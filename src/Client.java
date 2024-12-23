import java.util.ArrayList;

public class Client extends User{

    private String firstname;
    private String lastname;
    private static ClientOrder clientOrder;
    private static ArrayList<ClientOrder> history;


    public Client(String firstname, String lastname, String username, String password){
        super(username, password);
        this.firstname = firstname;
        this.lastname = lastname;
        clientOrder = new ClientOrder();
        history = new ArrayList<>();

    }

    public static void addProductInBasket(ArrayList<Product> products){

        String title;
        int pieces;
        Product product = null;
        read(title, pieces);
        for (Product pr: products){
            if(pr.getTitle().equals(title)){
                pr.increaseOrderCounter();
                product=pr;
            }
        }


        if(pieces<=product.getPieces()){
            ProductOrder newProductOrder = new ProductOrder(product, pieces);
            clientOrder.addClientOrderList(newProductOrder);
            clientOrder.addCost(product.getPrice()*product.getPieces());
        }

        else{
            write("Τα τεμάχια/κιλά δεν είναι αρκετά");
        }

    }

    public static void updateBasket(ArrayList<Product> products){

        String answer;
        ask("Αλλαγή ποσότητας ή διαγραφή;");
        read(answer);
        if(answer.equals("Αλλαγή πόσοτητας")){
            String title;
            int newPieces;
            read(title, newPieces);
            if(newPieces>0) {
                for (int i = 0; i < clientOrder.getClientOrderList().size(); i++) {
                    Product product;
                    product = clientOrder.getClientOrderList().get(i).getProduct();

                    if (product.getTitle().equals(title)) {
                        //Αφαιρούμε παλιά τιμή προιόντος
                        clientOrder.addCost((-1)*product.getPrice()* product.getPieces());
                        //Προσθέτουμε νέα τιμή προιόντος
                        clientOrder.addCost(product.getPrice()*newPieces);
                        //Ενημερώνουμε την τιμή
                        clientOrder.getClientOrderList().get(i).setPieces(newPieces);

                    }

                }
            }

            else if(newPieces==0){
                deleteProductFromBasket(title);
            }

            else{
                write("Σφάλμα");
            }


        }

        else if(answer.equals("Διαγραφή")){
            String title;
            read(title);
            deleteProductFromBasket(title);
            for(Product product: products){
                if(product.getTitle().equals(title)){
                    product.decreaseOrderCounter();
                }
            }

        }

        else{
            write("Σφάλμα");
        }





    }

    public static void deleteProductFromBasket(String title){
        for (int i = 0; i < clientOrder.getClientOrderList().size(); i++) {
                Product product;
                product = (Product) clientOrder.getClientOrderList().get(i).getProduct();
                if (product.getTitle().equals(title)) {
                    clientOrder.getClientOrderList().remove(i);
                    //Αφαιρούμε παλιά τιμή προιόντος
                    clientOrder.addCost((-1)*product.getPrice()* product.getPieces());

                }

            }

    }


    public static void completeClientOrder(ArrayList<Product> products){
        String date;
        read(date);
        String title;
        int pieces;
        Product product;
        setOrderDate(date);

        //Ενημέρωση κομματιών/κιλών
        for(ProductOrder thisOrder: clientOrder.getClientOrderList()){
            product = thisOrder.getProduct();
            pieces = thisOrder.getPieces();
            title = product.getTitle();
            for (Product pr: products){
                if(pr.getTitle().equals(title)){
                    pr.setPieces(pr.getPieces()-pieces);
                }
            }



        }
        history.add(clientOrder);
        clientOrder = new ClientOrder();

    }

    public static void accessHistory()
    {
        for(ClientOrder clientOrder: history){
            show(clientOrder.getDate());
            for(ProductOrder productOrder:clientOrder.getClientOrderList()){
                show(productOrder.getProduct());
                show(productOrder.getPieces());
            }


        }
    }

    public static void setOrderDate(String date){
        clientOrder.setDate(date);
    }


}
