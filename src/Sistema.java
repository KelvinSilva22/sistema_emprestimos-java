import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.Scanner;
import java.sql.ResultSet;

public class Sistema {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Cliente> clientes = new ArrayList<>();

        int op;

        do {
            System.out.println("\n1 - Cadastrar");
            System.out.println("2 - Mostrar Clientes");
            System.out.println("3 - Emprestimo");
            System.out.println("4 - Buscar cliente por CPF");
            System.out.println("5 - Excluir cpf");
            System.out.println("6 - Sair");
            System.out.println("Escolha: ");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    System.out.println("Nome: ");
                    String nome = sc.nextLine();

                    System.out.println("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();


                    System.out.println("CPF: ");
                    String cpf = sc.nextLine();



                    clientes.add(new Cliente(nome, idade, cpf));

                    try {
                        Connection conn = Conexao.conectar();

                        String sql = "INSERT INTO clientes (nome, idade, cpf) VALUES (?, ?, ?)";

                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setString(1, nome);
                        ps.setInt(2, idade);
                        ps.setString(3, cpf);

                        ps.executeUpdate();

                        System.out.println("Cliente salvo no banco");
                    } catch (Exception e) {
                        System.out.println("Erro ao salvar");
                    }

                    break;

                case 2:
                    try {
                        Connection conn = Conexao.conectar();

                        String sql = "SELECT * FROM clientes";

                        PreparedStatement ps = conn.prepareStatement(sql);

                        ResultSet rs = ps.executeQuery();

                        while (rs.next()) {
                            System.out.println("Nome: " + rs.getString("nome"));
                            System.out.println("Idade: " + rs.getInt("idade"));
                            System.out.println("CPF: " + rs.getString("cpf"));
                            System.out.println("-----------");
                        }

                    } catch (Exception e) {
                        System.out.println("Erro ao mostrar clientes");
                        e.printStackTrace();
                    }
                    break;

                case 3:
                    System.out.println("Valor: ");
                    double valor = sc.nextDouble();

                    System.out.println("Parcelas: ");
                    int parcelas = sc.nextInt();

                    Emprestimo e = new Emprestimo(valor, parcelas);
                    e.calcular();
                    break;
                case 4:
                    sc.nextLine();
                    System.out.println("Digite o cpf: ");
                    String cpfBusca = sc.nextLine();

                    try {
                        Connection conn = Conexao.conectar();

                        String sql = "SELECT * FROM clientes WHERE cpf = ?";

                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setString(1, cpfBusca);

                        ResultSet rs = ps.executeQuery();

                        if (rs.next()){
                            System.out.println("Nome: " + rs.getString("Nome"));
                            System.out.println("idade: " + rs.getInt("idade"));
                            System.out.println("CPF: " + rs.getString("cpf"));
                        } else {
                            System.out.println("Cliente nao encontrado");
                        }
                    } catch (Exception c) {
                        System.out.println("Erro ao buscar");
                    }
                    break;
                case 5:
                    System.out.println("Digite o CPF para excluir:");
                    String excluirCpf = sc.nextLine();

                    try {
                        Connection conn = Conexao.conectar();

                        String sql = "DELETE FROM clientes WHERE cpf = ?";

                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setString(1, excluirCpf);

                        int linhas = ps.executeUpdate();

                        if (linhas > 0) {
                            System.out.println("Cliente Excluido");
                        } else {
                            System.out.println("Erro ao excluir");
                        }
                    } catch (Exception ex) {
                        System.out.println("Erro ao excluir");
                    }
                    break;

                case 6:
                    System.out.println("Encerrando");
                    break;

                default:
                    System.out.println("Invalido");
            }

        } while (op != 6);
    }
    public class Conexao {
        public static Connection conectar(){
            try {
                return DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/sistema_emprestimos",
                        "root",
                        "As12As12@"
                );
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
                return null;
            }
        }
    }

}



