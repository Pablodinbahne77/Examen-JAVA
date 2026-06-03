package simulare_test;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Report {
    List<String> linii = new ArrayList<>();

    public synchronized void addLine(String line){
        linii.add(line);
    }

    void writeToFile(String filename) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
        for(String l : linii)
        {
            bw.write(l);
            bw.newLine();
        }
        bw.close();
    }
}
