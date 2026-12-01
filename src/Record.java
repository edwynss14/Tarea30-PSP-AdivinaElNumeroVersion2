public class Record {
    private int mejorIntento = -1;
    private String mejorJugador = "";

    public synchronized void comprobarYActualizar(int intentos, String nombre){
        if(intentos < mejorIntento || mejorIntento == -1){
            this.mejorIntento = intentos;
            this.mejorJugador = nombre;
        }
    }
    public synchronized String obtenerRecord(){
        if(mejorIntento == -1){
            return "OK Todavía no hay récord";
        }else if (mejorJugador != null){
            return "OK Récord: " + mejorIntento + " intentos (" + mejorJugador + ")";
        }
        return null;
    }
}
