
import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<GameRecord> historialPartidas = new ArrayList<>();

        QuizEngine quizEngine = new QuizEngine();

        // Cargar las preguntas
        QuestionBank.cargarPreguntas();

        // Pedir nombre del usuario
        System.out.println("Introduce tu nombre:");
        String nombreUsuario = input.nextLine();

        String volverJugar;

        do {

            // Seleccionar categoría
            System.out.println("\n--- SELECCIÓN DE CATEGORÍA ---");
            System.out.println("1. Cuidado de perros");
            System.out.println("2. Cuidado de gatos");
            System.out.println("3. Salud y bienestar animal");
            System.out.println("4. Adopción y protectoras");
            System.out.println("5. Tenencia responsable");

            System.out.println("Escoge una categoría (1-5):");
            int categoria = input.nextInt();

            String categoriaSeleccionada = "";

            // Comprobar categoría
            while (categoria < 1 || categoria > 5) {

                System.out.println("Categoría no válida. Escoge un número del 1 al 5:");
                categoria = input.nextInt();
            }

            if (categoria == 1) {
                categoriaSeleccionada = "Cuidado de perros";
            } else if (categoria == 2) {
                categoriaSeleccionada = "Cuidado de gatos";
            } else if (categoria == 3) {
                categoriaSeleccionada = "Salud y bienestar animal";
            } else if (categoria == 4) {
                categoriaSeleccionada = "Adopción y protectoras";
            } else if (categoria == 5) {
                categoriaSeleccionada = "Tenencia responsable";
            }

            // Pedir cantidad de preguntas
            System.out.println("¿Cuántas preguntas quieres responder? (5-20)");
            int cantidadPreguntas = input.nextInt();

            while (cantidadPreguntas < 5 || cantidadPreguntas > 20) {

                System.out.println("Introduce una cantidad entre 5 y 20:");
                cantidadPreguntas = input.nextInt();
            }

            // Obtener todas las preguntas
            Question[] todasPreguntas = QuestionBank.getPreguntas();

            // Crear array con las preguntas de la categoría seleccionada
            Question[] preguntasCategoria = new Question[20];

            int posicion = 0;

            for (int i = 0; i < todasPreguntas.length; i++) {

                if (todasPreguntas[i].getCategoria().equals(categoriaSeleccionada)) {
                    preguntasCategoria[posicion] = todasPreguntas[i];
                    posicion++;
                }
            }

            // Seleccionar preguntas mediante QuizEngine
            Question[] preguntasPartida = quizEngine.seleccionarPreguntas(
                    preguntasCategoria,
                    cantidadPreguntas
            );

            // Contadores
            int aciertos = 0;
            int errores = 0;

            // Comenzar partida
            System.out.println("\n--- COMIENZA EL QUIZ ---");

            for (int i = 0; i < preguntasPartida.length; i++) {

                System.out.println("\nPregunta " + (i + 1));
                System.out.println(preguntasPartida[i].getTexto());

                // Mostrar respuestas
                for (int j = 0; j < preguntasPartida[i].getRespuestas().length; j++) {

                    System.out.println(
                            preguntasPartida[i].getRespuestas()[j].getLetra()
                                    + ") "
                                    + preguntasPartida[i].getRespuestas()[j].getTexto()
                    );
                }

                // Pedir respuesta
                System.out.println("Introduce tu respuesta (A, B o C):");
                String respuestaUsuario = input.next().toUpperCase();

                // Validar respuesta
                while (!respuestaUsuario.equals("A") &&
                        !respuestaUsuario.equals("B") &&
                        !respuestaUsuario.equals("C")) {

                    System.out.println("Respuesta no válida. Introduce A, B o C:");
                    respuestaUsuario = input.next().toUpperCase();
                }

                // Comprobar respuesta mediante QuizEngine
                boolean respuestaCorrecta = quizEngine.comprobarRespuesta(
                        preguntasPartida[i],
                        respuestaUsuario.charAt(0)
                );

                if (respuestaCorrecta) {
                    System.out.println("¡Respuesta correcta!");
                    aciertos++;
                } else {
                    System.out.println("Respuesta incorrecta.");
                    errores++;
                }
            }

            // Calcular porcentaje mediante QuizEngine
            double porcentaje = quizEngine.calcularPorcentaje(
                    aciertos,
                    cantidadPreguntas
            );

            // Mostrar resultados
            System.out.println("\n--- RESULTADOS ---");
            System.out.println("Usuario: " + nombreUsuario);
            System.out.println("Categoría: " + categoriaSeleccionada);
            System.out.println("Aciertos: " + aciertos);
            System.out.println("Errores: " + errores);
            System.out.printf("Porcentaje: %.2f%%%n", porcentaje);

            // Mostrar mensaje mediante QuizEngine
            System.out.println(quizEngine.obtenerMensaje(porcentaje));

            // Guardar estadísticas de la partida
            GameRecord partida = new GameRecord(
                    nombreUsuario,
                    LocalDateTime.now(),
                    aciertos,
                    errores
            );

            historialPartidas.add(partida);

            // Preguntar si quiere volver a jugar
            System.out.println("\n¿Quieres jugar otra vez? (S/N)");
            volverJugar = input.next().toUpperCase();

            while (!volverJugar.equals("S") && !volverJugar.equals("N")) {

                System.out.println("Respuesta no válida. Introduce S o N:");
                volverJugar = input.next().toUpperCase();
            }

        } while (volverJugar.equals("S"));

        System.out.println("\n¡Gracias por jugar, " + nombreUsuario + "!");
        System.out.println("¡Esperamos que hayas aprendido algo nuevo sobre los animales!");

        // Mostrar historial de partidas
        System.out.println("\n--- HISTORIAL DE PARTIDAS ---");

        if (historialPartidas.isEmpty()) {

            System.out.println("No se han registrado partidas.");

        } else {

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

            for (int i = 0; i < historialPartidas.size(); i++) {

                System.out.println("\nPartida " + (i + 1));

                System.out.println("Usuario: "
                        + historialPartidas.get(i).getNombre());

                System.out.println("Fecha y hora: "
                        + historialPartidas.get(i).getFechaHora().format(formato));

                System.out.println("Aciertos: "
                        + historialPartidas.get(i).getCorrectas());

                System.out.println("Errores: "
                        + historialPartidas.get(i).getIncorrectas());
            }
        }

        input.close();
    }
}
