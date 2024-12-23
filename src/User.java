import java.util.ArrayList;

public class User {

    private String username;
    private String password;

    public User(String username, String password){
        this.username = username;
        this.password = password;
    }

    public static void search(ArrayList<Product> products,ArrayList<String []> cat0_subcat)
    {
        ask("Θέλεις αναζήτηση με βάση τον τίτλο, την κατηγορία ή και τα δύο;");
        boolean answerTitle, answerCategory;
        read(answerTitle, answerCategory);
        if(answerTitle==true && answerCategory==true){
            String title;
            read(title);

            String category;
            String productCategory="";
            read(category);

            for (Product product: products){
                productCategory=Main.getCategory(product.getSubCategory(), cat0_subcat);

                if(category.equals(productCategory) && title.equals(product.getTitle())){
                    product.show();

                }

            }

        }
        else if(answerTitle==true){
            String title;
            read(title);
            for(Product product: products){
                if(title.equals(product.getTitle())){
                    product.show();
                }
            }
        }

        else if(answerCategory==true){
            String category;
            String productCategory="";
            read(category);

            for (Product product: products){
                productCategory=Main.getCategory(product.getSubCategory(), cat0_subcat);


                if(category.equals(productCategory)){
                    product.show();

                }

            }

        }
    }

    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }


}

