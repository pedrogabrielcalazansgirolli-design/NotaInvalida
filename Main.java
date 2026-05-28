
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        
        try (Scanner sc = new Scanner(System.in)) {
            
            System.out.println("Programa de teste em Java");
            System.out.println("");
            System.out.println("Entre com o nome do aluno:");
            String nome = sc.nextLine();
            System.out.println("Entre com a nota do aluno:");
            double nota = sc.nextDouble();
            
            try {
                
                Aluno aluno = new Aluno(nome, nota);
                
                System.out.println("Dados do aluno");
                System.out.println("--------------");

                System.out.println(aluno.nome);
                System.out.println(aluno.nota);
                
            } catch (Exception e) {
                
                System.out.println(e.getMessage());
                
            }

        }

    }

}
