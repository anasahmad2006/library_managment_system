package lib;

import java.io.Serializable;
import java.time.LocalDate;


public class WaitingRequest implements Comparable<WaitingRequest>, Serializable {
    private int isbnBook;
    private Member member;
    private LocalDate requestDate;


    public WaitingRequest(int isbnBook, Member member,LocalDate requestDate){
        this.isbnBook=isbnBook;
        this.member=member;
        this.requestDate=requestDate;
    }

    public int getIsbnBook(){
        return this.isbnBook;
    }
    public Member getMember(){
        return member;
    }
    public LocalDate getRequestDate(){
        return requestDate;
    }

    @Override
    public int compareTo(WaitingRequest other){
        if(this.member.isGraduating() && !other.member.isGraduating()){
            return 1;
        }
        if(!this.member.isGraduating() && other.member.isGraduating()){
            return -1;
        }
        return other.requestDate.compareTo(this.requestDate);
    }

}
