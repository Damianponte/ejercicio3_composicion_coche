public class Main {
    public static void main(String[] args) {
        Coche vehiculo=new Coche("Mercedes",125);
        System.out.println("el vehiculo con la marca " + vehiculo.getMarca() + " : ");
        vehiculo.encender();
        System.out.println("el vehiculo con la marca " + vehiculo.getMarca() + " : ");
        vehiculo.apagar();
        System.out.println("el vehiculo con la marca " + vehiculo.getMarca() + " : ");
        vehiculo.apagar();

    }

}
