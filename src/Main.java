import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        QuestionBank.cargarPreguntas();
        Scanner input = new Scanner(System.in);

        //Vamos a pedir el nombre al usuario
        System.out.println("Introduzca su nombre de usuario:");
        String nombre = input.nextLine();

        //Validamos el nombre
        while (nombre.isBlank() || !nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ ]+")) {
            System.out.println("Nombre no válido. Introduzca un nombre que contenga solamente letras y espacios:");
            nombre = input.nextLine();
        }

        //Preguntar que categoria va a escoger
        System.out.println("Escoja una categoria para las preguntas:");
        System.out.println("1: Cuidado de perros");
        System.out.println("2: Cuidado de gatos");
        System.out.println("3: Salud y bienestar animal");
        System.out.println("4: Adopción y protectoras");
        System.out.println("5: Tenencia responsable");
        int categoria = input.nextInt();

        //Validacion de categoria
        while (categoria < 1 || categoria > 5) {
            System.out.println("Valor invalido, por favor introduzca un valor entre 1 y 5");
            categoria = input.nextInt();
        }

        //Categoria escogida
        String categoriaSeleccionada ="";
        if (categoria == 1) {
            System.out.println("Categoria 1 escogida");
            categoriaSeleccionada = "Cuidado de perros";
        } else if (categoria == 2) {
            System.out.println("Categoria 2 escogida");
            categoriaSeleccionada = "Cuidado de gatos";
        } else if (categoria == 3) {
            System.out.println("Categoria 3 escogida");
            categoriaSeleccionada = "Salud y bienestar animal";
        }  else if (categoria == 4) {
            System.out.println("Categoria 4 escogida");
            categoriaSeleccionada = "Adopción y protectoras";
        }  else if (categoria == 5) {
            System.out.println("Categoria 5 escogida");
            categoriaSeleccionada = "Tenencia responsable";
        } else {
            System.out.println("Categoria no escogida");
        }

        //Preguntamos cuantas preguntas tiene
        System.out.println("Introduzca la cantidad de preguntas entre 5 y 20:");
        int cantidadPreguntas = input.nextInt();

        //Comprobación del valor de cantidad de preguntas
        while (cantidadPreguntas < 5 || cantidadPreguntas > 20){
            System.out.println("Por favor, introduzca un número válido entre 5 y 20:");
            cantidadPreguntas = input.nextInt();
        }

        //Accedemos a las preguntas
        Question[] todasPreguntas = QuestionBank.getPreguntas();
        Question[] preguntasCategoria = new Question[20];
        int posicion = 0;
        for (int i = 0; i < todasPreguntas.length; i++) {
            if (todasPreguntas[i].getCategoria().equals(categoriaSeleccionada)) {
                preguntasCategoria[posicion] = todasPreguntas[i];
                posicion++;
            }
        }
        for (int i = 0; i < preguntasCategoria.length; i++) {
            System.out.println(preguntasCategoria[i].getTexto());
        }

        //Generador de numeros aleatorios
        Random random = new Random();
        Question[] preguntasPartida = new Question[cantidadPreguntas];
        for (int i = 0; i < cantidadPreguntas; i++) {
            int aleatorio = random.nextInt(preguntasCategoria.length);
        }
    }
}