package Library;

import java.io.Serializable;

public class Books implements Serializable {
    private String name;
    private String author;
    private int price;

    public Books(String name,String author, int price) {
        this.name = name;
        this.author = author;
        this.price = price;
    }

    public String toString() {
        return "Books [name=" + name + ", author=" + author + ", price=" + price + "]";
    }

    public void settitle (String title) {
        this.name = title;
    }

    public void setauthor (String author) {
        this.author = author;
    }

    public void setprice (int price) {
        this.price = price;
    }


}
