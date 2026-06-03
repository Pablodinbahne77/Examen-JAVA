import java.io.Serializable;
import java.util.Date;

public class DailyExpenses implements Expenses, Serializable, Cloneable {
    private static final long serialVersionUID = 1L;

    private Airplane airplane;
    private float kerosene_cost;
    private float insurance_cost;
    private float flightcrew_cost;
    private Date day;

    public DailyExpenses(Airplane airplane, float kerosene_cost, float insurance_cost, float flightcrew_cost, Date day) {
        this.airplane = new Airplane(airplane.getId_airplane(), airplane.getInsurance_company(), airplane.getdistance(), airplane.getKerosene_consumption());
        this.kerosene_cost = kerosene_cost;
        this.insurance_cost = insurance_cost;
        this.flightcrew_cost = flightcrew_cost;
        this.day = new Date(day.getTime());
    }

    public DailyExpenses(){
        this.airplane = new Airplane();
        this.kerosene_cost=0;
        this.insurance_cost=0;
        this.flightcrew_cost=0;
        this.day=new Date();
    }

    public Airplane getAirplane() throws Exception {
       Airplane copy = new Airplane();
       copy= (Airplane) airplane.clone();
       return copy;
    }

    public void setAirplane(Airplane airplane) {
        this.airplane = new Airplane(airplane.getId_airplane(), airplane.getInsurance_company(), airplane.getdistance(), airplane.getKerosene_consumption());
    }

    public float getKerosene_cost() {
        return kerosene_cost;
    }

    public void setKerosene_cost(float kerosene_cost) {
        this.kerosene_cost = kerosene_cost;
    }

    public float getInsurance_cost() {
        return insurance_cost;
    }

    public void setInsurance_cost(float insurance_cost) {
        this.insurance_cost = insurance_cost;
    }

    public float getFlightcrew_cost() {
        return flightcrew_cost;
    }

    public void setFlightcrew_cost(float flightcrew_cost) {
        this.flightcrew_cost = flightcrew_cost;
    }

    public Date getDay() {
        Date copy = new Date(day.getTime());
        return copy;
    }

    public void setDay(Date day) {
        this.day = new Date(day.getTime());
    }


    @Override
    public float getTotalCost() {
        return this.flightcrew_cost + this.insurance_cost + this.kerosene_cost;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        DailyExpenses copy =  (DailyExpenses) super.clone();
        copy.airplane = (Airplane) airplane.clone();
        copy.day = new Date(day.getTime());

        return copy;
    }

    @Override
    public String toString() {
        return "DailyExpenses{" +
                "airplane=" + airplane +
                ", kerosene_cost=" + kerosene_cost +
                ", insurance_cost=" + insurance_cost +
                ", flightcrew_cost=" + flightcrew_cost +
                ", day=" + day +
                '}';
    }
}
