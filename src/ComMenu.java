import java.sql.*;
import java.util.Scanner;

public class ComMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/javaBanco";
        String usuario = "ajava";
        String senha = "SenhaForte123@";

        int opcao = 0;

        try {
            Connection conexao = DriverManager.getConnection(url, usuario, senha);

            do {
                System.out.println("""
                        ===== ESCOLHA UMA OPÇÃO =====
                        1 - Inserir dados
                        2 - Listar dados
                        3 - Alterar dados
                        4 - Excluir dados
                        5 - Sair
                        """);
                System.out.print("Opção: ");
                opcao = sc.nextInt();
                sc.nextLine();
                switch (opcao) {

                    // INSERT
                    case 1:
                        System.out.print("Digite o nome: ");
                        String nome = sc.nextLine();
                        System.out.print("Digite o e-mail: ");
                        String email = sc.nextLine();
                        String insert = "INSERT INTO usuario (nome, email) VALUES (?, ?)";

                        PreparedStatement psInsert =conexao.prepareStatement(insert);
                        psInsert.setString(1, nome);
                        psInsert.setString(2, email);
                        psInsert.executeUpdate();
                        System.out.println("Usuário inserido com sucesso!");
                        break;

                    // SELECT
                    case 2:
                        Statement stmt = conexao.createStatement();
                        ResultSet resultado = stmt.executeQuery("SELECT * FROM usuario");
                        System.out.println("\n=== LISTA DE USUÁRIOS ===");

                        while (resultado.next()) {
                            System.out.printf("%d - %s - %s\n",
                                    resultado.getInt("id"),
                                    resultado.getString("nome"),
                                    resultado.getString("email")
                            );
                        }
                        break;

                    // UPDATE
                    case 3:

                        System.out.print("Digite o ID do usuário: ");
                        int idAlterar = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Novo nome: ");
                        String novoNome = sc.nextLine();
                        System.out.print("Novo e-mail: ");
                        String novoEmail = sc.nextLine();
                        String update = "UPDATE usuario SET nome = ?, email = ? WHERE id = ?";

                        PreparedStatement psUpdate = conexao.prepareStatement(update);

                        psUpdate.setString(1, novoNome);
                        psUpdate.setString(2, novoEmail);
                        psUpdate.setInt(3, idAlterar);

                        int linhasUpdate = psUpdate.executeUpdate();

                        if (linhasUpdate > 0) {

                            System.out.println("Usuário alterado com sucesso!");

                        } else {

                            System.out.println("Usuário não encontrado.");
                        }

                        break;

                    // DELETE
                    case 4:

                        System.out.print("Digite o ID para excluir: ");
                        int idExcluir = sc.nextInt();
                        sc.nextLine();

                        String delete =
                                "DELETE FROM usuario WHERE id = ?";

                        PreparedStatement psDelete =
                                conexao.prepareStatement(delete);

                        psDelete.setInt(1, idExcluir);

                        int linhasDelete = psDelete.executeUpdate();

                        if (linhasDelete > 0) {

                            System.out.println("Usuário excluído com sucesso!");

                        } else {

                            System.out.println("Usuário não encontrado.");
                        }

                        break;

                    case 5:

                        System.out.println("Saindo...");
                        break;

                    default:

                        System.out.println("Opção inválida.");
                }

            } while (opcao != 5);

        } catch (Exception e) {

            e.printStackTrace();
        }

        sc.close();
    }
}