package main;

import coleta.ColetorDeLixo;
import coleta.ListaDeColeta;
import gerador.GeradorDeLixo;

public class SimuladorLixoApp {

	public static void main(String[] args) {
		ListaDeColeta l = new ListaDeColeta();
		Thread geradorLixo = new Thread(new GeradorDeLixo(l));
		geradorLixo.start();
		Thread coletorGeral = new Thread(new ColetorDeLixo(l));
		coletorGeral.start();
		try {
			Thread.sleep(1000 * 300);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		coletorGeral.interrupt();

	}

}
