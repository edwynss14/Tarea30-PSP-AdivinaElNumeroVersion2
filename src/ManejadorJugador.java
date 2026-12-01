import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Locale;
import java.util.Random;

public class ManejadorJugador implements Runnable{
    private final Socket socket;
    private final Record record;

    public ManejadorJugador(Socket socket, Record record){
        this.socket = socket;
        this.record = record;
    }
    @Override
    public void run() {
        Random rd = new Random();
        try(Socket s = socket;
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter pr = new PrintWriter(socket.getOutputStream(), true)){
            int secreto = rd.nextInt(1, 101);
            int intentos = 0;
            String nombre = null;
            String linea;
            while((linea = br.readLine())!= null){
                linea = linea.trim();
                if(nombre == null){
                    if(linea.toUpperCase().startsWith("HOLA ")){
                        String posibleNombre = linea.substring(5).trim();
                        if(!posibleNombre.isEmpty()){
                            nombre = posibleNombre;
                            pr.println("OK Hola, " + nombre);
                        }else{
                            pr.println("ERR Identificate con HOLA");
                        }
                    }else{
                        pr.println("ERR Identificate con HOLA");
                    }
                }else{
                    if(linea.trim().equalsIgnoreCase("ADIOS")){
                        pr.println("OK Hasta luego");
                        break;

                    }
                    if(linea.equalsIgnoreCase("RECORD")){
                        pr.println(record.obtenerRecord());
                    }
                    else {
                        try{
                            int numero = Integer.parseInt(linea);
                            intentos++;
                            if(numero < secreto){
                                pr.println("MAYOR");
                            } else if(numero > secreto){
                                pr.println("MENOR");
                            } else if (numero == secreto){
                                record.comprobarYActualizar(intentos, nombre);
                                pr.println("ACIERTO en " + intentos + " intentos");
                                secreto = rd.nextInt(1, 101);
                                intentos = 0;
                            }
                        }catch (NumberFormatException e){
                            pr.println("ERR Comando no válido");
                        }
                    }
                }
            }
        }catch (IOException e){
            System.out.println("Cliente desconectado");

        }

    }
}
