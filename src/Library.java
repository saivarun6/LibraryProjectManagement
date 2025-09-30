import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private Map<Integer, Book> books=new HashMap<>();
    private Map<Integer, Member> members=new HashMap<>();
    private List<Transaction>transactions=new ArrayList<>();
    public void addBook(Book book) {
        books.put(book.getBookId(),book);
        System.out.println("Book added successfully");
    }
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found");
            return;
        }
        books.values().forEach(System.out::println);
    }
    public void registerMember(Member member) {
        members.put(member.getMemberId(),member);
        System.out.println("Member registered successfully");
    }
    public void viewMembers() {
        if (members.isEmpty()) {
            System.out.println("No members found");
            return;
        }
        members.values().forEach(System.out::println);
    }
    public void issueBook(int bookId, int memberId) {
        Book book=books.get(bookId);
        Member member=members.get(memberId);
        if (book==null) {
            System.out.println("Book not found");
            return;
        }
        if (member==null) {
            System.out.println("Member not found");
            return;
        }
        if(book.getQuantity()>0){
            book.setQuantity(book.getQuantity()-1);
            transactions.add(new Transaction(bookId,memberId));
            System.out.println("Book Issued successfully");
        }else{
            System.out.println("Book Not available");
        }
    }
    public void returnBook(int bookId, int memberId) {
        for(Transaction transaction:transactions){
            if(transaction.getBookId()==bookId&&transaction.getMemberId()==memberId){
                Book book=books.get(bookId);
                if(book==null){
                    book.setQuantity(book.getQuantity()+1);
                }
                transactions.remove(transaction);
                System.out.println("Book Returned successfully");
                return;
            }
        }
        System.out.println("No such issued record found");
    }
    public void viewIssuedBooks() {
        if (transactions.isEmpty()) {
            System.out.println("No issued books found");
            return;
        }
        transactions.forEach(System.out::println);
    }
}
