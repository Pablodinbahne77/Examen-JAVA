package examen.model.RO;

import java.util.Date;


public class FestivalTicket extends Ticket{
    enum TicketType{
        FULL_PASS, ONE_DAY, TWO_DAYS
    }
    private TicketType ticketType;

    FestivalTicket(){
        super();
        ticketType = null;
    }

    public FestivalTicket(String eventName, float price, Date eventDate, TicketType ticketType) {
        super(eventName, price, eventDate);
        this.ticketType = ticketType;
    }

    public TicketType getTicketType() {
        return ticketType;
    }

    public void setTicketType(TicketType ticketType) {
        this.ticketType = ticketType;
    }


    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public boolean isValid() {
        if(this.getEventDate().after(new Date()) && ticketType!=null)
            return true;
        return false;
    }

    @Override
    public String toString() {
        return "FestivalTicket{" +
                "ticketType=" + ticketType +
                '}';
    }
}
