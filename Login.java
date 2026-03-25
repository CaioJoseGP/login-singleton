import java.util.Random;

public class Login {
    private static Login instance;
    private String captchaCode;

    private Login() {

    }

    public static Login getInstance() {
        if(instance == null) {
            instance = new Login();
        }

        return instance;
    }

    public boolean validarLogin(Usuario usuario, String username, String password, String captcha) {
        return usuario.getUsername().equals(username) && 
            usuario.getPassword().equals(password) && 
            this.captchaCode.equals(captcha);
    }

    private String gerarCaptcha() {
        String alfaNumerico = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!@#$%";
        Random gerador = new Random();
        StringBuilder captcha = new StringBuilder();

        for(int i = 0; i <= 5; i++) {
            captcha.append(
                alfaNumerico.charAt(gerador.nextInt(alfaNumerico.length()))
            );
        }

        return captcha.toString();
    }

    public String getCaptcha() {
        this.captchaCode = gerarCaptcha();
        return this.captchaCode;
    }
}