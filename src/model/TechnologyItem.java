package model;

public class TechnologyItem extends WishItem {

    private String brand;
    private String model;
    private String specifications;

    public TechnologyItem(String name, String brand,
                          String model, String specifications) {

        super(name);
        this.brand = brand;
        this.model = model;
        this.specifications = specifications;
    }

    @Override
    public String showInformation() {
        return getName() + " - " + brand + " - " + model;
    }
}