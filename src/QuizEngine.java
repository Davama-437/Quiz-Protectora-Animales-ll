
import java.util.Random;

public class QuizEngine {

    private Random random;

    public QuizEngine() {
        random = new Random();
    }

    // Seleccionar preguntas aleatorias sin repetir
    public Question[] seleccionarPreguntas(Question[] preguntasCategoria, int cantidadPreguntas) {

        Question[] preguntasPartida = new Question[cantidadPreguntas];
        boolean[] preguntasUtilizadas = new boolean[preguntasCategoria.length];

        for (int i = 0; i < cantidadPreguntas; i++) {
            int aleatorio = random.nextInt(preguntasCategoria.length);
            while (preguntasUtilizadas[aleatorio]) {
                aleatorio = random.nextInt(preguntasCategoria.length);
            }
            preguntasUtilizadas[aleatorio] = true;
            preguntasPartida[i] = preguntasCategoria[aleatorio];
        }

        return preguntasPartida;
    }

    // Comprobar si la respuesta seleccionada es correcta
    public boolean comprobarRespuesta(Question pregunta, char respuestaUsuario) {

        for (Answer respuesta : pregunta.getRespuestas()) {
            if (Character.toUpperCase(respuesta.getLetra()) == Character.toUpperCase(respuestaUsuario)) {
                return respuesta.getRespuesta();
            }
        }
        return false;
    }

    // Calcular el porcentaje de aciertos
    public double calcularPorcentaje(int correctas, int totalPreguntas) {
        if (totalPreguntas == 0) {
            return 0;
        }
        return (double) correctas / totalPreguntas * 100;
    }

    // Obtener un mensaje según el porcentaje obtenido
    public String obtenerMensaje(double porcentaje) {

        if (porcentaje <= 33) {
            return "¡Sigue aprendiendo! Cada partida es una oportunidad para mejorar.";
        } else if (porcentaje <= 66) {
            return "¡Buen trabajo! Vas por buen camino.";
        } else if (porcentaje < 100) {
            return "¡Muy bien! Tienes bastantes conocimientos.";
        } else {
            return "¡Perfecto! Has conseguido todas las respuestas correctas.";
        }
    }
}
