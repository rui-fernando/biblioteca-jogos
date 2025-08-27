package labp2;

public class Videogame extends Jogo {
	
    private String dataDeLancamento;
    private int classificacaoIndicativa;
    private String plataforma;

    public Videogame(String titulo, String genero, boolean disponibilidade, int numeroDeJogadores, String dataDeLancamento, int classificacaoIndicativa, String plataforma){
        super(titulo, genero, disponibilidade, numeroDeJogadores);
        this.dataDeLancamento = dataDeLancamento;
        this.classificacaoIndicativa = classificacaoIndicativa;
        this.plataforma = plataforma;
    }
    // Gets e Sets
    public String getDataDeLancamento() {
        return dataDeLancamento;
    }

    public void setDataDeLancamento(String dataDeLancamento) {
        this.dataDeLancamento = dataDeLancamento;
    }

    public int getClassificacaoIndicativa() {
        return classificacaoIndicativa;
    }

    public void setClassificacaoIndicativa(int classificacaoIndicativa) {
        this.classificacaoIndicativa = classificacaoIndicativa;
    }
    
    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma){
        this.plataforma = plataforma;
    }

    // Métodos específicos


    public void ativarModoOnline() {
        System.out.println("Modo online ativado.");
    }

    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Data de lançamento: " + dataDeLancamento);
        System.out.println("Classificação indicativa: " + classificacaoIndicativa);
        System.out.println("Plataforma: " + plataforma);
    }
    
}
