package lib;

import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

public class Member implements Serializable {

    private int membershipNumber;
    private String name;
    private boolean graduating;
    private int  countLoanBook;


    public Member(int membershipNumber, String name, boolean graduating) {
        this.membershipNumber = membershipNumber;
        this.name = name;
        this.graduating = graduating;
        this.countLoanBook=0;
    }

    public int getMembershipNumber() { return this.membershipNumber; }
    public String getName() { return this.name; }
    public boolean isGraduating() { return this.graduating; }
    public int getCountLoanBook(){
        return this.countLoanBook;
    }

    public void addBookLoan(){
        countLoanBook++;
    }
    public void removeBookLoan(){
        countLoanBook--;
    }
}
