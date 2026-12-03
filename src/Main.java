import gui.MainFrame;
import lib.Library;

public class Main{
    public static void main(String[] args) {
        Library library=new Library();
        MainFrame m=new MainFrame(library);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Saving data ...");
            library.saveData("book.txt",library.getBooks(),"Error save books");
            library.saveData("member.txt",library.getMembers(),"Error save members");
            library.saveData("borrowRecords.txt",library.getBorrowRecords(),"Error save borrow records");
            library.saveData("waitingQueue.txt",library.getWaitingQueue(),"Error save waiting Queue");
            System.out.println("Save is good");
        }));
    }
}