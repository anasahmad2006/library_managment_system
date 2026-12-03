package lib;


import java.io.*;
import java.time.LocalDate;
import java.util.Map;
import java.util.TreeMap;


public class Library {
    private AVLTree<Book> books = new AVLTree<>();
    private AVLTree<BorrowingRecords> borrowRecords = new AVLTree<>();
    private AVLTree<Member> members = new AVLTree<>();
    private CustomPriorityQueue<WaitingRequest> waitingQueue;

    public static int countIdRecords;
    public static void setCountIdRecords(int maxCount) {
        countIdRecords = maxCount;
    }

    public Library() {
        this.books = readData("book.txt", new AVLTree<Book>(), "Error read file book");
        this.members = readData("member.txt", new AVLTree<Member>(), "Error read file member");
        this.borrowRecords = readData("borrowRecords.txt", new AVLTree<BorrowingRecords>(), "Error read file borrow record");
        this.waitingQueue=readData("waitingQueue.txt",new CustomPriorityQueue<>(),"Error read file waiting Queue");

        int maxBorrowId = findMaxRecordId(this.borrowRecords.root);
        setCountIdRecords(maxBorrowId);
    }

    public AVLTree<Book> getBooks() {
        return this.books;
    }
    public AVLTree<Member> getMembers() {
        return this.members;
    }
    public AVLTree<BorrowingRecords> getBorrowRecords() {
        return this.borrowRecords;
    }
    public CustomPriorityQueue<WaitingRequest> getWaitingQueue(){
        return this.waitingQueue;
    }
    //methods Book
    public String addBook(Book book) {
        Node<Book> bookIsFoundOrNot = this.books.search(book.getIsbn(), this.books.root);
        if (bookIsFoundOrNot == null) {
            this.books.root =this.books.insert(book, book.getIsbn(), this.books.root);
            return "Add Success";
        }
        else {
            bookIsFoundOrNot.data.addCopies(book.getCopies());
            return "The Book is really found,add copies";
        }
    }

    public void deleteBook(int isbn) {
        this.books.root =this.books.delete(isbn, this.books.root);
    }

    public void editBook(int isbn, String title, String author, int publicationYear,
                         String specialization, int copies) {
        this.books.edit(isbn, this.books.root, new Book(isbn, title, author, publicationYear, specialization, copies));
    }

    public Book searchBook(int isbn) {
        Node<Book> searchBook = this.books.search(isbn, this.books.root);
        if (searchBook != null) {
            return searchBook.data;
        }
        return null;
    }

    public int availableBook() {
        return countAvailable(this.books.root);
    }

    private int countAvailable(Node<Book> root) {
        if (root == null) {
            return 0;
        }
        int countRoot = root.data.getCopies();
        int countLeft = countAvailable(root.left);
        int countRight = countAvailable(root.right);

        return countRoot + countLeft + countRight;
    }
    public int totalBooks(){
        return countTotalBook(this.books.root);
    }
    private int countTotalBook(Node<Book> root){
        if(root==null){
            return 0;
        }
        return 1+countTotalBook(root.left) +countTotalBook(root.right);
    }

    //methods Member
    public String addMember(Member member) {
        Node<Member> memberIsFoundOrNot = this.members.search(member.getMembershipNumber(), this.members.root);
        if (memberIsFoundOrNot == null) {
            this.members.root =this.members.insert(member, member.getMembershipNumber() , this.members.root);
            return "Add Success";
        } else {
            return "Member is really found";
        }
    }

    public void deleteMember(int membershipNumber) {
        this.members.root=this.members.delete(membershipNumber, this.members.root);
    }

    public void editMember(int membershipNumber, String name, boolean graduating) {
        this.members.edit(membershipNumber, this.members.root, new Member(membershipNumber, name, graduating));
    }
    public int totalMembers(){
        return countTotalMember(this.members.root);
    }
    private int countTotalMember(Node<Member> root){
        if(root==null){
            return 0;
        }
        return 1+countTotalMember(root.left) +countTotalMember(root.right);
    }


    public BorrowingRecords searchBorrowRecord(int idProcess) {
        Node<BorrowingRecords> borrowingRecordsNode = this.borrowRecords.search(idProcess, this.borrowRecords.root);
        if (borrowingRecordsNode != null) {
            return borrowingRecordsNode.data;
        } else {
            return null;
        }
    }


