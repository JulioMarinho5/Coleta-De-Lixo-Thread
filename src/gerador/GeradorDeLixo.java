package gerador;


import java.util.concurrent.ThreadLocalRandom;

import coleta.ListaDeColeta;
import lixo.TipoLixo;

public class GeradorDeLixo implements Runnable {
	private ListaDeColeta lista;

	public GeradorDeLixo(ListaDeColeta lista) {
		this.lista = lista;
	}

	@Override
	public void run() {
		long fim = System.currentTimeMillis() + 3 * 60 * 1000;

		while (System.currentTimeMillis() < fim) {
			TipoLixo lixo = gerarTipoAleatorio();
			lista.addLixo(lixo);
			System.out.println("Lixo Gerado: " + lixo.name());
			try {
				Thread.sleep(ThreadLocalRandom.current().nextInt(3000, 5001));
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}

	}

	private TipoLixo gerarTipoAleatorio() {
		TipoLixo[] tipos = TipoLixo.values();
		return tipos[ThreadLocalRandom.current().nextInt(tipos.length)];
	}

}
