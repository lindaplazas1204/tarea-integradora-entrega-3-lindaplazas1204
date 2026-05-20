package model;

public class BookItem extends WishItem {

    private String author;
    private String editorial;
    private String genre;

    public BookItem(String name, String author,
                    String editorial, String genre) {

        super(name);
        this.author = author;
        this.editorial = editorial;
        this.genre = genre;
    }

    @Override
    public String showInformation() {
        return getName() + " - " + author;
    }
}