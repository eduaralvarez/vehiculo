public class Main {
    public static void main(String[] args){
        vehiculo vehiculo1 = new vehiculo("nissan" , "1960");

        Moto moto1 = new Moto("2016" , "yz" ,  "cos 93e");

        cicla cicla1 = new cicla("2000" , "piga" ,2);

    System.out.println("===informacion vehiculo====");
     vehiculo1.motrarinfo();

     System.out.println("===informacion moto===");
     moto1.mostrarinfo();

     System.out.println("===informacion cicla===");
     cicla1.motrarinfo();
}
    }

    
