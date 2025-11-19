package coleta;

import java.util.LinkedList;
import java.util.Queue;

import lixo.TipoLixo;

public class Reciclaveis {
	private Queue<TipoLixo> listaReciclaveis = new LinkedList<>();

	public void addLixoReciclavel(TipoLixo lixo) {
		listaReciclaveis.add(lixo);
	}

	public void removerLixoReciclavel() {
		listaReciclaveis.poll();
	}

	public int qtdReciclaveis() {
		return listaReciclaveis.size();
	}

	public Queue<TipoLixo> verListaReciclaveis() {
		return listaReciclaveis;
	}

}
