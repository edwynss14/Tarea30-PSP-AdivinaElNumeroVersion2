import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args){
        try{
            ServerSocket servidor = new ServerSocket(6666);
            System.out.println("Esperando conexión...");
            Record record = new Record();
            while(true){
                Socket cliente = servidor.accept();
                new Thread(new ManejadorJugador(cliente, record)).start();
                System.out.println("Cliente conectado desde " + cliente.getInetAddress());

            }

        }catch (IOException e){
            System.err.println("ERROR: " + e.getMessage());
            System.out.println("Cliente desconectado");
        }
    }
}
