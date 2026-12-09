/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

/**
 *
 * @author anastankovic
 */

        
import communication.Operacija;
import communication.Receiver;
import communication.Request;
import communication.Response;
import communication.Sender;
import domain.Kategorija;
import domain.Klijent;
import domain.Mesto;
import domain.Posiljka;
import domain.PostanskiSluzbenik;
import domain.Proizvod;
import domain.RadnaSmena;
import domain.StatusPosiljke;
import domain.StavkaPosiljke;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.Map;

public class Komunikacija {

    private static Komunikacija instance;
    private Socket socket;
    private Sender sender;
    private Receiver receiver;

    private Komunikacija() {
       
    }

    public static Komunikacija getInstance() {
        if (instance == null) {
            instance = new Komunikacija();
        }
        return instance;
    }

   
    public void connect() throws Exception {
        if (socket == null || socket.isClosed()) {
            socket = new Socket("localhost", 9000);
            sender = new Sender(socket);
            receiver = new Receiver(socket);
        }
    }

    
    public PostanskiSluzbenik login(String username, String password) throws Exception {
       
        connect();

       
        PostanskiSluzbenik sluzbenik = new PostanskiSluzbenik();
        sluzbenik.setUsername(username);
        sluzbenik.setPassword(password);

        
        Request request = new Request(Operacija.LOGIN, sluzbenik);
        
       
        sender.send(request);

        
        Response response = (Response) receiver.receive();

       
        if (response.getException() != null) {
            throw response.getException();
        }

       
        return (PostanskiSluzbenik) response.getResult();
    }
    
    public Klijent kreirajKlijenta(Klijent klijent) throws Exception {
    
        connect();
    
        Request request = new Request(Operacija.KREIRAJ_KLIJENTA, klijent);
        sender.send(request);

        Response response = (Response) receiver.receive();

        if (response.getException() != null) {
            throw response.getException();
        }

        return (Klijent) response.getResult();
}

    public Klijent nadjiKlijenta(Klijent klijentZaPretragu) throws Exception {
       
        connect();

    
        Request request = new Request(Operacija.PRETRAZI_KLIJENTA, klijentZaPretragu);

       
        sender.send(request);

        
        Response response = (Response) receiver.receive();

        
        if (response.getException() != null) {
            throw response.getException();
        }

       
        return (Klijent) response.getResult();
    }

