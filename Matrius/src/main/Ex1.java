package main;

import java.util.Scanner;

public class Ex1 {
	public static void leerMatriz(int matriz[][]) {
		int n=0;
		Scanner pregunta= new Scanner(System.in);
		for(int i=0; i<3; i++) {
			for(int j=0; j<4; j++) {
				n=pregunta.nextInt();
				matriz[i][j]=n;
			}
		}
	}
	
	public static void mostrarMatriz(int matriz[][]) {
		for(int i=0; i<3; i++) {
			for(int j=0; j<4; j++) {
				System.out.print(matriz[i][j]+" ");
			}
			System.out.println();
		}
	}
	
	public static int contarPares(int matriz[][]) {
		int pares=0;
		for(int i=0; i<3; i++) {
			for(int j=0; j<4; j++) {
				
				if(matriz[i][j]%2==0) {
					pares++;
				}
			}
		}
		return pares;
	}
	public static void main (String[] args) {
		
		
		int n=0,pares=0;
		int matriz[][];
		matriz=new int[3][4];
		System.out.println("Introduce valores para una matriza 3x4");
		
		leerMatriz(matriz);
		
		mostrarMatriz(matriz);
		
		System.out.println("En la matriz hay: "+contarPares(matriz)+" pares");

		
		 
	}
}
