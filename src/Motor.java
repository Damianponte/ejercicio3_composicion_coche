public class Motor {
    //Un coche tiene una marca y un motor.
    // El motor tiene una potencia y puede estar encendido o apagado.
    // Diseña las clases necesarias y un programa que permita arrancar y apagar el coche.
    // El programa principal solo debe interactuar con el coche, nunca directamente con el motor.

    private int potencia;
    private boolean encendido;

    public Motor(int potencia, boolean encendido) {
        this.potencia = potencia;
        this.encendido = false;
    }

    public int getPotencia() {
        return potencia;
    }

    public boolean isEncendido() {
        return encendido;
    }
     public void arrancar(){
            if (encendido==false){
                encendido=true;
                System.out.println(" Tiene el motor encendido con potencia de " + potencia + " CV.");
            } else {
                System.out.println(" ya  tiene el motor encendido.");

            }
     }
    public void apagar(){
        if (encendido==true){
            encendido=false;
            System.out.println("tiene el motor apagado");
        }else{
            System.out.println("ya tiene el motor  apagado");
        }
    }

}