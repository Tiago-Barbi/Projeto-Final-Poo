import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CRMService {
    private final String FILE_NAME = "clientes.txt";

    public CRMService() {
        File file = new File(FILE_NAME);
        try {
            if (!file.exists()) file.createNewFile();
        } catch (IOException e) {
            System.err.println("Erro ao inicializar arquivo: " + e.getMessage());
        }
    }

    public List<Cliente> listarTodos() {
        List<Cliente> clientes = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (!linha.trim().isEmpty()) {
                    clientes.add(Cliente.fromFileLine(linha));
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
        return clientes;
    }

    public void cadastrar(Cliente cliente) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(cliente.toFileLine());
            writer.newLine();
            System.out.println("▶ Cliente cadastrado com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar cliente: " + e.getMessage());
        }
    }

    private void salvarLista(List<Cliente> clientes) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, false))) {
            for (Cliente c : clientes) {
                writer.write(c.toFileLine());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao atualizar arquivo: " + e.getMessage());
        }
    }

    public boolean atualizarEtapa(int id, String novoStatus) {
        List<Cliente> clientes = listarTodos();
        boolean encontrado = false;

        for (Cliente c : clientes) {
            // Só permite atualizar se o cliente estiver ativo
            if (c.getId() == id && c.isAtivo()) {
                c.setStatusEtapa(novoStatus);
                encontrado = true;
                break;
            }
        }

        if (encontrado) salvarLista(clientes);
        return encontrado;
    }

    // MODIFICADO: Agora faz a exclusão lógica (Soft Delete) salvando o motivo
    public boolean excluirComMotivo(int id, String motivo) {
        List<Cliente> clientes = listarTodos();
        boolean modificado = false;

        for (Cliente c : clientes) {
            if (c.getId() == id && c.isAtivo()) {
                c.setAtivo(false); // Desativa o cliente
                c.setMotivoExclusao(motivo); // Define o motivo digitado
                modificado = true;
                break;
            }
        }

        if (modificado) salvarLista(clientes);
        return modificado;
    }

    public int gerarProximoId() {
        List<Cliente> clientes = listarTodos();
        if (clientes.isEmpty()) return 1;
        return clientes.get(clientes.size() - 1).getId() + 1;
    }
}