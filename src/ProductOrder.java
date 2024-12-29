public class ProductOrder {
    Product product;
    int pieces;

    public ProductOrder(Product product, int pieces){
        this.pieces = pieces;
        this.product = product;
    }

    public void setProduct(Product product){
        this.product = product;
    }

    public void setPieces(int pieces) {
        this.pieces = pieces;
    }

    public Product getProduct() {
        return product;
    }

    public int getPieces() {
        return pieces;
    }
}
