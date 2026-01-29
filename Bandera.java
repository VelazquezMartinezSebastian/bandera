import java.util.Scanner;

public class Bandera {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean flag = false;

        System.out.print("Ingresa tu contraseña");
        String usuario = sc.nextLine();
        System.out.print("Ingresa contraseña");
        String contrasena = sc.nextLine();

        if (usuario.equals("Sebas") && contrasena.equals("123")){
            flag = true;

            if (flag == true) {
                System.out.print("Bienvenido");
                
            }
            }

        
        else 
            {System.out.print("Contraseña o usuario incorrecto");
        }
        }
    }
    
}
