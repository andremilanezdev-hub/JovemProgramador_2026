import java.sql.*;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/javaBanco";
        String usuario = "ajava";
        String senha = "SenhaForte123@", nome, email;


        Connection conexao = null;
        try {
            ///Padrão
            conexao = DriverManager.getConnection(url, usuario, senha);
            Statement stmt = conexao.createStatement();

            System.out.print("Digite o nome: ");
            nome = sc.nextLine();
            System.out.print("Digite o e-mail: ");
            email = sc.nextLine();

            ///Inserir dados
            String insert = "insert into usuario (nome,email) values (?,?)";
            PreparedStatement psInsert = conexao.prepareStatement(insert);
            psInsert.setString(1,nome);
            psInsert.setString(2,email);
            psInsert.executeUpdate();

            System.out.println("Usuário inserido com sucesso");


            //Listar dados
            ResultSet resultado = stmt.executeQuery("Select * from usuario");

            System.out.println("Lista de usuário");

            while (resultado.next()){
                System.out.printf(" %d - %s - %s \n",resultado.getInt("id"),resultado.getString("nome"),resultado.getString("email"));
            }

            conexao.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}