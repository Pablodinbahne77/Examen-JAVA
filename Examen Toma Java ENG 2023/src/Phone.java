import java.io.Serializable;
import java.util.Objects;

public class Phone implements Serializable, Cloneable, ElectronicDevices {
    private float weight;
    private double diagonal;
    private String producer;

    public Phone() {
        weight=0;
        diagonal=0;
        producer="";
    }

    public float getWeight() {
        return weight;
    }

    public double getDiagonal() {
        return diagonal;
    }

    public String getProducer() {
        return producer;
    }

    public void setWeight(float weight) throws Exception{
        if(weight<=0)
            throw new Exception("Date invalide pentru weight!");
        this.weight = weight;
    }

    public void setDiagonal(double diagonal) throws Exception{
        if(diagonal<=0)
            throw new Exception("Date invalide pentru diagonal!");
        this.diagonal = diagonal;
    }

    public void setProducer(String producer) throws Exception{
        if(producer==null || producer.length()<=1)
            throw new Exception("Date invalide pentru producer!");
        this.producer = producer;
    }

    @Override
    public String infoDevice() {
        return producer;
    }

    @Override
    public boolean equals(Object obj) {
        if(this==obj) return true;

        if(obj==null || this.getClass()!=obj.getClass()) return false;

        Phone p = (Phone) obj;

        if(p.weight!=this.weight) return false;
        else if (p.diagonal!=this.diagonal) return false;
        else if (!p.producer.equals(this.producer)) return false;
        else return true;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public int hashCode() {
        return Objects.hash(weight, diagonal, producer);
    }

    @Override
    public String toString() {
        return "Phone{" +
                "weight=" + weight +
                ", diagonal=" + diagonal +
                ", producer='" + producer + '\'' +
                '}';
    }
}


