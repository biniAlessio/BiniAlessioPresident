/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package binialessiopresident;

/**
 *
 * @author bini.alessio
 */

public class RisultatoStagione {

    private String nomeSquadra;
    private String nomeCampionato;
    private int punti;
    private int vittorie;
    private int pareggi;
    private int sconfitte;
    private String esitoFinale;

    public RisultatoStagione(String nomeSquadra, String nomeCampionato, int punti, int vittorie, int pareggi, int sconfitte, String esitoFinale) {
        this.nomeSquadra = nomeSquadra;
        this.nomeCampionato = nomeCampionato;
        this.punti = punti;
        this.vittorie = vittorie;
        this.pareggi = pareggi;
        this.sconfitte = sconfitte;
        this.esitoFinale = esitoFinale;
    }

    public String getNomeSquadra() {
        return nomeSquadra;
    }

    public String getNomeCampionato() {
        return nomeCampionato;
    }

    public int getPunti() {
        return punti;
    }

    public int getVittorie() {
        return vittorie;
    }

    public int getPareggi() {
        return pareggi;
    }

    public int getSconfitte() {
        return sconfitte;
    }

    public String getEsitoFinale() {
        return esitoFinale;
    }
}
