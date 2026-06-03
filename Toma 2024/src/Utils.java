import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class Utils {
    private static List<DailyExpenses> dailyExpenses = new ArrayList<>();

    public static List<DailyExpenses> getDailyExpenses() throws Exception {
        List<DailyExpenses> copy = new ArrayList<>();
        for(DailyExpenses de : dailyExpenses)
        {
            copy.add((DailyExpenses) de.clone());
        }
        return copy;
    }

    public static void setDailyExpenses(List<DailyExpenses> dailyE) throws Exception {
        dailyExpenses = new ArrayList<>();
        for(DailyExpenses de : dailyE)
            dailyExpenses.add((DailyExpenses) de.clone());
    }

     public static void writeBinaryDailyExpenses(String file) throws Exception {
         FileOutputStream fos = new FileOutputStream(file);
         ObjectOutputStream oos = new ObjectOutputStream(fos);

         for(DailyExpenses de : dailyExpenses)
             oos.writeObject(de);

         oos.close();
     }
}
