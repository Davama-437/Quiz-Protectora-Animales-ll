import java.lang.reflect.AnnotatedWildcardType;

public class QuestionBank {

    private static Question[] preguntas;

    public static void cargarPreguntas(){
       preguntas = new Question[100];
       //Categoria: Cuidado de perros
           //Pregunta 1
       Answer respuestaA = new Answer ('A',"Una vez a la semana",false);
       Answer respuestaB = new Answer ('B',"Varias veces al dia",true);
       Answer respuestaC = new Answer ('C',"Solo cuando tiene hambre",false);
       Answer[] respuestas = {respuestaA, respuestaB,respuestaC};
       Question pregunta1 = new Question("¿Cuántas veces al día necesita salir a pasear el perro?","Cuidado de perros",respuestas);
       preguntas[0] = pregunta1;

          //Pregunta 2
        Answer respuestaA2 = new Answer ('A',"Agua limpia y fresca",true);
        Answer respuestaB2 = new Answer ('B',"Leche",false);
        Answer respuestaC2 = new Answer ('C',"Dulces",false);
        Answer[] respuestas2 = {respuestaA2, respuestaB2,respuestaC2};
        Question pregunta2 = new Question ("¿Qué debemos tener siempre disponible un perro?","Cuidado de perros",respuestas2);
        preguntas[1] = pregunta2;

           //Pregunta 3
        Answer respuestaA3 = new Answer ('A',"Esperar varios meses", false);
        Answer respuestaB3 = new Answer ('B',"Darle medicamentos humanos",false);
        Answer respuestaC3 = new Answer ('C',"Llevarlo al veterinario", true);
        Answer[] respuestas3 = {respuestaA3, respuestaB3,respuestaC3};
        Question pregunta3 = new Question ("¿Qué debemos hacer si nuestro perro está enfermo?","Cuidado de perros",respuestas3);
        preguntas[2] = pregunta3;

           //Pregunta 4
        Answer respuestaA4 = new Answer ('A',"Para mantener limpios los espacios públicos",true);
        Answer respuestaB4 = new Answer ('B',"Para que otros perros puedan comerlos", false);
        Answer respuestaC4 = new Answer ('C', "Porque los perros no pueden hacer sus necesidades", false);
        Answer[] respuestas4 = {respuestaA4, respuestaB4,respuestaC4};
        Question pregunta4 = new Question ("¿Por qué debemos recoger los excrementos de nuestro perro?","Cuidado de perros",respuestas4);
        preguntas[3] = pregunta4;

           //Pregunta 5
        Answer respuestaA5 = new Answer ('A', "Adoptarlo sin pensarlo", false);
        Answer respuestaB5 = new Answer ('B', "Asegurarnos de que podemos asumir sus cuidados", true);
        Answer respuestaC5 = new Answer ('C', "Elegirlo únicamente por su aspecto",false);
        Answer[] respuestas5 = {respuestaA5, respuestaB5,respuestaC5};
        Question pregunta5 = new Question ("¿Qué debemos hacer antes de adoptar un perro?","Cuidado de perros",respuestas5);
        preguntas[4] = pregunta5;

           //Pregunta 6
        Answer respuestaA6 = new Answer ('A', "Chocolate",true);
        Answer respuestaB6 = new Answer ('B', "Zanahoria",false);
        Answer respuestaC6 = new Answer ('C',"Manzana sin semillas",false);
        Answer[] respuestas6 = {respuestaA6,respuestaB6,respuestaC6};
        Question pregunta6 = new Question  ("¿Que alimento es peligroso para los perros?","Cuidado de perros",respuestas6);
        preguntas[5] = pregunta6;

           //Pregunta 7
        Answer respuestaA7 = new Answer ('A', "Para cambiar el color de su pelo", false);
        Answer respuestaB7 = new Answer ('B',"Para evitar que necesite bañarse", false);
        Answer respuestaC7 = new Answer ('C',"Para mantener su pelaje limpio y saludable", true);
        Answer[] respuestas7 = {respuestaA7, respuestaB7,respuestaC7};
        Question pregunta7 = new Question ("¿Por qué es importante cepillar a nuestro perro?", "Cuidado de perros",respuestas7);
        preguntas[6] = pregunta7;

           //Pregunta 8
        Answer respuestaA8 = new Answer ('A', "Ignorarlo", false);
        Answer respuestaB8 = new Answer ('B', "Avisar a una protectora o avisar a las autoridades", true);
        Answer respuestaC8 = new Answer ('C', "Dejarlo en cualquier lugar", false);
        Answer[] respuestas8 = {respuestaA8, respuestaB8,respuestaC8};
        Question preguntas8 = new Question ("¿Qué debemos hacer si encontramos un perro abandonado?","Cuidado de perros",respuestas8 );
        preguntas[7] = preguntas8;

           //Pregunta 9
        Answer respuestaA9 = new Answer ('A',"Un lugar tranquilo y cómodo",true);
        Answer respuestaB9 = new Answer ('B',"Dormir siempre en la calle", false);
        Answer respuestaC9 = new Answer ('C',"No tener zona propia", false);
        Answer[] respuestas9 = {respuestaA9, respuestaB9, respuestaC9};
        Question pregunta9 = new Question ("¿Qué necesita un perro para descansar correctamente?","Cuidado de perros",respuestas9 );
        preguntas[8] = pregunta9;

          //Pregunta 10
        Answer respuestaA10 = new Answer ('A', "Solamente para que haga sus necesidades", false);
        Answer respuestaB10 = new Answer ('B',"Para mantenerlo encerrado después", false);
        Answer respuestaC10 = new Answer ('C',"Para que haga ejercicio y explore su entorno", true);
        Answer[] respuestas10 = {respuestaA10, respuestaB10, respuestaC10};
        Question pregunta10 = new Question ("¿Por qué debemos pasear a nuestro perro?", "Cuidado de perros",respuestas10 );
        preguntas[9] = pregunta10;

          //Pregunta 11
        Answer respuestaA11 = new Answer ('A',"Evitarlas siempre", false);
        Answer respuestaB11 = new Answer ('B',"Seguir las recomendaciones veterinarias", true);
        Answer respuestaC11 = new Answer ('C', "Administrarlas únicamente cuando sea mayor", false);
        Answer[] respuestas11 = {respuestaA11, respuestaB11, respuestaC11};
        Question pregunta11 = new Question ("¿Qué debemos hacer con las vacunas de nuestro perro?", "Cuidado de perros",respuestas11 );
        preguntas[10] = pregunta11;

          //Pregunta 12
        Answer respuestaA12 = new Answer ('A', "Gritarle y asustarlo", false);
        Answer respuestaB12 = new Answer ('B',"Castigarlo físicamente", false);
        Answer respuestaC12 = new Answer ('C',"Educarlo con paciencia y refuerzo positivo",true);
        Answer[] respuestas12 = {respuestaA12, respuestaB12, respuestaC12};
        Question pregunta12 = new Question ("¿Cómo debemos tratar a nuestro perro cuando hace algo mal?", "Cuidado de perros",respuestas12 );
        preguntas[11] = pregunta12;

          //Pregunta 13
        Answer respuestaA13 = new Answer ('A',"Asegurarnos de que tendrá sus necesidades cubiertas y evitar periodos excesivos",true);
        Answer respuestaB13 = new Answer ('B',"Dejarlo sin agua", false);
        Answer respuestaC13 = new Answer ('C',"Encerrarlo en un espacio muy pequeño",false);
        Answer[] respuestas13 = {respuestaA13, respuestaB13, respuestaC13};
        Question pregunta13 = new Question ("¿Qué debemos hacer antes de dejar a nuestro perro solo durante muchas horas?","Cuidado de perros",respuestas13);
        preguntas[12] = pregunta13;

          //Pregunta 14
        Answer respuestaA14 = new Answer ('A',"Para controlar su alimentación", false);
        Answer respuestaB14 = new Answer ('B',"Para identificarlo y ayudar a localizar a su responsable",true);
        Answer respuestaC14 = new Answer ('C',"Para medir su temperatura",false);
        Answer[]respuestas14 = {respuestaA14, respuestaB14};
        Question pregunta14 = new Question ("¿Para qué sirve el microchip de un perro?","Cuidado de perros",respuestas14);
        preguntas[13] = pregunta14;

           //Pregunta 15
        Answer respuestaA15 = new Answer ('A',"Pasearlo durante las horas de más sol",false);
        Answer respuestaB15 = new Answer ('B',"Evitar darle agua", false);
        Answer respuestaC15 = new Answer ('C',"Proporcionarle sombra, agua y evitar las horas de más calor", true);
        Answer[] respuestas15 = {respuestaA15, respuestaB15};
        Question pregunta15 = new Question("¿Qué debemos hacer durante los días de mucho sol?","Cuidado de perros",respuestas15);
        preguntas[14] = pregunta15;



    }
}

