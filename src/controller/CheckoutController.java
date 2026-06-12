package controller;

import model.CartModel;
import model.CartModel.CartItem;
import model.CheckoutModel;
import model.CheckoutModel.Branch;
import view.CartView;
import view.CheckoutView;
import view.HomeView;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class CheckoutController {
    private final CheckoutView view;
    private final CheckoutModel model;
    private final String userID;
    private final String userName;
    private final List<CartItem> items;
    private final double grandTotal;
    private String selectedShippingType = null;
    private String selectedShippingDetail = null;
    private String selectedPaymentMethod = null;

    public CheckoutController(CheckoutView view, CheckoutModel model, String userID, String userName, List<CartItem> items, double grandTotal) {
        this.view = view;
        this.model = model;
        this.userID = userID;
        this.userName = userName;
        this.items = items;
        this.grandTotal = grandTotal;

        view.setController(this);
        view.updateCartItems(items);
        view.cartItemCountLabel.setText(String.valueOf(items.stream().mapToInt(CartItem::getQuantity).sum()));

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        currencyFormat.setMaximumFractionDigits(0);
        view.totalLabelValue.setText(currencyFormat.format(grandTotal));
        view.displayPaymentMethods(model.getPaymentMethods());

        view.backButton.addActionListener(e -> {
            view.dispose();
            CartModel cartModel = new CartModel(userID);
            CartView cartView = new CartView();

            new CartController(cartView, cartModel, userID, userName);
            cartView.setVisible(true);
        });

        view.deliveryOptionPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectedShippingType = "Delivery";
                view.updateSelectedDeliveryUIMaster("Delivery", view.deliveryOptionPanel);

                String address = model.getCustomerAddress();
                view.showAddressChooser(address);
            }
        });

        view.pickupOptionPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                selectedShippingType = "Pickup";
                view.updateSelectedDeliveryUIMaster("Pickup", view.pickupOptionPanel);

                List<Branch> branches = model.getBranches();
                view.showBranchChooser(branches);
            }
        });

        view.payButton.addActionListener(e -> {
            if (selectedShippingType == null) {
                JOptionPane.showMessageDialog(view, "Silakan pilih metode pengiriman (Delivery atau Pickup).", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (selectedShippingDetail == null) {
                JOptionPane.showMessageDialog(view, "Silakan pilih alamat pengiriman atau cabang pengambilan.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (selectedPaymentMethod == null) {
                JOptionPane.showMessageDialog(view, "Silakan pilih metode pembayaran.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = model.processCheckout(selectedPaymentMethod, selectedShippingType, selectedShippingDetail, grandTotal);

            if (success) {
                JOptionPane.showMessageDialog(view, "Pembayaran berhasil! Terima kasih telah menyewa di GearZone.", "Sukses", JOptionPane.INFORMATION_MESSAGE);
                view.dispose();

                new HomeView(model.conn, userID, userName).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(view, "Terjadi kesalahan saat memproses pembayaran. Silakan coba lagi.", "Pembayaran Gagal", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    public void handleSubOptionSelected(String detail) {
        this.selectedShippingDetail = detail;
        view.updateAddressOrBranchSelectionUI(detail);
    }

    public void handlePaymentMethodSelected(String methodName) {
        this.selectedPaymentMethod = methodName;
        view.updateSelectedPaymentUIMaster(methodName);
    }
}