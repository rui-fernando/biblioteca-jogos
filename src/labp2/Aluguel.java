package labp2;

public class Aluguel {
	
    private Jogo jogo;
    private Cliente cliente;
    private String dataAluguel;
    private String dataDevolucao;

    public Aluguel(Jogo jogo, Cliente cliente, String dataAluguel, String dataDevolucao){
        this.jogo = jogo;
        this.cliente = cliente;
        this.dataAluguel = dataAluguel;
        this.dataDevolucao = dataDevolucao;
    }

    //Gets e Sets
    public Jogo getJogo() {
        return jogo;
    }

    public void setJogo(Jogo jogo) {
        this.jogo = jogo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getDataAluguel() {
        return dataAluguel;
    }

    public void setDataAluguel(String dataAluguel) {
        this.dataAluguel = dataAluguel;
    }

    public String getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolução(String dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }
    //Métodos
    public void registrarAluguel(Jogo jogo){
        jogo.marcarComoAlugado();
        cliente.alugarJogo(jogo);
        System.out.println("Aluguel registrado: " + jogo.getTitulo() + " - " + cliente.getNome());
    }
    public void registrarDevolucao(Jogo jogo)
    {
        jogo.marcarComoDisponivel();
        cliente.devolverJogo(jogo);
        System.out.println("Devolução registrada: " + jogo.getTitulo() + "por " + cliente.getNome());
    }
  }