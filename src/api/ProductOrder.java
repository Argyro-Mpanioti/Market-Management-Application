package api;

import java.io.Serializable;

/**
 * Η κλάση αυτή αναπαριστά μια παραγγελία προϊόντος, η οποία περιλαμβάνει το προϊόν και την ποσότητα του.
 * Κάθε αντικείμενο ProductOrder αντιστοιχεί σε μια παραγγελία ενός προϊόντος με μια συγκεκριμένη ποσότητα.
 * @author Δέσποινα Νεράκη ΑΕΜ:4777
 */
public class ProductOrder implements Serializable {
    private Product product;
    private double quantity;


/**
 * Δημιουργεί ένα νέο αντικείμενο ProductOrder με το δοθέν προϊόν και την ποσότητα του.
 *
 * @param product το προϊόν που παραγγέλθηκε
 * @param quantity η ποσότητα του προϊόντος που παραγγέλθηκε
 */
    public ProductOrder(Product product,double quantity)
    {
        this.quantity=quantity;
        this.product=product;
    }

/**
 * Ορίζει το προϊόν που παραγγέλθηκε.
 *
 * @param product το προϊόν που θα οριστεί στην παραγγελία
 */
    public void setProduct(Product product) {
        this.product = product;
    }

/**
 * Επιστρέφει την ποσότητα του προϊόντος που παραγγέλθηκε.
 *
 * @return την ποσότητα του προϊόντος που παραγγέλθηκε
 */
    public double getQuantity() {
        return quantity;
    }

/**
 * Επιστρέφει το προϊόν που παραγγέλθηκε.
 *
 * @return το προϊόν που παραγγέλθηκε
 */
    public Product getProduct() {
        return product;
    }

/**
 * Αυτή η μέθοδος ελέγχει εάν το αντικείμενο obj είναι ίδιο με το αντικείμενο ProductOrder.
 * @param obj το αντικείμενο
 * @return εάν είναι ίσα.
 */
    @Override
    public boolean equals(Object obj)
    {
        if(obj==this)
        {
            return true;
        }
        if(!(obj instanceof ProductOrder))
        {
            return false;
        }
        ProductOrder productOrder=(ProductOrder) obj;
        return (productOrder.getProduct().equals(this.getProduct()) && productOrder.quantity ==this.quantity);
    }

/**
 * Ορίζει την ποσότητα που παραγγέλθηκε.
 *
 * @param quantity την ποσότητα που θα οριστεί στην παραγγελία
 */
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }
}
