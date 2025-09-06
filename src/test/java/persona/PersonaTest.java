package persona;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.objetos2.persona.Atleta;
import ar.edu.unahur.objetos2.persona.Persona;

public class PersonaTest {

    private Persona julieta = new Persona(42);
    private Atleta ana = new Atleta(25);

    @Test
    public void potenciaJulieta(){
        assertEquals(20, julieta.potencia());
    }

    @Test
    public void inteligenciaJulieta(){
        assertEquals(8, julieta.inteligencia());
    }

    @Test
    public void noDestacadaJulieta(){
        assertFalse(julieta.esDestacada());
    }

    @Test
    public void potenciaAna(){
        assertEquals(28, ana.potencia());
    }

    @Test
    public void inteligenciaAna(){
        assertEquals(12, ana.inteligencia());
    }

    @Test
    public void noDestacadaAna(){
        assertTrue(ana.esDestacada());
    }
}
