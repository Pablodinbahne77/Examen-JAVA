import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        // Creezi 5 obiecte Airplane
        Airplane a1 = new Airplane(1, "Allianz", 1200.5f, 450.0f);
        Airplane a2 = new Airplane(2, "AXA", 850.0f, 320.0f);
        Airplane a3 = new Airplane(3, "Generali", 2100.0f, 780.0f);
        Airplane a4 = new Airplane(4, "Uniqa", 500.0f, 190.0f);
        Airplane a5 = new Airplane(5, "Vienna Insurance", 1750.0f, 650.0f);

// Creezi 5 obiecte DailyExpenses
        DailyExpenses de1 = new DailyExpenses(a1, 1350.0f, 200.0f, 800.0f, new Date());
        DailyExpenses de2 = new DailyExpenses(a2, 960.0f, 150.0f, 600.0f, new Date());
        DailyExpenses de3 = new DailyExpenses(a3, 2340.0f, 300.0f, 1200.0f, new Date());
        DailyExpenses de4 = new DailyExpenses(a4, 570.0f, 100.0f, 400.0f, new Date());
        DailyExpenses de5 = new DailyExpenses(a5, 1950.0f, 250.0f, 1000.0f, new Date());

// Adaugi in lista si serializezi
        List<DailyExpenses> list = new ArrayList<>();
        list.add(de1);
        list.add(de2);
        list.add(de3);
        list.add(de4);
        list.add(de5);

        Utils utils = new Utils();
        utils.setDailyExpenses(list);
        Utils.writeBinaryDailyExpenses("expenses.bin");
    }
}
