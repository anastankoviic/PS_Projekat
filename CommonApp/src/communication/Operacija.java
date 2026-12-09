/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package communication;

/**
 *
 * @author anastankovic
 */
public enum Operacija {
    
    LOGIN,
    LOGOUT,
    

    KREIRAJ_POSILJKU,
    PRETRAZI_POSILJKU,
    IZMENI_POSILJKU,
    OBRISI_POSILJKU,
    UCITAJ_POSILJKE,//novo

 
    KREIRAJ_KLIJENTA,
    PRETRAZI_KLIJENTA,
    //UPDATE_KLIJENTA,
    OBRISI_KLIJENTA,
    UCITAJ_KLIJENTE, //novo 
    NADJI_KLIJENTE,
   
    KREIRAJ_SLUZBENIKA,         
    UPDATE_SLUZBENIKA,        
    //OBRISI_SLUZBENIKA,
    UCITAJ_SLUZBENIKA, //novo
    NADJI_SLUZBENIKA,

    //novo
    GET_MESTO, 
    UCITAJ_RADNE_SMENE, 
    KREIRAJ_RADNU_SMENU, 
    UCITAJ_PROIZVODE, 
    UCITAJ_STAVKE,
    IZMENI_KLIJENTA,
    
    
    
    
}
