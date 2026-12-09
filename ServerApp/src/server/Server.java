/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author anastankovic
 */
public class Server extends Thread{

    public ServerSocket getServerSocket() {
        return serverSocket;
    }

    public void setServerSocket(ServerSocket serverSocket) {
        this.serverSocket = serverSocket;
    }

    public List<ProcessClientRequests> getClients() {
        return clients;
    }
    
    public void setClients(List<ProcessClientRequests> clients) {
        this.clients = clients;
    }
    
    private ServerSocket serverSocket;
    
    private List<ProcessClientRequests> clients; 

    public Server() {
        this.clients = new ArrayList<>();
    }
    

    @Override
    public void run() {
        try {
            serverSocket = new ServerSocket(9000);
            System.out.println("Server je pokrenut i osluskuje na portu 9000...");

            while (true) {
                System.out.println("Cekam novu konekciju...");
                Socket clientSocket = serverSocket.accept(); 
                System.out.println("Novi klijent se uspesno povezao!");

          
                ProcessClientRequests clientThread = new ProcessClientRequests(clientSocket, this);
                clients.add(clientThread);
                
               
                clientThread.start();
            }
        } catch (IOException ex) {
            System.out.println("Server je zaustavljen ili je doslo do greske: " + ex.getMessage());
        }
    }
    
    
    public void removeClient(ProcessClientRequests client) {
        clients.remove(client);
    }

   
    
}
