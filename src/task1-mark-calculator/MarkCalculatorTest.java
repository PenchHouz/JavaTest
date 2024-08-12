import static org.junit.Assert.*;

import java.util.Arrays;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameter;
import org.junit.runners.Parameterized.Parameters;

@RunWith(Parameterized.class)
public class MarkCalculatorTest {
	/**
	 * Return a list of parameters which are different implementation of 
	 * interface {@linkplain MarkCalculator}. 
	 * Do NOT Modify this part
	*/
	@Parameters
    public static Iterable<? extends Object> getImplementations() {
		return Arrays.asList(
			new MarkCalculator0(),
			new MarkCalculator1(),
			new MarkCalculator2(),
			new MarkCalculator3(),
			new MarkCalculator4(),
			new MarkCalculator5(),
			new MarkCalculator6(),
			new MarkCalculator7(),
			new MarkCalculator8(),
			new MarkCalculator9(),
			new MarkCalculator10(),
			new MarkCalculator11(),
			new MarkCalculator12(),
			new MarkCalculator13()
        );
    }

	@Parameter
	public MarkCalculator calculator;

	/*
	 * Hint: Many students get stuck in this lab. Ensure you create out-of-bounds,
	 * 	tests which expect an exception. Furthermore, note that if the first,
	 * 	statement in such a test results in an exception, then later statements
	 * 	will not be executed.
	 */
	// ########## YOUR CODE STARTS HERE ##########
	
	/* EXAMPLE Test case 1 */
	@Test(timeout = 1000, expected = ComponentOutOfRangeException.class)
	public void testException() throws ComponentOutOfRangeException {
		this.calculator.calculateMark(-1, 0, 0, 0, true, false);
		//this.calculator.calculateMark(11, 0, 0, 0, true, false);
		//this.calculator.calculateMark(0, -1, 0, 0, true, false);
		//this.calculator.calculateMark(0, 11, 0, 0, true, false);
		//this.calculator.calculateMark(0, 0, 11, 0, true, false);
		//this.calculator.calculateMark(0, 0, -1, 0, true, false);
		//this.calculator.calculateMark(0, 0, 0, -1, true, false);
		//this.calculator.calculateMark(0, 0, 0, 101, true, false);


	}
	@Test(timeout = 1000, expected = ComponentOutOfRangeException.class)
	public void testException1() throws ComponentOutOfRangeException {
		this.calculator.calculateMark(0, -2, 3, 0, false, false);
	}

		/* EXAMPLE Test case 2 */
	@Test(timeout = 1000)
	public void testGradeN() throws ComponentOutOfRangeException {
		assertEquals(new MarkGrade(0, Grade.N), this.calculator.calculateMark(0, 0, 0, 0, true, false));
		//Test :  if a student does not attend the final exam, they receive the grade NCN and their final mark is null
		assertNull(this.calculator.calculateMark(0, 0, 0, 0, false, false).mark);
		assertEquals(this.calculator.calculateMark(0, 0, 0, 0, false, false), new MarkGrade(null, Grade.NCN));
		//Test : If all assessment items are redeemable on the final exam, the returned mark and grade will be the greater of the calculated overall grade, or the grade resulting from just the final exam.
		assertEquals(this.calculator.calculateMark(0,0,0,80,true,true),new MarkGrade(80,Grade.HD));
		assertEquals(this.calculator.calculateMark(10,10,10,40,true,true),new MarkGrade(64,Grade.C));
		//Simple Test round
		assertEquals(this.calculator.calculateMark(10,10,10,65,true,true),new MarkGrade(79,Grade.D));
		assertEquals(this.calculator.calculateMark(10,10,10,66,true,true),new MarkGrade(80,Grade.HD));
		assertEquals(this.calculator.calculateMark(10,10,9,65,true,true),new MarkGrade(78,Grade.D));
		//Multiple test of float
		assertEquals(this.calculator.calculateMark(10,9,9,71,true,true),new MarkGrade(80,Grade.HD));
		assertEquals(this.calculator.calculateMark(10,10,10,100,true,true),new MarkGrade(100,Grade.HD));
		assertEquals(this.calculator.calculateMark(0,0,0,0,true,true),new MarkGrade(0,Grade.N));

		MarkGrade state= this.calculator.calculateMark(10,9,9,71,true,true);
		state.mark=20;
		assertEquals(state,new MarkGrade(20,Grade.HD));








	}

	//TODO: write other test cases

	// ########## YOUR CODE ENDS HERE ##########
}
