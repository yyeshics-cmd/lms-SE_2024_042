package lms.model;

public abstract class Member implements Comparable<Member>{
    private String memberId;
    private String name;
    private int borrowedCount;
    private int maxBorrowedLimit;

    public Member(String memberId, String name, int maxBorrowedLimit){
        setMemberId(memberId);
        setName(name);
        setMaxBorrowedLimit(maxBorrowedLimit);
        this.borrowedCount = 0;
    }

    //getters
    public String getMemberId(){
        return memberId;
    }
    public String getName(){
        return name;
    }
    public int getBorrowedCount(){
        return borrowedCount;
    }
    public int getMaxBorrowedLimit(){ return maxBorrowedLimit; }

    //setters
    public void setMemberId(String memberId){
        if(memberId == null || memberId.isBlank()){
            throw new IllegalArgumentException("Member ID cannot be blank");
        }
        this.memberId = memberId;
    }
    public void setName(String name){
        if(name == null || name.isBlank()){
           throw new IllegalArgumentException("Name cannot be blank");
        }
        this.name = name;
    }
    public void setBorrowedCount(int borrowedCount){
        if(borrowedCount < 0){
            throw new IllegalArgumentException("Borrowed count cannot be negative");
        }
        this.borrowedCount = borrowedCount;
    }
    public void setMaxBorrowedLimit(int maxBorrowedLimit){
        if(maxBorrowedLimit < 0){
            throw new IllegalArgumentException("Max Borrowed Limit cannot be negative");
        }
        this.maxBorrowedLimit = maxBorrowedLimit;
    }

    public void incrementBorrowedCount(){
        setBorrowedCount(this.borrowedCount + 1);
    }

    public void decrementBorrowedCount(){
        if(borrowedCount > 0){
            setBorrowedCount(this.borrowedCount - 1);
        }
    }

    @Override
    public int compareTo(Member other){
        return Integer.compare(other.borrowedCount, this.borrowedCount);
    }

    public String toString(){
        return "Member ( Id = '" + memberId + "', Name = '" + name + "', borrowedCount = " + borrowedCount + ")";
    }

}