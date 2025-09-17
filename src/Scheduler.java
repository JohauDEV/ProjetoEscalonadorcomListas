public class Scheduler {
    private final ListaDeProcessos listaAlta = new ListaDeProcessos();
    private final ListaDeProcessos listaMedia = new ListaDeProcessos();
    private final ListaDeProcessos listaBaixa = new ListaDeProcessos();
    private final ListaDeProcessos listaBloqueados = new ListaDeProcessos();
    private int contadorAlta = 0;

    public void adicionarProcesso(Processo p) {
        switch (p.getPrioridade()) {
            case 1 -> listaAlta.adicionarNoFim(p);
            case 2 -> listaMedia.adicionarNoFim(p);
            case 3 -> listaBaixa.adicionarNoFim(p);
        }
    }

    private void desbloquearProcesso() {
        if (!listaBloqueados.estaVazia()) {
            Processo p = listaBloqueados.removerDoInicio();
            System.out.println("Desbloqueando processo " + p.getNome());
            adicionarProcesso(p);
        }
    }

    public void executarCiclo() {
        desbloquearProcesso(); // sempre no início do ciclo
        Processo atual = null;

        // regra anti-inanição
        if (contadorAlta >= 5) {
            if (!listaMedia.estaVazia()) {
                atual = listaMedia.removerDoInicio();
            } else if (!listaBaixa.estaVazia()) {
                atual = listaBaixa.removerDoInicio();
            }
            contadorAlta = 0;
        }

        // execução padrão
        if (atual == null) {
            if (!listaAlta.estaVazia()) {
                atual = listaAlta.removerDoInicio();
                contadorAlta++;
            } else if (!listaMedia.estaVazia()) {
                atual = listaMedia.removerDoInicio();
                contadorAlta = 0;
            } else if (!listaBaixa.estaVazia()) {
                atual = listaBaixa.removerDoInicio();
                contadorAlta = 0;
            }
        }

        if (atual == null) {
            System.out.println("Nenhum processo disponível para executar.");
            return;
        }

        // checar recurso
        if ("DISCO".equalsIgnoreCase(atual.getRecursoNecessario()) && !atual.jaFoiBloqueado()) {
            atual.setBloqueadoAntes(true);
            listaBloqueados.adicionarNoFim(atual);
            System.out.println(" Processo " + atual.getNome() + " bloqueado (aguardando DISCO).");
            return;
        }

        // simular execução
        atual.consumirCiclo();
        System.out.println(" Executando " + atual);

        if (atual.terminou()) {
            System.out.println("Processo " + atual.getNome() + " finalizado.");
        } else {
            adicionarProcesso(atual); // volta para sua lista
        }
    }

    public boolean temProcessos() {
        return !(listaAlta.estaVazia() && listaMedia.estaVazia() &&
                listaBaixa.estaVazia() && listaBloqueados.estaVazia());
    }
}

