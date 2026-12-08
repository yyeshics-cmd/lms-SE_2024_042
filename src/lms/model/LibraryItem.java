package lms.model;

import lms.exception.ItemNotAvailableException;

public abstract class LibraryItem implements Loanable{
    private String id;
    private String title;
    private boolean isBorrowed;
    private Member borrower;

    public LibraryItem(String id, String title){
        setId(id);
        setTitle(title);
        this.isBorrowed = false;
    }

    //getters
    public String getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public boolean isBorrowed(){
        return isBorrowed;
    }

    //setters
    public void setId(String id){
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("ID cannot be empty");
        }
        this.id = id;
    }
    public void setTitle(String title){
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Title cannot be empty");
        }
        this.title = title;
    }

    public void setBorrowed(boolean borrowed){
        this.isBorrowed = borrowed;
    }

    @Override
    public void loan(Member member) throws ItemNotAvailableException{
        if(isBorrowed){
            throw new ItemNotAvailableException(title + " is already on loan.");
        }else if(member.getBorrowedCount() >= member.getMaxBorrowedLimit()){
            throw new ItemNotAvailableException(member.getName() + " has reached the limit of " + member.getMaxBorrowedLimit() + " items.");
        }else{
            isBorrowed = true;
            this.borrower = member;
            member.incrementBorrowedCount();
            System.out.println(title + " loaned to " + member.getName());
        }
    }

    public void returnItem() throws ItemNotAvailableException{
        if(isBorrowed){
            isBorrowed = false;
            if(borrower != null){
                borrower.decrementBorrowedCount();
                System.out.println(title + " returned.");
                this.borrower = null;
            }
        }else{
            throw new ItemNotAvailableException(title + " is not on loan.");
        }
    }

    public abstract double calculateLateFee(int daysLate);

    public String toString(){
        return getClass().getSimpleName() + "{ID = '" + id + "', Title = '" + title + "', Borrowed = " + isBorrowed + "}";
    }

}
