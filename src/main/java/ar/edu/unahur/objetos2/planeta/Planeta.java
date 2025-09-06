package ar.edu.unahur.objetos2.planeta;

import java.util.List;

import ar.edu.unahur.objetos2.persona.Persona;

public class Planeta {
    private List<Persona> habitantes;
    private Integer cantMuseos;
    private Integer longitud;

    public Planeta(List<Persona> habitantes) {
        this.habitantes = habitantes;
        this.cantMuseos = 0;
    }

    public List<Persona>  delegacionDiplomatica(){
        return habitantes.stream().filter(h -> h.esDestacada()).toList();
        // return habitantes.stream().filter(Persona :: esDestacada).toList();
    }

    public void construirMurallas(Integer valor){
        longitud += valor;
    }
    public void fundarMuseo(){
        cantMuseos += 1;
    }

    public Integer potenciaAparente(){
        Integer potenciaMaxima = habitantes.stream().mapToInt(h -> h.potencia()).max().orElse(0);
        return potenciaMaxima * habitantes.size();
    }

    public boolean necesitaReforzar(){
        return this.potenciaAparente() >= this.potenciaReal()*2;
    }
    public Integer valorInicial(){
        return this.personasConPotenciaMayorA(30).size();
    }

    public List<Persona> personasConPotenciaMayorA(Integer potencia){
        return habitantes.stream().filter(h -> h.potencia() >= potencia).toList();
    }

    public boolean esCulto(){
        return cantMuseos >= 2 && habitantes.stream().allMatch(h -> h.inteligencia() >= 10);
    }

    public Integer potenciaReal() {
        // [pepe,juan,carla]
        // [1,    5,    23]
        return habitantes.stream().mapToInt(h -> h.potencia()).sum();
    }

    public void recibirTributo(){
        habitantes.forEach(h -> h.ofrecerTributo(this));
    }

    public List<Persona> habitantesValiosos(){
        return habitantes.stream().filter(h -> h.valor() >= 40).toList();
    }

    public void apaciguarOtroPlaneta(Planeta unPlaneta){
        this.habitantesValiosos().forEach(h -> h.ofrecerTributo(unPlaneta));
    }

    
}
