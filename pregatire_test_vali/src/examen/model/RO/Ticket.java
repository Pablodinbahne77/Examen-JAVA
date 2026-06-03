package examen.model.RO;

import java.io.Serializable;
import java.util.Date;

public abstract class Ticket implements  ITicket, Cloneable,
 Comparable<Ticket>, Serializable {
    private static int counter = 0;
    private int id;
    private String eventName;
    private float price;
    Date eventDate;

    Ticket(){
        id = -1;
        eventName = "";
        price = 0;
        eventDate = null;
    }

    public Ticket(String eventName, float price, Date eventDate) {
        if(eventName == null)
            throw new IllegalArgumentException("Numele nu poate fi null!");
        if(price < 0)
            throw new IllegalArgumentException("Pretul nu poate fi negativ");

        id = ++counter;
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

    public void setEventName(String eventName) {
        if(eventName == null)
            throw new IllegalArgumentException("Numele nu poate fi null!");
        this.eventName = eventName;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        if(price < 0)
            throw new IllegalArgumentException("Pretul nu poate fi negativ");
        this.price = price;
    }

    public Date getEventDate() {
        return eventDate;
    }

    public void setEventDate(Date eventDate) {
        this.eventDate = eventDate;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        Ticket copy = (Ticket) super.clone();
        copy.eventDate = new Date(this.eventDate.getTime());
        return copy;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(!(obj instanceof Ticket)) return false;
        Ticket other = (Ticket) obj;
        return this.eventName.equals(other.eventName)
                && this.price == other.price
                && this.eventDate.equals(other.eventDate);
    }

    @Override
    public int compareTo(Ticket o) {
        return this.eventDate.compareTo(o.eventDate);
    }

    public abstract boolean isValid();

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", eventName='" + eventName + '\'' +
                ", price=" + price +
                ", eventDate=" + eventDate +
                '}';
    }
}
