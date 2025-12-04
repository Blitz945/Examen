public class GestorReservas {
    private Reserva[]  reservas;
    private int contador ;

    public GestorReservas (int Capacidad){
        reservas = new Reserva[Capacidad];
        contador = 0;
    }

    public void agregarReserva(Reserva r){
        if (contador < reservas.length) {
            reservas[contador] = r;
            contador++;    
        }else{
            System.out.println("No puedes añadir mas reservas");
        }
    }
    public  Reserva[] getReservas() {
        return reservas;
    }
    public int getcontador(){
        return contador;
    }
}
