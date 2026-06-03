package simulare_test;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {
        Map<String, List<Player>> playersByTeam = new HashMap<>();
        List<Player> Allplayers = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader("players.txt"));
        br.readLine();
        String line = br.readLine();
        while(line != null){
            String[] parts = line.split(",");
            String name = parts[0];
            String team = parts[1];
            int points = Integer.parseInt(parts[2]);
            int rebounds = Integer.parseInt(parts[3]);
            int assits = Integer.parseInt(parts[4]);

            Player player = new Player(name,team, points, rebounds, assits);
            Allplayers.add(player);

            if(!playersByTeam.containsKey(team)){
                List<Player> players = new ArrayList<>();
                players.add(player);
                playersByTeam.put(team, players);
            }
            else
                playersByTeam.get(team).add(player);

            line = br.readLine();
        }
        br.close();


        List<Player> playersTopScorers = Allplayers.stream()
                        .filter(p -> p.getPoints() > 25)
                                .collect(Collectors.toUnmodifiableList());
        //for(Player p : playersTopScorers)
            //System.out.println(p);

        List<Player> playersSortedByPoints = Allplayers.stream()
                        .sorted((p1, p2) -> p2.getPoints() - p1.getPoints())
                                .collect(Collectors.toUnmodifiableList());
//        for(Player p : playersSortedByPoints)
//            System.out.println(p);


        for(String s : playersByTeam.keySet()){
            double average = playersByTeam.get(s).stream()
                            .mapToInt(p -> p.getPoints())
                                    .average()
                                            .orElse(0);
            Player topScorer = playersByTeam.get(s).stream()
                    .max((p1,p2) -> p1.getPoints() - p2.getPoints())
                    .get();

            System.out.println("Team " + s
            +" has average points of " + average
            +" and the top scorer: "+ topScorer.getName());
        }

        Map<String, Double> avgPerTeam = new HashMap<>();

        Report raport = new Report();


        Thread t1 = new Thread(() ->{
            for(String s : playersByTeam.keySet()) {
                double average = playersByTeam.get(s).stream()
                        .mapToInt(p -> p.getPoints())
                        .average()
                        .orElse(0);
                avgPerTeam.put(s, average);
            }
        });

        Map<String, String> topScorers = new HashMap<>();

        Thread t2 = new Thread(() ->{
            for(String s : playersByTeam.keySet()) {
                Player topScorer = playersByTeam.get(s).stream()
                        .max((p1, p2) -> p1.getPoints() - p2.getPoints())
                        .get();
                topScorers.put(s, topScorer.getName());
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        Thread t3 = new Thread(() -> {
            for(String s : avgPerTeam.keySet()){
                String linie = "Team: " + s
                        + " | Avg Points: "
                        + avgPerTeam.get(s)
                        + " | Top Scorer: "
                        + topScorers.get(s);
                raport.addLine(linie);
            }
            try {
                raport.writeToFile("report.txt");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        t3.start();
        t3.join();
    }
}
