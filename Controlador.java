package controller;

public class Controlador {
	public Controlador() {
		super();
	}
	
	public int FuncaoMulti (int A, int B) {
		if (B > A) {
			return 0;
			
		}
		else {
			int RES = 1 + FuncaoMulti(A-B, B);
			return RES;
		}
	}
}
