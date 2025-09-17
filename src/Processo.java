public class Processo {
    private int id;
    private String nome;
    private int prioridade; // 1=Alta, 2=Média, 3=Baixa
    private int ciclosNecessarios;
    private String recursoNecessario;
    private boolean bloqueadoAntes = false; // usado para controlar primeiro bloqueio

    public Processo(int id, String nome, int prioridade, int ciclosNecessarios, String recursoNecessario) {
        this.id = id;
        this.nome = nome;
        this.prioridade = prioridade;
        this.ciclosNecessarios = ciclosNecessarios;
        this.recursoNecessario = recursoNecessario;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getPrioridade() { return prioridade; }
    public int getCiclosNecessarios() { return ciclosNecessarios; }
    public String getRecursoNecessario() { return recursoNecessario; }
    public boolean jaFoiBloqueado() { return bloqueadoAntes; }

    public void setBloqueadoAntes(boolean valor) {
        this.bloqueadoAntes = valor;
    }

    public void consumirCiclo() {
        ciclosNecessarios--;
    }

    public boolean terminou() {
        return ciclosNecessarios <= 0;
    }

    @Override
    public String toString() {
        return "[" + id + " - " + nome + " | Prioridade=" + prioridade + " | Ciclos=" + ciclosNecessarios + "]";
    }
}

