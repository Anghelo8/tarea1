package pe.edu.vallegrande.losreyes.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Document(collection = "purchases")
public class Purchase {

    @Id
    private String id;

    @Field("purchase_id")
    private int purchaseId;

    @Field("purchase_date")
    private String purchaseDate;

    @Field("payment_method")
    private String paymentMethod;

    @Field("total_purchase")
    private double totalPurchase;

    @Field("supplier")
    private Supplier supplier;

    @Field("products")
    private List<ProductDetail> products;

    // GETTERS & SETTERS

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getPurchaseId() { return purchaseId; }
    public void setPurchaseId(int purchaseId) { this.purchaseId = purchaseId; }

    public String getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(String purchaseDate) { this.purchaseDate = purchaseDate; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public double getTotalPurchase() { return totalPurchase; }
    public void setTotalPurchase(double totalPurchase) { this.totalPurchase = totalPurchase; }

    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }

    public List<ProductDetail> getProducts() { return products; }
    public void setProducts(List<ProductDetail> products) { this.products = products; }
}