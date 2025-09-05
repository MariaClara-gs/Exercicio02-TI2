package app;

import java.util.List;
import java.util.Scanner;
import dao.DAO;
import dao.UsuarioDAO;
import model.Usuario;

public class Principal {
	public static void main(String[] args) {
		UsuarioDAO usuarioDAO = new UsuarioDAO();
		Scanner sc = new Scanner(System.in);
		int opcao;
		//menu
		System.out.println("\n========= Menu de Usuarios ========= \n");
		System.out.println("1 - Inserir");
		System.out.println("2 - Listar");
		System.out.println("3 - Atualizar");
		System.out.println("4 - Excluir");
		System.out.println("5 - Sair");
		
		do{ //repete enquanto a opcao for diferente menor que 1 ou maior que 5
			opcao = sc.nextInt();
		}while(opcao < 1 || opcao > 5);
		
		//enquanto opcao diferente de 5
		while(opcao != 5) {
			switch(opcao) { //opcoes de acesso CRUD
			case 1:
				inserirUsuario(usuarioDAO, sc);
				break;
			case 2:
				listarUsuarios(usuarioDAO);
				break;
			case 3:
				atualizarUsuario(usuarioDAO, sc);
                break;
            case 4:
                excluirUsuario(usuarioDAO, sc);
                break;
            default:
                System.out.println("Opcao invalida!");
                break;
			}
			
			//menu
			System.out.println("\n========= Menu de Usuarios ========= \n");
			System.out.println("1 - Inserir");
			System.out.println("2 - Listar");
			System.out.println("3 - Atualizar");
			System.out.println("4 - Excluir");
			System.out.println("5 - Sair");
			
			do{
				opcao = sc.nextInt();
			}while(opcao < 1 || opcao > 5);
			
		}
		
		System.out.println("Encerrando o programa...");
		
		sc.close();
		
	}
	
	//listar/mostrar
	private static void listarUsuarios(UsuarioDAO usuarioDAO) {
		System.out.println("========= Lista de Usuarios =========");
        List<Usuario> usuarios = usuarioDAO.get();
        
        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuario cadastrado.");
        } else {
            for (Usuario u : usuarios) {
                System.out.println(u);
            }
        }
	}
	
	//inserir
	public static void inserirUsuario(UsuarioDAO usuarioDAO, Scanner sc) {
		System.out.println("========= Inserir Usuario =========");
        Usuario novoUsuario = new Usuario();
        
        System.out.print("Codigo: ");
        novoUsuario.setCodigo(sc.nextInt());
        sc.nextLine(); 
        
        System.out.print("Login: ");
        novoUsuario.setLogin(sc.nextLine());
        
        System.out.print("Senha: ");
        novoUsuario.setSenha(sc.nextLine());
        
        System.out.print("Sexo (M/F): ");
        novoUsuario.setSexo(sc.next().toUpperCase().charAt(0));
        
        if (usuarioDAO.insert(novoUsuario)) {
            System.out.println("Usuario inserido com sucesso!");
        } else {
            System.out.println("Falha ao inserir usuario.");
        }
	}
	
	//atualizar/modificar dados
	public static void atualizarUsuario(UsuarioDAO usuarioDAO, Scanner sc) {
		System.out.println("========= Atualizar Usuario =========");
		System.out.print("Digite o codigo do usuario que deseja atualizar dados: ");
        int codigo = sc.nextInt();
        sc.nextLine();
        
        Usuario usuario = new Usuario();
        usuario.setCodigo(codigo);
        
        System.out.print("Novo Login: ");
        usuario.setLogin(sc.nextLine());
        
        System.out.print("Nova Senha: ");
        usuario.setSenha(sc.nextLine());
        
        System.out.print("Novo Sexo (M/F): ");
        usuario.setSexo(sc.next().toUpperCase().charAt(0));
        
        if (usuarioDAO.update(usuario)) {
            System.out.println("Usuario atualizado com sucesso!");
        } else {
            System.out.println("Falha ao atualizar. Usuario nao encontrado.");
        }
	}
	
	//excluir
	private static void excluirUsuario(UsuarioDAO usuarioDAO, Scanner sc) {
		System.out.println("========= Excluir Usuario =========");
        System.out.print("Digite o codigo do usuarioque deseja excluir: ");
        int codigo = sc.nextInt();
        sc.nextLine();
        
        if (usuarioDAO.delete(codigo)) {
            System.out.println("Usuario excluido com sucesso!");
        } else {
            System.out.println("Falha ao excluir. Usuario não encontrado.");
        }
    }
}
