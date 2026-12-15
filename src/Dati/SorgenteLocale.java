/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dati;

import com.google.gson.*;
import java.io.FileReader;
import java.util.*;
import Modelli.Campionato;
import Modelli.Squadra;
/**
 *
 * @author bini.alessio
 */
public class SorgenteLocale implements SorgenteDati {

    @Override
    public List<Squadra> caricaSquadre() {
        List<Squadra> lista = new ArrayList<>();
        try {
            JsonObject json = new Gson().fromJson(new FileReader("squadre.json"), JsonObject.class);
            for (JsonElement elem : json.getAsJsonArray("teams")) {
                JsonObject team = elem.getAsJsonObject();
                String nome = team.get("strTeam").getAsString();
                String lega = team.get("strLeague").getAsString();
                int capienza = Integer.parseInt(team.get("intStadiumCapacity").getAsString());

                int forza = 74;
                if (capienza > 80000) forza += 20;
                else if (capienza > 60000) forza += 15;
                else if (capienza > 40000) forza += 10;
                else if (capienza > 25000) forza += 5;

                lista.add(new Squadra(nome, lega, forza));
            }
        } catch (Exception e) {
            System.out.println("Errore squadre.json");
        }
        return lista;
    }
}