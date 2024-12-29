import java.util.ArrayList;

public class User{

    private String username;
    private String password;

    public User(String username, String password)
    {
        this.username=username;
        this.password=password;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }


    public void search(ArrayList<String[]> cat0_subcat, ArrayList<Product> products)
    {
        boolean searchTitle,searchCategory;
        SelectABOrBoth selectABOrBoth =new SelectABOrBoth("Κάνεις αναζήτηση με βάση τον τίτλο, την κατηγορία ή και τα δύο;","Τίτλος","Κατηγορία");
        searchTitle= selectABOrBoth.getSearchA();
        searchCategory= selectABOrBoth.getSearchB();

        String productCategory;

        if(searchTitle==false && searchCategory==false)
        {
            for(Product product:products)
            {
                product.show();
            }
        }
        else if(searchTitle==true && searchCategory==true)
        {
            ReadText readText=new ReadText("τίτλο");
            String title=readText.getText();

            SelectCategory selectCategory=new SelectCategory(cat0_subcat,false,true);
            String category= selectCategory.getCategory();

            for(Product product:products)
            {
                productCategory=Main.getCategory(product.getSubcategory(),cat0_subcat);
                if(category.equals(productCategory) && product.getTitle().toLowerCase().contains(title.toLowerCase()))
                {
                    product.show();
                }
            }

        }
        else if(searchTitle==true)
        {
            ReadText readText=new ReadText("τίτλο");
            String title=readText.getText();

            for(Product product:products)
            {
                if(product.getTitle().toLowerCase().contains(title.toLowerCase()))
                {
                    product.show();
                }
            }
        }
        else if(searchCategory==true)
        {
            SelectCategory selectCategory=new SelectCategory(cat0_subcat,false,true);
            String category= selectCategory.getCategory();

            for(Product product:products)
            {
                productCategory=Main.getCategory(product.getSubcategory(),cat0_subcat);
                if(category.equals(productCategory))
                {
                    product.show();
                }
            }
        }
    }
}
