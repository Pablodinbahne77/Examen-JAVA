package examen.model.ENG;

import java.io.Serializable;
import java.util.Objects;

public class Phone  implements ElectronicDevice, Serializable, Cloneable {
    private float weight;
    private double diagonal;
    private String producer;

    public float getWeight() {
        return weight;
    }

    public void setWeight(float weight) {
        if(weight<=0)
            throw new IllegalArgumentException("Weight can not be less than 1");
        this.weight = weight;
    }

    public double getDiagonal() {
        return diagonal;
    }

    public void setDiagonal(double diagonal) {
        if(diagonal<=0)
            throw new IllegalArgumentException("diagonal can not be less than 1");
        this.diagonal = diagonal;
    }

    public String getProducer() {
        return producer;
    }

    public void setProducer(String producer) {
        if(producer == null || producer.length() <=1)
            throw new IllegalArgumentException("Producer invalid");
        this.producer = producer;
    }

    public Phone(){
        weight = 0.0f;
        diagonal = 0.00;
        producer = null;
    }

    @Override
    public String infoDevice() {
        return producer;
    }

    @Override
    public int hashCode() {
        return Objects.hash(weight, diagonal, producer);
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof Phone)) return false;
        Phone p = (Phone) obj;
        return this.weight == p.weight
                && this.diagonal == p.diagonal
                && this.producer.equals(p.producer);
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return (Phone) super.clone();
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
