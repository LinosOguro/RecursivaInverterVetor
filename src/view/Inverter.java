package view;

import controller.InverterController;
import java.util.Scanner;
import java.util.Arrays;

public class Inverter {

	public static void main(String[] args) {
		InverterController ic = new InverterController();
		Scanner ler = new Scanner(System.in);
		
//		int[] vetor = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		
		System.out.println("Insira o tamanho do vetor");
		int tamanho = ler.nextInt();
		
		int[] vetor = new int[tamanho];
		
		for(int i = 0; i < tamanho; i++) {
			System.out.println("Insira o valor da posição n# " + (i + 1));
			vetor[i] = ler.nextInt();
		}
		
		System.out.println("Vetor antes: " + Arrays.toString(vetor));
		ic.inverterVetor(vetor, vetor.length, 0);
		System.out.println("Vetor depois: " + Arrays.toString(vetor));
		
		ler.close();
	}
}
