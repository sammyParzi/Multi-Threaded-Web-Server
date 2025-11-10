import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server{

    public void startServer(int port) throws IOException{
        ServerSocket server = new ServerSocket(port);
        server.setSoTimeout(10000);
        while (true) {
            System.out.println("Server is listening on port " + port);
            Socket acceptConn = server.accept();
            System.out.println("Client connected to socket " + acceptConn.getLocalSocketAddress());
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptConn.getInputStream()));
            BufferedWriter toClient = new BufferedWriter(new OutputStreamWriter(acceptConn.getOutputStream()));
            toClient.write("Hello from server!");
            toClient.newLine();
            toClient.flush();
            System.out.println("Msg from client: " + fromClient.readLine());
            toClient.close();
            fromClient.close();
            acceptConn.close();
        }
    }

    public static void main(String[] args) {
        // code
        Server s = new Server();
        try {
            s.startServer(9090);
        } catch (IOException e) {
            // e.printStackTrace();
            System.out.println(e.getMessage());
        }
    }
}