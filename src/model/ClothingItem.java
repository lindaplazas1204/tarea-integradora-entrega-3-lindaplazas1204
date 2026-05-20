package model;

public class ClothingItem extends WishItem {

    private String category;
    private String brand;
    private String size;

    public ClothingItem(String name, String category,
                        String brand, String size) {

        super(name);
        this.category = category;
        this.brand = brand;
        this.size = size;
    }

    @Override
    public String showInformation() {
        return getName() + " - Talla: " + size;
    }
}