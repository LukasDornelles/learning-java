package exCalculadora;
public class PrincipalCalculadora {
        public static void main(String[] args) {
            Calculadora dobro = new Calculadora();
            int resultado = dobro.dobrar(3);
            System.out.println(resultado);
        }
}
