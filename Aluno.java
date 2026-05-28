public class Aluno {    
    String nome;
    final double nota;

    public Aluno(String nome, double nota) {

        if (nota < 0 || nota > 10) {
            throw new NotaInvalidaException();
        }

        this.nome = nome;
        this.nota = nota;
    }
    
}