    public void kreirajPosiljku(Posiljka posiljka) throws Exception {
        
        connect();

        Request request = new Request(Operacija.KREIRAJ_POSILJKU, posiljka); 
        sender.send(request);

        Response response = (Response) receiver.receive();

        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public void logout(PostanskiSluzbenik ulogovani) throws Exception {
        
        connect();

        Request request = new Request(Operacija.LOGOUT, ulogovani);
        
       
        sender.send(request);

        
        Response response = (Response) receiver.receive();

       
        if (response.getException() != null) {
            throw response.getException();
        }

        zatvoriKonekciju();
       
    }
    
    
    public List<Mesto> getSvaMesta() throws Exception {
        
        connect();
        
        Request request = new Request(Operacija.GET_MESTO, null);
        
        sender.send(request);
        
        Response response = (Response) receiver.receive();
        
        if (response.getException() != null) {
            throw response.getException();
        }
        
        return (List<Mesto>) response.getResult();
}

    private void zatvoriKonekciju() {
        
        try {
            
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        socket = null;
        sender = null;
        receiver = null;
    }

    public List<Klijent> ucitajKlijente() throws Exception {
        
        connect();
        
        Request request = new Request(Operacija.UCITAJ_KLIJENTE, null);
        
        sender.send(request);
        
        Response response = (Response) receiver.receive();
        
        if (response.getException() != null) {
            throw response.getException();
        }
        
        return (List<Klijent>) response.getResult();
    }

    

    public List<RadnaSmena> ucitajRadneSmene() throws Exception {
        
        connect();
        
        Request request = new Request(Operacija.UCITAJ_RADNE_SMENE, null);
        
        sender.send(request);
        
        Response response = (Response) receiver.receive();
        
        if (response.getException() != null) {
            throw response.getException();
        }
        
        return (List<RadnaSmena>) response.getResult();
    }

    
    public void kreirajRadnuSmenu(RadnaSmena novaSmena) throws Exception {
        
        connect();

        Request request = new Request(Operacija.KREIRAJ_RADNU_SMENU, novaSmena); 
        sender.send(request);

        Response response = (Response) receiver.receive();

        if (response.getException() != null) {
            throw response.getException();
        }
        
    }
        
    
    
    public List<Proizvod> ucitajProizvode() throws Exception {
        
        connect();
        
        Request request = new Request(Operacija.UCITAJ_PROIZVODE, null);
        
        sender.send(request);
        
        Response response = (Response) receiver.receive();
        
        if (response.getException() != null) {
            throw response.getException();
        }
        
        return (List<Proizvod>) response.getResult();
    }

    public List<Posiljka> pretraziPosiljke(Map<String, Object> kriterijumi) throws Exception {
        
        Request request = new Request(Operacija.PRETRAZI_POSILJKU, kriterijumi);
        
        sender.send(request);
        
        Response response = (Response) receiver.receive(); 
        
        return (List<Posiljka>) response.getResult();
    }

    public List<PostanskiSluzbenik> ucitajSluzbenike() throws Exception {
        
        connect();
        
        Request request = new Request(Operacija.UCITAJ_SLUZBENIKA, null);
        
        sender.send(request);
        
        Response response = (Response) receiver.receive();
        
        if (response.getException() != null) {
            throw response.getException();
        }
        
        return (List<PostanskiSluzbenik>) response.getResult();
    }

    public List<Posiljka> ucitajPosiljke() throws Exception {
        
        connect();
        
        Request request = new Request(Operacija.UCITAJ_POSILJKE, null);
        
        sender.send(request);
        
        Response response = (Response) receiver.receive();
        
        if (response.getException() != null) {
            throw response.getException();
        }
        
        return (List<Posiljka>) response.getResult();
    }

    public List<StavkaPosiljke> ucitajStavke(Long idIzabrane) throws Exception {
        
        connect();
        
        Request request = new Request(Operacija.UCITAJ_STAVKE, idIzabrane);
        
        sender.send(request);
        
        Response response = (Response) receiver.receive();
        
        if (response.getException() != null) {
            throw response.getException();
        }
        
        return (List<StavkaPosiljke>) response.getResult();
    }

    public List<Klijent> pretraziKlijente(Klijent klijentZaPretragu) throws Exception {
        
        Request request = new Request(Operacija.NADJI_KLIJENTE, klijentZaPretragu);
        
        sender.send(request);
        
        Response response = (Response) receiver.receive(); 
        
        return (List<Klijent>) response.getResult();
    }

    public void izmeniKlijenta(Klijent trenutniKlijent) throws Exception {
        
        Request request = new Request(Operacija.IZMENI_KLIJENTA, trenutniKlijent);
    
        sender.send(request);

        Response response = (Response) receiver.receive();

        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public void izmeniPosiljku(Posiljka trenutnaPosiljka) throws Exception {
        
        Request request = new Request(Operacija.IZMENI_POSILJKU, trenutnaPosiljka);
    
        sender.send(request);

        Response response = (Response) receiver.receive();

        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public void obrisiKlijenta(Klijent izabraniKlijent) throws Exception {
        
        Request request = new Request(Operacija.OBRISI_KLIJENTA, izabraniKlijent);

        sender.send(request);
        
        Response response = (Response) receiver.receive();
        
        if (response.getException() != null) {
            throw response.getException();
        }
    }

    public PostanskiSluzbenik kreirajSluzbenika(PostanskiSluzbenik noviSluzbenik) throws Exception {
        
        connect();
    
        Request request = new Request(Operacija.KREIRAJ_SLUZBENIKA, noviSluzbenik);
        sender.send(request);

        Response response = (Response) receiver.receive();

        if (response.getException() != null) {
            throw response.getException();
        }

        return (PostanskiSluzbenik) response.getResult();
    }

    public PostanskiSluzbenik nadjiSluzbenika(PostanskiSluzbenik sluzbenik) throws Exception {
       
        connect();

    
        Request request = new Request(Operacija.NADJI_SLUZBENIKA, sluzbenik );

       
        sender.send(request);

        
        Response response = (Response) receiver.receive();

        
        if (response.getException() != null) {
            throw response.getException();
        }

       
        return (PostanskiSluzbenik) response.getResult();
    }
}
    

