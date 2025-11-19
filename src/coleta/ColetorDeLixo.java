package coleta;

import java.util.concurrent.ThreadLocalRandom;

import lixo.TipoLixo;

public class ColetorDeLixo implements Runnable {
	private ListaDeColeta lista;
	private Reciclaveis lixosReciclaveis = new Reciclaveis();
	private NaoReciclaveis lixosNaoReciclaveis = new NaoReciclaveis();

	public ColetorDeLixo(ListaDeColeta lista) {
		this.lista = lista;
	}

	@Override
	public void run() {
		while (!Thread.currentThread().isInterrupted()) {
			TipoLixo lixo = lista.removerLixo();
			if (lixo != null) {
				if (lixo.isReciclavel()) {
					lixosReciclaveis.addLixoReciclavel(lixo);
					System.out.println(lixo.name() + " coletado e enviado aos recicláveis!");
				} else {
					lixosNaoReciclaveis.addLixoNaoReciclavel(lixo);
					System.out.println(lixo.name() + " coletado e enviado aos não-recicláveis!");
				}
			}
			try {
				Thread.sleep(ThreadLocalRandom.current().nextInt(4000, 6001));
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		System.out.println("Coleta de lixo finalizada!");

	}

}
