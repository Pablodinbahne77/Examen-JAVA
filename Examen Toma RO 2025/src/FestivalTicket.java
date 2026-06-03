import java.text.SimpleDateFormat;
import java.util.Date;

public class FestivalTicket extends Ticket{
    public enum TicketType {full_pass, one_day, two_days};

    private TicketType ticketType;

    public FestivalTicket(){
        super();
        this.ticketType=null;
    }

    public FestivalTicket(String eventName, float price, Date eventDate, TicketType ticketType) throws Exception {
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
        return (FestivalTicket) super.clone();
    }

    @Override
    public boolean equals(Object obj) {
        if(!super.equals(obj)) return false;

        FestivalTicket ft = (FestivalTicket) obj;

        if(this.ticketType!=ft.ticketType) return false;
        else return true;
    }

    @Override
    public boolean isValid() {
         Date dataPrezent = new Date();
         if(this.getEventDate()==null) return false;
         else if(this.getEventDate().getTime()>dataPrezent.getTime() && this.ticketType!=null) return true;
         else return false;

    }

    @Override
    public String toString() {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        String data = (this.getEventDate()!=null) ? sdf.format(this.getEventDate()) : "N/A";

        return "Ticket{" +
                "id=" + this.getId()+
                ", eventName='" + this.getEventName() + '\'' +
                ", price=" + this.getPrice() +
                ", eventDate=" + data +
                ", ticketType=" + this.ticketType.name() +
                '}';
    }
}
