package coleta;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

import lixo.TipoLixo;

public class ListaDeColeta {
	private Queue<TipoLixo> listaDeColetaGeral = new ConcurrentLinkedQueue<>();

	public void addLixo(TipoLixo lixo) {
		listaDeColetaGeral.add(lixo);
	}

	public TipoLixo removerLixo() {
		return listaDeColetaGeral.poll();
	}

	public Queue<TipoLixo> getLixo() {
		return listaDeColetaGeral;
	}

}
