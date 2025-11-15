// Arquivo: Main.java
public class Main {
    public static void main(String[] args) {
        Fila impressora = new Fila();

        // 1. Verifica a fila vazia
        System.out.println("A fila está vazia? " + impressora.fila_vazia());
        impressora.visualizar_fila();

        // 2. Adiciona 3 Docs normais (vão para o final)
        impressora.adicionar_Doc_normal();
        impressora.adicionar_Doc_normal();
        impressora.adicionar_Doc_normal();

        // 3. Adiciona 2 documentos urgentes (vão para o início)
        impressora.adicionar_Doc_urgente();
        impressora.adicionar_Doc_urgente();

        // 4. Visualiza a fila (Urgentes devem estar no topo)
        impressora.visualizar_fila();
        System.out.println("Total de Docs na fila: " + impressora.total_Docs());
        System.out.println("Total de páginas a imprimir: " + impressora.total_paginas());

        // 5. Processa o próximo Doc (deve ser o último URGENTE adicionado)
        Doc docProcessado1 = impressora.processar_proximo();
        System.out.println("\nPROCESSADO (PRÓXIMO): " + docProcessado1);

        // 6. Processa o último Doc (deve ser o último NORMAL adicionado)
        Doc docProcessado2 = impressora.processar_ultimo();
        System.out.println("PROCESSADO (ÚLTIMO): " + docProcessado2);

        // 7. Visualiza a fila final
        impressora.visualizar_fila();
        System.out.println("Total de Docs restante: " + impressora.total_Docs());
        System.out.println("A fila está vazia? " + impressora.fila_vazia());
    }
}
