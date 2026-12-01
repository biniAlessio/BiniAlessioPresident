/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package binialessiopresident;

/**
 *
 * @author bini.alessio
 */

public class Squadra {
    private String nome;
    private String campionatoOrigine;
    private int forza;

    public Squadra(String nome, String campionatoOrigine, int forza) {
        this.nome = nome;
        this.campionatoOrigine = campionatoOrigine;
        this.forza = forza;
    }

    public String getNome() {
        return nome;
    }

    public String getCampionatoOrigine() {
        return campionatoOrigine;
    }

    public int getForza() {
        return forza;
    }

    @Override
    public String toString() {
        return nome + " (" + campionatoOrigine + " - Forza: " + forza + ")";
    }
}
