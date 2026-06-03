package examen.model.RO;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Festival extends Thread{
    private TreeSet<FestivalTicket> participants;
    public Predicate<FestivalTicket> p;
    public List<ITicket> validTickets = new ArrayList<>();

    public Festival(){
        participants = new TreeSet<>();
    }

    public void addParticipants(FestivalTicket festivalTicket){
        participants.add(festivalTicket);
    }

    public void deleteParticipant(FestivalTicket festivalTicket){
        participants.remove(festivalTicket);
    }

    public Set<FestivalTicket> getParticipants(){
        return this.participants;
    }

    public void saveData(String file) throws IOException {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file));
        for(FestivalTicket ticket : this.participants)
            oos.writeObject(ticket);
        oos.close();
    }

    public void reloadData(String file) throws IOException {
        participants.clear();
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
        try{
            while(true){
                FestivalTicket ft = (FestivalTicket) ois.readObject();
                this.addParticipants(ft);
            }
        } catch (EOFException e) {
        }
        catch (ClassNotFoundException e){
            throw new RuntimeException(e);
        }
    }

    public List<FestivalTicket> getFullPassParticipants(){
        p = ft -> ft.getTicketType() == FestivalTicket.TicketType.FULL_PASS;
        return this.getParticipants().stream()
                .filter(p)
                .collect(Collectors.toList());
    }

    @Override
    public void run() {
        for(FestivalTicket ft : participants)
            if(ft.isValid())
                validTickets.add(ft);
    }

    public JSONArray serializeToJson() throws JSONException {
        JSONArray array = new JSONArray();

        for(FestivalTicket ft : participants){
            JSONObject obj = new JSONObject();
            obj.put("id", ft.getId());
            obj.put("eventName", ft.getEventName());
            obj.put("price", ft.getPrice());
            obj.put("ticketType", ft.getTicketType().toString());

            array.put(obj);
        }
        return array;
    }

    @Override
    public String toString() {
        return "Festival{" +
                "participants=" + participants +
                ", p=" + p +
                ", validTickets=" + validTickets +
                '}';
    }
}
