/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dati;


import java.util.List;


/**
 *
 * @author bini.alessio
 */
public interface SorgenteDati {
    List<Squadra> caricaSquadre();
    List<Campionato> caricaCampionati();
}