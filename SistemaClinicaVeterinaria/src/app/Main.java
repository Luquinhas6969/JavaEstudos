package app;

import model.AuxiliarVeterinario;
import model.Veterinario;
import model.VeterinarioEspecialista;

public class Main {

	public static void main(String[] args) {
		
		Veterinario vet = new Veterinario("ZE", "Castração", 20, "Cardiologista");
		VeterinarioEspecialista vetEsp = new VeterinarioEspecialista("Joao", "Parto", 10, "Cardiologista");
		AuxiliarVeterinario auxVet = new AuxiliarVeterinario("enzo", "Vacinação", 5);
		
		vet.calcularValorAtendimento(2);
		vetEsp.calcularValorAtendimento(2);
		auxVet.calcularValorAtendimento(2);
		
		
		vet.exibirDados();
		vetEsp.exibirDados();
		auxVet.exibirDados();
	}
}
