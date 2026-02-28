package controller;

public class InverterController {
	
	public InverterController() {
		super();
	}
	
	public void inverterVetor(int[] vetor, int tamanho, int i) {
		if (i >= tamanho / 2) {
            return;
        } else {
        	int aux = vetor[i];
        	vetor[i] = vetor[tamanho - 1 - i];
        	vetor[tamanho - 1 - i] = aux;
        	inverterVetor(vetor, tamanho, i + 1);
        }
	}
}
