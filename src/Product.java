public class Product {
    private String title;
    private String description;
    private String subCategory;
    private double price;
    private int pieces;
    private int orderCounter;

    public Product(String title, String description, String subCategory, double price, int pieces){
        this.title = title;
        this.description = description;
        this.subCategory = subCategory;
        this.price = price;
        this.pieces = pieces;
        orderCounter=0;
    }

    public String getTitle(){
        return title;
    }

    public String getSubCategory(){
        return subCategory;
    }

    public double getPrice(){
        return price;
    }

    public int getPieces(){
        return pieces;
    }

    public int getOrderCounter() {
        return orderCounter;
    }

    public void setPieces(int pieces){
        this.pieces = pieces;
    }

    public void change(String title, String description, String subCategory, double price, int pieces){
        this.title = title;
        this.description = description;
        this.subCategory = subCategory;
        this.price = price;
        this.pieces = pieces;
    }

    public void show(){
        System.out.println("Τίτλος:" +title);
        System.out.println("Περιγραφή:" +description);
        System.out.println("Κατηγορία:" +subCategory);
        System.out.println("Τιμή:" +price);
        System.out.println("Τεμάχια:" +pieces);
    }

    public void increaseOrderCounter(){
        orderCounter++;
    }

    public void decreaseOrderCounter(){
        orderCounter--;
    }
}
