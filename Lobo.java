package ClasseAbstrata;

public class Lobo extends Animal {
	public Lobo(String nome, String sexo, String raca) {

		super(nome, sexo, raca);
	}
	
	public void nome() {
		System.out.println("Marquinhos");
	}

	@Override
	public void dormir() {
		System.out.println("lobo esta dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("Lobo esta caminhando");
	}

	@Override
	public void correr() {
		System.out.println("Lobo esta correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("Lobo esta uivando");
	}
}
