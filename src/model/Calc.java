package model;

import java.util.ArrayList;
import java.util.List;

public class Calc {
	//Generics
	private List<String> lastOperations;
	
	public Calc(){
		lastOperations = new ArrayList<String>();
	}
	
	public double sum(double n1, double n2) {
		double sum = n1 + n2;
		saveOperations(n1, "+", n2, sum);
		return sum;
	}
	public double sub(double n1, double n2) {
		double sub = n1 - n2;
		saveOperations(n1, "-", n2, sub);
		return sub;
	}
	public double mult(double n1, double n2) {
		double mult = n1 * n2;
		saveOperations(n1, "*", n2, mult);
		return mult;
	}
	public double div(double n1, double n2) {
		if (n1 <= 0)
				throw new IllegalArgumentException("numerador invalido");

		if (n2 <= 0)
				throw new IllegalArgumentException("denominador invalido");
		
		double div = n1 / n2;
		saveOperations(n1, "/", n2, div);
		return div;
	}
	public double res(double n1, double n2) {
		if (n1 <= 0)
				throw new IllegalArgumentException("numerador invalido");

		if (n2 <= 0)
				throw new IllegalArgumentException("denominador invalido");
		
		double res = n1 % n2;
		saveOperations(n1, "MOD", n2, res);
		return res;
	}
	public int fac(int n1) {
		for (int i = n1; i > 0; i--) {
			n1 *= i;
		}
		return n1;
	}
	public String bin(int n1) {
		String bin = "";
		while(n1>0) {
			bin = (n1%2) + bin;
			n1 /= 2;
		}
		return bin;
	}
	public String hex(int n1) {
		char[] mem = "0123456789ABCDEF".toCharArray();
		String hex = "";
		while (n1 > 0) {
			int reminder = n1 % 16;
			hex = mem[reminder] + hex;
			n1 /= 16;
		}
		return hex;
	}
	public double sumPercentual(double n1, double n2) {
		double sum = n1 + n2 / 100;
		saveOperations(n1, "+", n2/100, sum);
		return sum;
	}
	public double subPercentual(double n1, double n2) {
		double sub = n1 - n2 / 100;
		saveOperations(n1, "-", n2/100, sub);
		return sub;
	}
	public double percentual(double n1, double n2) {
		double percent = n1 * (n2 / 100);
		saveOperations(n1, "*", n2/100, percent);
		return percent;
	}
	
	public List<String> getLastOperation(){
		List<String> copyLastOperations = new ArrayList<>();
		for (String operations : lastOperations){
			copyLastOperations.add(operations);
		}
		
		return copyLastOperations;
	}
	

	private void saveOperations(double n1, String operation, double n2, double result) {
		String operationStr = String.format("%.2f %s %.2f = %.2f", n1, operation, n2, result);
		lastOperations.add(operationStr);
	}
}
