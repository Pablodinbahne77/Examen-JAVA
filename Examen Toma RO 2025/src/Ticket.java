import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;

public abstract class Ticket implements ITicket, Cloneable, Comparable<Ticket>, Serializable {
    private int id;
    private String eventName;
    private float price;
    private Date eventDate;
    public static int idIncrement = 0;

    public Ticket()
    {
        id=-1;
        eventName="";
        price=0;
        eventDate=null;
    }

    public Ticket(String eventName, float price, Date eventDate) throws Exception{
        if(eventName==null || price<0)
            throw new Exception("Date invalide!");
        idIncrement++;
        this.id=idIncrement;
        this.eventName = eventName;
        this.price = price;
        this.eventDate = eventDate;
    }

    public int getId() {
        return id;
    }

    public String getEventName() {
        return eventName;
    }

    public float getPrice() {
        return price;
    }

    public Date getEventDate() {
        return eventDate;
    }

    public static int getIdIncrement() {
        return idIncrement;
    }

    public void setEventName(String eventName) throws Exception {
        if(eventName==null)
            throw new Exception("Noul nume este null!");
        this.eventName = eventName;
    }

    public void setPrice(float price) throws Exception{
        if(price<0)
            throw new Exception("Pretul nou este mai mic decat 0!");
        this.price = price;
    }

    public void setEventDate(Date eventDate) {
        this.eventDate = eventDate;
    }

    public static void setIdIncrement(int idIncrement) {
        Ticket.idIncrement = idIncrement;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        Ticket  copie = (Ticket) super.clone();
        idIncrement++;
        copie.id=idIncrement;
        if(this.eventDate!=null)
            copie.eventDate = new Date(this.eventDate.getTime());

        return copie;
    }

    @Override
    public boolean equals(Object obj) {
        if(this==obj) return true;

        if(obj==null || this.getClass()!=obj.getClass()) return false;

        Ticket t = (Ticket) obj;

        if(t.price!=this.price) return false;
        else if(!this.eventName.equals(t.eventName)) return false;
        else if(!Objects.equals(this.eventDate, t.eventDate)) return false;
        else return true;
    }

    @Override
    public int compareTo(Ticket t) {

        if(this.eventDate==null && t.eventDate!=null) return -1;
        else if (this.eventDate!=null && t.eventDate==null) return 1;
        else if(this.eventDate==null && t.eventDate==null) return 0;

        else if(this.eventDate.getTime()==t.eventDate.getTime()) return 0;
        else if(this.eventDate.getTime()<t.eventDate.getTime()) return -1;
        else return 1;
    }

    @Override
    public String toString() {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String data = (eventDate!=null) ? sdf.format(eventDate) : "N/A";

        return "Ticket{" +
                "id=" + id +
                ", eventName='" + eventName + '\'' +
                ", price=" + price +
                ", eventDate=" + data +
                '}';
    }


}
