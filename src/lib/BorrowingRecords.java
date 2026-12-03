package lib;

import java.io.Serializable;
import java.time.LocalDate;


public class BorrowingRecords implements Serializable {

    private final int idProcess;
    private int isbnBook;
    private Member member;
    private LocalDate loanDate;
    private LocalDate expectedReturn;

    public BorrowingRecords(int isbnBook, Member member,
                        LocalDate loanDate, LocalDate expectedReturn,int countIdProcess) {
        this.isbnBook = isbnBook;
        this.member=member;
        this.loanDate = loanDate;
        this.expectedReturn = expectedReturn;
        this.idProcess=countIdProcess;

    }

    public int getIsbnBook() { return this.isbnBook; }
    public Member getMember(){
        return this.member;
    }
    public LocalDate getLoanDate() { return this.loanDate; }
    public LocalDate getExpectedReturn() { return this.expectedReturn; }
    public  int getIdProcess(){
        return this.idProcess;
    }


}
