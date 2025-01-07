import java.io.Serializable;

public class ProductOrder implements Serializable {
    private Product product;
    private double pieces;

    ProductOrder(Product product,double pieces)
    {
        this.pieces=pieces;
        this.product=product;
    }

    public void setPieces(double pieces) {
        this.pieces = pieces;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public double getPieces() {
        return pieces;
    }

    public Product getProduct() {
        return product;
    }
}
