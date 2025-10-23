package Movie;

public class Type {


    private String name;
    private String price;


    public Type ( String name, String price) {

        this.name = name;
        this.price = price;
    }


    //----------------------------------------------

    //set sa name
    public void setName(String name) {
        this.name = name;
    }

    //get sa name
    public String getName() {
        return name;
    }

    //---------------------------------------------

    //set sa price
    public void setPrice(String price) {
        this.price = price;
    }

    //get sa name

    public String getPrice() {
        return price;
    }
}




