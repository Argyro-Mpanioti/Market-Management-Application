import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

public class Manager extends User {
    public Manager(String username, String password)
    {
        super(username,password);
    }

    public void submit(ArrayList<String[]> cat0_subcat, ArrayList<Product> products)
    {
        new ManagerMenuDialogs(cat0_subcat,products);
    }

    public static void continueSubmit(ArrayList<String> elementsArray,ArrayList<Product> products,ArrayList<String[]> cat0_subcat) throws IOException
    {

        String piecesText=elementsArray.get(5);
        double pieces;
        pieces=Double.parseDouble(piecesText);

        boolean productExists=false;
        for (Product product : products) {
            if (elementsArray.get(0).equals(product.getTitle())) {
                productExists = true;
            }
        }

        double priceDouble;
        if(!productExists)
        {
            /*
            title:0  description:1  price:2  cat:3  subcat:4  posot:5
             */

            priceDouble=Double.parseDouble(elementsArray.get(2));
            Product newProduct=new Product(elementsArray.get(0),elementsArray.get(1),elementsArray.get(4),priceDouble,pieces);
            products.add(newProduct);

            try(BufferedWriter out = new BufferedWriter(new FileWriter("products.txt",true)))
            {
                out.write("\n");
                out.write(newProduct.toString(cat0_subcat));
            }
        }
        else
        {
            JOptionPane.showMessageDialog(null,"Υπάρχει ήδη προϊόν με αυτόν τον τίτλο.","Σφάλμα",JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void edit(ArrayList<String[]> cat0_subcat, ArrayList<Product> products,boolean searchByTitle,boolean searchByCategory) throws IOException
    {
        int answer=JOptionPane.YES_OPTION;
        SearchProduct searchProduct=new SearchProduct(cat0_subcat,products,searchByTitle,searchByCategory);
        while(searchProduct.getProduct()==null)
        {
            answer=JOptionPane.showConfirmDialog(null,"Δεν επέλεξες προϊόν προς επεξεργασία. Θέλεις να επιστρέψεις στο μενού επιλογής προϊόντος; (Αν όχι τότε θα επιστρέψεις στο μενού)","Σφάλμα",JOptionPane.YES_NO_OPTION);
            if(answer==JOptionPane.YES_OPTION)
            {
                searchProduct=new SearchProduct(cat0_subcat,products,searchByTitle,searchByCategory);
            }
            else
            {
                break;
            }
        }

        if(answer==JOptionPane.YES_OPTION)
        {
            boolean titleChange, descriptionChange, subcategoryChange, categoryChange, priceChange, piecesChange;

            SelectCharacteristics selectCharacteristics = new SelectCharacteristics();
            titleChange = selectCharacteristics.getTitleChange();
            descriptionChange = selectCharacteristics.getDescriptionChange();
            categoryChange = selectCharacteristics.getCategoryChange();
            subcategoryChange = selectCharacteristics.getSubcategoryChange();
            priceChange = selectCharacteristics.getPriceChange();
            piecesChange = selectCharacteristics.getPiecesChange();


            while (categoryChange && !subcategoryChange) {
                JOptionPane.showMessageDialog(null, "Όταν αλλάζει η κατηγορία πρέπει πάντα να αλλάζει η υποκατηγορία", "Σφάλμα", JOptionPane.WARNING_MESSAGE);

                selectCharacteristics = new SelectCharacteristics();
                titleChange = selectCharacteristics.getTitleChange();
                descriptionChange = selectCharacteristics.getDescriptionChange();
                categoryChange = selectCharacteristics.getCategoryChange();
                subcategoryChange = selectCharacteristics.getSubcategoryChange();
                priceChange = selectCharacteristics.getPriceChange();
                piecesChange = selectCharacteristics.getPiecesChange();
            }

            Product productToEdit = searchProduct.getProduct();

            ArrayList<String> array = new ArrayList<>();
            if (titleChange) {
                array.add("τίτλο");
            }
            if (descriptionChange) {
                array.add("περιγραφή");
            }
            if (priceChange) {
                array.add("τιμή");
            }

            int cat0_subcatPosition = 0;
            for (int i = 0; i < cat0_subcat.size(); i++) {
                if (Main.getCategory(productToEdit.getSubcategory(), cat0_subcat).equals(cat0_subcat.get(i)[0])) {
                    cat0_subcatPosition = i;
                }
            }

            boolean[] changes = new boolean[6];
            changes[0] = titleChange;
            changes[1] = descriptionChange;
            changes[2] = priceChange;
            changes[3] = categoryChange;
            changes[4] = subcategoryChange;
            changes[5] = piecesChange;


            new ManagerMenuDialogs(array, cat0_subcat, categoryChange, subcategoryChange, cat0_subcatPosition, changes, productToEdit);

        }
    }


    public static void continueEdit(ArrayList<String> elementsArray,ArrayList<String[]> cat0_subcat,Product productToEdit,boolean[] changes) throws IOException
    {
        /*
        title:0  description:1  price:2  cat:3  subcat:4  posot:5
        */

        String newTitle;
        String newDescription;
        String newSubcategory;
        double newPrice;
        double newPieces;
        String title;
        String oldTitle;

        oldTitle=productToEdit.getTitle();

        newTitle=productToEdit.getTitle();
        newDescription=productToEdit.getDescription();
        newPrice=productToEdit.getPrice();
        newSubcategory=productToEdit.getSubcategory();
        newPieces=productToEdit.getPieces();

        int returnArrayPosition=0;
        if(changes[0])
        {
            newTitle = elementsArray.get(returnArrayPosition);
            returnArrayPosition++;
        }
        if(changes[1])
        {
            newDescription=elementsArray.get(returnArrayPosition);
            returnArrayPosition++;
        }
        if(changes[2])
        {
            newPrice=Double.parseDouble(elementsArray.get(returnArrayPosition));
            returnArrayPosition++;
        }
        if(changes[3])
        {
            returnArrayPosition++;
        }
        if(changes[4])
        {
            newSubcategory=elementsArray.get(returnArrayPosition);
            returnArrayPosition++;
        }
        if(changes[5])
        {
            newPieces=Double.parseDouble(elementsArray.get(returnArrayPosition));
        }

        productToEdit.change(newTitle, newDescription, newSubcategory, newPrice, newPieces);


        try (BufferedReader in = new BufferedReader(new FileReader("products.txt"));
             BufferedWriter out = new BufferedWriter(new FileWriter("products2.txt"))) {


            String line2;
            while ((line2 = in.readLine()) != null) {
                if (line2.startsWith("Τίτλος:")) {
                    title = line2.substring(8);
                    if (title.equals(oldTitle)) {

                        in.readLine();
                        in.readLine();
                        in.readLine();
                        in.readLine();
                        in.readLine();

                        out.write(productToEdit.toString(cat0_subcat));
                    }
                    else
                    {
                        out.write(line2+"\n");
                    }
                }
                else
                {
                    out.write(line2+"\n");
                }
            }
        }

        File file=new File("products.txt");
        file.delete();
        File newFile=new File("products2.txt");
        newFile.renameTo(new File("products.txt"));

    }


    public void showStatistics(ArrayList<Product> products,ArrayList<String[]> cat0_subcat)
    {
        SelectAorB selectAorB=new SelectAorB("Θέλεις να δεις τα προϊόντα που έχουν εξαντληθεί ή τα προϊόντα που εμφανίστηκαν στις περισσότερες παραγγελίες","Τα προϊόντα που έχουν εξαντληθεί","Τα προϊόντα που εμφανίστηκαν στις περισσότερες παραγγελίες");

        if(!selectAorB.isWindowClosedAbruptly())
        {
            boolean selectDepleted=selectAorB.getSearchA();
            boolean selectMostShown=selectAorB.getSearchB();
            new ManagerMenuDialogs(selectDepleted,selectMostShown,products,cat0_subcat);
        }
    }
}
