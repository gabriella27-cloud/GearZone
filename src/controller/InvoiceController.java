package controller;

import model.HistoryModel;
import model.InvoiceModel;
import view.HistoryView;
import view.InvoiceView;

import java.sql.Connection;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class InvoiceController {
    private final InvoiceView view;
    private final InvoiceModel model;

    public InvoiceController(InvoiceView view, InvoiceModel model, String invID, String userID, String userName, Connection conn) {
        this.view = view;
        this.model = model;

        view.setTitle("Detail Invoice: " + invID);

        List<InvoiceModel.InvoiceItem> items = model.getInvoiceItems();
        double totalPrice = model.getTotalPrice();

        for (InvoiceModel.InvoiceItem item : items) {
            view.itemsPanel.add(view.createItemPanel(
                item.imagePath(),
                item.name(),
                item.quantity(),
                item.rentalDate(),
                item.dueDate(),
                item.price()
            ));
        }

        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        currencyFormat.setMaximumFractionDigits(0);
        view.totalPriceLabel.setText("Total: " + currencyFormat.format(totalPrice));

        view.backButton.addActionListener(e -> {
            view.dispose();
            HistoryView historyView = new HistoryView();
            HistoryModel historyModel = new HistoryModel(conn);

            new HistoryController(historyView, historyModel, userID, userName);
            historyView.setVisible(true);
        });

        view.setVisible(true);
    }
}