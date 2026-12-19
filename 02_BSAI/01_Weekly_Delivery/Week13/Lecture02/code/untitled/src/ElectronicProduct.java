public class ElectronicProduct extends Product{

    int warrantyPeriod;
    boolean texable;

    public ElectronicProduct(String id, String name, double price, int warrantyPeriod, boolean texable) {
        super(id, name, price);
        this.warrantyPeriod = warrantyPeriod;
        this.texable = texable;
    }

    public int getWarrantyPeriod() {
        return warrantyPeriod;
    }

    public void setWarrantyPeriod(int warrantyPeriod) {
        this.warrantyPeriod = warrantyPeriod;
    }

    @Override
    public double calculatePrice() {
        return getPrice()*.1+getPrice();
    }

    @Override
    public String toString() {
        return "ElectronicProduct{" +
                "texable=" + texable +
                ", id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }


}