    //loanBook
    public int checkOutRangeOfLoanOrNot(int countLoanBook) {
        if (countLoanBook >= 3) {
            return 0;
        } else {
            return 1;
        }

    }
    private boolean checkBookAvailableOrNot(int isbn) {
        Node<Book> book = this.books.search(isbn, this.books.root);
        if (book.data.getCopies() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public String loanBook(int membershipNumber, int isbn, LocalDate returnLoan) {
        Node<Member> mem = this.members.search(membershipNumber, this.members.root);
        if (mem != null) {
            int checkAvailableMemberLoanOrNot = checkOutRangeOfLoanOrNot(mem.data.getCountLoanBook());
            if (checkAvailableMemberLoanOrNot == 0) {
                return "member can't borrow Book (Out Of Range) ";
            }
            Member newMem = mem.data;
            Node<Book> book = this.books.search(isbn, this.books.root);
            if (book != null) {
                boolean availableOrNot = checkBookAvailableOrNot(isbn);
                if (availableOrNot) {
                    Book b = book.data;
                    b.borrowOneCopy();
                    b.increaseBorrowCount();
                    this.books.edit(book.key, this.books.root, b);

                    newMem.addBookLoan();
                    this.members.edit(membershipNumber, this.members.root, newMem);

                    BorrowingRecords borrowRecord = new BorrowingRecords(isbn, newMem, LocalDate.now(), returnLoan,++countIdRecords);

                    this.borrowRecords.root=this.borrowRecords.insert(borrowRecord,borrowRecord.getIdProcess(),this.borrowRecords.root);
                    return "Borrow Book Success";
                }
                else {
                    waitingQueue.add(new WaitingRequest(isbn,newMem, LocalDate.now()));
                    return "add Waiting Queue Success";
                }
            }
            return "Book not found";
        }
        return "member Not Found";
    }

    public String returnBook(int membershipNumber, int isbn) {
        Node<Member> memNode = this.members.search(membershipNumber, this.members.root);
        Node<Book> bookNode = this.books.search(isbn, this.books.root);

        if (memNode == null || bookNode == null) {
            return "Member or Book not found";
        }
        Member member = memNode.data;
        Book book = bookNode.data;

        member.removeBookLoan();
        book.addCopies(1);

        this.books.edit(isbn, this.books.root, book);
        this.members.edit(membershipNumber, this.members.root, member);

        CustomPriorityQueue<WaitingRequest> tempQueue = new CustomPriorityQueue<>();
        boolean assignedToWaitingStudent = false;

        while (!waitingQueue.isEmpty()) {
            WaitingRequest currentRequest = waitingQueue.poll();

            if (!assignedToWaitingStudent && currentRequest.getIsbnBook() == isbn) {
                Member waitingMember = currentRequest.getMember();

                if (checkOutRangeOfLoanOrNot(waitingMember.getCountLoanBook()) != 0) {
                    book.borrowOneCopy();
                    book.increaseBorrowCount();
                    waitingMember.addBookLoan();

                    this.books.edit(isbn, this.books.root, book);
                    this.members.edit(waitingMember.getMembershipNumber(), this.members.root, waitingMember);

                    BorrowingRecords newRecord = new BorrowingRecords(isbn, waitingMember, LocalDate.now(), LocalDate.now().plusDays(14),++countIdRecords);

                    this.borrowRecords.root = this.borrowRecords.insert(newRecord, newRecord.getIdProcess(), this.borrowRecords.root);

                    assignedToWaitingStudent = true;
                    System.out.println("Book automatically assigned to waiting member: " + waitingMember.getName());
                } else {
                    tempQueue.add(currentRequest);
                }
            } else {
                tempQueue.add(currentRequest);
            }
        }
        waitingQueue.addAll(tempQueue);

        return "Book Returned Successfully" + (assignedToWaitingStudent ? " and assigned to next student." : "");
    }
    private int findMaxRecordId(Node<BorrowingRecords> node) {
        if (node == null) {
            return 0;
        }
        while (node.right != null) {
            node = node.right;
        }
        return node.key;
    }


    //mostBorrowedBook
    public Book mostBorrowedBook() {
        if (this.books.root == null) {
            return null;
        }
        Node<Book> resultNode = findMostBorrowed(this.books.root);
        return resultNode != null ? resultNode.data : null;
    }

    private Node<Book> findMostBorrowed(Node<Book> node) {
        if (node == null) {
            return null;
        }
        Node<Book> maxNode = node;
        Node<Book> leftMax = findMostBorrowed(node.left);
        if (leftMax != null && leftMax.data.getBorrowCount() > maxNode.data.getBorrowCount()) {
            maxNode = leftMax;
        }
        Node<Book> rightMax = findMostBorrowed(node.right);
        if (rightMax != null && rightMax.data.getBorrowCount() > maxNode.data.getBorrowCount()) {
            maxNode = rightMax;
        }
        return maxNode;
    }

    //most read author
    public String mostAuthorRead() {
        if (this.books.root == null) {
            return null;
        }
        Map<String, Integer> mostRead = new TreeMap<>();
        findMostAuthorRead(this.books.root, mostRead);

        int count = -1;
        String mostAuthor = null;
        for (Map.Entry<String, Integer> m : mostRead.entrySet()) {
            if (m.getValue() > count) {
                count = m.getValue();
                mostAuthor = m.getKey();
            }
        }
        return mostAuthor;
    }
    private void findMostAuthorRead(Node<Book> node, Map<String, Integer> mostRead) {
        if (node == null) {
            return;
        }

        Book currentBook = node.data;
        String author = currentBook.getAuthor();
        int borrows = currentBook.getBorrowCount();
        mostRead.put(author, mostRead.getOrDefault(author, 0) + borrows);

        findMostAuthorRead(node.left, mostRead);
        findMostAuthorRead(node.right, mostRead);
    }


    //method saveDataInFiles
    public void saveData(String fileName, Object data, String errorMessage) {
        try (ObjectOutputStream obj = new ObjectOutputStream(new FileOutputStream(fileName))) {
            obj.writeObject(data);
            obj.flush();
        } catch (IOException e) {
            System.out.println(errorMessage);
        }
    }

    //readDataFiles
    @SuppressWarnings("unchecked")
    public <T> T readData(String fileName, T defaultValue, String errorMessage) {
        try (ObjectInputStream obj = new ObjectInputStream(new FileInputStream(fileName))) {
            return (T) obj.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(errorMessage);
        }
        return defaultValue;
    }
}


