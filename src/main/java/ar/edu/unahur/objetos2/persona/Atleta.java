package ar.edu.unahur.objetos2.persona;

import ar.edu.unahur.objetos2.planeta.Planeta;

public class Atleta extends Persona{
    private Integer masaMuscular = 4;
    private Integer cantTecnicas = 2;
    public Integer getMasaMuscular() {
        return masaMuscular;
    }
    public Integer getCantTecnicas() {
        return cantTecnicas;
    }

    public Atleta(Integer edad) {
        super(edad);
    }
    @Override
    public Integer potencia(){
        return super.potencia() + masaMuscular * cantTecnicas;
    }

    public void setMasaMuscular(Integer masaMuscular) {
        this.masaMuscular = masaMuscular;
    }
    public void setCantTecnicas(Integer cantTecnicas) {
        this.cantTecnicas = cantTecnicas;
    }
    @Override
    public boolean esDestacada(){
        return super.esDestacada() || cantTecnicas > 5;
    }

    public void entrenar(Integer cantDias){
        masaMuscular += cantDias / 5;
    }

    public void aprenderTecnica(){
        cantTecnicas += 1;
    }

    @Override
    public void ofrecerTributo(Planeta unPlaneta){
        unPlaneta.construirMurallas(2);
    }
}
