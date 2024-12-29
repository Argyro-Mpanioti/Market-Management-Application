import java.io.*;
import java.util.ArrayList;

public class Manager extends User {

    public Manager(String username, String password)
    {
        super(username,password);
    }

    public ArrayList<Product> submit(ArrayList<String[]> cat0_subcat, ArrayList<Product> products) throws IOException
    {

        ArrayList<String> array=new ArrayList<>();
        array.add("τίτλο");
        array.add("περιγραφή");
        array.add("τιμή");


        ReadText read=new ReadText(array,cat0_subcat,products);
        return products;
    }

    public static ArrayList<Product> continueSubmit(ArrayList<String> elementsArray,ArrayList<Product> products) throws IOException
    {
        String kgOrPieces;
        ReadText read;
        String priceString;

        for(String str:elementsArray)
        {
            System.out.println("st"+str);
        }


        String piecesText=elementsArray.get(5);
        int pieces;
        pieces=Integer.parseInt(piecesText);

        boolean productExists=false;
        for(int i=0;i< products.size();i++)
        {
            if(elementsArray.get(0).equals(products.get(i).getTitle()))
            {
                productExists=true;
            }
        }

        double priceDouble;
        if(productExists==false)
        {
            priceDouble=Double.parseDouble(elementsArray.get(4));
            Product newProduct=new Product(elementsArray.get(2),elementsArray.get(3),elementsArray.get(0),priceDouble,pieces);
            products.add(newProduct);
            try(BufferedWriter out=new BufferedWriter(new FileWriter("products.txt",true)))
            {
                /*
                cat 0 subcat 1 titlos 2 des 3 price 4 posot 5
                 */

                out.write("Τίτλος: "+elementsArray.get(2)+"\n");
                out.write("Περιγραφή: "+elementsArray.get(3)+"\n");
                out.write("Κατηγορία: "+elementsArray.get(0)+"\n");
                out.write("Υποκατηγορία: "+elementsArray.get(1)+"\n");
                priceString=elementsArray.get(2).replace('.',',');
                out.write("Τιμή: "+priceString+"€\n");
                if(elementsArray.get(1).equals("Φρούτα")||elementsArray.get(1).equals("Λαχανικά"))
                {
                    kgOrPieces="kg";
                }
                else
                {
                    kgOrPieces="τεμάχια";
                }
                if(kgOrPieces.equals("τεμάχια"))
                {
                    kgOrPieces=" τεμάχια";
                }
                out.write("Ποσότητα: "+pieces+kgOrPieces+"\n");
            }
        }
        else
        {
            WriteText wl=new WriteText("Αυτο το προϊόν υπάρχει ήδη. Μπορείς αν θέλεις να το επεξεργαστείς.");
        }
        return products;
    }

