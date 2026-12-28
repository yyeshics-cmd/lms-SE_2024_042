package lms.service;

import lms.exception.ItemNotAvailableException;
import lms.model.*;

import java.util.List;

public class LibraryController {
    private final Library library;

    public LibraryController(Library library){
        this.library = library;
    }

    public void addItem(String type, String id, String title, String detail){
        if(library.hasItem(id)){
            throw new IllegalArgumentException("An item with this ID already exists");
        }

        LibraryItem item;

        if(type.equals("Book")){
            item = new Book(id, title, detail);
        }else if(type.equals("DVD")){
            try{
                int duration = Integer.parseInt(detail);
                item = new DVD(id, title, duration);
            }catch(NumberFormatException e){
                throw new IllegalArgumentException("Duration must be a whole number");
            }
        }else if(type.equals("Magazine")){
            try{
                int issueNumber = Integer.parseInt(detail);
                item = new Magazine(id, title, issueNumber);
            }catch(NumberFormatException e){
                throw new IllegalArgumentException("IssueNumber must be a whole number");
            }
        }else{
            throw new IllegalArgumentException("Invalid item type");
        }

       library.addItem(item);
    }

    public void borrow(String itemId, String memberId) throws ItemNotAvailableException{
        library.borrowItem(itemId, memberId);
    }

    public void giveBack(String itemId) throws ItemNotAvailableException{
        library.returnItem(itemId);
    }

    public List<LibraryItem> getItems(){
        return library.getLibraryItem();
    }

    public List<Member> getMembers(){
        return library.getMembers();
    }
}
