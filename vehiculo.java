public class vehiculo {

    public String marca;
    public String modelo;

    public vehiculo(String marca , String modelo){
        this.marca = marca;
        this.modelo = modelo;

    }

    public void motrarinfo(){
        System.out.println("marca:" + marca);
        System.out.println("modelo:" + modelo);

    }
    
}
