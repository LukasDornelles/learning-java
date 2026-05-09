package alura.screenmatch.models;

public class Serie extends Titulo{
	private int temporadas;
    private int episodiosPorTemp;
    private boolean ativa;
    private int minutosPorEpisodio;
    
    public int getTemporadas() {
        return temporadas;
    }
    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }
    public int getEpisodiosPorTemp() {
        return episodiosPorTemp;
    }
    public void setEpisodiosPorTemp(int episodiosPorTemp) {
        this.episodiosPorTemp = episodiosPorTemp;
    }
    public boolean isAtiva() {
        return ativa;
    }
    public void setAtiva(boolean ativa) {
        this.ativa = ativa;
    }
    public int getMinutosPorEpisodio() {
        return minutosPorEpisodio;
    }
    public void setMinutosPorEpisodio(int minutosPorEpisodio) {
        this.minutosPorEpisodio = minutosPorEpisodio;
    }

    @Override // "super.metodo - 'tem esse metodo na classe mae, e aqui eu voyu azer diferente'"
    public int getDuracaoEmMinutos(){
        return temporadas * episodiosPorTemp * minutosPorEpisodio;
    }

    
}
