package pom.aditya.cse_junit1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class cseaddTest {
	cseadd c= new cseadd();
	@Test
     void test() {
		int result=c.add(2, 3);
		assertEquals(5,result);
		
      
	}

}
