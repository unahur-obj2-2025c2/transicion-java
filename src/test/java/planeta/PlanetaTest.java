package planeta;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ar.edu.unahur.objetos2.persona.Atleta;
import ar.edu.unahur.objetos2.persona.Docente;
import ar.edu.unahur.objetos2.persona.Persona;
import ar.edu.unahur.objetos2.planeta.Planeta;

public class PlanetaTest {
    private Persona julieta = new Persona(42);
    private Atleta ana = new Atleta(25);
    private Atleta rosa = new Atleta(45);
    private Atleta perla = new Atleta(28);
    private Docente monica = new Docente(45);
    private Docente luisa = new Docente(35);
    private List<Persona> habitantes = List.of(julieta,ana,rosa,perla,monica,luisa);
    private Planeta triton = new Planeta(habitantes);
    @BeforeEach
    public void inicio(){
        rosa.setCantTecnicas(8);
        perla.setCantTecnicas(4);
        perla.setMasaMuscular(6);
        monica.setCursos(6);
        luisa.setCursos(1);
    }

    @Test
    public void conformacionDelegacionDiplomatica(){
        assertEquals(List.of(ana,rosa,monica), triton.delegacionDiplomatica());
    }

     @Test
    public void cvalorDeDefensa(){
        assertEquals(2, triton.valorInicial());
    }

     @Test
    public void noEsCulto(){
        assertFalse( triton.esCulto());
    }

    @Test
    public void potenciaReal(){
        assertEquals(184, triton.potenciaReal());
    }

    @Test
    public void perlaEntrenaYAprende(){
        perla.entrenar(15);
        perla.aprenderTecnica();
        assertEquals(65, perla.potencia());
        assertFalse(perla.esDestacada());
    }
}
