/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logic;

import domain.Klijent;
import domain.Mesto;
import domain.Posiljka;
import domain.PostanskiSluzbenik;
import domain.Proizvod;
import domain.RadnaSmena;
import domain.StavkaPosiljke;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import so.klijent.IzmeniKlijentaSO;
import so.klijent.KreirajKlijentaSO;
import so.klijent.NadjiKlijentaSO;
import so.klijent.PronadjiKijenteSO;
import so.klijent.UcitajKlijenteSO;
import so.mesto.MestoSO;
import so.posiljka.IzmeniPosiljkuSO;
import so.posiljka.KreirajPosiljkuSO;
import so.posiljka.PretraziPosiljkeSO;
import so.posiljka.UcitajPosiljkuSO;
import so.posiljka.UcitajStavkeSO;
import so.proizvodi.UcitajProizvodeSO;
import so.rs.KreirajRadnuSmenuSO;
import so.rs.RadnaSmenaSO;
import so.sluzbenik.LoginSO;
import so.sluzbenik.LogoutSO;
import so.sluzbenik.UcitajSluzbenikeSO;
import so.klijent.ObrisiKlijentaSO;
import so.sluzbenik.KreirajSluzbenikaSO;
import so.sluzbenik.NadjiSluzbenikaSO;

/**
 *
 * @author anastankovic
 */
public class Controller {
    
    private static Controller instance;
    
    private List<PostanskiSluzbenik> ulogovaniSluzbenici = new ArrayList();
    

    private Controller() {
    }
    
    

    public static Controller getInstance() {
        
        if(instance == null){
            
            instance= new Controller();
        }
           
        return instance;
    }

    public List<PostanskiSluzbenik> getUlogovaniSluzbenici() {
        return ulogovaniSluzbenici;
    }
    
    
    


    public PostanskiSluzbenik login(PostanskiSluzbenik sluzbenik) throws Exception {
        
          LoginSO so = new LoginSO();

           
          so.execute(sluzbenik);
          
          PostanskiSluzbenik ulogovan = so.getSluzbenik();
         
          ulogovaniSluzbenici.add(ulogovan);
         
     
          return so.getSluzbenik();
        
    }

    public void kreirajKlijenta(Klijent k) throws Exception {
        
        KreirajKlijentaSO so = new KreirajKlijentaSO();
       
    
        so.execute(k);

    }

    public Klijent nadjiKlijenta(Klijent klijent) throws Exception {
        
        NadjiKlijentaSO so = new NadjiKlijentaSO();
        
        so.execute(klijent);
        
        return so.getNadjeniKlijent();
    }

    public void logout(PostanskiSluzbenik sluzbenik) throws Exception {
        
       LogoutSO so = new LogoutSO();
       so.execute(sluzbenik);
    }

    
    public void listaKorisnika(){

         System.out.println("Lista ulogovanih korisnika: ");

         for (PostanskiSluzbenik ps : ulogovaniSluzbenici) {
                System.out.println(ps.getUsername()+" ");
          }

         System.out.println();
    }
    
    
    
    public List<Mesto> getSvaMesta() throws Exception {
        
        MestoSO so = new MestoSO();
        so.execute(null);
        return so.getMesta();
    }

    public List<Klijent> ucitajKlijente() throws Exception {
        
        UcitajKlijenteSO so = new UcitajKlijenteSO();
        so.execute(null);
        return so.getKlijenti();
    }

    public List<RadnaSmena> ucitajRadneSmene() throws Exception {
        
        RadnaSmenaSO so = new RadnaSmenaSO();
        so.execute(null);
        return so.getSmene();
    }
    
    public void kreirajRadnuSmenu(RadnaSmena rs) throws Exception {
        
        KreirajRadnuSmenuSO so = new KreirajRadnuSmenuSO();
       
    
        so.execute(rs);

    }

    public List<Proizvod> ucitajProizvode() throws Exception {
        
        UcitajProizvodeSO so = new UcitajProizvodeSO();
        
        so.execute(null);
        
        return so.getProizvodi();
    }

    public void kreirajPosiljku(Posiljka p) throws Exception {
        
        KreirajPosiljkuSO so = new KreirajPosiljkuSO();
       
        so.execute(p);
    }

    public List<PostanskiSluzbenik> ucitajSluzbenike() throws Exception {
        
        UcitajSluzbenikeSO so = new UcitajSluzbenikeSO();
        
        so.execute(null);
        
        return so.getSluzbenici();
    }

    public List<Posiljka> pretraziPosiljke(Map<String, Object> kriterijumiPretrage) throws Exception {
        
        PretraziPosiljkeSO so = new PretraziPosiljkeSO();
        so.execute(kriterijumiPretrage);
        return so.getPosiljke();
    }

    public List<Posiljka> ucitajPosiljke() throws Exception {
        
        UcitajPosiljkuSO so = new UcitajPosiljkuSO();
        
        so.execute(null);
        
        return so.getPosiljke();
    }
    
    public List<StavkaPosiljke> ucitajStavke(Long idPosiljke) throws Exception {
        
        UcitajStavkeSO so = new UcitajStavkeSO();
        
        so.execute(idPosiljke);
        
        return so.getStavke();
    }

    public List<Klijent> pretraziKlijente(Klijent klijentKriterijum) throws Exception {
        PronadjiKijenteSO so = new PronadjiKijenteSO();
        so.execute(klijentKriterijum);
        return so.getNadjeniKlijenti();
    }

    public void izmeniKlijenta(Klijent klijentZaIzmenu) throws Exception {
        
        IzmeniKlijentaSO so = new IzmeniKlijentaSO();
        so.execute(klijentZaIzmenu);
        
    }

    public void izmeniPosiljku(Posiljka posiljkaZaIzmenu) throws Exception {
        
        IzmeniPosiljkuSO so = new IzmeniPosiljkuSO();
        so.execute(posiljkaZaIzmenu);
    }

    public void obrisiKlijenta(Klijent klijentZaBrisanje) throws Exception {
        
        ObrisiKlijentaSO so = new ObrisiKlijentaSO();
        so.execute(klijentZaBrisanje);
    }

    public PostanskiSluzbenik nadjiSluzbenika(PostanskiSluzbenik sluzbenik) throws Exception {
        
        NadjiSluzbenikaSO so = new NadjiSluzbenikaSO();
        so.execute(sluzbenik);
        return so.getNadjeniSluzbenik();
                
    }

    public void kreirajSluzbenika(PostanskiSluzbenik s) throws Exception {
        
        KreirajSluzbenikaSO so = new KreirajSluzbenikaSO();
        so.execute(s);
                
    }
    
}
