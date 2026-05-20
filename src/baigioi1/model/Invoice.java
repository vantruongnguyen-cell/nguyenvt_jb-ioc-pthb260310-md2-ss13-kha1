package baigioi1.model;

public class Invoice {
    private int id;
    private double amount;

    public Invoice() {
    }

    public Invoice(int id, double amount) {
        this.id = id;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
    @Override
    public String toString() {
        return "Mã hóa đơn: " + id +
                ", Số tiền: " + amount;
    }
}
