import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server{

    public void startServer(int port) throws IOException{
        ServerSocket server = new ServerSocket(port);
        server.setSoTimeout(10000);
        while (true) {
            System.out.println("Server is listening on port " + port);
            Socket acceptConn = server.accept();
            // Create new Thread for each new connection
            Server s = new Server();
            Thread thread = new Thread(()-> s.getClient.accept(acceptConn));
            thread.start();
        }
    }

    public Consumer<Socket> getClient = (Socket socket) -> {
        System.out.println("Client connected to socket " + socket.getLocalSocketAddress());
        try {
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter toClient = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            toClient.write("Hello from server!");
            toClient.newLine();
            toClient.flush();
            System.out.println("Msg from client: " + fromClient.readLine());
            toClient.close();
            fromClient.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    };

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