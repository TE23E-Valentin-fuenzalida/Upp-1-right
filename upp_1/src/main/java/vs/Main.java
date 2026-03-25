package vs;

import com.google.gson.Gson; //För att skapa en gson objekt att läsa in
import com.google.gson.GsonBuilder; //Skapa Gson med mer lättläst output
import com.google.gson.reflect.TypeToken; //Skapa TypeToken
import java.nio.file.Files; //Filhantering
import java.nio.file.Paths; //Filhantering
import java.lang.reflect.Type; //För att spara typen från TypeToken
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        String medlemmarstr = "";
        String hjälpenstr = "";
        String besökandestr = "";
        String avstängdastr = "";

        try {
            medlemmarstr = Files.readString(Paths.get("medlemmar.json"));
            hjälpenstr = Files.readString(Paths.get("f_hjälpen.json"));
            besökandestr = Files.readString(Paths.get("besökande.json"));
            avstängdastr = Files.readString(Paths.get("avstängda.json"));
        } catch (Exception e) {
            IO.println("Ett fel uppstod: "+e.getMessage());
            e.printStackTrace();
        }

        Type personType = new TypeToken<HashSet<Person>>(){}.getType();
        HashSet<Person> medlemmArrayList = gson.fromJson(medlemmarstr, personType);
        HashSet<Person> hjälpArrayList = gson.fromJson(hjälpenstr, personType);
        HashSet<Person> besökandeArrayList = gson.fromJson(besökandestr, personType);
        HashSet<Person> avstängdaArrayList = gson.fromJson(avstängdastr, personType);
        try {
    
            
            HashSet<Person> medlemmar_f_hjälpen_total = new HashSet<>(medlemmArrayList);
            medlemmar_f_hjälpen_total.retainAll(hjälpArrayList);
    
            IO.println("Medlammar som kan 1:a hjälpen: ");
            for (Person person : medlemmar_f_hjälpen_total) {
                IO.println(person);
            }
            IO.println("ANTAL: "+medlemmar_f_hjälpen_total.size());
    
            String uppdateradmedlemmar = gson.toJson(medlemmar_f_hjälpen_total);
    
            Files.writeString(Paths.get("medlemmar_f_hjälp.json"), uppdateradmedlemmar);
        } catch (Exception e) {
            IO.println("Ett fel uppstod: "+e.getMessage());
        }

        try {

            HashSet<Person> deltgare_total = new HashSet<>(besökandeArrayList);
            deltgare_total.addAll(medlemmArrayList);
            deltgare_total.removeAll(avstängdaArrayList);

            IO.println("deltagare");
            for (Person deltagare : deltgare_total) {
                IO.println(deltagare);
            }
            IO.println("ANTAL: "+deltgare_total.size());

            String updateradbesökande = gson.toJson(deltgare_total);

            Files.writeString(Paths.get("deltagare.json"), updateradbesökande);
        } catch (Exception e) {
            IO.println("Ett fel uppstod: "+e.getMessage());
        }

    }
}