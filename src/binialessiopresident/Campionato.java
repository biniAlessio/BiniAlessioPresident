/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package binialessiopresident;

/**
 *
 * @author bini.alessio
 */

public class Campionato {
    private String nome;
    private int giornate;
    private int difficolta;

    public Campionato(String nome, int giornate, int difficolta) {
        this.nome = nome;
        this.giornate = giornate;
        this.difficolta = difficolta;
    }

    public String getNome() {
        return nome;
    }

    public int getGiornate() {
        return giornate;
    }

    public int getDifficolta() {
        return difficolta;
    }

    @Override
    public String toString() {
        return nome + " (" + giornate + " giornate - Difficoltà: " + difficolta + ")";
    }
}
