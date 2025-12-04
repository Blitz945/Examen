

public class Reserva {
    private String codigo;
    private String nombrePelicula;
    private double costoBase;

    public Reserva (String codigo,String nombrePelicula,double costoBase){
        this.codigo = codigo;
        this. nombrePelicula = nombrePelicula;
        this.costoBase = costoBase;

    }
    
    public String getcodigo(){
        return codigo;
    }
    public String getnombrePelicula(){
        return nombrePelicula;
    }
    public void setnombrePelicula(String nombrePelicula){
        this.nombrePelicula = nombrePelicula;
    }
    public double getcostoBase(){
        return costoBase;
    }
    public void setcostoBase(double costoBase){
        this.costoBase = costoBase;
    }
    public String obternerDetalles(){
        return" Codigo "+ codigo +" Pelicula: "+ nombrePelicula +" Costo Base: "+ costoBase;
    }
    
    public double calcularcosto(){
        return 0;
    }
}   

