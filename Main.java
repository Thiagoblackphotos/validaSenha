import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a sua Senha");
        String senha = scanner.nextLine();

        if (validarSenha(senha)){
            System.out.println("Senha valida");
        } else { 
            System.out.println("senha negada");
        }



    }

    public static boolean validarSenha(String senha){
        if (senha.length() < 8){
            return false;
        }

        boolean letaraMaiuscula = false;
        boolean letaraMinuscula = false;
        boolean caracterEspecial = false;
        boolean digito = false;

        for (char c : senha.toCharArray()){
            if (Character.isUpperCase(c)){
                letaraMaiuscula = true;
            } else if (Character.isLowerCase(c)){
                letaraMinuscula = true;
            } else if (Character.isDigit(c)){
                digito = true;
            } else if (!Character.isLetterOrDigit(c)){
                caracterEspecial = true;
            }
        }

        return letaraMaiuscula && letaraMinuscula && digito && caracterEspecial;
    }
}