    public ArrayList<Product> edit(ArrayList<String[]> cat0_subcat, ArrayList<Product> products) throws IOException
    {
        String newTitle;
        String newDescription;
        String newSubcategory = "";
        String newCategory;
        String newPriceString;
        double newPrice;
        String newPiecesString;
        int newPieces;

        ReadText read = new ReadText("τίτλο");
        String oldTitle = read.getText();


        Product productToEdit = new Product();
        boolean productExists = false;
        for (int i = 0; i < products.size(); i++) {
            if (oldTitle.equals(products.get(i).getTitle())) {
                productToEdit = products.get(i);
                productToEdit.show();
                productExists = true;
            }
        }

        String title;

        if (productExists == true)
        {
            WriteText wl = new WriteText("Το προϊόν υπάρχει. Διάλεξε ποια χαρακτηριστικά του θέλεις να αλλάξουν και τις νέες τους τιμές");

            boolean titleChange, descriptionChange, subcategoryChange, categoryChange, priceChange, piecesChange;
            SelectCharacteristics selectCharacteristics = new SelectCharacteristics();
            titleChange = selectCharacteristics.getTitleChange();
            descriptionChange = selectCharacteristics.getDescriptionChange();
            categoryChange = selectCharacteristics.getCategoryChange();
            subcategoryChange = selectCharacteristics.getSubcategoryChange();
            priceChange = selectCharacteristics.getPriceChange();
            piecesChange = selectCharacteristics.getPiecesChange();


            boolean error;

            if (categoryChange == true && subcategoryChange == false)
            {
                WriteText writeText = new WriteText("Σφάλμα: Όταν αλλάζει η κατηγορία πρέπει πάντα να αλλάζει η κατηγορία");
                error = true;
            }
            else
            {
                error = false;
            }
            if (error == false)
            {

                ReadText readText;

                newTitle = oldTitle;
                if (titleChange == true) {
                    readText = new ReadText("νεό τίτλο");
                    newTitle = readText.getText();
                }

                newDescription = productToEdit.getDescription();
                if (descriptionChange == true) {
                    readText = new ReadText("νέα περιγραφή");
                    newDescription = readText.getText();
                }

                newCategory= Main.getCategory(productToEdit.getSubcategory(),cat0_subcat);
                if(categoryChange==true)
                {
                    SelectCategory selectCategory=new SelectCategory(cat0_subcat,true,true);
                    newCategory= selectCategory.getCategory();
                    newSubcategory= selectCategory.getSubcategory();
                }
                else
                {
                    int j=0;
                    for(int i=0;i<cat0_subcat.size();i++)
                    {
                        if(cat0_subcat.get(i)[0].equals(newCategory))
                        {
                            j=i;
                        }
                    }
                    SelectSubcategory selectSubcategory=new SelectSubcategory(cat0_subcat.get(j),true);
                }

                newPrice = productToEdit.getPrice();
                if (priceChange == true)
                {
                    readText = new ReadText("νέα τιμή");
                    newPriceString = readText.getText();
                    newPriceString = newPriceString.replace(',', '.');
                    newPrice = Double.parseDouble(newPriceString);
                }

                newPieces = productToEdit.getPieces();
                if (piecesChange == true) {
                    String kgOrPieces;
                    if (newSubcategory.equals("Φρούτα") || newSubcategory.equals("Λαχανικά")) {
                        kgOrPieces = "κιλά";
                    } else {
                        kgOrPieces = "τεμάχια";
                    }
                    readText = new ReadText("νέα " + kgOrPieces);
                    newPiecesString = readText.getText();
                    newPieces = Integer.parseInt(newPiecesString);
                }


                productToEdit.change(newTitle, newDescription, newSubcategory, newPrice, newPieces);

                try (BufferedReader in = new BufferedReader(new FileReader("products.txt"));
                     BufferedWriter out = new BufferedWriter(new FileWriter("products.txt"))) {
                    String line2;
                    while ((line2 = in.readLine()) != null) {
                        if (line2.startsWith("Τίτλος:")) {
                            title = line2.substring(8);
                            if (title.equals(oldTitle)) {
                                line2 = in.readLine();
                                line2 = in.readLine();
                                line2 = in.readLine();
                                line2 = in.readLine();
                                line2 = in.readLine();

                                out.write("Τίτλος: " + newTitle + "\n");
                                out.write("Περιγραφή: " + newDescription + "\n");
                                out.write("Κατηγορία: " + newCategory);
                                out.write("Υποκατηγορία:" + newSubcategory);
                                newPriceString = newPrice + "";
                                newPriceString = newPriceString.replace('.', ',');
                                out.write("Τιμή: " + newPriceString + "€\n");
                                out.write("Ποσότητα:" + newPieces);

                                if (newSubcategory.equals("Φρούτα") || newSubcategory.equals("Λαχανικά"))
                                {
                                    out.write("kg\n");
                                }
                                else
                                {
                                    out.write(" τεμάχια\n");
                                }
                            }
                            else
                            {
                                out.write(line2);
                            }
                        }
                        else
                        {
                            out.write(line2);
                        }
                    }
                }
            }
        }
        else
        {
            WriteText wl = new WriteText("Το προϊόν δεν υπάρχει.");
        }
        return products;
    }


    public void showStatistics(ArrayList<Product> products)
    {
        SelectABOrBoth selectABOrBoth=new SelectABOrBoth("Θέλεις να δεις τα προϊόντα που έχουν εξαντληθεί, τα προϊόντα που εμφανίστηκαν στις περισσότερες παραγγελίες ή και τα δύο","Τα προϊόντα που έχουν εξαντληθεί","Ττα προϊόντα που εμφανίστηκαν στις περισσότερες παραγγελίες");
        boolean selectDepleted=selectABOrBoth.getSearchA();
        boolean selectMostShown=selectABOrBoth.getSearchB();

        if(selectDepleted==true)
        {
            WriteText writeText=new WriteText("Τα προϊόντα που έχουν εξαντληθεί είναι:");

            for(Product product:products)
            {
                if(product.getPieces()==0)
                {
                    product.show();
                }
            }
        }

        if(selectMostShown==true)
        {
            int maxOrderCounter=0;
            for(Product product:products)
            {
                if(product.getOrderCounter()>maxOrderCounter)
                {
                    maxOrderCounter=product.getOrderCounter();
                }
            }

            WriteText writeText=new WriteText("Τα προϊόντα που εμφανίστηκαν στις περισσότερες παραγγελίες είναι:");
            for(Product product:products)
            {
                if(product.getOrderCounter()==maxOrderCounter)
                {
                    product.show();
                }
            }
        }

    }


    public static ArrayList<Manager> initializationManagers() throws IOException
    {
        ArrayList<Manager> managerList=new ArrayList<>();

        String username="";
        String password="";

        String line;

        String[] arrayLine;

        Manager manager;

        InputStream f;
        f = Main.class.getResourceAsStream("/resources/manager_details.txt");
        try(BufferedReader in= new BufferedReader(new InputStreamReader(f)))
        {
            while((line=in.readLine())!=null)
            {
                arrayLine=line.split("[:\\s\\,]");
                for(int i=2;i<arrayLine.length;i++)
                {
                    if(arrayLine[i-2].equals("Username"))
                    {
                        username=arrayLine[i];
                    }
                    else if(arrayLine[i-2].equals("password"))
                    {
                        password=arrayLine[i];
                    }
                }
                manager=new Manager(username,password);
                managerList.add(manager);
            }
        }

        return managerList;
    }
}
