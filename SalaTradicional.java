public class SalaTradicional extends Reserva {

    private int duracionMin;

    public SalaTradicional (String codigo,String nombrePelicula,double costoBase,int duracionMin){
        super(codigo,nombrePelicula,costoBase);
        this.duracionMin = duracionMin;

    }
    public int getduracionMin(){
        return duracionMin;
    }
    public void setduracionMin(int duracionMin){
        this.duracionMin = duracionMin;

    }
    @Override
    public String obternerDetalles(){
        String resultado = super.obternerDetalles();
        resultado +=" Duracion de la pelicula: " + duracionMin;
        return resultado;


    }
    @Override
    public double calcularcosto(){
        return getcostoBase();



    }
}
    

