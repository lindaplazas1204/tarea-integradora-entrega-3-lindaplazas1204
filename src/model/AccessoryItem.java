package model;

public class AccessoryItem extends WishItem {

    private String type;
    private String brand;
    private String material;

    public AccessoryItem(String name, String type,
                         String brand, String material) {

        super(name);
        this.type = type;
        this.brand = brand;
        this.material = material;
    }

    public String getType() {
        return type;
    }

    public String getBrand() {
        return brand;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public String showInformation() {

        return "Accessory Item\n"
                + "Name: " + getName()
                + "\nType: " + type
                + "\nBrand: " + brand
                + "\nMaterial: " + material;
    }
}