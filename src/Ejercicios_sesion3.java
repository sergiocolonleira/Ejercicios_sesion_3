import java.util.Scanner; //Importo el Scanner, para leer lo que el usuario escriba por teclado.

public class Ejercicios_sesion3 {
    //Zona de declaración de variables y demás cousas//

    static boolean AUTORIZACION_MEDICA; //Declaro variable de autorización médica para usarla después en secuencia if.
    static int NUMERO_ENTRENAMIENTOS; //Variable del número de entrenamientos en el último meas
    static int EDAD; //Edad del usuario
    static String NOMBRE_PARTICIPANTE; //Nombre del participante


    static void main() {// Le aplico el void porque es una función que no me va a devolver nada. Creo las 4 funciones principales del ejercicio.
        leerDatos(); //Con esto recojo los datos que mete el usuario en teclado
        comprobarRequisitos(); // Con esto compruebo si el participante puede participar en la carrera con los datos que ha aportado
        clasificacionEdades(); //Esta función me sirve para clasificar a los usuarios en grupos de edades, también para discriminar, si no tienen certificado médico no sigue adelante
        mostrarInforme(); //Creo esta función para imprimir por pantalla el resultado de la clasificación anterior
    }



    static void leerDatos() { //Creo la función para llamar a la recogida de datos
        Scanner scanner = new Scanner(System.in); //Me permite leer lo que pone el usuario en el terminal, hace falta importarlo. Primero importas luego pones esto y ya funciona.
        System.out.println("Nombre: ");
        NOMBRE_PARTICIPANTE = scanner.nextLine(); // Lee texto y lo guarda en la variable.
        System.out.println("Edad: ");
        EDAD = scanner.nextInt(); //Me permite leer la siguiente línea, es Int, por tanto debe de ser un entero. También guarda la variable

        System.out.println("Número de entrenamientos ");//Gestionar errores en tema números x letrás y demás.
        NUMERO_ENTRENAMIENTOS = scanner.nextInt(); //

        System.out.println("Autorización médica? si/no ");
        String respuesta = scanner.next();
        AUTORIZACION_MEDICA = respuesta.equalsIgnoreCase("si"); //Con esto hago que todo lo que entre por teclado sea en minúscula.
        scanner.close(); //Acabé de leer, por tanto cierro
    }

    static void comprobarRequisitos() { //
        if (NUMERO_ENTRENAMIENTOS >= 3 && AUTORIZACION_MEDICA && EDAD >= 16) {
            System.out.println("Puedes participar en la carrera");
        } else {
            System.out.println("No puedes participar en la carrera");
        }

    }

    static void clasificacionEdades(){ //Void porque no quiero que me "devuelva" nada, y String porque el parámetro que va a salir es string
        if (AUTORIZACION_MEDICA) { //Pongo esto como condición a seguir, si no tiene autorización médica no puede participar, por tanto no se va a clasificar en los grupos de edades.
            if (EDAD <= 16) {
                System.out.println("Categoría Junior");
            } else if (EDAD >= 17 && EDAD <= 45) {
                System.out.println("Categoría Mayores");
            } else {
                System.out.println("Categoría Veteranos");

            }
        }

    }
static void mostrarInforme () {
    Scanner scanner = new Scanner(System.in); //Abro un nuevo scanner porque el otro lo cerré antes
    System.out.println("--INFORME--"); //Genero esto como cabecera
    System.out.println("Nombre:" + (NOMBRE_PARTICIPANTE)); //Sout para que me lea el nombre del participante con la palabra "Nombre" antes. Ojo con el +
    clasificacionEdades(); //Llamo a la función, ya me va a dar el resultado de forma automática gracias al scanner
    scanner.close(); //Cierro el scanner porque no me va a hacer falta leer nada mas.

    if (NUMERO_ENTRENAMIENTOS >= 3 && AUTORIZACION_MEDICA && EDAD >= 16) { //Hago la función de if para los requisitos de la carrera, o todo o nada.
            System.out.println("Puedes participar en la carrera");
        } else {
            System.out.println("No puedes participar en la carrera");
        }

    }


    }


