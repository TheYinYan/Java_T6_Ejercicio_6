public class App {
    public static void main(String[] args) throws Exception {
        int num = (int) (Math.random() * 101);
        boolean salir = false;
        int numUser = 0;
        int oportunidades = 5;
        System.out.println("""
                Estoy pensando un numero del 0 al 100, intenta adivinarlo.
                Tienes 5 oportunidades.""");
        do {
            numUser = Integer.parseInt(System.console().readLine("Introduce el número: "));
            if (numUser == num) {
                System.out.println("¡Enhorabuena! ¡has acertado");
                salir = true;
            } else {
                oportunidades--;
                if (oportunidades == 0) {
                    System.out.printf("Lo siento, no has acertado, estaba pensando en %d%n", num);
                    salir = true;
                } else {
                    System.out.printf("Te quedan %d opotunidades%n", oportunidades);

                    System.out.printf("El numero que estoy pensando es " + ((num > numUser) ? "mayor" : "menor") + " que %d%n", numUser);

                }
            }
        } while (!salir);
    }
}
