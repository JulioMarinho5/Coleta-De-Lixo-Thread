package coleta;

import java.util.LinkedList;
import java.util.Queue;

import lixo.TipoLixo;

public class NaoReciclaveis {
	private Queue<TipoLixo> listaNaoReciclaveis = new LinkedList<>();

	public void addLixoNaoReciclavel(TipoLixo lixo) {
		listaNaoReciclaveis.add(lixo);
	}

	public void removerLixoNaoReciclavel() {
		listaNaoReciclaveis.poll();
	}

	public int qtdNaoReciclaveis() {
		return listaNaoReciclaveis.size();
	}

	public Queue<TipoLixo> verListaNaoReciclaveis() {
		return listaNaoReciclaveis;
	}

}
