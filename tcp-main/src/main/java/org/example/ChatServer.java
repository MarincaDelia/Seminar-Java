package org.example;

import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    // Lista în care ținem toți clienții conectați
    private static Set<PrintWriter> clientWriters = new HashSet<>();

    public static void main(String[] args) throws IOException {
        System.out.println("Serverul de chat a pornit pe portul 5005...");
        ServerSocket serverSocket = new ServerSocket(5005);

        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("Un nou client s-a conectat!");

            // Pentru fiecare client, pornim un fir de execuție nou
            new Thread(new ClientHandler(clientSocket)).start();
        }
    }

    // Clasa care gestionează fiecare client individual
    private static class ClientHandler implements Runnable {
        private Socket socket;
        private PrintWriter out;
        private BufferedReader in;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);

                // Adăugăm clientul în listă (sincronizat pentru siguranță)
                synchronized (clientWriters) {
                    clientWriters.add(out);
                }

                String message;
                // Citim mesaje de la acest client
                while ((message = in.readLine()) != null) {
                    System.out.println("Am primit un mesaj și îl trimit mai departe.");

                    // Trimitem mesajul către TOȚI ceilalți clienți
                    synchronized (clientWriters) {
                        for (PrintWriter writer : clientWriters) {
                            if (writer != out) { // Nu trimitem înapoi celui care a scris
                                writer.println(message);
                            }
                        }
                    }
                }
            } catch (IOException e) {
                System.out.println("Un client a ieșit cu eroare.");
            } finally {
                // Dacă clientul a plecat, îl scoatem din listă și închidem socket-ul
                if (out != null) {
                    synchronized (clientWriters) {
                        clientWriters.remove(out);
                    }
                }
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("Un client s-a deconectat.");
            }
        }
    }
}