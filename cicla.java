public class cicla extends vehiculo {

    private Integer numpedales;

    public cicla (String modelo , String marca , Integer numpedales) {
        super(modelo , marca);
        this.numpedales = numpedales;
    }

 
    public void motrarinfo() {
        super.motrarinfo();
        System.out.println("numpedales:" + numpedales);
    }
    
    
}
