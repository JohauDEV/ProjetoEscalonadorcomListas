# Projeto: Escalonador de Processos com Listas de Prioridade e Prevenção de Inanição

**Disciplina:** Algoritmos e Estrutura de Dados I  
**Professor:** Dimmy Magalhães  
**Avaliação:** P1  
---

## Integrantes

João Ricardo de Brito Melo Santos
2° Periodo Turma Allen

---

## Descrição
Este projeto implementa um **escalonador de processos** do sistema operacional fictício **iCEVOS**.  
O escalonador gerencia múltiplos níveis de prioridade, evita inanição (starvation) e trata bloqueios de processos que requisitam recursos (como `DISCO`).  

As listas foram implementadas manualmente (listas encadeadas simples), conforme exigência do enunciado, sem uso de estruturas prontas (`ArrayList`, `LinkedList`, `Queue`, etc.).

---

## Funcionalidades
- Três filas de prioridade (**alta, média, baixa**) + fila de bloqueados.  
- **Anti-inanição**: após 5 execuções seguidas de alta prioridade, força a execução de média (ou baixa).  
- **Bloqueio e desbloqueio**: primeira vez que o processo pede `DISCO`, vai para a fila de bloqueados; a cada ciclo, o mais antigo é desbloqueado.  
- Execução de processos:
  - Reduz `ciclosNecessarios` em 1.
  - Se zerar, o processo termina.
  - Se não zerar, volta para o fim da fila de prioridade original.  
- Saída detalhada no console:
  - Ciclo atual
  - Processo em execução
  - Fila de bloqueados
  - Término ou desbloqueio de processos  

---
