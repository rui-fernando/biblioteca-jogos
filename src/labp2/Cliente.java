package labp2;

import java.util.ArrayList;

public class Cliente {
	
    private String nome;
    private String id;
    private String email;
    private String telefone;
    private ArrayList<Jogo> jogosAlugados;
    
    public Cliente(String nome, String id, String email, String telefone){
        this.nome = nome;
        this.id = id;
        this.email = email;
        this.telefone = telefone;
        this.jogosAlugados = new ArrayList<>();
    }

    // Gets e Sets
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public ArrayList<Jogo> getJogosAlugados() {
        return jogosAlugados;
    }

    public void setJogosAlugados(ArrayList<Jogo> jogosAlugados) {
        this.jogosAlugados = jogosAlugados;
    }

    // Métodos
    public void alugarJogo(Jogo jogo) {
        if (jogo.getDisponibilidade()){
            jogosAlugados.add(jogo);
            jogo.marcarComoAlugado();
            System.out.println("Jogo alugado: " + jogo.getTitulo());
        } 
        else{
            System.out.println("Jogo indisponível para aluguel.");
        }
        
    }

    public void devolverJogo(Jogo jogo) {
        if (jogosAlugados.contains(jogo)){
            jogosAlugados.remove(jogo);
            jogo.marcarComoDisponivel();
            System.out.println("Jogo devolvido: " + jogo.getTitulo());
        }
        else{
            System.out.println("Jogo não alugado.");
        }
    }

    public void listarJogosAlugados() {
        if (jogosAlugados.isEmpty()){
            System.out.println("Nenhum jogo alugado.");
        }
        else{
            System.out.println("Jogos alugados:");
            for (Jogo jogo : jogosAlugados){
                System.out.println("- " + jogo.getTitulo());
            }
        }
    }
}
