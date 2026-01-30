public class Coche {
    //Un coche tiene una marca y un motor.
    // El motor tiene una potencia y puede estar encendido o apagado.
    // Diseña las clases necesarias y un programa que permita arrancar y apagar el coche.
    // El programa principal solo debe interactuar con el coche, nunca directamente con el motor.

    private String marca;
    private Motor motor;

    public Coche(String marca, int potencia) {
        this.marca = marca;
        this.motor = new Motor(potencia,false);
    }

    public String getMarca() {
        return marca;
    }

    public Motor getMotor() {
        return motor;
    }

public void encender(){
        getMarca();
     motor.arrancar();
}
public void apagar(){
        getMarca();
        motor.apagar();
    }

}