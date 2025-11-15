import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Classe de domínio: representa um aluno.
// Mantém Alta Coesão: cuida apenas de seus próprios dados.
class Aluno {
    private String nome;
    private String curso;

    public Aluno(String nome, String curso) {
        this.nome = nome;
        this.curso = curso;
    }

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }

    @Override
    public String toString() {
        return "Aluno: " + nome + " | Curso: " + curso;
    }
}

// Repositório responsável pelo armazenamento dos alunos.
// Mantém Baixo Acoplamento em relação ao restante do sistema.
class AlunoRepositorio {
    private List<Aluno> alunos = new ArrayList<>();

    public void adicionar(Aluno aluno) {
        alunos.add(aluno);
    }

    public List<Aluno> listarTodos() {
        return alunos;
    }

    public boolean estaVazio() {
        return alunos.isEmpty();
    }

    // Nova funcionalidade: excluir aluno por nome
    public boolean excluirPorNome(String nome) {
        return alunos.removeIf(a -> a.getNome().equalsIgnoreCase(nome));
    }
}

// Controller GRASP: coordena o caso de uso "Gerenciar Alunos"
// e reduz o acoplamento entre interface e regras de negócio.
class AlunoController {
    private AlunoRepositorio repositorio;

    public AlunoController(AlunoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    // Padrão GRASP: Creator aplicado aqui
    public void cadastrarAluno(String nome, String curso) {
        Aluno novoAluno = new Aluno(nome, curso);
        repositorio.adicionar(novoAluno);
        System.out.println("Aluno cadastrado com sucesso.");
    }

    public void listarAlunos() {
        if (repositorio.estaVazio()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        System.out.println("=== Lista de Alunos Cadastrados ===");
        for (Aluno aluno : repositorio.listarTodos()) {
            System.out.println(aluno);
        }
    }

    // Controller coordena a exclusão chamando o repositório
    public void excluirAluno(String nome) {
        boolean removido = repositorio.excluirPorNome(nome);
        if (removido) {
            System.out.println("Aluno removido com sucesso.");
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }
}

// interface: apenas entrada/saída; delega tudo ao controller.
public class SistemaCadastroAlunos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AlunoRepositorio repositorio = new AlunoRepositorio();
        AlunoController controller = new AlunoController(repositorio);

        int opcao;

        do {
            exibirMenu();
            System.out.print("Escolha uma opção: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Digite um número válido: ");
                scanner.next();
            }
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do aluno: ");
                    String nome = scanner.nextLine();

                    System.out.print("Curso do aluno: ");
                    String curso = scanner.nextLine();

                    controller.cadastrarAluno(nome, curso);
                    break;

                case 2:
                    controller.listarAlunos();
                    break;

                case 3:
                    System.out.print("Nome do aluno a excluir: ");
                    String nomeExcluir = scanner.nextLine();
                    controller.excluirAluno(nomeExcluir);
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
            System.out.println();
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("Sistema de Cadastro de Alunos ");
        System.out.println("1 - Cadastrar aluno");
        System.out.println("2 - Listar alunos");
        System.out.println("3 - Excluir aluno");
        System.out.println("0 - Sair");
    }
}
