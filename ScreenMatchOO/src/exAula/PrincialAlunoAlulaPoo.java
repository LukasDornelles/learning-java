package exAula;
import java.util.Scanner;

import exAluno.Aluno;

public class PrincialAlunoAlulaPoo {
    public static void main(String[] args) {
        AlunoAulaPoo aluno1 = new AlunoAulaPoo();
        AlunoAulaPoo aluno2 = new AlunoAulaPoo();
        AlunoAulaPoo aluno3 = new AlunoAulaPoo();
        AlunoAulaPoo aluno4 = new AlunoAulaPoo();
        AlunoAulaPoo aluno5 = new AlunoAulaPoo();
        
        
        Scanner sc = new Scanner(System.in);
        Aluno[] turma = new Aluno[5];

       

        for(int i =0; i<turma.length; i++){
            

            System.out.println("Informe o nome: ");
            aluno1.setNome(sc.next());
            aluno2.setNome(sc.next());

            System.out.println("Informe a turma: ");
            aluno1.setTurma(sc.next());
        
            System.out.println("Informe a matricula: ");
            aluno1.setMatricula(sc.next());
        
            System.out.println("Frequencia do aluno: ");
            aluno1.setFrequencia(sc.nextDouble());

            System.out.println("Informe ano de nascimento: ");
            aluno1.setAnoNascimento(sc.nextInt());

            int anoAtual = aluno1.calcularIdade(2026);
            System.out.println(anoAtual);

            //um vetor double que vai receber 3 valores

            double[] notas = new double[3];
            for(int j = 0; j<notas.length; j++){
                System.out.println("Nota " + (j + 1) + ":");
                notas[j] = sc.nextDouble();
                double maiorNota = 0;
                if(notas[j] > maiorNota){
                    maiorNota = notas[j];
                }
                System.out.println(maiorNota);
            }
 

        }
        
    }
}
