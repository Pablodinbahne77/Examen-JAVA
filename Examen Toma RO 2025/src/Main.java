import org.json.JSONArray;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        FestivalTicket ft1 = new FestivalTicket("Untold", 250, sdf.parse("15/07/2026"), FestivalTicket.TicketType.full_pass);
        FestivalTicket ft2 = new FestivalTicket("Electric Castle", 180, sdf.parse("20/06/2026"), FestivalTicket.TicketType.one_day);
        FestivalTicket ft3 = new FestivalTicket("Neversea", 150, sdf.parse("10/07/2026"), FestivalTicket.TicketType.two_days);
        FestivalTicket ft4 = new FestivalTicket("Summerwell", 200, sdf.parse("01/08/2026"), FestivalTicket.TicketType.full_pass);
        FestivalTicket ft5 = new FestivalTicket("Jazz in the Park", 50, sdf.parse("05/09/2026"), FestivalTicket.TicketType.one_day);
        FestivalTicket ft6 = new FestivalTicket("Saga", 300, sdf.parse("01/01/2020"), FestivalTicket.TicketType.full_pass); // data in trecut - invalid
        FestivalTicket ft7 = new FestivalTicket("ARTmania", 100, null, FestivalTicket.TicketType.two_days); // data null - invalid

        Festival festival = new Festival();
        festival.addParticipant(ft1);
        festival.addParticipant(ft2);
        festival.addParticipant(ft3);
        festival.addParticipant(ft4);
        festival.addParticipant(ft5);
        festival.addParticipant(ft6);
        festival.addParticipant(ft7);

        List<FestivalTicket> listaFullPass = festival.getFullPassParticipants();
        System.out.println(listaFullPass);

        System.out.println("\n");

        JSONArray array = festival.serializeToJson();
        System.out.println(array);

        System.out.println("\n");

        festival.start();
        festival.join();

        System.out.println(festival.validTickets);

        System.out.println("\n");

        festival.saveData("participants.bin");
        festival.reloadData("participants.bin");

        System.out.println(festival.getParticipants());
    }
}
