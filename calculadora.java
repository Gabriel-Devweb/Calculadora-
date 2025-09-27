  import java.util.Scanner;

  public class calculadora {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite um número");
    int num1 = scanner.nextInt();
    System.out.println("Digite outro número");
    int num2 = scanner.nextInt();
    System.out.print("Escolha a operação (+, -, *, /): ");
    char operacao = scanner.next().charAt(0);
    int resultado;

    switch (operacao) {
      case '+':
        resultado = num1 + num2;
        System.out.println(resultado);
          break;
      case '-': 
        resultado = num1 - num2;
         System.out.println(resultado);
          break;
      case '*':
        resultado = num1 * num2;
         System.out.println(resultado);
          break;
      case '/':
        resultado = num1 / num2;
         System.out.println(resultado);
          break;
      case '%':
        resultado = num1 % num2;
         System.out.println(resultado);
          break;
      default:
        System.out.println("Operação inválida"); 
    }
    scanner.close();
  }
}