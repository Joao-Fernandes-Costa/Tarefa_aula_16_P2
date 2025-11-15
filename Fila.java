// Arquivo: FilaDeImpressao.java
import java.util.Deque;
import java.util.LinkedList;
import java.util.Random;
import java.util.Set; // Usado para garantir IDs únicos
import java.util.HashSet; // Usado para garantir IDs únicos

public class Fila {

    // A Fila (DEQUE) é implementada com LinkedList, como sugerido
    // nos slides [cite: 705]
    private Deque<Doc> fila;
    private Random rand;
    private Set<Integer> idsUsados; // Armazena IDs para evitar repetição

    // Construtor para inicializar a estrutura [cite: 758]
    public Fila() {
        this.fila = new LinkedList<>();
        this.rand = new Random();
        this.idsUsados = new HashSet<>();
    }

    // --- Métodos Privados (Auxiliares) ---

    private int gerarIdUnico() {
        int id;
        // Garante que o ID não seja repetido
        do {
            id = rand.nextInt(1000) + 1; // 1 a 1000
        } while (idsUsados.contains(id));
        idsUsados.add(id);
        return id;
    }

    private String gerarTipo() {
        String[] tipos = {"PDF", "TXT", "JPG", "PNG", "DOCX", "XLSX"};
        return tipos[rand.nextInt(tipos.length)];
    }

    private int gerarPaginas() {
        return rand.nextInt(100) + 1; // 1 a 100
    }

    // --- Funcionalidades Obrigatórias ---

    // Adiciona Doc no final do DEQUE [cite: 661]
    public void adicionar_Doc_normal() {
        Doc doc = new Doc(gerarIdUnico(), gerarTipo(), gerarPaginas());
        fila.addLast(doc);
        System.out.println("ADICIONADO (NORMAL): " + doc);
    }

    // Adiciona Doc no início do DEQUE [cite: 661]
    public void adicionar_Doc_urgente() {
        Doc doc = new Doc(gerarIdUnico(), gerarTipo(), gerarPaginas());
        fila.addFirst(doc);
        System.out.println("ADICIONADO (URGENTE): " + doc);
    }

    // Remove e retorna Doc do início do DEQUE [cite: 661]
    public Doc processar_proximo() {
        if (fila_vazia()) {
            System.out.println("FILA VAZIA. Nenhum Doc para processar.");
            return null;
        }
        return fila.removeFirst();
    }

    // Remove e retorna Doc do final do DEQUE [cite: 661]
    public Doc processar_ultimo() {
        if (fila_vazia()) {
            System.out.println("FILA VAZIA. Nenhum Doc para processar.");
            return null;
        }
        return fila.removeLast();
    }

    // Mostra todos os Docs no DEQUE [cite: 804, 805]
    public void visualizar_fila() {
        if (fila_vazia()) {
            System.out.println("A fila de impressão está vazia.");
            return;
        }
        System.out.println("\n--- ESTADO ATUAL DA FILA DE IMPRESSÃO ---");
        // Itera pela fila (do início ao fim)
        for (Doc doc : fila) {
            System.out.println("   " + doc);
        }
        System.out.println("-------------------------------------------");
    }

    // Verifica se a fila está vazia [cite: 770]
    public boolean fila_vazia() {
        return fila.isEmpty();
    }

    // Calcula total de Docs na DEQUE [cite: 799, 801]
    public int total_Docs() {
        return fila.size();
    }

    // Calcula total de páginas na DEQUE (requer percorrer a lista) [cite: 805]
    public int total_paginas() {
        int total = 0;
        for (Doc doc : fila) {
            total += doc.getPaginas();
        }
        return total;
    }
}
