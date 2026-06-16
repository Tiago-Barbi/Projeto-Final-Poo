public class Cliente {
    private int id;
    private String nome;
    private String email;
    private String telefone;
    private String statusEtapa;
    private boolean ativo;          // NOVO: Define se o cliente está ativo ou foi excluído
    private String motivoExclusao;  // NOVO: Guarda o motivo caso tenha sido excluído

    // Construtor para novos clientes (nascem ativos e sem motivo de exclusão)
    public Cliente(int id, String nome, String email, String telefone, String statusEtapa) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.statusEtapa = statusEtapa;
        this.ativo = true;
        this.motivoExclusao = "N/A";
    }

    // Construtor completo para quando formos ler do arquivo
    public Cliente(int id, String nome, String email, String telefone, String statusEtapa, boolean ativo, String motivoExclusao) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.statusEtapa = statusEtapa;
        this.ativo = ativo;
        this.motivoExclusao = motivoExclusao;
    }

    // Transforma o objeto em texto incluindo os novos campos
    public String toFileLine() {
        return id + ";" + nome + ";" + email + ";" + telefone + ";" + statusEtapa + ";" + ativo + ";" + motivoExclusao;
    }

    // Reconstrói o objeto lendo os novos campos do arquivo
    public static Cliente fromFileLine(String line) {
        String[] partes = line.split(";");
        return new Cliente(
                Integer.parseInt(partes[0]),
                partes[1],
                partes[2],
                partes[3],
                partes[4],
                Boolean.parseBoolean(partes[5]),
                partes[6]
        );
    }

    // Getters e Setters
    public int getId() { return id; }
    public String getNome() { return nome; }
    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
    public String getMotivoExclusao() { return motivoExclusao; }
    public void setMotivoExclusao(String motivoExclusao) { this.motivoExclusao = motivoExclusao; }
    public String getStatusEtapa() { return statusEtapa; }
    public void setStatusEtapa(String statusEtapa) { this.statusEtapa = statusEtapa; }

    @Override
    public String toString() {
        if (ativo) {
            return String.format("ID: %d | Nome: %-15s | Email: %-20s | Tel: %-12s | Etapa: [%s]",
                    id, nome, email, telefone, statusEtapa);
        } else {
            return String.format("ID: %d | Nome: %-15s | Motivo da Exclusão: %s",
                    id, nome, motivoExclusao);
        }
    }
}