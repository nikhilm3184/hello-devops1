package com.devops1;

import java.io.*;
import java.net.*;

public class Main {

    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(9090);

        System.out.println("Server started on port 9090");

        while (true) {

            Socket socket = server.accept();

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            out.println("HTTP/1.1 200 OK");
            out.println("Content-Type: text/html");
            out.println();

            out.println("<h1>Hello DevOps</h1>");

            socket.close();
        }
    }
}