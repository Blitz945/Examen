public class Sala3D extends Reserva {
    private double valorLentes;
   
   
   
    public Sala3D(String codigo,String nombrePelicula,double costoBase,double valorLentes){
        super(codigo, nombrePelicula, costoBase);
        this.valorLentes = valorLentes;


    }
    public double getvalorLentes(){
        return valorLentes;
    }
    public void setvalorLentes(int valorLentes){
        this.valorLentes = valorLentes;
        
    }
    @Override

    public String obternerDetalles(){
        String resultado = super.obternerDetalles();
        resultado +="  valor de los lentes: " + valorLentes;
        return resultado;
        
    }
    @Override

    public double calcularcosto(){
        return getcostoBase() + valorLentes;
    }
}
