package lms;

import lms.model.*;
import lms.service.Library;
import lms.ui.MainFrame;
import lms.service.LibraryController;

import javax.swing.*;

public class GuiMain {
    public static void main(String[] args){
        Library library = new Library();

        Book b1 = new Book("B001", "Clean Code", "Robert C.Martin");
        Book b2 = new Book("B002", "Effective Java", "Joshua Bloch");
        Book b3 = new Book("B003", "Head First Java", "Kathy Sierra");
        Book b4 = new Book("B004", "Design Patterns", "Erich Gamma");

        DVD d1 = new DVD("D001", "Introduction to Algorithms", 120);
        Magazine m1 = new Magazine("M001", "Software Weekly", 42);

        library.addItem(b1);
        library.addItem(b2);
        library.addItem(b3);
        library.addItem(b4);
        library.addItem(d1);
        library.addItem(m1);

        Member s1 = new Student("S001", "Alice");
        Member s2 = new Student("S002", "Kasun Silva");
        Member st1 = new Staff("ST001", "Dr. Smith");

        library.addMember(s1);
        library.addMember(s2);
        library.addMember(st1);

        SwingUtilities.invokeLater(() -> {
            LibraryController controller = new LibraryController(library);

            MainFrame frame = new MainFrame(controller);
            frame.setVisible(true);
        });
    }
}
