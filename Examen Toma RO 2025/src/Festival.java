import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;


public class Festival  extends Thread{
    private TreeSet<FestivalTicket> participants = new TreeSet<>();

    void addParticipant(FestivalTicket ft)
    {
        participants.add(ft);
    }

    void deleteParticipant(FestivalTicket ft)
    {
        participants.remove(ft);
    }

    Set<FestivalTicket> getParticipants()
    {
        return participants;
    }

    void saveData(String file) throws Exception {
        FileOutputStream fos = new FileOutputStream(file);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(participants);
        oos.close();
    }

    void reloadData(String file) throws Exception {
        FileInputStream fis = new FileInputStream(file);
        ObjectInputStream ois = new ObjectInputStream(fis);
        participants = (TreeSet<FestivalTicket>) ois.readObject();
        ois.close();
    }

    public Predicate<FestivalTicket> p;

    List<FestivalTicket> getFullPassParticipants()
    {
        p= ft -> ft.getTicketType()== FestivalTicket.TicketType.full_pass;

        List<FestivalTicket> list = participants.stream()
                .filter(p)
                .collect(Collectors.toList());

        return list;
    }

    public List<ITicket> validTickets = new ArrayList<>();
    @Override
    public void run() {
        validTickets.clear();
        for(FestivalTicket ft : participants)
            if(ft.isValid())
                validTickets.add(ft);
    }

    public JSONArray serializeToJson()
    {
        JSONArray array = new JSONArray();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        for(FestivalTicket ft : participants)
        {
            JSONObject obj = new JSONObject();
            obj.put("id", ft.getId());
            obj.put("eventName", ft.getEventName());
            obj.put("price", ft.getPrice());

            String data = (ft.getEventDate()!=null) ? sdf.format(ft.getEventDate()) : "N/A";
            obj.put("eventDate", data);

            obj.put("ticketType", ft.getTicketType()!=null ? ft.getTicketType().name() : "N/A");

            array.put(obj);
        }
        return array;
    }


}
