package LibraryManagement;

public class BookData {
    public String book_id;
    public boolean status;
    public int count;

    BookData(String id){
        this.book_id = id;
        this.count = 1;
        this.status = true;
    }

}
