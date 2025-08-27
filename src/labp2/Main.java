package labp2;

import java.util.ArrayList;

public class Main {
	public static void main(String[] args) {
		
		//criando biblioteca de jogos
		BibliotecaDeJogos biblioteca = new BibliotecaDeJogos("PlayGames", "Rua das Palmeiras, 1098");
		
		//criando clientes
		Cliente cliente1 = new Cliente("Hygor","0.000.158", "hygor@gmail.com", "(83) 98881-1478");
		Cliente cliente2 = new Cliente("Carol", "1.0001.160", "carol@gmail.com", "(81) 97123-1235");
		Cliente cliente3 = new Cliente("Paulo", "0.002.174", "paulo@gmail.com", "(83) 92365-1111");
		
		//adicionando clientes na biblioteca
		biblioteca.registrarCliente(cliente1);
		biblioteca.registrarCliente(cliente2);
		biblioteca.registrarCliente(cliente3);
		
		System.out.println();
		
		//criando jogos
	    Jogo jogo1 = new Videogame("The Witcher 3", "Ação", true, 1, "05/18/2015", 18, "Console e PC");
	    Jogo jogo2 = new Tabuleiro("Xadrez", "Estratégia", true, 2, 64, 32);
	    Jogo jogo3 = new Videogame("Super Mario", "Aventura", true, 1, "09/13/1985", 3, "Super Nintendo");
	    Jogo jogo4 = new Cartas("Poker", "Cartas", true, 4, 52);
		
	    //adicionando jogos na biblioteca
        biblioteca.adicionarJogo(jogo1);
        biblioteca.adicionarJogo(jogo2);
        biblioteca.adicionarJogo(jogo3);
        biblioteca.adicionarJogo(jogo4);
        
        System.out.println();
        
        biblioteca.listarJogosDisponiveis();

        System.out.println();
        
        cliente1.alugarJogo(jogo1); //alugou The Witcher 3
        cliente1.alugarJogo(jogo2); //alugou Xadrez
        
        System.out.println();
        
        cliente1.listarJogosAlugados();
        cliente1.devolverJogo(jogo1);
        
        System.out.println();
        
        biblioteca.listarJogosDisponiveis();
        
        System.out.println();
        
        cliente2.alugarJogo(jogo4);
        
        System.out.println();
        
        Jogo jogoEncontrado = biblioteca.procurarJogoPorTitulo("The Witcher 3");
        if (jogoEncontrado != null){
          jogoEncontrado.exibirInformacoes();
        }
        else{
          System.out.println("Jogo não encontrado.");
        }
        
        System.out.println();
        
        biblioteca.removerJogo(jogo3);
        
        System.out.println();
        
        biblioteca.listarJogosDisponiveis();
		
	}
}
