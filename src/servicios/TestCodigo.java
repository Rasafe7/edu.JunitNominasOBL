package servicios;

import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestCodigo {
	

	    private CodigoProbar gestor;

	    @BeforeEach
	    void setUp() {
	        gestor = new CodigoProbar();
	    }
	    //Compruebo que la retencion funcione con un salario limpio
	    @Test
	    void salarioSinAntiguedadNiExtras() {
	        double resultado = gestor.calcularSalarioNeto(1500, 0, 0);
	        assertEquals(1350, resultado, 0.00);
	    }
	    //Probamos con antiguedad
	    @Test
	    void salarioConAntiguedad() {
	        double resultado = gestor.calcularSalarioNeto(1500, 2, 0);
	        assertEquals(1440, resultado, 0.00);
	    }
	    //Pruebo que la paga de horas extras funcione usando salario limpio
	    @Test
	    void salarioConHorasExtraMenoresA10() {
	        double resultado = gestor.calcularSalarioNeto(1500, 0, 5);
	        assertEquals(1485, resultado, 0.00);
	    }
	    //Pruebo el caso de mas de 10 horas extras trabajadas
	    @Test
	    void salarioConMasDe10HorasExtra() {
	        double resultado = gestor.calcularSalarioNeto(1500, 0, 15);
	        assertEquals(1620, resultado, 0.00);
	    }
	    //Pruebo con un sueldo igual a 2000€ para el 15% de retencion (usando los 2 años)
	    @Test
	    void salarioConRetencion15PorCiento() {
	        double resultado = gestor.calcularSalarioNeto(1900, 2, 0);
	        assertEquals(1700, resultado, 0.00);
	    }
	    //Se comprueba la retencion de 10% en un sueldo menos a 2000€
	    @Test
	    void salarioConRetencion10PorCiento() {
	        double resultado = gestor.calcularSalarioNeto(1900, 1, 0);
	        assertEquals(1755, resultado, 0.00);
	    }
	    
	}
	


