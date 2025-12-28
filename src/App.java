public class App {
    
    public static boolean Primo(int n){
        if (n < 2) {
            return false;
        }
        for(int i = 2; i < Math.sqrt(n); i++){
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) throws Exception {
        int[] numeros = new int[10];
        int[] primo = new int[10];
        int[] noprimo = new int[10];

        int ContradorPrimo = 0;
        int ContradorNoPrimo = 0;

        for(int i = 0; i < numeros.length; i++){
            System.out.print("Introduce el numero "+ i +": ");
            numeros[i] = Integer.parseInt(System.console().readLine());
        }

        System.out.println("\nÍNDICE | VLAOR");
        System.out.println("----------------");
        for(int i = 0; i < numeros.length; i++){
            System.out.printf(" %2d | %3d%n", i , numeros[i]);
        }

        for(int n : numeros){
            if (Primo(n)) {
                primo[ContradorPrimo++] = n;
            }else{
                noprimo[ContradorNoPrimo++] = n;
            }
        }

        int indice = 0;

        for(int i = 0; i < ContradorPrimo; i++){
            numeros[indice++] = primo[i];
        }

        for(int i = 0; i < ContradorNoPrimo; i++){
            numeros[indice++] = noprimo[i];
        }

        System.out.println("\nARRAY REORDENADO (ORDENADO):");
        System.out.println("ÍNDICE | VALOR");
        System.out.println("--------------");
        for(int i = 0; i < numeros.length; i++){
            System.out.printf(" %2d | %3d%n", i, numeros[i]);
        }
    }
}
