package ParallelExecution;

import org.testng.annotations.Test;

public class TestClass2 {

	public class TestClass1 {
		
		@Test
		public void test11() {
			
			System.out.println(Thread.currentThread().getId());
		}
		
		@Test
		public void test12() {
			
			System.out.println(Thread.currentThread().getId());
		}
		@Test
		public void test13() {
			
			System.out.println(Thread.currentThread().getId());
		}
		
		@Test
		public void test14() {
			
			System.out.println(Thread.currentThread().getId());
		}
		@Test
		public void test15() {
			
			System.out.println(Thread.currentThread().getId());
		}

		
		
		@Test
		public void test16() {
			
			System.out.println(Thread.currentThread().getId());
		}
		@Test
		public void test17() {
			
			System.out.println(Thread.currentThread().getId());
		}

	}
}
