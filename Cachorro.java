package ClasseAbstrata;

public class Cachorro extends Animal {
	public Cachorro(String nome, String sexo, String raca) {

		super(nome, sexo, raca);
	}

	@Override
	public void dormir() {
		System.out.println("cachorro esta dormindo");
	}

	@Override
	public void caminhar() {
		System.out.println("cachorrro esta caminhando");
	}

	@Override
	public void correr() {
		System.out.println("cachorro esta correndo");
	}

	@Override
	public void emitirSom() {
		System.out.println("cachorro esta latindo");
	}

}
