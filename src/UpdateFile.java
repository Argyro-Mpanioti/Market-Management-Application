import java.io.*;
import java.util.ArrayList;

public class UpdateFile {
    public UpdateFile(ArrayList<Product> products,ArrayList<String[]> cat0_subcat) throws IOException
    {
        try (BufferedWriter out = new BufferedWriter(new FileWriter("products.txt")))
        {
            for(Product product:products)
            {
                out.write(product.toString(cat0_subcat));
                out.write("\n");
            }
        }
    }
}
