package labp2;

public class Cartas extends Jogo {
	
    private int quantidadeDeCartas;

    public Cartas(String titulo, String genero, boolean disponibilidade, int numeroDeJogadores, int quantidadeDeCartas){
        super(titulo, genero, disponibilidade, numeroDeJogadores);
        this.quantidadeDeCartas = quantidadeDeCartas;
    }

    // Gets e Sets
    public int getQuantidadeDeCartas() {
        return quantidadeDeCartas;
    }

    public void setQuantidadeDeCartas(int quantidadeDeCartas) {
        this.quantidadeDeCartas = quantidadeDeCartas;
    }

    // Métodos específicos
    public void comprarCarta() {
        quantidadeDeCartas++;
        System.out.println("Total de cartas compradas: " + quantidadeDeCartas);
    }

    public void embaralhar() {
        System.out.println("Cartas embaralhadas!");
    }
}
