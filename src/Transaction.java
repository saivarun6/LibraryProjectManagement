public class Transaction {
    private int bookId;
    private int memberId;
    public Transaction(int bookId, int memberId) {
        this.bookId=bookId;
        this.memberId=memberId;
    }
    public int getBookId() {
        return bookId;
    }
    public int getMemberId() {
        return memberId;
    }
    @Override
    public String toString() {
        return "BookID: " + bookId + ", MemberID: " + memberId;
    }
}
