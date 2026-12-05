package lms;

import lms.exception.ItemNotAvailableException;
import lms.exception.MemberNotFoundException;
import lms.model.*;
import lms.service.Library;

public class Main {

    public static void attempt(Library library, String itemId, String memberId){
        try{
            library.borrowItem(itemId, memberId);
        }catch(ItemNotAvailableException e){
            System.out.println("Cannot borrow: " + e.getMessage());
        }catch(MemberNotFoundException e){
            System.out.println("Unknown member: " + e.getMemberId());
        }finally{
            System.out.println("    (attempt finished: item " + itemId + ", member " + memberId + ")");
        }
    }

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

        // 1.Success
        System.out.println("1. Success");
        attempt(library, "B001", "S001");

        // 2.Already on loan (checked exception)
        System.out.println("2. Already on loan (checked exception)");
        attempt(library, "B001", "S002");

        // 3.Unknown member (unchecked exception)
        System.out.println("3. Unknown member (unchecked exception)");
        attempt(library, "D001", "S999");

        // 4.Unknown item
        System.out.println("4. Unknown item");
        attempt(library, "X404", "S001");

        // 5.Returning something not on loan
        System.out.println("5. Returning something not on loan");
        try{
            library.returnItem("B003");
        }catch(ItemNotAvailableException e){
            System.out.println("Cannot return: " + e.getMessage());
        }

        // 6.Bad data (IllegalArgumentException)
        System.out.println("6. Bad data (IllegalArgumentException)");
        try{
            new Book("B002", " ", "Someone");
        }catch(IllegalArgumentException e){
            System.out.println("Invalid book: " + e.getMessage());
        }

        // 7.Student's limit of 3
        System.out.println("7. Student borrowing limit");
        attempt(library, "B002", "S001");
        attempt(library, "B003", "S001");
        attempt(library, "B004", "S001");

        // 8.Return free slot so a borrows work again
        System.out.println("8. Return frees a slot");
        try {
            library.returnItem("B001");
        } catch (ItemNotAvailableException e) {
            System.out.println("Cannot return: " + e.getMessage());
        }
        attempt(library, "B004", "S001");

    }
}
