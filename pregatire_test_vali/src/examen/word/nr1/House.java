package examen.word.nr1;

import java.util.ArrayList;
import java.util.List;

public class House{
    private int id_house;
    private String location;
    private String admin_company;
    private List<Utilities> utilities = new ArrayList<>();

    public House(int id_house, String location, String admin_company, List<Utilities> utilities) {
        this.id_house = id_house;
        this.location = location;
        this.admin_company = admin_company;
        this.utilities = utilities;
    }

    public int getId_house() {
        return id_house;
    }

    public void setId_house(int id_house) {
        this.id_house = id_house;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getAdmin_company() {
        return admin_company;
    }

    public void setAdmin_company(String admin_company) throws InvalidHouseData {
        if(admin_company == null || admin_company.isEmpty())
            throw new InvalidHouseData("Name invalid");
        this.admin_company = admin_company;
    }

    public List<Utilities> getUtilities() {
        return utilities;
    }

    public void setUtilities(List<Utilities> utilities) {
        this.utilities = utilities;
    }

    public double calculateTotal() {
        double total = 0;
        for(Utilities u : utilities)
            total += u.expenses();
        return total;
    }

    @Override
    public String toString() {
        return "House{" +
                "id_house=" + id_house +
                ", location='" + location + '\'' +
                ", admin_company='" + admin_company + '\'' +
                ", utilities=" + utilities +
                '}';
    }
}
