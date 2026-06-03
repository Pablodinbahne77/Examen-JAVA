import java.io.Serializable;

public class Airplane implements Cloneable, Serializable {
    private int id_airplane;
    private String insurance_company;
    private float distance;
    private float kerosene_consumption;

    public Airplane(int id_airplane, String insurance_company, float distance, float kerosene_consumption) {
        this.id_airplane = id_airplane;
        this.insurance_company = insurance_company;
        this.distance = distance;
        this.kerosene_consumption = kerosene_consumption;
    }

    public Airplane() {
        this.id_airplane=0;
        this.insurance_company="";
        this.distance=0;
        this.kerosene_consumption=0;
    }

    public int getId_airplane() {
        return id_airplane;
    }

    public void setId_airplane(int id_airplane) {
        this.id_airplane = id_airplane;
    }

    public String getInsurance_company() {
        return insurance_company;
    }

    public void setInsurance_company(String insurance_company) throws Exception{
        this.insurance_company = insurance_company;
    }

    public float getdistance() {
        return distance;
    }

    public void setdistance(float distance) throws Exception{
        if(distance<0)
            throw new Exception("Distance cannot be lower than 0");
        this.distance = distance;
    }

    public float getKerosene_consumption() {
        return kerosene_consumption;
    }

    public void setKerosene_consumption(float kerosene_consumption) {
        this.kerosene_consumption = kerosene_consumption;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return new Airplane(id_airplane, insurance_company, distance, kerosene_consumption);
    }

    @Override
    public String toString() {
        return "Airplane{" +
                "id_airplane=" + id_airplane +
                ", insurance_company='" + insurance_company + '\'' +
                ", distance=" + distance +
                ", kerosene_consumption=" + kerosene_consumption +
                '}';
    }
}
