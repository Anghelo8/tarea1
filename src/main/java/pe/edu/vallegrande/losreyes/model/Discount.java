package pe.edu.vallegrande.losreyes.model;

public class Discount {

    private String description;
    private double percentage;
    private double amount;

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}