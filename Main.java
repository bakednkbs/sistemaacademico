package sistemaacademico;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Secretaria secretaria = new Secretaria();
        Aluno aluno1 = new Aluno("Drácula", "1", "Culinária", 666);
        Aluno aluno2 = new Aluno("Frankenstein", "2", "Medicina", 666);
        Aluno aluno3 = new Aluno("Freddy Krueger", "3", "Beleza&Moda", 666);
        Aluno aluno4 = new Aluno("Jason Voorhees", "4", "Lenhador", 666);
        Aluno aluno5 = new Aluno("Michael Myers", "5", "Açougueiro", 666);
        Professor prof1 = new Professor("John Wick", "6", "Assassinato", "Número 1");
        Professor prof2 = new Professor("John McClane", "7", "Protagonismo", "Especialista");
        Professor prof3 = new Professor("James Bond", "8", "Infiltração", "007");
        Professor prof4 = new Professor("Rambo", "9", "Guerrilha", "Veterano");
        Professor prof5 = new Professor("T-800", "10", "Robótica", "Do Futuro");
        secretaria.cadastrarPessoa(aluno1);
        secretaria.cadastrarPessoa(aluno2);
        secretaria.cadastrarPessoa(aluno3);
        secretaria.cadastrarPessoa(aluno4);
        secretaria.cadastrarPessoa(aluno5);
        secretaria.cadastrarPessoa(prof1);
        secretaria.cadastrarPessoa(prof2);
        secretaria.cadastrarPessoa(prof3);
        secretaria.cadastrarPessoa(prof4);
        secretaria.cadastrarPessoa(prof5);
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\nSistema Acadêmico");
            System.out.println("1 - Login");
            System.out.println("2 - Cadastrar");
            System.out.println("3 - Listar Pessoas");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();
            if (opcao == 1) {
                System.out.print("Digite o CPF: ");
                String cpf = scanner.nextLine();
                Pessoa pessoaEncontrada = null;
                for (Pessoa p : secretaria.getPessoas()) {
                    if (p.getCpf().equals(cpf)) {
                        pessoaEncontrada = p;
                        break;
                    }
                }
                if (pessoaEncontrada != null) {
                    if (pessoaEncontrada instanceof Aluno) {
                        Aluno aluno = (Aluno) pessoaEncontrada;
                        aluno.login();
                        System.out.println("\nMenu do Aluno");
                        System.out.println("1 - Assistir a Aula");
                        System.out.println("2 - Matar Aula");
                        System.out.print("Escolha o que fazer: ");
                        int acaoAluno = scanner.nextInt();
                        scanner.nextLine();
                        if (acaoAluno == 1) {
                            aluno.estudar();
                        } else if (acaoAluno == 2) {
                            System.out.println(aluno.getNome() + " Fugir da Faculdade para Asssustar os outros!");
                        } else {
                            System.out.println("Opção inválida.");
                        }
                    } else if (pessoaEncontrada instanceof Professor) {
                        Professor professor = (Professor) pessoaEncontrada;
                        professor.login();
                        System.out.println("\nMenu do Professor");
                        System.out.println("1 - Ministrar Aula");
                        System.out.println("2 - Pedir Aumento");
                        System.out.print("Escolha o que fazer: ");
                        int acaoProf = scanner.nextInt();
                        scanner.nextLine();
                        if (acaoProf == 1) {
                            professor.ministrarAula();
                        } else if (acaoProf == 2) {
                            System.out.println(professor.getNome() + " Solicitou um aumento, mas foi negado :/");
                        } else {
                            System.out.println("Opção inválida.");
                        }
                    }
                } else {
                    System.out.println("Pessoa não encontrada no sistema.");
                }
            } else if (opcao == 2) {
                System.out.println("\nTipo de Cadastro");
                System.out.println("1 - Aluno");
                System.out.println("2 - Professor");
                System.out.print("Escolha uma opção: ");
                int tipo = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("CPF: ");
                String cpf = scanner.nextLine();
                if (tipo == 1) {
                    System.out.print("Curso: ");
                    String curso = scanner.nextLine();
                    System.out.print("Período: ");
                    int periodo = scanner.nextInt();
                    scanner.nextLine();
                    Aluno aluno = new Aluno(nome, cpf, curso, periodo);
                    secretaria.cadastrarPessoa(aluno);
                } else if (tipo == 2) {
                    System.out.print("Disciplina: ");
                    String disciplina = scanner.nextLine();
                    System.out.print("Titulação: ");
                    String titulacao = scanner.nextLine();
                    Professor professor = new Professor(nome, cpf, disciplina, titulacao);
                    secretaria.cadastrarPessoa(professor);
                }
            } else if (opcao == 3) {
                System.out.println();
                secretaria.listarPessoas();
            }
        }
        scanner.close();
    }
}