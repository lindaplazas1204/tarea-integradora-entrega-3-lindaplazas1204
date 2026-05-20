package model;

public abstract class WishItem {

    private String name;

    public WishItem(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract String showInformation();
}