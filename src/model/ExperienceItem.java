package model;

public class ExperienceItem extends WishItem {

    private String type;
    private String city;
    private String restrictions;

    public ExperienceItem(String name, String type,
                          String city, String restrictions) {

        super(name);
        this.type = type;
        this.city = city;
        this.restrictions = restrictions;
    }

    public String getType() {
        return type;
    }

    public String getCity() {
        return city;
    }

    public String getRestrictions() {
        return restrictions;
    }

    @Override
    public String showInformation() {

        return "Experience Item\n"
                + "Name: " + getName()
                + "\nType: " + type
                + "\nCity: " + city
                + "\nRestrictions: " + restrictions;
    }
}