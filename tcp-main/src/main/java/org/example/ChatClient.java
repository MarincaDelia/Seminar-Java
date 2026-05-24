package org.example;

import java.io.*;
import java.net.*;

public class ChatClient {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5005);
            System.out.println("Te-ai conectat la serverul de chat!");

            // Firul de execuție (Thread) 1: ASCULTĂ mesaje de la ceilalți
            Thread incomingMessagesThread = new Thread(() -> {
                try {
                    BufferedReader serverIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    String response;
                    while ((response = serverIn.readLine()) != null) {
                        // Când primim un mesaj, îl afișăm pe ecran
                        System.out.println("\n[Partener de chat]: " + response);
                        System.out.print("Tu: "); // Resetăm prompt-ul
                    }
                } catch (IOException e) {
                    System.out.println("Conexiunea cu serverul s-a închis.");
                }
            });
            incomingMessagesThread.start();

            // Firul de execuție (Thread) 2: TRIMITE mesaje de la tastatura ta
            PrintWriter serverOut = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

            String userMessage;
            while (true) {
                System.out.print("Tu: ");
                userMessage = userInput.readLine();

                if (userMessage.equalsIgnoreCase("exit")) {
                    break;
                }

                serverOut.println(userMessage);
            }

            socket.close();
            System.exit(0); // Oprim și celălalt thread când dăm exit

        } catch (IOException e) {
            System.out.println("Nu mă pot conecta la server.");
            e.printStackTrace();
        }
    }
}