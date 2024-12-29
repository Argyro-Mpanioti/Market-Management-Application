public class ProductOrder {
    Product product;
    int pieces;

    ProductOrder(Product product,int pieces)
    {
        this.pieces=pieces;
        this.product=product;
    }

    public void setPieces(int pieces) {
        this.pieces = pieces;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getPieces() {
        return pieces;
    }

    public Product getProduct() {
        return product;
    }
}
