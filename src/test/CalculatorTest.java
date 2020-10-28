
package test;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CalculatorTest
{
    private Calculator testSubject;
    
    @Before
    public void setUp() throws Exception
    {
	this.testSubject = new Calculator();
    }
    
    @After
    public void tearDown() throws Exception
    {
	testSubject = null;
    }
    
    @Test
    public void testAdd()
    {
	assertEquals("Adding", 32, testSubject.add(12, 20));
    }
}
