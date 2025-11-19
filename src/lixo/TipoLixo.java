package lixo;

public enum TipoLixo {
	PAPEL(true), PLASTICO(true), VIDRO(true), ORGANICO(true), METAL(true), NAO_RECLICLAVEL(false);

	private boolean reciclavel;

	private TipoLixo(boolean reciclavel) {
		this.reciclavel = reciclavel;
	}

	public boolean isReciclavel() {
		return reciclavel;
	}

}
