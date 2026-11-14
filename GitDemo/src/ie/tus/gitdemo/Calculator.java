package ie.tus.gitdemo;
public class Calculator {
 public int add(int a, int b) {
 return a + b;
 }
 public int subtract(int a, int b) {
 return a - b;
 }
 public int multiply(int a, int b) {
 return a * b;
 }
 //public int divide(int firstNumber, int secondNumber) {
	    //return 0;
	//}
 //public int divide(int firstNumber, int secondNumber) {
	   // return firstNumber / secondNumber;
	//}
 public int divide(int firstNumber, int secondNumber) {

	    if (secondNumber == 0) {
	        throw new IllegalArgumentException("Divisor cannot be zero");
	    }

	    return firstNumber / secondNumber;
	}
}