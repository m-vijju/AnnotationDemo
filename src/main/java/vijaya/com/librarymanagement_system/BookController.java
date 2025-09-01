package vijaya.com.librarymanagement_system;

public class BookController {
    private Books book;
    private BookView view;

    public BookController(Books book, BookView view) {
        this.book = book;
        this.view = view;
    }

    public void setBookId(int bid) {
        book.setBid(bid);
    }

    public void setBookName(String bname) {
        book.setBname(bname);
    }

    public void setBookType(String btype) {
        book.setBtype(btype);
    }

    public int getBookId() {
        return book.getBid();
    }

    public String getBookName() {
        return book.getBname();
    }

    public String getBookType() {
        return book.getBtype();
    }

    public void updateView() {
        view.print(book.getBid(), book.getBname(), book.getBtype());
    }
}