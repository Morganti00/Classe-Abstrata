package ClasseAbstrata;

public class Principal {

	public static void main(String[] args) {
		Carro Audi = new Carro("00000", "F1", "Vermelho", 2000);
		Audi.ligar();
		Audi.acelerar();
		Audi.virar();
		Audi.frear();

		System.out.println("------------------------------------");

		Onibus Amarelinho = new Onibus ("11111", "XB1", "Prata", 2020);
		Amarelinho.ligar();
		Amarelinho.acelerar();
		Amarelinho.virar();
		Amarelinho.frear();

	}

}
