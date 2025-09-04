public class Moto extends vehiculo {

    private String placa;

    public Moto(String modelo , String marca , String placa ){
        super(marca , modelo);
        this.placa = placa;
    }

    public void mostrarinfo(){
        super.motrarinfo();
        System.out.println("placa:" + placa);
    }
    
}
