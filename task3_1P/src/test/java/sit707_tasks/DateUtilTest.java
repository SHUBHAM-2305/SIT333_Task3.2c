package sit707_tasks;

import org.junit.Assert;
import org.junit.Test;

public class DateUtilTest {

	@Test
	public void testStudentIdentity() {
		String studentId = "225142554";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Shubham Rana";
		Assert.assertNotNull("Student name is null", studentName);
	}

	/*
	 * Equivalence Classes used:
	 *
	 * Day:
	 * D1 = 1 to 28
	 * D2 = 29
	 * D3 = 30
	 * D4 = 31
	 *
	 * Month:
	 * M1 = 31-day months
	 * M2 = 30-day months
	 * M3 = February
	 *
	 * Year:
	 * Y1 = Leap year
	 * Y2 = Non-leap year
	 */

	// -----------------------------
	// D1: day between 1 and 28
	// -----------------------------

	@Test
	public void testD1M1Y1_NormalIncrementIn31DayMonth() {
		DateUtil date = new DateUtil(15, 1, 2024);
		System.out.println("Before increment: " + date);
		date.increment();
		System.out.println("After increment: " + date);

		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testD1M2Y1_NormalIncrementIn30DayMonth() {
		DateUtil date = new DateUtil(15, 4, 2024);
		date.increment();

		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(4, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testD1M3Y2_NormalIncrementInFebruaryNonLeapYear() {
		DateUtil date = new DateUtil(15, 2, 2023);
		date.increment();

		Assert.assertEquals(16, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	@Test
	public void testD1M1Y1_NormalDecrementIn31DayMonth() {
		DateUtil date = new DateUtil(15, 1, 2024);
		date.decrement();

		Assert.assertEquals(14, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	// -----------------------------
	// D2: day = 29
	// -----------------------------

	@Test
	public void testD2M3Y1_February29IncrementLeapYear() {
		DateUtil date = new DateUtil(29, 2, 2024);
		date.increment();

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(3, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testD2M3Y1_February29DecrementLeapYear() {
		DateUtil date = new DateUtil(29, 2, 2024);
		date.decrement();

		Assert.assertEquals(28, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testD2M2Y1_Day29IncrementIn30DayMonth() {
		DateUtil date = new DateUtil(29, 4, 2024);
		date.increment();

		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(4, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testD2M1Y1_Day29IncrementIn31DayMonth() {
		DateUtil date = new DateUtil(29, 1, 2024);
		date.increment();

		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	// -----------------------------
	// D3: day = 30
	// -----------------------------

	@Test
	public void testD3M2Y1_Day30IncrementIn30DayMonth() {
		DateUtil date = new DateUtil(30, 4, 2024);
		date.increment();

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(5, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testD3M1Y1_Day30IncrementIn31DayMonth() {
		DateUtil date = new DateUtil(30, 1, 2024);
		date.increment();

		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testD3M2Y1_Day30DecrementIn30DayMonth() {
		DateUtil date = new DateUtil(30, 6, 2024);
		date.decrement();

		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(6, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	// -----------------------------
	// D4: day = 31
	// -----------------------------

	@Test
	public void testD4M1Y1_Day31IncrementIn31DayMonth() {
		DateUtil date = new DateUtil(31, 1, 2024);
		date.increment();

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testD4M1Y1_Day31DecrementIn31DayMonth() {
		DateUtil date = new DateUtil(31, 3, 2024);
		date.decrement();

		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(3, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testD4M1Y1_December31IncrementToNextYear() {
		DateUtil date = new DateUtil(31, 12, 2024);
		date.increment();

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2025, date.getYear());
	}

	// -----------------------------
	// February special cases
	// -----------------------------

	@Test
	public void testFebruary28IncrementToFebruary29InLeapYear() {
		DateUtil date = new DateUtil(28, 2, 2024);
		date.increment();

		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testFebruary28IncrementToMarch1InNonLeapYear() {
		DateUtil date = new DateUtil(28, 2, 2023);
		date.increment();

		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(3, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	@Test
	public void testMarch1DecrementToFebruary29InLeapYear() {
		DateUtil date = new DateUtil(1, 3, 2024);
		date.decrement();

		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testMarch1DecrementToFebruary28InNonLeapYear() {
		DateUtil date = new DateUtil(1, 3, 2023);
		date.decrement();

		Assert.assertEquals(28, date.getDay());
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	// -----------------------------
	// Year boundary cases
	// -----------------------------

	@Test
	public void testJanuary1IncrementToJanuary2() {
		DateUtil date = new DateUtil(1, 1, 2024);
		date.increment();

		Assert.assertEquals(2, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2024, date.getYear());
	}

	@Test
	public void testJanuary1DecrementToDecember31PreviousYear() {
		DateUtil date = new DateUtil(1, 1, 2024);
		date.decrement();

		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(12, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}
}