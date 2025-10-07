package day19aug;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CalTesting {

	@Test
	void test() {
		 Calculator calc = new Calculator();
	        int res = calc.add(20, 30);
	        int res1 = calc.div(10, 5);
	        int res2 = calc.mul(2, 3);
	        int res3 = calc.sub(30, 20);

	        assertEquals(50, res );
	        assertEquals(2, res1 );
	        assertEquals(6, res2 );
	        assertEquals(10, res3 );
	        
	}

}
