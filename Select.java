package Movie;

public class Select {
    private Integer id;
    private String title;
    private String price;


    public Select(Integer id, String title, String price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }



    public void setName (String title) {
            this.title = title;

        }
        public String getName() {
        return this.title;
        }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getPrice() {
        return price;
    }
}


