/** Project: Lab4
 * Purpose Details: piza class
 * Course: IST 242
 * Author: Nafiz Hussain
 * Date Developed: 3/27/2026
 * Last Date Changed:3/31/2026...
 */
 //Pizza class with fields, constructor, getters/setters.

public class Pizza {
    private String size;
    private String crust;
    private String toppings;

    // Default constructor (required for Jackson)
    public Pizza() {}

    public Pizza(String size, String crust, String toppings) {
        this.size = size;
        this.crust = crust;
        this.toppings = toppings;
    }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public String getCrust() { return crust; }
    public void setCrust(String crust) { this.crust = crust; }

    public String getToppings() { return toppings; }
    public void setToppings(String toppings) { this.toppings = toppings; }

    @Override
    public String toString() {
        return "Pizza{" +
                "size='" + size + '\'' +
                ", crust='" + crust + '\'' +
                ", toppings='" + toppings + '\'' +
                '}';
    }
}