package labp2;

public class Tabuleiro extends Jogo {
	
    private int quantidadeDeCasas;
    private int quantidadeDePecas;
    private int posicaoDaPeca;
 
    public Tabuleiro(String titulo, String genero, boolean disponibilidade, int numeroDeJogadores, int quantidadeDeCasas, int quantidadeDePecas){
        super(titulo, genero, disponibilidade, numeroDeJogadores);
        this.quantidadeDeCasas = quantidadeDeCasas;
        this.quantidadeDePecas = quantidadeDePecas;
    }

    // Gets e Sets
    public int getQuantidadeDeCasas() {
        return quantidadeDeCasas;
    }

    public void setQuantidadeDeCasas(int quantidadeDeCasas) {
        this.quantidadeDeCasas = quantidadeDeCasas;
    }

    public int getQuantidadeDePecas() {
        return quantidadeDePecas;
    }

    public void setQuantidadeDePecas(int quantidadeDePecas) {
        this.quantidadeDePecas = quantidadeDePecas;
    }
    
    public void setPosicaoDaPeca(int posicaoDaPeca){
        this.posicaoDaPeca = posicaoDaPeca;
    }
    // Métodos específicos
    public void reiniciarTabuleiro() {
        posicaoDaPeca = 0;
        System.out.println("Tabuleiro reiniciado!");
    }

    // public void atualizarOcupacao() {
    //     // Implementação do método atualizarOcupacao
    // }

    public void moverPeca() {
        posicaoDaPeca++;
        System.out.println("A peça foi movida para a posição " + posicaoDaPeca);
    }

    public void exibirInformacoes(){
        super.exibirInformacoes();
        System.out.println("Quantidade de casas: " + quantidadeDeCasas);
        System.out.println("Quantidade de peças: " + quantidadeDePecas);
    }
}
