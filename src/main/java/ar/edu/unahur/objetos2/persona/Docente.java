package ar.edu.unahur.objetos2.persona;

import ar.edu.unahur.objetos2.planeta.Planeta;

public class Docente extends Persona {
    public Docente(Integer edad) {
        super(edad);
    }

    private Integer cursos = 0;

    @Override
    public Integer inteligencia(){
        return super.inteligencia() + cursos*2;
    }

    @Override
    public boolean esDestacada(){
        return cursos > 3;
    }

    public Integer getCursos() {
        return cursos;
    }

    public void setCursos(Integer cursos) {
        this.cursos = cursos;
    }

    @Override
    public void ofrecerTributo(Planeta unPlaneta){
        unPlaneta.fundarMuseo();
    }

    @Override
     public Integer valor(){
        return super.valor() +5;
    }

}
