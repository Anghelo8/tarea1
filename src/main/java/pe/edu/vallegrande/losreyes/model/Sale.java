package pe.edu.vallegrande.losreyes.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Document(collection = "sales")
public class Sale {

    @Id
    private String id;

    @Field("sale_id")
    private int saleId;

    @Field("sale_date")
    private String saleDate;

    @Field("payment_method")
    private String paymentMethod;

    @Field("sale_total")
    private double saleTotal;

    @Field("sale_status")
    private int saleStatus;

    @Field("customer")
    private Customer customer;

    @Field("products")
    private List<ProductDetail> products;

    // GETTERS & SETTERS

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getSaleId() { return saleId; }
    public void setSaleId(int saleId) { this.saleId = saleId; }

    public String getSaleDate() { return saleDate; }
    public void setSaleDate(String saleDate) { this.saleDate = saleDate; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public double getSaleTotal() { return saleTotal; }
    public void setSaleTotal(double saleTotal) { this.saleTotal = saleTotal; }

    public int getSaleStatus() { return saleStatus; }
    public void setSaleStatus(int saleStatus) { this.saleStatus = saleStatus; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public List<ProductDetail> getProducts() { return products; }
    public void setProducts(List<ProductDetail> products) { this.products = products; }
}