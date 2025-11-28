class NoDocumento {
    Documento dado; 
    NoDocumento proximo;

    public NoDocumento(Documento dado) {
        this.dado = dado;
        this.proximo = null;
    }
}


class FilaImpressao {
    private NoDocumento inicio;
    private NoDocumento fim; 
    private int tamanho;

    public FilaImpressao() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

 
    public boolean estaVazia() {
        return inicio == null;
    }

    
    public void enfileirar(Documento doc) {
        NoDocumento novoNo = new NoDocumento(doc);
        if (estaVazia()) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
        tamanho++;
    }

    public Documento desenfileirar() {
        if (estaVazia()) {
            throw new RuntimeException("A fila de impressão está vazia.");
        }
        Documento docProcessado = inicio.dado;
        inicio = inicio.proximo;
        tamanho--;
        
        if (inicio == null) {
            fim = null; 
        }
        return docProcessado;
    }

    public void mostrarFila() {
        if (estaVazia()) {
            System.out.println("Nenhum documento aguardando na fila.");
            return;
        }
        NoDocumento atual = inicio;
        int posicao = 1;
        System.out.println("\n--- Documentos na Fila de Impressão ---");
        while (atual != null) {
            System.out.printf("[%d] %s\n", posicao++, atual.dado.toString());
            atual = atual.proximo;
        }
        System.out.println("------------------------------------");
    }
    
    public int calcularTotalPaginas() {
        int total = 0;
        NoDocumento atual = inicio;
        while (atual != null) {
            total += atual.dado.getPaginas();
            atual = atual.proximo;
        }
        return total;
    }
    
    public boolean cancelarDocumento(String nomeDoc) {
        if (estaVazia()) {
            return false;
        }
        
        
        if (inicio.dado.getNome().equalsIgnoreCase(nomeDoc)) {
            desenfileirar(); 
            return true;
        }
        
        
        NoDocumento atual = inicio;
        NoDocumento anterior = null;

        while (atual != null && !atual.dado.getNome().equalsIgnoreCase(nomeDoc)) {
            anterior = atual;
            atual = atual.proximo;
        }

        if (atual == null) {
            return false;
        }

        
        anterior.proximo = atual.proximo;

        if (atual == fim) {
            fim = anterior;
        }

        tamanho--;
        return true;
    }
}