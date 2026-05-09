package exAluno;
public class PrincipalAluno {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Jorge", 5, 7 ,8);

        System.out.println("Aluno "+ aluno1.getNome());

        System.out.println("Nota 1: "+ aluno1.getN1());
        System.out.println("Nota 2: "+ aluno1.getN2());
        System.out.println("Nota 3: "+ aluno1.getN3());

        System.out.println("Media do aluno(a) "+ aluno1.getNome() +aluno1.calcularMedia());
    }
}
