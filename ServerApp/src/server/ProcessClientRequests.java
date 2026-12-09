/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import communication.Receiver;
import communication.Request;
import communication.Response;
import communication.Sender;
import domain.Klijent;
import domain.Mesto;
import domain.Posiljka;
import domain.PostanskiSluzbenik;
import domain.Proizvod;
import domain.RadnaSmena;
import domain.StavkaPosiljke;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.Map;
import logic.Controller;
import so.klijent.ObrisiKlijentaSO;
import so.sluzbenik.LogoutSO;

/**
 *
 * @author anastankovic
 */
class ProcessClientRequests extends Thread {
    
    private Socket clientSocket;
    private Sender sender;
    private Receiver receiver;
    private Server server; 

    public ProcessClientRequests(Socket clientSocket, Server server) {
        this.clientSocket = clientSocket;
        this.server = server;
        this.sender = new Sender(clientSocket);
        this.receiver = new Receiver(clientSocket);
    }

    @Override
    public void run() {
        while (!clientSocket.isClosed()) {
            try {
                
                Request request = (Request) receiver.receive();
                Response response = new Response();

                try {
                    
                    switch (request.getOperacija()) {
                        
                        case LOGIN:
                            
                            try{
                            PostanskiSluzbenik ps = (PostanskiSluzbenik) request.getObjekat();
                          
                            PostanskiSluzbenik ulogovani = Controller.getInstance().login(ps);
                            Controller.getInstance().listaKorisnika();
                            response.setResult(ulogovani);
                            }
                            catch(Exception e){
                                response.setException(e);
                            }
                            break;
                            
                        case LOGOUT:
                           
                            PostanskiSluzbenik sluzbenikZaOdjavu = (PostanskiSluzbenik) request.getObjekat();
                            LogoutSO logoutSO = new LogoutSO();
                            logoutSO.execute(sluzbenikZaOdjavu); 
                            response.setResult(true);
                            sender.send(response);
                            closeConnection();
                            return;
                            
                        case KREIRAJ_KLIJENTA:
                            Klijent k = (Klijent) request.getObjekat();
                            Controller.getInstance().kreirajKlijenta(k);
                            response.setResult(k); 
                            break;
                        
                        case PRETRAZI_KLIJENTA:
                            Klijent klijentKriterijum = (Klijent) request.getObjekat();
                            Klijent nadjeniKlijent = Controller.getInstance().nadjiKlijenta(klijentKriterijum);
                            response.setResult(nadjeniKlijent);
                            break;
                            
                        case GET_MESTO:
                            try {
                                List<Mesto> mesta = Controller.getInstance().getSvaMesta();
                                response.setResult(mesta);
                            } catch (Exception e) {
                                response.setException(e);
                            }
                            break;
                            
                        case UCITAJ_KLIJENTE:
                            try {
                                List<Klijent> klijenti = Controller.getInstance().ucitajKlijente();
                                response.setResult(klijenti);
                            } catch (Exception e) {
                                response.setException(e);
                            }
                            break;
                            
                        case UCITAJ_RADNE_SMENE:
                            try {
                                List<RadnaSmena> smene = Controller.getInstance().ucitajRadneSmene();
                                response.setResult(smene);
                            } catch (Exception e) {
                                response.setException(e);
                            }
                            break;
                            
                        case KREIRAJ_RADNU_SMENU:
                            RadnaSmena rs = (RadnaSmena) request.getObjekat();
                            Controller.getInstance().kreirajRadnuSmenu(rs);
                            response.setResult(rs); 
                            break;
                            
                        case UCITAJ_PROIZVODE:
                            try {
                                List<Proizvod> p = Controller.getInstance().ucitajProizvode();
                                response.setResult(p);
                            } catch (Exception e) {
                                response.setException(e);
                            }
                            break;
                           
                        case KREIRAJ_POSILJKU:
                            Posiljka p = (Posiljka) request.getObjekat();
                            Controller.getInstance().kreirajPosiljku(p);
                            response.setResult(p); 
                            break;
                            
                        case UCITAJ_SLUZBENIKA:
                            try {
                                List<PostanskiSluzbenik> ps = Controller.getInstance().ucitajSluzbenike();
                                response.setResult(ps);
                            } catch (Exception e) {
                                response.setException(e);
                            }
                            break;
                            
                            
                         case PRETRAZI_POSILJKU:
                            Map<String, Object> kriterijumiPretrage = (Map<String, Object>) request.getObjekat();
                            List<Posiljka> pronadjenePosiljke = Controller.getInstance().pretraziPosiljke(kriterijumiPretrage);
                            response.setResult(pronadjenePosiljke);
                            break;
                            
                         case UCITAJ_POSILJKE:
                            try {
                                List<Posiljka> pos = Controller.getInstance().ucitajPosiljke();
                                response.setResult(pos);
                            } catch (Exception e) {
                                response.setException(e);
                            }
                            break;
                            
                         case UCITAJ_STAVKE:
                             
                             Long idPosiljke = (Long) request.getObjekat();
                             try {
                                List<StavkaPosiljke> stavke = Controller.getInstance().ucitajStavke(idPosiljke);
                                response.setResult(stavke);
                            } catch (Exception e) {
                                response.setException(e);
                            }
                             
                            break;
                            
                          case NADJI_KLIJENTE:
                            Klijent kKriterijum = (Klijent) request.getObjekat();
                            List<Klijent> nadjeniKlijenti = Controller.getInstance().pretraziKlijente(kKriterijum);
                            response.setResult(nadjeniKlijenti);
                            break;
                            
                          case IZMENI_KLIJENTA:
                            Klijent klijentZaIzmenu = (Klijent) request.getObjekat();
                            Controller.getInstance().izmeniKlijenta(klijentZaIzmenu);
                            break;
                       
                           case IZMENI_POSILJKU:
                            Posiljka posiljkaZaIzmenu = (Posiljka) request.getObjekat();
                            Controller.getInstance().izmeniPosiljku(posiljkaZaIzmenu);
                            break;
                            
                            case OBRISI_KLIJENTA:
                             Klijent klijentZaBrisanje = (Klijent) request.getObjekat();
                             Controller.getInstance().obrisiKlijenta(klijentZaBrisanje);
                             break;
                             
                            case NADJI_SLUZBENIKA:
                                PostanskiSluzbenik sluzbenik = (PostanskiSluzbenik) request.getObjekat();
                                PostanskiSluzbenik nadjiS = Controller.getInstance().nadjiSluzbenika(sluzbenik);
                                response.setResult(nadjiS);
                                break;
                            case KREIRAJ_SLUZBENIKA:
                                PostanskiSluzbenik s = (PostanskiSluzbenik) request.getObjekat();
                                Controller.getInstance().kreirajSluzbenika(s);
                                response.setResult(s); 
                                break;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    response.setException(e); 
                }
                
                
                if (!clientSocket.isClosed()) {
                    sender.send(response);
                }

            } catch (Exception ex) {
                System.out.println("Klijent se naglo odjavio ili je doslo do prekida veze.");
                break;
            }
        }
        closeConnection();
    }

    private void closeConnection() {
        try {
            if (clientSocket != null && !clientSocket.isClosed()) {
                clientSocket.close();
            }
            server.removeClient(this); 
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
