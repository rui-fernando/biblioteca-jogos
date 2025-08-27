package labp2;

public class Jogo {
	
    private String titulo;
    private String genero;
    private boolean disponibilidade;
    private int numeroDeJogadores;

    public Jogo(String titulo, String genero, boolean disponibilidade, int numeroDeJogadores) {
        this.titulo = titulo;
        this.genero = genero;
        this.disponibilidade = disponibilidade;
        this.numeroDeJogadores = numeroDeJogadores;
    }

    // Gets e Sets
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public boolean getDisponibilidade() {
        return disponibilidade;
    }

    public void setDisponibilidade(boolean disponibilidade) {
        this.disponibilidade = disponibilidade;
    }

    public int getNumeroDeJogadores() {
        return numeroDeJogadores;
    }

    public void setNumeroDeJogadores(int numeroDeJogadores) {
        this.numeroDeJogadores = numeroDeJogadores;
    }

    // Métodos
    public void marcarComoAlugado() {
        disponibilidade = false;
    }

    public void marcarComoDisponivel() {
        disponibilidade = true;
    }

    public void exibirInformacoes(){
        System.out.println("Título: " + titulo);
        System.out.println("Gênero: " + genero);
        System.out.println("Disponibilidade: " + (disponibilidade ? "Sim" : "Não"));
        System.out.println("Número de Jogadores: " + numeroDeJogadores);
    }
}

