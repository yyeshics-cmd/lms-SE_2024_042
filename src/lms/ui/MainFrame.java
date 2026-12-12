package lms.ui;

import lms.model.Book;
import lms.model.DVD;
import lms.model.LibraryItem;
import lms.model.Magazine;
import lms.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;

public class MainFrame extends JFrame {
    private Library library;
    private JTable table;
    private DefaultTableModel tableModel;

    public MainFrame(Library library){
        this.library = library;

        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820, 460);
        setLocationRelativeTo(null);
    }

    private JPanel createTablePanel(){
        String columns[] = {"ID", "Title", "Type", "Detail", "Status"};

        tableModel = new DefaultTableModel(columns, 0);

        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        JPanel panel = new JPanel(new BorderLayout());

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private void refreshTable(){
        tableModel.setRowCount(0);

        for(LibraryItem item : library.getLibraryItem()){
            String type = "";
            String detail = "";

            if(item instanceof Book){
                Book book = (Book) item;

                type = "Book";
                detail = book.getAuthor();
            }else if(item instanceof DVD){
                DVD dvd = (DVD) item;

                type = "DVD";
                detail = "120 min";
            }else if(item instanceof Magazine){
                type = "Magazine";
                detail = "Issue 42";
            }

            String status;
            if(item.isBorrowed()){
                status = "Borrowed";
            }else{
                status = "Available";
            }

            Object[] row = {
                    item.getId(),
                    item.getTitle(),
                    type,
                    detail,
                    status
            };

            tableModel.addRow(row);
        }
    }
}
