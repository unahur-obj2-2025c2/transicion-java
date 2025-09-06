package ar.edu.unahur.objetos2.persona;

import ar.edu.unahur.objetos2.planeta.Planeta;

public class Persona {
    private Integer edad;
    public final Integer POTENCIA2 = 20; //Segunda opcion 

    public Persona(Integer edad) {
        this.edad = edad;
    }

    public Integer getEdad() {
        return edad;
    }

    private void setEdad(Integer edad) {
        this.edad = edad;
    }

    public void cumplirAnios(){
        this.setEdad(this.getEdad() + 1);
    }

    public Integer inteligencia(){
        return edad >= 20 && edad <= 40 ? 12 : 8;
    }

    public Integer potencia(){
        return 20;
    }

    public boolean esDestacada(){
        return edad.equals(25) || edad.equals(35);
        // return edad == 25 || edad == 35;
    }

    public boolean esDestacada2(){
        return !(edad != 35 && edad != 25);
    }

    public void ofrecerTributo(Planeta unPlaneta){}

    public Integer valor(){
        return this.potencia() + this.inteligencia();
    }
}
