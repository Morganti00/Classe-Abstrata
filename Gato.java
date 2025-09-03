package ClasseAbstrata;

public class Gato extends Animal {
	public Gato(String nome, String sexo, String raca) {

		super(nome, sexo, raca);
	}

	@Override
	public void dormir() {
		System.out.println("gato esta dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("gato esta caminhando");
	}

	@Override
	public void correr() {
		System.out.println("gato esta correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("gato esta miando");
	}

}
