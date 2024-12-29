import java.util.List;

public class Product {
    private String title;
    private String description;
    private String subcategory;
    private double price;
    private int pieces;

    private int orderCounter;

    public Product(String title, String description,String subcategory, double price, int pieces)
    {
        this.title=title;
        this.description=description;
        this.subcategory=subcategory;
        this.price=price;
        this.pieces=pieces;
        orderCounter=0;
    }

    public Product() {}

    public void change(String title, String description, String subcategory, double price, int pieces)
    {
        this.title=title;
        this.description=description;
        this.subcategory=subcategory;
        this.price=price;
        this.pieces=pieces;
    }

    public void show()
    {
        System.out.println("Τίτλος: "+title);
        System.out.println("Περιγραφή: "+description);
        System.out.println("Κατηγορία: "+subcategory);
        System.out.println("Τιμή: "+price);
        System.out.println("Κομμάτια: "+pieces);
    }

    public void increaseOrderCounter()
    {
        orderCounter++;
    }

    public void decreaseOrderCounter()
    {
        orderCounter--;
    }

    public double getPrice() {
        return price;
    }

    public int getPieces() {
        return pieces;
    }

    public String getSubcategory() {
        return subcategory;
    }

    public String getDescription() {
        return description;
    }

    public String getTitle() {
        return title;
    }
    public int getOrderCounter() {
        return orderCounter;
    }

    public void setSubcategory(String subcategory) {
        this.subcategory = subcategory;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPieces(int pieces) {
        this.pieces = pieces;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setOrderCounter(int orderCounter) {
        this.orderCounter = orderCounter;
    }


}
