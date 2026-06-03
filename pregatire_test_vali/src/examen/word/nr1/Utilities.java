package examen.word.nr1;

public class Utilities implements Payable{
    private String name;
    private double consumption;
    private double unitPrice;

    public Utilities(String name, double consumption, double unitPrice) {
        this.name = name;
        this.consumption = consumption;
        this.unitPrice = unitPrice;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getConsumption() {
        return consumption;
    }

    public void setConsumption(double consumption) {
        this.consumption = consumption;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double expenses(){
        return consumption*unitPrice;
    }

    @Override
    public String toString() {
        return "Utilities{" +
                "name='" + name + '\'' +
                ", consumption=" + consumption +
                ", unitPrice=" + unitPrice +
                '}';
    }
}
