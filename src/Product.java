public class Product {

    public String name;

    public String description;

    public String ID;

    public double cost;

    //Contructor
    public Product(String name, String description, String ID, double cost) {
        this.name = name;
        this.description = description;
        this.ID = ID;
        this.cost = cost;
    }

    //Getters and Setters

    public double getCost() {
        return cost;
    }

    public String getDescription() {
        return description;
    }

    public String getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setName(String name) {
        this.name = name;
    }

    //Override toString()
    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", ID='" + ID + '\'' +
                ", cost=" + cost +
                '}';
    }

    public String toCSVDataString() {
        return ID + ", " + name + ", " + description + ", " + cost;
    }

    public String toXMLDataString() {
        return "<Product>\n" +
                "   <ID>" + ID + "</ID>\n" +
                "   <Name>" + name + "</Name>\n" +
                "   <Description>" + description + "</Description>\n" +
                "   <Cost>" + cost + "</Cost>\n" +
                "</Product>";
    }

    public String toJSONDataString() {
        return "{ \"ID\": \"" + ID +
                "\", \"name\": \"" + name +
                "\", \"description\": \"" + description +
                "\", \"cost\": " +
                cost + " }";
    }

    public String getId() {
        return ID;
    }
}
