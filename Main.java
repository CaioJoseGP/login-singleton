import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Usuario usuarioCadastrado = new Usuario("dev_mestre", "java123");
        Login sistema = Login.getInstance();

        System.out.println("=== SISTEMA DE LOGIN SINGLETON ===");
        System.out.print("Digite o usuário: ");
        String userDigitado = scanner.nextLine();

        System.out.print("Digite a senha: ");
        String passDigitado = scanner.nextLine();

        String captchaGerado = sistema.getCaptcha();
        System.out.println("\n\nCAPTCHA: [" + captchaGerado + "]");
        System.out.println("----------------------------------");

        System.out.print("Digite o código captcha: ");
        String captchaDigitado = scanner.nextLine();

        boolean logado = sistema.validarLogin(
            usuarioCadastrado, 
            userDigitado, 
            passDigitado, 
            captchaDigitado
        );

        System.out.println("\n----------------------------------");
        if (logado) {
            System.out.println("ACESSO PERMITIDO! Bem-vindo ao sistema.");
        } else {
            System.out.println("ACESSO NEGADO! Usuário, senha ou captcha incorretos.");
        }
        
        scanner.close();
    }
}