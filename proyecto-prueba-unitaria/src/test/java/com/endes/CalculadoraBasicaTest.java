package com.endes;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculadoraBasicaTest {

	@BeforeAll
	static void setUpBeforeClass() throws Exception {
	}

	@AfterAll
	static void tearDownAfterClass() throws Exception {
	}

	@BeforeEach
	void setUp() throws Exception {
	}

	@AfterEach
	void tearDown() throws Exception {
	}

	
	
		@Test
		@DisplayName("Prueba unitaria de la suma")
		void testSuma() {
			int resultadoEsperado = 9;
			int resultado = CalculadoraBasica.sumar(6, 3);
			
			assertEquals(resultadoEsperado, resultado, "La suma no es correcta");
		}
		@Test
		@DisplayName("Pruea de la resta")
		void testResta() {
			int resultadoEsperado = 3;
			int resultado = CalculadoraBasica.restar(9, 6);
			
			assertEquals(resultadoEsperado, resultado, "La resta no es correcta");
		}
		
		@Test
		@DisplayName("Prueba de la multiplicación")
		void testMultiplicacion() {
			int resultadoEsperado = 15;
			int resultado = CalculadoraBasica.multiplicar(3, 5);
			assertEquals(resultadoEsperado, resultado, "La multiplicación no es correcta");
		}
		
		
	

}
