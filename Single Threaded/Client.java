import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {

    public void startClient(int port) throws IOException{
        // make client side socket
        InetAddress address = InetAddress.getByName("localhost");
        Socket client = new Socket(address, port);
        BufferedReader fromServer = new BufferedReader(new InputStreamReader(client.getInputStream()));
        BufferedWriter toServer = new BufferedWriter(new OutputStreamWriter(client.getOutputStream()));
        toServer.write("Hello from client!");
        toServer.newLine();
        toServer.flush();
        System.out.println("Msg from server: " + fromServer.readLine());
        client.close();
        fromServer.close();
        toServer.close();
    }
    public static void main(String[] args) {
        // Code
        Client c = new Client();
        try {
            c.startClient(9090);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
