public class QuestionBank {

    private static Question[] preguntas;

    public static void cargarPreguntas() {
        preguntas = new Question[100];
//Categoria: Cuidado de perros
//Pregunta 1
     Answer respuestaA = new Answer('A', "Una vez a la semana", false);
     Answer respuestaB = new Answer('B', "Varias veces al dia", true);
     Answer respuestaC = new Answer('C', "Solo cuando tiene hambre", false);
     Answer[] respuestas = {respuestaA, respuestaB, respuestaC};
     Question pregunta1 = new Question("¿Cuántas veces al día necesita salir a pasear el perro?", "Cuidado de perros", respuestas);
     preguntas[0] = pregunta1;

//Pregunta 2
     Answer respuestaA2 = new Answer('A', "Agua limpia y fresca", true);
     Answer respuestaB2 = new Answer('B', "Leche", false);
     Answer respuestaC2 = new Answer('C', "Dulces", false);
     Answer[] respuestas2 = {respuestaA2, respuestaB2, respuestaC2};
     Question pregunta2 = new Question("¿Qué debemos tener siempre disponible un perro?", "Cuidado de perros", respuestas2);
     preguntas[1] = pregunta2;

//Pregunta 3
     Answer respuestaA3 = new Answer('A', "Esperar varios meses", false);
     Answer respuestaB3 = new Answer('B', "Darle medicamentos humanos", false);
     Answer respuestaC3 = new Answer('C', "Llevarlo al veterinario", true);
     Answer[] respuestas3 = {respuestaA3, respuestaB3, respuestaC3};
     Question pregunta3 = new Question("¿Qué debemos hacer si nuestro perro está enfermo?", "Cuidado de perros", respuestas3);
     preguntas[2] = pregunta3;

//Pregunta 4
     Answer respuestaA4 = new Answer('A', "Para mantener limpios los espacios públicos", true);
     Answer respuestaB4 = new Answer('B', "Para que otros perros puedan comerlos", false);
     Answer respuestaC4 = new Answer('C', "Porque los perros no pueden hacer sus necesidades", false);
     Answer[] respuestas4 = {respuestaA4, respuestaB4, respuestaC4};
     Question pregunta4 = new Question("¿Por qué debemos recoger los excrementos de nuestro perro?", "Cuidado de perros", respuestas4);
     preguntas[3] = pregunta4;

//Pregunta 5
     Answer respuestaA5 = new Answer('A', "Adoptarlo sin pensarlo", false);
     Answer respuestaB5 = new Answer('B', "Asegurarnos de que podemos asumir sus cuidados", true);
     Answer respuestaC5 = new Answer('C', "Elegirlo únicamente por su aspecto", false);
     Answer[] respuestas5 = {respuestaA5, respuestaB5, respuestaC5};
     Question pregunta5 = new Question("¿Qué debemos hacer antes de adoptar un perro?", "Cuidado de perros", respuestas5);
     preguntas[4] = pregunta5;

//Pregunta 6
     Answer respuestaA6 = new Answer('A', "Chocolate", true);
     Answer respuestaB6 = new Answer('B', "Zanahoria", false);
     Answer respuestaC6 = new Answer('C', "Manzana sin semillas", false);
     Answer[] respuestas6 = {respuestaA6, respuestaB6, respuestaC6};
     Question pregunta6 = new Question("¿Que alimento es peligroso para los perros?", "Cuidado de perros", respuestas6);
     preguntas[5] = pregunta6;

//Pregunta 7
     Answer respuestaA7 = new Answer('A', "Para cambiar el color de su pelo", false);
     Answer respuestaB7 = new Answer('B', "Para evitar que necesite bañarse", false);
     Answer respuestaC7 = new Answer('C', "Para mantener su pelaje limpio y saludable", true);
     Answer[] respuestas7 = {respuestaA7, respuestaB7, respuestaC7};
     Question pregunta7 = new Question("¿Por qué es importante cepillar a nuestro perro?", "Cuidado de perros", respuestas7);
     preguntas[6] = pregunta7;

//Pregunta 8
     Answer respuestaA8 = new Answer('A', "Ignorarlo", false);
     Answer respuestaB8 = new Answer('B', "Avisar a una protectora o avisar a las autoridades", true);
     Answer respuestaC8 = new Answer('C', "Dejarlo en cualquier lugar", false);
     Answer[] respuestas8 = {respuestaA8, respuestaB8, respuestaC8};
     Question pregunta8 = new Question("¿Qué debemos hacer si encontramos un perro abandonado?", "Cuidado de perros", respuestas8);
     preguntas[7] = pregunta8;

//Pregunta 9
     Answer respuestaA9 = new Answer('A', "Un lugar tranquilo y cómodo", true);
     Answer respuestaB9 = new Answer('B', "Dormir siempre en la calle", false);
     Answer respuestaC9 = new Answer('C', "No tener zona propia", false);
     Answer[] respuestas9 = {respuestaA9, respuestaB9, respuestaC9};
     Question pregunta9 = new Question("¿Qué necesita un perro para descansar correctamente?", "Cuidado de perros", respuestas9);
     preguntas[8] = pregunta9;

//Pregunta 10
     Answer respuestaA10 = new Answer('A', "Solamente para que haga sus necesidades", false);
     Answer respuestaB10 = new Answer('B', "Para mantenerlo encerrado después", false);
     Answer respuestaC10 = new Answer('C', "Para que haga ejercicio y explore su entorno", true);
     Answer[] respuestas10 = {respuestaA10, respuestaB10, respuestaC10};
     Question pregunta10 = new Question("¿Por qué debemos pasear a nuestro perro?", "Cuidado de perros", respuestas10);
     preguntas[9] = pregunta10;

//Pregunta 11
     Answer respuestaA11 = new Answer('A', "Evitarlas siempre", false);
     Answer respuestaB11 = new Answer('B', "Seguir las recomendaciones veterinarias", true);
     Answer respuestaC11 = new Answer('C', "Administrarlas únicamente cuando sea mayor", false);
     Answer[] respuestas11 = {respuestaA11, respuestaB11, respuestaC11};
     Question pregunta11 = new Question("¿Qué debemos hacer con las vacunas de nuestro perro?", "Cuidado de perros", respuestas11);
     preguntas[10] = pregunta11;

//Pregunta 12
     Answer respuestaA12 = new Answer('A', "Gritarle y asustarlo", false);
     Answer respuestaB12 = new Answer('B', "Castigarlo físicamente", false);
     Answer respuestaC12 = new Answer('C', "Educarlo con paciencia y refuerzo positivo", true);
     Answer[] respuestas12 = {respuestaA12, respuestaB12, respuestaC12};
     Question pregunta12 = new Question("¿Cómo debemos tratar a nuestro perro cuando hace algo mal?", "Cuidado de perros", respuestas12);
     preguntas[11] = pregunta12;

//Pregunta 13
     Answer respuestaA13 = new Answer('A', "Asegurarnos de que tendrá sus necesidades cubiertas y evitar periodos excesivos", true);
     Answer respuestaB13 = new Answer('B', "Dejarlo sin agua", false);
     Answer respuestaC13 = new Answer('C', "Encerrarlo en un espacio muy pequeño", false);
     Answer[] respuestas13 = {respuestaA13, respuestaB13, respuestaC13};
     Question pregunta13 = new Question("¿Qué debemos hacer antes de dejar a nuestro perro solo durante muchas horas?", "Cuidado de perros", respuestas13);
     preguntas[12] = pregunta13;

//Pregunta 14
     Answer respuestaA14 = new Answer('A', "Para controlar su alimentación", false);
     Answer respuestaB14 = new Answer('B', "Para identificarlo y ayudar a localizar a su responsable", true);
     Answer respuestaC14 = new Answer('C', "Para medir su temperatura", false);
     Answer[] respuestas14 = {respuestaA14, respuestaB14,respuestaC14};
     Question pregunta14 = new Question("¿Para qué sirve el microchip de un perro?", "Cuidado de perros", respuestas14);
     preguntas[13] = pregunta14;

//Pregunta 15
     Answer respuestaA15 = new Answer('A', "Pasearlo durante las horas de más sol", false);
     Answer respuestaB15 = new Answer('B', "Evitar darle agua", false);
     Answer respuestaC15 = new Answer('C', "Proporcionarle sombra, agua y evitar las horas de más calor", true);
     Answer[] respuestas15 = {respuestaA15, respuestaB15,respuestaC15};
     Question pregunta15 = new Question("¿Qué debemos hacer durante los días de mucho sol?", "Cuidado de perros", respuestas15);
     preguntas[14] = pregunta15;

// Pregunta 16
     Answer respuesta16A = new Answer('A', "Ayudarle a relacionarse de forma positiva con personas y otros animales", true);
     Answer respuesta16B = new Answer('B', "Enseñarle a vivir siempre encerrado", false);
     Answer respuesta16C = new Answer('C', "Evitar que conozca otros entornos", false);
     Answer[] respuestas16 = {respuesta16A, respuesta16B, respuesta16C};
     preguntas[15] = new Question("¿Qué significa socializar a un perro?", "Cuidado de perros", respuestas16);

// Pregunta 17
     Answer respuesta17A = new Answer('A', "Obligarlo a enfrentarse a lo que le asusta", false);
     Answer respuesta17B = new Answer('B', "Tener paciencia y respetar sus límites", true);
     Answer respuesta17C = new Answer('C', "Reírnos de él", false);
     Answer[] respuestas17 = {respuesta17A, respuesta17B, respuesta17C};
     preguntas[16] = new Question("¿Qué debemos hacer si nuestro perro tiene miedo?", "Cuidado de perros", respuestas17);

// Pregunta 18
     Answer respuesta18A = new Answer('A', "Nunca revisarlas", false);
     Answer respuesta18B = new Answer('B', "Cortarlas todas las semanas sin comprobar su longitud", false);
     Answer respuesta18C = new Answer('C', "Revisarlas y acudir a un profesional si necesitan mantenimiento", true);
     Answer[] respuestas18 = {respuesta18A, respuesta18B, respuesta18C};
     preguntas[17] = new Question("¿Qué debemos hacer con las uñas de nuestro perro?", "Cuidado de perros", respuestas18);

// Pregunta 19
     Answer respuesta19A = new Answer('A', "Avisar de su desaparición y contactar con las autoridades y protectoras", true);
     Answer respuesta19B = new Answer('B', "Esperar sin hacer nada", false);
     Answer respuesta19C = new Answer('C', "Comprar otro perro", false);
     Answer[] respuestas19 = {respuesta19A, respuesta19B, respuesta19C};
     preguntas[18] = new Question("¿Qué debemos hacer si nuestro perro se pierde?", "Cuidado de perros", respuestas19);

// Pregunta 20
     Answer respuesta20A = new Answer('A', "Tenerlo únicamente como decoración", false);
     Answer respuesta20B = new Answer('B', "Dedicarle tiempo, atención, cuidados y cariño durante toda su vida", true);
     Answer respuesta20C = new Answer('C', "Dejar que se cuide solo", false);
     Answer[] respuestas20 = {respuesta20A, respuesta20B, respuesta20C};
     preguntas[19] = new Question("¿Cuál es una responsabilidad importante al tener un perro?", "Cuidado de perros", respuestas20);

//Categoria 2      Cuidado de gatos
// Pregunta 21
     Answer respuesta21A = new Answer('A', "Agua limpia y fresca", true);
     Answer respuesta21B = new Answer('B', "Leche de vaca", false);
     Answer respuesta21C = new Answer('C', "Solo agua una vez al día", false);
     Answer[] respuestas21 = {respuesta21A, respuesta21B, respuesta21C};
     preguntas[20] = new Question("¿Qué necesita un gato para beber?", "Cuidado de gatos", respuestas21);

// Pregunta 22
     Answer respuesta22A = new Answer('A', "Para que duerma", false);
     Answer respuesta22B = new Answer('B', "Para que haga sus necesidades", true);
     Answer respuesta22C = new Answer('C', "Para guardar sus juguetes", false);
     Answer[] respuestas22 = {respuesta22A, respuesta22B, respuesta22C};
     preguntas[21] = new Question("¿Para qué sirve el arenero de un gato?", "Cuidado de gatos", respuestas22);

// Pregunta 23
     Answer respuesta23A = new Answer('A', "Una vez al mes", false);
     Answer respuesta23B = new Answer('B', "Solo cuando huela mucho", false);
     Answer respuesta23C = new Answer('C', "Retirando los desechos diariamente", true);
     Answer[] respuestas23 = {respuesta23A, respuesta23B, respuesta23C};
     preguntas[22] = new Question("¿Con qué frecuencia debemos limpiar el arenero?", "Cuidado de gatos", respuestas23);

// Pregunta 24
     Answer respuesta24A = new Answer('A', "Chocolate", true);
     Answer respuesta24B = new Answer('B', "Comida específica para gatos", false);
     Answer respuesta24C = new Answer('C', "Alimento húmedo para gatos", false);
     Answer[] respuestas24 = {respuesta24A, respuesta24B, respuesta24C};
     preguntas[23] = new Question("¿Qué alimento debemos evitar dar a nuestro gato?", "Cuidado de gatos", respuestas24);

// Pregunta 25
     Answer respuesta25A = new Answer('A', "Para afilar sus dientes", false);
     Answer respuesta25B = new Answer('B', "Para cuidar sus uñas y marcar su territorio", true);
     Answer respuesta25C = new Answer('C', "Para limpiar sus orejas", false);
     Answer[] respuestas25 = {respuesta25A, respuesta25B, respuesta25C};
     preguntas[24] = new Question("¿Por qué necesitan rascar los gatos?", "Cuidado de gatos", respuestas25);

// Pregunta 26
     Answer respuesta26A = new Answer('A', "Juguetes adecuados y rascadores", true);
     Answer respuesta26B = new Answer('B', "Objetos pequeños que pueda tragarse", false);
     Answer respuesta26C = new Answer('C', "Productos de limpieza", false);
     Answer[] respuestas26 = {respuesta26A, respuesta26B, respuesta26C};
     preguntas[25] = new Question("¿Qué podemos ofrecer a nuestro gato para que se entretenga?", "Cuidado de gatos", respuestas26);

// Pregunta 27
     Answer respuesta27A = new Answer('A', "Ignorarlo durante varios días", false);
     Answer respuesta27B = new Answer('B', "Cambiarle toda la comida sin consultar", false);
     Answer respuesta27C = new Answer('C', "Consultar con un veterinario", true);
     Answer[] respuestas27 = {respuesta27A, respuesta27B, respuesta27C};
     preguntas[26] = new Question("¿Qué debemos hacer si nuestro gato deja de comer?", "Cuidado de gatos", respuestas27);

// Pregunta 28
     Answer respuesta28A = new Answer('A', "Sí, siempre", false);
     Answer respuesta28B = new Answer('B', "No, puede exponerse a peligros", true);
     Answer respuesta28C = new Answer('C', "Solo durante la noche", false);
     Answer[] respuestas28 = {respuesta28A, respuesta28B, respuesta28C};
     preguntas[27] = new Question("¿Es recomendable dejar salir a un gato al exterior sin protección?", "Cuidado de gatos", respuestas28);

// Pregunta 29
     Answer respuesta29A = new Answer('A', "Para eliminar pelo muerto y evitar nudos", true);
     Answer respuesta29B = new Answer('B', "Para que no necesite comer", false);
     Answer respuesta29C = new Answer('C', "Para que duerma más", false);
     Answer[] respuestas29 = {respuesta29A, respuesta29B, respuesta29C};
     preguntas[28] = new Question("¿Por qué es importante cepillar a algunos gatos?", "Cuidado de gatos", respuestas29);

// Pregunta 30
     Answer respuesta30A = new Answer('A', "Ignorarlo", false);
     Answer respuesta30B = new Answer('B', "Arrancárselas", false);
     Answer respuesta30C = new Answer('C', "Consultar cómo cortarlas de forma segura", true);
     Answer[] respuestas30 = {respuesta30A, respuesta30B, respuesta30C};
     preguntas[29] = new Question("¿Qué debemos hacer si nuestro gato tiene las uñas demasiado largas?", "Cuidado de gatos", respuestas30);

// Pregunta 31
     Answer respuesta31A = new Answer('A', "Que siempre está enfermo", false);
     Answer respuesta31B = new Answer('B', "Puede expresar bienestar, aunque también otras emociones", true);
     Answer respuesta31C = new Answer('C', "Que tiene hambre siempre", false);
     Answer[] respuestas31 = {respuesta31A, respuesta31B, respuesta31C};
     preguntas[30] = new Question("¿Qué significa que un gato ronronee?", "Cuidado de gatos", respuestas31);

// Pregunta 32
     Answer respuesta32A = new Answer('A', "Utilizar un transportín adecuado", true);
     Answer respuesta32B = new Answer('B', "Llevarlo suelto en el coche", false);
     Answer respuesta32C = new Answer('C', "Transportarlo en una bolsa abierta", false);
     Answer[] respuestas32 = {respuesta32A, respuesta32B, respuesta32C};
     preguntas[31] = new Question("¿Qué debemos hacer para transportar a un gato de forma segura?", "Cuidado de gatos", respuestas32);

// Pregunta 33
     Answer respuesta33A = new Answer('A', "Para que pueda escaparse", false);
     Answer respuesta33B = new Answer('B', "Para evitar que coma", false);
     Answer respuesta33C = new Answer('C', "Para observar su entorno y sentirse seguro", true);
     Answer[] respuestas33 = {respuesta33A, respuesta33B, respuesta33C};
     preguntas[32] = new Question("¿Por qué es importante que un gato tenga lugares elevados?", "Cuidado de gatos", respuestas33);

// Pregunta 34
     Answer respuesta34A = new Answer('A', "Obligarlo a salir", false);
     Answer respuesta34B = new Answer('B', "Respetar su espacio y observar su comportamiento", true);
     Answer respuesta34C = new Answer('C', "Gritarle para que salga", false);
     Answer[] respuestas34 = {respuesta34A, respuesta34B, respuesta34C};
     preguntas[33] = new Question("¿Qué debemos hacer si nuestro gato se esconde constantemente y parece asustado?", "Cuidado de gatos", respuestas34);

// Pregunta 35
     Answer respuesta35A = new Answer('A', "Para protegerlo frente a determinadas enfermedades", true);
     Answer respuesta35B = new Answer('B', "Para que tenga más pelo", false);
     Answer respuesta35C = new Answer('C', "Para que no necesite comer", false);
     Answer[] respuestas35 = {respuesta35A, respuesta35B, respuesta35C};
     preguntas[34] = new Question("¿Por qué debemos vacunar a nuestro gato?", "Cuidado de gatos", respuestas35);

// Pregunta 36
     Answer respuesta36A = new Answer('A', "Juntarlos inmediatamente", false);
     Answer respuesta36B = new Answer('B', "Dejar al gato nuevo solo fuera de casa", false);
     Answer respuesta36C = new Answer('C', "Hacer una presentación gradual y controlada", true);
     Answer[] respuestas36 = {respuesta36A, respuesta36B, respuesta36C};
     preguntas[35] = new Question("¿Qué debemos hacer antes de introducir otro gato en casa?", "Cuidado de gatos", respuestas36);

// Pregunta 37
     Answer respuesta37A = new Answer('A', "Una dieta basada únicamente en verduras", false);
     Answer respuesta37B = new Answer('B', "Una alimentación adecuada para sus necesidades", true);
     Answer respuesta37C = new Answer('C', "Restos de cualquier comida", false);
     Answer[] respuestas37 = {respuesta37A, respuesta37B, respuesta37C};
     preguntas[36] = new Question("¿Qué tipo de alimentación necesita un gato?", "Cuidado de gatos", respuestas37);

// Pregunta 38
     Answer respuesta38A = new Answer('A', "Consultar con un veterinario", true);
     Answer respuesta38B = new Answer('B', "Dejar de darle agua", false);
     Answer respuesta38C = new Answer('C', "No hacer nada", false);
     Answer[] respuestas38 = {respuesta38A, respuesta38B, respuesta38C};
     preguntas[37] = new Question("¿Qué debemos hacer si nuestro gato bebe o orina mucho más de lo habitual?", "Cuidado de gatos", respuestas38);

// Pregunta 39
     Answer respuesta39A = new Answer('A', "Para conocer su edad exacta", false);
     Answer respuesta39B = new Answer('B', "Para controlar cuánto duerme", false);
     Answer respuesta39C = new Answer('C', "Para identificarlo y facilitar que pueda regresar a casa", true);
     Answer[] respuestas39 = {respuesta39A, respuesta39B, respuesta39C};
     preguntas[38] = new Question("¿Para qué sirve colocar un microchip a nuestro gato?", "Cuidado de gatos", respuestas39);

// Pregunta 40
     Answer respuesta40A = new Answer('A', "Mantenerlo en un lugar ruidoso", false);
     Answer respuesta40B = new Answer('B', "Ofrecerle un espacio tranquilo y cómodo", true);
     Answer respuesta40C = new Answer('C', "Despertarlo constantemente", false);
     Answer[] respuestas40 = {respuesta40A, respuesta40B, respuesta40C};
     preguntas[39] = new Question("¿Qué debemos hacer para que nuestro gato descanse bien?", "Cuidado de gatos", respuestas40);

//Categoria 3 - Salud y bienestar
// PREGUNTA 41
     Answer respuesta41A = new Answer('A', "El dueño del animal", false);
     Answer respuesta41B = new Answer('B', "Un veterinario", true);
     Answer respuesta41C = new Answer('C', "Cualquier persona", false);
     Answer[] respuestas41 = {respuesta41A, respuesta41B, respuesta41C};
     preguntas[40] = new Question("¿Quién debe diagnosticar las enfermedades de una mascota?", "Salud y bienestar animal", respuestas41);

// PREGUNTA 42
     Answer respuesta42A = new Answer('A', "Buscar atención veterinaria", true);
     Answer respuesta42B = new Answer('B', "Esperar varios días para ver qué ocurre", false);
     Answer respuesta42C = new Answer('C', "Ignorarla si no parece grave", false);
     Answer[] respuestas42 = {respuesta42A, respuesta42B, respuesta42C};
     preguntas[41] = new Question("¿Qué debemos hacer si nuestra mascota tiene una herida importante?", "Salud y bienestar animal", respuestas42);

// PREGUNTA 43
     Answer respuesta43A = new Answer('A', "Para que no necesite hacer ejercicio", false);
     Answer respuesta43B = new Answer('B', "Para cambiar su comportamiento", false);
     Answer respuesta43C = new Answer('C', "Para ayudar a prevenir determinadas enfermedades", true);
     Answer[] respuestas43 = {respuesta43A, respuesta43B, respuesta43C};
     preguntas[42] = new Question("¿Para qué sirven las vacunas en los animales?", "Salud y bienestar animal", respuestas43);

// PREGUNTA 44
     Answer respuesta44A = new Answer('A', "Para que tengan más energía", false);
     Answer respuesta44B = new Answer('B', "Para prevenir y controlar los parásitos", true);
     Answer respuesta44C = new Answer('C', "Para mejorar el color de su pelaje", false);
     Answer[] respuestas44 = {respuesta44A, respuesta44B, respuesta44C};
     preguntas[43] = new Question("¿Por qué es importante desparasitar a nuestras mascotas?", "Salud y bienestar animal", respuestas44);

// PREGUNTA 45
     Answer respuesta45A = new Answer('A', "Debilidad y encías secas", true);
     Answer respuesta45B = new Answer('B', "Tener mucho apetito", false);
     Answer respuesta45C = new Answer('C', "Dormir más de lo habitual después de jugar", false);
     Answer[] respuestas45 = {respuesta45A, respuesta45B, respuesta45C};
     preguntas[44] = new Question("¿Qué puede ser una señal de deshidratación en un animal?","Salud y bienestar animal",respuestas45);

// PREGUNTA 46
     Answer respuesta46A = new Answer('A', "Esperar a que se encuentre mal", false);
     Answer respuesta46B = new Answer('B', "Darle comida para compensarlo", false);
     Answer respuesta46C = new Answer('C', "Contactar inmediatamente con un veterinario", true);
     Answer[] respuestas46 = {respuesta46A, respuesta46B, respuesta46C};
     preguntas[45] = new Question("¿Qué debemos hacer si nuestra mascota ingiere una sustancia tóxica?","Salud y bienestar animal",respuestas46);

// PREGUNTA 47
     Answer respuesta47A = new Answer('A', "Para que no tenga que salir de casa", false);
     Answer respuesta47B = new Answer('B', "Para comprobar su salud y detectar problemas", true);
     Answer respuesta47C = new Answer('C', "Para evitar que necesite alimentarse", false);
     Answer[] respuestas47 = {respuesta47A, respuesta47B, respuesta47C};
     preguntas[46] = new Question("¿Por qué son importantes las revisiones veterinarias?","Salud y bienestar animal",respuestas47);

// PREGUNTA 48
     Answer respuesta48A = new Answer('A', "Buscar atención veterinaria urgente", true);
     Answer respuesta48B = new Answer('B', "Dejar que descanse y esperar varios días", false);
     Answer respuesta48C = new Answer('C', "Darle más comida de lo habitual", false);
     Answer[] respuestas48 = {respuesta48A, respuesta48B, respuesta48C};
     preguntas[47] = new Question("¿Qué debemos hacer si un animal tiene dificultades para respirar?","Salud y bienestar animal",respuestas48);

// PREGUNTA 49
     Answer respuesta49A = new Answer('A', "Para que tenga un aspecto diferente", false);
     Answer respuesta49B = new Answer('B', "Para que no necesite revisiones veterinarias", false);
     Answer respuesta49C = new Answer('C', "Para ayudar a prevenir problemas de salud", true);
     Answer[] respuestas49 = {respuesta49A, respuesta49B, respuesta49C};
     preguntas[48] = new Question("¿Por qué es importante mantener una buena higiene en nuestras mascotas?","Salud y bienestar animal",respuestas49);

// PREGUNTA 50
     Answer respuesta50A = new Answer('A', "Ignorar el cambio porque es normal", false);
     Answer respuesta50B = new Answer('B', "Observarla y consultar con un veterinario si es necesario", true);
     Answer respuesta50C = new Answer('C', "Cambiar su alimentación inmediatamente sin consultar", false);
     Answer[] respuestas50 = {respuesta50A, respuesta50B, respuesta50C};
     preguntas[49] = new Question("¿Qué debemos hacer si nuestra mascota cambia repentinamente de comportamiento?","Salud y bienestar animal",respuestas50);

// PREGUNTA 51
     Answer respuesta51A = new Answer('A', "Una dieta adaptada a su especie, edad y necesidades", true);
     Answer respuesta51B = new Answer('B', "Cualquier alimento que comamos las personas", false);
     Answer respuesta51C = new Answer('C', "La misma comida durante toda su vida sin cambios", false);
     Answer[] respuestas51 = {respuesta51A, respuesta51B, respuesta51C};
     preguntas[50] = new Question("¿Cómo debe ser la alimentación de una mascota?","Salud y bienestar animal",respuestas51);

// PREGUNTA 52
     Answer respuesta52A = new Answer('A', "Reducir su comida al mínimo", false);
     Answer respuesta52B = new Answer('B', "Ignorar el problema", false);
     Answer respuesta52C = new Answer('C', "Consultar al veterinario y adaptar su alimentación y ejercicio", true);
     Answer[] respuestas52 = {respuesta52A, respuesta52B, respuesta52C};
     preguntas[51] = new Question("¿Qué debemos hacer si nuestra mascota tiene sobrepeso?","Salud y bienestar animal",respuestas52);

// PREGUNTA 53
     Answer respuesta53A = new Answer('A', "Para que duerma menos", false);
     Answer respuesta53B = new Answer('B', "Para mantener una buena salud física y mental", true);
     Answer respuesta53C = new Answer('C', "Para que siempre esté cansada", false);
     Answer[] respuestas53 = {respuesta53A, respuesta53B, respuesta53C};
     preguntas[52] = new Question("¿Por qué es importante que los animales hagan ejercicio?","Salud y bienestar animal",respuestas53);

// PREGUNTA 54
     Answer respuesta54A = new Answer('A', "Consultar con un veterinario", true);
     Answer respuesta54B = new Answer('B', "Cambiarle el agua por leche", false);
     Answer respuesta54C = new Answer('C', "Esperar varias semanas", false);
     Answer[] respuestas54 = {respuesta54A, respuesta54B, respuesta54C};
     preguntas[53] = new Question("¿Qué debemos hacer si nuestra mascota vomita repetidamente?","Salud y bienestar animal",respuestas54);

// PREGUNTA 55
     Answer respuesta55A = new Answer('A', "Para que sus dientes sean más blancos", false);
     Answer respuesta55B = new Answer('B', "Para que pueda comer más rápido", false);
     Answer respuesta55C = new Answer('C', "Para prevenir problemas en los dientes y las encías", true);
     Answer[] respuestas55 = {respuesta55A, respuesta55B, respuesta55C};
     preguntas[54] = new Question("¿Por qué debemos cuidar la salud dental de nuestras mascotas?","Salud y bienestar animal",respuestas55);

// PREGUNTA 56
     Answer respuesta56A = new Answer('A', "Reducir la cantidad de agua que beben", false);
     Answer respuesta56B = new Answer('B', "Proporcionarles agua, sombra y un ambiente fresco", true);
     Answer respuesta56C = new Answer('C', "Dejarlos al sol para que se acostumbren", false);
     Answer[] respuestas56 = {respuesta56A, respuesta56B, respuesta56C};
     preguntas[55] = new Question("¿Cómo debemos cuidar a nuestras mascotas durante una ola de calor?","Salud y bienestar animal",respuestas56);

// PREGUNTA 57
     Answer respuesta57A = new Answer('A', "Buscar atención veterinaria urgente y empezar a refrescarla de forma segura", true);
     Answer respuesta57B = new Answer('B', "Esperar a que se recupere sola", false);
     Answer respuesta57C = new Answer('C', "Darle una comida abundante", false);
     Answer[] respuestas57 = {respuesta57A, respuesta57B, respuesta57C};
     preguntas[56] = new Question("¿Qué debemos hacer si sospechamos que nuestra mascota tiene un golpe de calor?","Salud y bienestar animal",respuestas57);

// PREGUNTA 58
     Answer respuesta58A = new Answer('A', "Para saber cuánto come cada día", false);
     Answer respuesta58B = new Answer('B', "Para conocer su raza", false);
     Answer respuesta58C = new Answer('C', "Para reducir riesgos relacionados con el sobrepeso o la falta de peso", true);
     Answer[] respuestas58 = {respuesta58A, respuesta58B, respuesta58C};
     preguntas[57] = new Question("¿Por qué es importante controlar el peso de nuestras mascotas?", "Salud y bienestar animal", respuestas58);

// PREGUNTA 59
     Answer respuesta59A = new Answer('A', "Darle una cantidad pequeña para probar", false);
     Answer respuesta59B = new Answer('B', "Consultar con un veterinario", true);
     Answer respuesta59C = new Answer('C', "Utilizar medicamentos de otras mascotas", false);
     Answer[] respuestas59 = {respuesta59A, respuesta59B, respuesta59C};
     preguntas[58] = new Question("¿Qué debemos hacer antes de administrar un medicamento a nuestra mascota?", "Salud y bienestar animal", respuestas59);

// PREGUNTA 60
     Answer respuesta60A = new Answer('A', "Que nunca tenga contacto con otros animales", false);
     Answer respuesta60B = new Answer('B', "Que siempre esté jugando", false);
     Answer respuesta60C = new Answer('C', "Que pueda sentirse segura y expresar comportamientos naturales", true);
     Answer[] respuestas60 = {respuesta60A, respuesta60B, respuesta60C};
     preguntas[59] = new Question("¿Qué significa cuidar el bienestar emocional de un animal?", "Salud y bienestar animal", respuestas60);

//Categoria 4 - Adopción y protectoras
// PREGUNTA 61
     Answer respuesta61A = new Answer('A', "Dar un hogar a un animal que lo necesita", true);
     Answer respuesta61B = new Answer('B', "Comprar un animal de raza", false);
     Answer respuesta61C = new Answer('C', "Conseguir un animal para regalarlo", false);
     Answer[] respuestas61 = {respuesta61A, respuesta61B, respuesta61C};
     preguntas[60] = new Question("¿Qué significa adoptar un animal?","Adopción y protectoras",respuestas61);

// PREGUNTA 62
     Answer respuesta62A = new Answer('A', "Una tienda donde se venden animales", false);
     Answer respuesta62B = new Answer('B', "Una organización que ayuda y protege a los animales", true);
     Answer respuesta62C = new Answer('C', "Un lugar donde se entrenan animales", false);
     Answer[] respuestas62 = {respuesta62A, respuesta62B, respuesta62C};
     preguntas[61] = new Question("¿Qué es una protectora de animales?","Adopción y protectoras",respuestas62);

// PREGUNTA 63
     Answer respuesta63A = new Answer('A', "El color y el tamaño del animal", false);
     Answer respuesta63B = new Answer('B', "Si es de una raza conocida", false);
     Answer respuesta63C = new Answer('C', "Nuestro tiempo, espacio y capacidad para cuidarlo", true);
     Answer[] respuestas63 = {respuesta63A, respuesta63B, respuesta63C};
     preguntas[62] = new Question("¿Qué debemos valorar antes de adoptar una mascota?","Adopción y protectoras",respuestas63);

// PREGUNTA 64
     Answer respuesta64A = new Answer('A', "Un hogar temporal para un animal", true);
     Answer respuesta64B = new Answer('B', "Un lugar donde comprar animales", false);
     Answer respuesta64C = new Answer('C', "Una residencia permanente para todos los animales", false);
     Answer[] respuestas64 = {respuesta64A, respuesta64B, respuesta64C};
     preguntas[63] = new Question("¿Qué es una casa de acogida?","Adopción y protectoras",respuestas64);

// PREGUNTA 65
     Answer respuesta65A = new Answer('A', "Porque los animales adoptados no necesitan cuidados", false);
     Answer respuesta65B = new Answer('B', "Porque ayudamos a animales que necesitan un hogar", true);
     Answer respuesta65C = new Answer('C', "Porque todos los animales de protectoras son iguales", false);
     Answer[] respuestas65 = {respuesta65A, respuesta65B, respuesta65C};
     preguntas[64] = new Question("¿Por qué es positivo adoptar en lugar de comprar?","Adopción y protectoras",respuestas65);

// PREGUNTA 66
     Answer respuesta66A = new Answer('A', "Elegirlo únicamente por su aspecto", false);
     Answer respuesta66B = new Answer('B', "Llevárselo a casa sin informarse", false);
     Answer respuesta66C = new Answer('C', "Informarnos sobre su carácter y sus necesidades", true);
     Answer[] respuestas66 = {respuesta66A, respuesta66B, respuesta66C};
     preguntas[65] = new Question("¿Qué debemos hacer antes de decidirnos por un animal de una protectora?","Adopción y protectoras",respuestas66);

// PREGUNTA 67
     Answer respuesta67A = new Answer('A', "Valorar si la familia puede ofrecerle los cuidados necesarios", true);
     Answer respuesta67B = new Answer('B', "Entregarlo sin hacer ninguna pregunta", false);
     Answer respuesta67C = new Answer('C', "Comprobar solamente el tamaño de la vivienda", false);
     Answer[] respuestas67 = {respuesta67A, respuesta67B, respuesta67C};
     preguntas[66] = new Question("¿Qué suele hacer una protectora antes de entregar un animal en adopción?","Adopción y protectoras",respuestas67);

// PREGUNTA 68
     Answer respuesta68A = new Answer('A', "Ignorar sus necesidades", false);
     Answer respuesta68B = new Answer('B', "Colaborar con donaciones, voluntariado o difusión", true);
     Answer respuesta68C = new Answer('C', "Llevar animales sin avisar", false);
     Answer[] respuestas68 = {respuesta68A, respuesta68B, respuesta68C};
     preguntas[67] = new Question("¿Cómo podemos ayudar a una protectora si no podemos adoptar?","Adopción y protectoras",respuestas68);

// PREGUNTA 69
     Answer respuesta69A = new Answer('A', "Una persona que compra animales", false);
     Answer respuesta69B = new Answer('B', "Una persona que visita la protectora una vez", false);
     Answer respuesta69C = new Answer('C', "Una persona que ayuda de forma voluntaria en el centro", true);
     Answer[] respuestas69 = {respuesta69A, respuesta69B, respuesta69C};
     preguntas[68] = new Question("¿Qué hace un voluntario en una protectora de animales?","Adopción y protectoras",respuestas69);

// PREGUNTA 70
     Answer respuesta70A = new Answer('A', "Darle tiempo para adaptarse a su nuevo entorno", true);
     Answer respuesta70B = new Answer('B', "Obligarlo a relacionarse con todo el mundo", false);
     Answer respuesta70C = new Answer('C', "Cambiar constantemente sus rutinas", false);
     Answer[] respuestas70 = {respuesta70A, respuesta70B, respuesta70C};
     preguntas[69] = new Question("¿Qué debemos hacer durante los primeros días de una adopción?","Adopción y protectoras",respuestas70);

// PREGUNTA 71
     Answer respuesta71A = new Answer('A', "Solamente su nombre", false);
     Answer respuesta71B = new Answer('B', "Su salud, carácter y necesidades", true);
     Answer respuesta71C = new Answer('C', "Únicamente su color", false);
     Answer[] respuestas71 = {respuesta71A, respuesta71B, respuesta71C};
     preguntas[70] = new Question("¿Qué información debemos conocer antes de adoptar un animal?","Adopción y protectoras",respuestas71);

// PREGUNTA 72
     Answer respuesta72A = new Answer('A', "Llevarlos a casa sin avisar a nadie", false);
     Answer respuesta72B = new Answer('B', "Dejarlos donde están", false);
     Answer respuesta72C = new Answer('C', "Contactar con una protectora o con las autoridades", true);
     Answer[] respuestas72 = {respuesta72A, respuesta72B, respuesta72C};
     preguntas[71] = new Question("¿Qué debemos hacer si encontramos una camada de animales abandonados?","Adopción y protectoras",respuestas72);

// PREGUNTA 73
     Answer respuesta73A = new Answer('A', "Porque necesitan un hogar temporal mientras esperan una solución", true);
     Answer respuesta73B = new Answer('B', "Porque no necesitan atención veterinaria", false);
     Answer respuesta73C = new Answer('C', "Porque nunca podrán ser adoptados", false);
     Answer[] respuestas73 = {respuesta73A, respuesta73B, respuesta73C};
     preguntas[72] = new Question("¿Por qué son importantes las familias de acogida?","Adopción y protectoras",respuestas73);

// PREGUNTA 74
     Answer respuesta74A = new Answer('A', "Adoptar solamente mientras sea pequeño", false);
     Answer respuesta74B = new Answer('B', "Comprometerse a cuidar al animal durante toda su vida", true);
     Answer respuesta74C = new Answer('C', "Dejar que otras personas se encarguen de sus cuidados", false);
     Answer[] respuestas74 = {respuesta74A, respuesta74B, respuesta74C};
     preguntas[73] = new Question("¿Qué significa realizar una adopción responsable?","Adopción y protectoras",respuestas74);

// PREGUNTA 75
     Answer respuesta75A = new Answer('A', "Devolverlo inmediatamente sin buscar ayuda", false);
     Answer respuesta75B = new Answer('B', "Ignorar su comportamiento", false);
     Answer respuesta75C = new Answer('C', "Tener paciencia y pedir orientación a la protectora o a un profesional", true);
     Answer[] respuestas75 = {respuesta75A, respuesta75B, respuesta75C};
     preguntas[74] = new Question("¿Qué debemos hacer si un animal adoptado tiene dificultades para adaptarse?","Adopción y protectoras",respuestas75);

// PREGUNTA 76
     Answer respuesta76A = new Answer('A', "Establecer el compromiso y las condiciones de la adopción", true);
     Answer respuesta76B = new Answer('B', "Permitir vender al animal inmediatamente", false);
     Answer respuesta76C = new Answer('C', "Evitar que el animal reciba atención veterinaria", false);
     Answer[] respuestas76 = {respuesta76A, respuesta76B, respuesta76C};
     preguntas[75] = new Question("¿Para qué sirve un contrato de adopción?","Adopción y protectoras",respuestas76);

// PREGUNTA 77
     Answer respuesta77A = new Answer('A', "Publicar información falsa sobre ellos", false);
     Answer respuesta77B = new Answer('B', "Compartir sus anuncios e información de adopción", true);
     Answer respuesta77C = new Answer('C', "Ocultar sus anuncios", false);
     Answer[] respuestas77 = {respuesta77A, respuesta77B, respuesta77C};
     preguntas[76] = new Question("¿Cómo podemos ayudar a difundir animales que buscan un hogar?","Adopción y protectoras",respuestas77);

// PREGUNTA 78
     Answer respuesta78A = new Answer('A', "Para que tengan más crías", false);
     Answer respuesta78B = new Answer('B', "Para cambiar su personalidad", false);
     Answer respuesta78C = new Answer('C', "Para ayudar a evitar camadas no deseadas y prevenir ciertos problemas de salud", true);
     Answer[] respuestas78 = {respuesta78A, respuesta78B, respuesta78C};
     preguntas[77] = new Question("¿Por qué puede ser recomendable esterilizar a una mascota?","Adopción y protectoras",respuestas78);

// PREGUNTA 79
     Answer respuesta79A = new Answer('A', "Buscar ayuda y una solución responsable, contactando con profesionales o entidades", true);
     Answer respuesta79B = new Answer('B', "Abandonarlo en la calle", false);
     Answer respuesta79C = new Answer('C', "Dejarlo en cualquier lugar", false);
     Answer[] respuestas79 = {respuesta79A, respuesta79B, respuesta79C};
     preguntas[78] = new Question("¿Qué debemos hacer si ya no podemos cuidar de nuestra mascota?","Adopción y protectoras",respuestas79);

// PREGUNTA 80
     Answer respuesta80A = new Answer('A', "Que siempre necesitan menos cuidados", false);
     Answer respuesta80B = new Answer('B', "Que podemos conocer mejor su carácter y sus necesidades", true);
     Answer respuesta80C = new Answer('C', "Que no necesitan adaptarse a un hogar", false);
     Answer[] respuestas80 = {respuesta80A, respuesta80B, respuesta80C};
     preguntas[79] = new Question("¿Qué ventaja puede tener adoptar un animal adulto?","Adopción y protectoras",respuestas80);

//Categoria 5 - Tenencia responsable
     // PREGUNTA 81
     Answer respuesta81A = new Answer('A', "Cuidarla y atender sus necesidades durante toda su vida", true);
     Answer respuesta81B = new Answer('B', "Darle comida solamente cuando lo pida", false);
     Answer respuesta81C = new Answer('C', "Dejar que se cuide por sí misma", false);

     Answer[] respuestas81 = {respuesta81A, respuesta81B, respuesta81C};

     preguntas[80] = new Question(
             "¿Qué significa tener una mascota de forma responsable?",
             "Tenencia responsable",
             respuestas81
     );

// PREGUNTA 82
     Answer respuesta82A = new Answer('A', "Comprar todos sus juguetes", false);
     Answer respuesta82B = new Answer('B', "Valorar si podemos asumir su cuidado y sus gastos", true);
     Answer respuesta82C = new Answer('C', "Elegir el animal más pequeño", false);

     Answer[] respuestas82 = {respuesta82A, respuesta82B, respuesta82C};

     preguntas[81] = new Question(
             "¿Qué debemos hacer antes de llevar una mascota a casa?",
             "Tenencia responsable",
             respuestas82
     );

// PREGUNTA 83
     Answer respuesta83A = new Answer('A', "Dejarla sola en casa", false);
     Answer respuesta83B = new Answer('B', "Llevarla a cualquier lugar sin planificación", false);
     Answer respuesta83C = new Answer('C', "Organizar su cuidado con una persona responsable o un servicio adecuado", true);

     Answer[] respuestas83 = {respuesta83A, respuesta83B, respuesta83C};

     preguntas[82] = new Question(
             "¿Qué debemos hacer si nos vamos de vacaciones y no podemos llevar a nuestra mascota?",
             "Tenencia responsable",
             respuestas83
     );

// PREGUNTA 84
     Answer respuesta84A = new Answer('A', "Porque dependen de las personas y pueden sufrir daños y peligros", true);
     Answer respuesta84B = new Answer('B', "Porque pueden encontrar comida fácilmente", false);
     Answer respuesta84C = new Answer('C', "Porque siempre saben regresar a casa", false);

     Answer[] respuestas84 = {respuesta84A, respuesta84B, respuesta84C};

     preguntas[83] = new Question(
             "¿Por qué nunca debemos abandonar a un animal?",
             "Tenencia responsable",
             respuestas84
     );

// PREGUNTA 85
     Answer respuesta85A = new Answer('A', "Dejar que salga solo por la calle", false);
     Answer respuesta85B = new Answer('B', "Identificarlo correctamente y mantenerlo controlado", true);
     Answer respuesta85C = new Answer('C', "No permitir que tenga ningún contacto con personas", false);

     Answer[] respuestas85 = {respuesta85A, respuesta85B, respuesta85C};

     preguntas[84] = new Question(
             "¿Cómo podemos evitar que nuestra mascota se pierda?",
             "Tenencia responsable",
             respuestas85
     );

// PREGUNTA 86
     Answer respuesta86A = new Answer('A', "Ignorar las quejas de los vecinos", false);
     Answer respuesta86B = new Answer('B', "Dejar que haga lo que quiera", false);
     Answer respuesta86C = new Answer('C', "Tomar medidas para controlar su comportamiento y respetar la convivencia", true);

     Answer[] respuestas86 = {respuesta86A, respuesta86B, respuesta86C};

     preguntas[85] = new Question(
             "¿Qué debemos hacer si nuestra mascota molesta a otras personas?",
             "Tenencia responsable",
             respuestas86
     );

// PREGUNTA 87
     Answer respuesta87A = new Answer('A', "Llevarlo controlado y respetar las normas de los espacios públicos", true);
     Answer respuesta87B = new Answer('B', "Dejar que corra sin supervisión", false);
     Answer respuesta87C = new Answer('C', "Permitir que se acerque a cualquier persona", false);

     Answer[] respuestas87 = {respuesta87A, respuesta87B, respuesta87C};

     preguntas[86] = new Question(
             "¿Qué responsabilidad tenemos al pasear a nuestro perro?",
             "Tenencia responsable",
             respuestas87
     );

// PREGUNTA 88
     Answer respuesta88A = new Answer('A', "Para que los animales no puedan salir de casa", false);
     Answer respuesta88B = new Answer('B', "Para favorecer la seguridad y la convivencia", true);
     Answer respuesta88C = new Answer('C', "Para evitar que las mascotas jueguen", false);

     Answer[] respuestas88 = {respuesta88A, respuesta88B, respuesta88C};

     preguntas[87] = new Question(
             "¿Por qué debemos respetar las normas sobre animales en espacios públicos?",
             "Tenencia responsable",
             respuestas88
     );

// PREGUNTA 89
     Answer respuesta89A = new Answer('A', "Grabarlo y compartirlo en redes sociales sin hacer nada más", false);
     Answer respuesta89B = new Answer('B', "Ignorar la situación", false);
     Answer respuesta89C = new Answer('C', "Avisar a las autoridades o a los servicios correspondientes", true);

     Answer[] respuestas89 = {respuesta89A, respuesta89B, respuesta89C};

     preguntas[88] = new Question(
             "¿Qué debemos hacer si vemos que alguien maltrata a un animal?",
             "Tenencia responsable",
             respuestas89
     );

// PREGUNTA 90
     Answer respuesta90A = new Answer('A', "Su seguridad, transporte y necesidades durante el viaje", true);
     Answer respuesta90B = new Answer('B', "Solamente el destino al que vamos", false);
     Answer respuesta90C = new Answer('C', "Llevarla sin ningún tipo de preparación", false);

     Answer[] respuestas90 = {respuesta90A, respuesta90B, respuesta90C};

     preguntas[89] = new Question(
             "¿Qué debemos tener en cuenta al viajar con una mascota?",
             "Tenencia responsable",
             respuestas90
     );

// PREGUNTA 91
     Answer respuesta91A = new Answer('A', "Porque todos los animales necesitan el mismo espacio", false);
     Answer respuesta91B = new Answer('B', "Porque tener una mascota implica un compromiso a largo plazo", true);
     Answer respuesta91C = new Answer('C', "Porque los animales no necesitan atención diaria", false);

     Answer[] respuestas91 = {respuesta91A, respuesta91B, respuesta91C};

     preguntas[90] = new Question(
             "¿Por qué no debemos regalar o adquirir animales de forma impulsiva?",
             "Tenencia responsable",
             respuestas91
     );

// PREGUNTA 92
     Answer respuesta92A = new Answer('A', "Dejar que los niños jueguen con ellos sin supervisión", false);
     Answer respuesta92B = new Answer('B', "Evitar que los niños se acerquen a los animales", false);
     Answer respuesta92C = new Answer('C', "Enseñarles a respetarlos y supervisar sus interacciones", true);

     Answer[] respuestas92 = {respuesta92A, respuesta92B, respuesta92C};

     preguntas[91] = new Question(
             "¿Cómo podemos favorecer una convivencia segura entre niños y mascotas?",
             "Tenencia responsable",
             respuestas92
     );

// PREGUNTA 93
     Answer respuesta93A = new Answer('A', "Alimentación, veterinario, higiene y otros cuidados", true);
     Answer respuesta93B = new Answer('B', "Solamente la compra del animal", false);
     Answer respuesta93C = new Answer('C', "Únicamente los juguetes", false);

     Answer[] respuestas93 = {respuesta93A, respuesta93B, respuesta93C};

     preguntas[92] = new Question(
             "¿Qué gastos debemos tener en cuenta al cuidar de una mascota?",
             "Tenencia responsable",
             respuestas93
     );

// PREGUNTA 94
     Answer respuesta94A = new Answer('A', "Dejar de proporcionarle cuidados", false);
     Answer respuesta94B = new Answer('B', "Buscar orientación y alternativas de ayuda para atenderla", true);
     Answer respuesta94C = new Answer('C', "Abandonarla", false);

     Answer[] respuestas94 = {respuesta94A, respuesta94B, respuesta94C};

     preguntas[93] = new Question(
             "¿Qué podemos hacer si tenemos dificultades económicas para cuidar de nuestra mascota?",
             "Tenencia responsable",
             respuestas94
     );

// PREGUNTA 95
     Answer respuesta95A = new Answer('A', "Porque así no necesita hacer ejercicio", false);
     Answer respuesta95B = new Answer('B', "Porque no debe jugar nunca", false);
     Answer respuesta95C = new Answer('C', "Porque descansar es necesario para su salud y bienestar", true);

     Answer[] respuestas95 = {respuesta95A, respuesta95B, respuesta95C};

     preguntas[94] = new Question(
             "¿Por qué debemos respetar los momentos de descanso de nuestra mascota?",
             "Tenencia responsable",
             respuestas95
     );

// PREGUNTA 96
     Answer respuesta96A = new Answer('A', "Buscar ayuda profesional y tomar medidas de seguridad", true);
     Answer respuesta96B = new Answer('B', "Castigarla inmediatamente", false);
     Answer respuesta96C = new Answer('C', "Ignorar el comportamiento", false);

     Answer[] respuestas96 = {respuesta96A, respuesta96B, respuesta96C};

     preguntas[95] = new Question(
             "¿Qué debemos hacer si nuestra mascota tiene un comportamiento peligroso?",
             "Tenencia responsable",
             respuestas96
     );

// PREGUNTA 97
     Answer respuesta97A = new Answer('A', "Mantener siempre los mismos cuidados sin cambios", false);
     Answer respuesta97B = new Answer('B', "Adaptar sus cuidados a sus nuevas necesidades", true);
     Answer respuesta97C = new Answer('C', "Dejar de llevarla al veterinario", false);

     Answer[] respuestas97 = {respuesta97A, respuesta97B, respuesta97C};

     preguntas[96] = new Question(
             "¿Cómo debemos cuidar a una mascota cuando se hace mayor?",
             "Tenencia responsable",
             respuestas97
     );

// PREGUNTA 98
     Answer respuesta98A = new Answer('A', "Para que tenga un aspecto diferente", false);
     Answer respuesta98B = new Answer('B', "Para que pueda salir sola", false);
     Answer respuesta98C = new Answer('C', "Para facilitar su identificación si se pierde", true);

     Answer[] respuestas98 = {respuesta98A, respuesta98B, respuesta98C};

     preguntas[97] = new Question(
             "¿Por qué es importante identificar correctamente a nuestra mascota?",
             "Tenencia responsable",
             respuestas98
     );

// PREGUNTA 99
     Answer respuesta99A = new Answer('A', "Informarnos sobre sus necesidades y comprobar que su tenencia es legal", true);
     Answer respuesta99B = new Answer('B', "Adquirirlo sin conocer sus características", false);
     Answer respuesta99C = new Answer('C', "Elegirlo solamente por su apariencia", false);
     Answer[] respuestas99 = {respuesta99A, respuesta99B, respuesta99C};
     preguntas[98] = new Question("¿Qué debemos hacer antes de adquirir un animal exótico?","Tenencia responsable",respuestas99);

// PREGUNTA 100
     Answer respuesta100A = new Answer('A', "Darle regalos constantemente", false);
     Answer respuesta100B = new Answer('B', "Ofrecerle cuidados, respeto, atención y afecto", true);
     Answer respuesta100C = new Answer('C', "Dejar que haga siempre lo que quiera", false);
     Answer[] respuestas100 = {respuesta100A, respuesta100B, respuesta100C};
     preguntas[99] = new Question("¿Cuál es la mejor manera de demostrar cariño a nuestra mascota?","Tenencia responsable",respuestas100);
    }

    public static Question[] getPreguntas(){
     return preguntas;
    }

}

