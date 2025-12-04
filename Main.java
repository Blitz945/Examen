public class Main {
    public static void main(String[] args) {

        GestorReservas gestor = new GestorReservas(4);
        SalaTradicional  salaTradicional = new SalaTradicional("code2020", "fnaf", 70500, 120);
        SalaTradicional salatTradicional2= new SalaTradicional("code2754", "El telefono", 45000, 90);
        Sala3D sala3d = new Sala3D("code6758", "destras del ultimo no hay nadie", 50000, 50);
        Sala3D sala3d2 = new Sala3D("code9844", "50 sombras de gray", 70000, 70);
        
        gestor.agregarReserva(salaTradicional);
        gestor.agregarReserva(salatTradicional2);
        gestor.agregarReserva(sala3d);
        gestor.agregarReserva(sala3d2);


        Reserva[] reservas = gestor.getReservas();
        System.out.println("======RESERVAS REGISTRADA====");
        for(int i = 0 ; i <gestor.getcontador();i++){
            System.out.println("\n");
            System.out.println(reservas[i].obternerDetalles());   
        }
       
        
       
                  
    }   
    
}

        