package LibraryManagement;

import java.util.ArrayList;
import java.util.List;

public class BookService {
    List<BookData> bookdb = new ArrayList<>();

    public void addBook(String id) {
        boolean flag = false;
        for (BookData i : bookdb) {
            if (i.book_id.equals(id)) {
                i.count += 1;
                flag = true;
            }
        }

        if (!flag) {
            bookdb.add(new BookData(id));
        }
    }

    // returns the count of the book
    public int search(String id) {
        for (BookData i : bookdb) {
            if (i.book_id.equals(id)) {
                if (i.count > 0) return i.count;
            }
        }
        return 0;
    }

    public void issueBook(String id) {
        int n = search(id);
        if(n==0){
            System.out.println("Book is not available");
        }else{
            for(BookData i : bookdb){
                if(i.book_id.equals(id)){
                    i.count -= 1;
                }
            }
        }
    }

}

