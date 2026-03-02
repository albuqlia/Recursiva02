package view;

import javax.swing.JOptionPane;

import controller.Controlador;

public class Principal {
	public static void main (String [] args) {
		Controlador C = new Controlador();
		int A = Integer.parseInt(JOptionPane.showInputDialog("INFORME O DIVIDENDO:"));
		int B = Integer.parseInt(JOptionPane.showInputDialog("INFORME O DIVISOR:"));
		int RES = C.FuncaoMulti(A, B);
		System.out.println(A + " / " + B + " = " + RES);
	}
}
