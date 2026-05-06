# EJERCICIOSRECURSIVIDAD
/**
 Propósito:
 Calcular factorial de un entero usando recursión.
*/
import java.math.BigInteger;
import java.util.Random;

public class FactorialEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Factorial recursivo (una sola responsabilidad)
    public static BigInteger calcularFactorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n debe ser >= 0");
        }
        if (n <= 1) {
            return BigInteger.ONE;
        }
        return BigInteger.valueOf(n).multiply(calcularFactorial(n - 1));
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int n = generador.nextInt(13); // 0..12
        System.out.println("FactorialEjercicio - Entrada: n = " + n);
        System.out.println("Resultado: " + calcularFactorial(n));
    }
}


/**
 Propósito:
 Invertir un número entero no negativo usando recursión con acumulador.
*/
import java.util.Random;

public class InvertirNumeroEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Invierte número usando acumulador (uso interno)
    public static int invertirNumero(int n, int acumulador) {
        if (n == 0) {
            return acumulador;
        }
        int digito = n % 10;
        return invertirNumero(n / 10, acumulador * 10 + digito);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int numero = generador.nextInt(100000); // 0..99999
        System.out.println("InvertirNumeroEjercicio - Entrada: " + numero);
        System.out.println("Resultado: " + invertirNumero(numero, 0));
    }
}

/**
 Propósito:
 Calcular la sumatoria armónica 1 + 1/2 + ... + 1/n recursivamente.
*/
import java.util.Random;

public class SumatoriaHarmonicaEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Sumatoria armónica recursiva
    public static double calcularSumatoriaHarmonica(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser >= 1");
        }
        if (n == 1) {
            return 1.0;
        }
        return 1.0 / n + calcularSumatoriaHarmonica(n - 1);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int n = 1 + generador.nextInt(10); // 1..10
        System.out.println("SumatoriaHarmonicaEjercicio - Entrada: n = " + n);
        System.out.printf("Resultado: %.6f%n", calcularSumatoriaHarmonica(n));
    }
}


/**
 Propósito:
 Sumar los dígitos de un número entero no negativo usando recursión.
*/
import java.util.Random;

public class SumarDigitosEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Suma de dígitos recursiva
    public static int sumarDigitos(int n) {
        if (n < 10) {
            return Math.max(n, 0);
        }
        return (n % 10) + sumarDigitos(n / 10);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int numero = generador.nextInt(100000); // 0..99999
        System.out.println("SumarDigitosEjercicio - Entrada: " + numero);
        System.out.println("Resultado: " + sumarDigitos(numero));
    }
}


/**
 Propósito:
 Calcular la sumatoria 1 + 2 + ... + n recursivamente.
*/
import java.util.Random;

public class SumatoriaEnterosEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Sumatoria recursiva
    public static int calcularSumatoriaEnteros(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + calcularSumatoriaEnteros(n - 1);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int n = generador.nextInt(21); // 0..20
        System.out.println("SumatoriaEnterosEjercicio - Entrada: n = " + n);
        System.out.println("Resultado: " + calcularSumatoriaEnteros(n));
    }
}


/**
 Propósito:
 Calcular base^exponente recursivamente usando exponenciación rápida.
*/
import java.util.Random;

public class PotenciaEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Potencia recursiva (exponente >= 0)
    public static long calcularPotencia(long base, int exponente) {
        if (exponente < 0) {
            throw new IllegalArgumentException("exponente debe ser >= 0");
        }
        if (exponente == 0) {
            return 1L;
        }
        if (exponente == 1) {
            return base;
        }
        long mitad = calcularPotencia(base, exponente / 2);
        long resultadoMitad = mitad * mitad;
        return (exponente % 2 == 0) ? resultadoMitad : resultadoMitad * base;
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        long base = generador.nextInt(9); // 0..8
        int exponente = generador.nextInt(7); // 0..6
        System.out.println("PotenciaEjercicio - Entrada: base = " + base + ", exponente = " + exponente);
        System.out.println("Resultado: " + calcularPotencia(base, exponente));
    }
}


/**
 Propósito:
 Calcular el máximo común divisor (MCD) usando el algoritmo de Euclides recursivo.
*/
import java.util.Random;

public class McdEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // MCD recursivo
    public static int calcularMcd(int m, int n) {
        if (n == 0) {
            return Math.abs(m);
        }
        return calcularMcd(n, m % n);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int m = generador.nextInt(101); // 0..100
        int n = generador.nextInt(101); // 0..100
        System.out.println("McdEjercicio - Entrada: m = " + m + ", n = " + n);
        System.out.println("Resultado: " + calcularMcd(m, n));
    }
}



/**
 Propósito:
 Copiar una cadena en otra usando recursión carácter a carácter.
*/
public class CopiarCadenaEjercicio {

    // Copia recursiva de cadena
    public static String copiarCadena(String origen, int indice) {
        if (origen == null) {
            return null;
        }
        if (indice >= origen.length()) {
            return "";
        }
        return origen.charAt(indice) + copiarCadena(origen, indice + 1);
    }

    public static void main(String[] args) {
        String origen = "Recursividad";
        System.out.println("CopiarCadenaEjercicio - Entrada: \"" + origen + "\"");
        System.out.println("Resultado: \"" + copiarCadena(origen, 0) + "\"");
    }
}




/**
 Propósito:
 Calcular el cociente de la división entera por restas sucesivas recursivas.
*/
import java.util.Random;

public class CocienteRestasEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Cociente por restas sucesivas (divisor > 0)
    public static int calcularCocientePorRestas(int dividendo, int divisor) {
        if (divisor <= 0) {
            throw new IllegalArgumentException("divisor debe ser > 0");
        }
        if (dividendo < divisor) {
            return 0;
        }
        return 1 + calcularCocientePorRestas(dividendo - divisor, divisor);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int dividendo = generador.nextInt(101); // 0..100
        int divisor = 1 + generador.nextInt(12); // 1..12
        System.out.println("CocienteRestasEjercicio - Entrada: dividendo = " + dividendo + ", divisor = " + divisor);
        System.out.println("Cociente: " + calcularCocientePorRestas(dividendo, divisor));
    }
}



/**
 Propósito:
 Multiplicar dos enteros usando sumas sucesivas recursivas (maneja signo).
*/
import java.util.Random;

public class MultiplicacionSumasEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Multiplicación por sumas sucesivas
    public static int multiplicarPorSumas(int a, int b) {
        if (b < 0) {
            return -multiplicarPorSumas(a, -b);
        }
        if (b == 0) {
            return 0;
        }
        return a + multiplicarPorSumas(a, b - 1);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int a = generador.nextInt(21) - 10; // -10..10
        int b = generador.nextInt(11); // 0..10
        System.out.println("MultiplicacionSumasEjercicio - Entrada: a = " + a + ", b = " + b);
        System.out.println("Resultado: " + multiplicarPorSumas(a, b));
    }
}


/**
 Propósito:
 Leer n valores (generados aleatoriamente) y sumar los elementos del vector recursivamente.
*/
import java.util.Random;

public class SumarVectorEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Suma recursiva de vector
    public static int sumarVector(int[] vector, int indice) {
        if (vector == null || indice >= vector.length) {
            return 0;
        }
        return vector[indice] + sumarVector(vector, indice + 1);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int tamano = 1 + generador.nextInt(8); // 1..8
        int[] vector = new int[tamano];
        for (int i = 0; i < tamano; i++) {
            vector[i] = generador.nextInt(21); // 0..20
        }
        System.out.print("SumarVectorEjercicio - Vector: [");
        for (int i = 0; i < tamano; i++) {
            System.out.print(vector[i] + (i < tamano - 1 ? ", " : ""));
        }
        System.out.println("]");
        System.out.println("Suma: " + sumarVector(vector, 0));
    }
}



/**
 Propósito:
 Crear una matriz m x n (valores aleatorios) y sumar sus elementos recursivamente.
*/
import java.util.Random;

public class SumarMatrizEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Suma recursiva de matriz
    public static int sumarMatriz(int[][] matriz, int fila, int columna) {
        if (matriz == null || fila >= matriz.length) {
            return 0;
        }
        if (columna >= matriz[fila].length) {
            return sumarMatriz(matriz, fila + 1, 0);
        }
        return matriz[fila][columna] + sumarMatriz(matriz, fila, columna + 1);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int filas = 1 + generador.nextInt(4); // 1..4
        int columnas = 1 + generador.nextInt(5); // 1..5
        int[][] matriz = new int[filas][columnas];
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = generador.nextInt(21); // 0..20
            }
        }
        System.out.println("SumarMatrizEjercicio - Matriz (" + filas + "x" + columnas + "):");
        for (int i = 0; i < filas; i++) {
            System.out.print("[");
            for (int j = 0; j < columnas; j++) {
                System.out.print(matriz[i][j] + (j < columnas - 1 ? ", " : ""));
            }
            System.out.println("]");
        }
        System.out.println("Suma total: " + sumarMatriz(matriz, 0, 0));
    }
}



/**
 Propósito:
 Imprimir la serie de Fibonacci hasta n usando recursión con memoización.
*/
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class FibonacciEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Fibonacci recursivo con memoización externa
    public static long calcularFibonacci(int n, Map<Integer, Long> memo) {
        if (n == 0) {
            return 0L;
        }
        if (n == 1) {
            return 1L;
        }
        if (memo.containsKey(n)) {
            return memo.get(n);
        }
        long valor = calcularFibonacci(n - 1, memo) + calcularFibonacci(n - 2, memo);
        memo.put(n, valor);
        return valor;
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int limite = generador.nextInt(16); // 0..15
        System.out.println("FibonacciEjercicio - Límite n = " + limite);
        Map<Integer, Long> memo = new HashMap<>();
        System.out.print("Serie: ");
        for (int i = 0; i <= limite; i++) {
            System.out.print(calcularFibonacci(i, memo) + (i < limite ? ", " : ""));
        }
        System.out.println();
    }
}



/**
 Propósito:
 Imprimir la serie de Fibonacci hasta n usando recursión con memoización.
*/
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class FibonacciEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Fibonacci recursivo con memoización externa
    public static long calcularFibonacci(int n, Map<Integer, Long> memo) {
        if (n == 0) {
            return 0L;
        }
        if (n == 1) {
            return 1L;
        }
        if (memo.containsKey(n)) {
            return memo.get(n);
        }
        long valor = calcularFibonacci(n - 1, memo) + calcularFibonacci(n - 2, memo);
        memo.put(n, valor);
        return valor;
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int limite = generador.nextInt(16); // 0..15
        System.out.println("FibonacciEjercicio - Límite n = " + limite);
        Map<Integer, Long> memo = new HashMap<>();
        System.out.print("Serie: ");
        for (int i = 0; i <= limite; i++) {
            System.out.print(calcularFibonacci(i, memo) + (i < limite ? ", " : ""));
        }
        System.out.println();
    }
}




/**
 Propósito:
 Calcular la función de Ackermann con límites de seguridad para demostración.
*/
import java.util.Random;

public class AckermannEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;
    private static final int LIMITE_M = 3;
    private static final int LIMITE_N = 6;

    // Ackermann recursiva con validación de límites
    public static int funcionAckermann(int m, int n) {
        if (m < 0 || n < 0) {
            throw new IllegalArgumentException("m y n deben ser >= 0");
        }
        if (m > LIMITE_M || n > LIMITE_N) {
            throw new IllegalArgumentException("valores demasiado grandes para demostración");
        }
        if (m == 0) {
            return n + 1;
        }
        if (n == 0) {
            return funcionAckermann(m - 1, 1);
        }
        return funcionAckermann(m - 1, funcionAckermann(m, n - 1));
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int m = generador.nextInt(LIMITE_M + 1); // 0..LIMITE_M
        int n = generador.nextInt(LIMITE_N + 1); // 0..LIMITE_N
        System.out.println("AckermannEjercicio - Entrada: m = " + m + ", n = " + n);
        System.out.println("Resultado: " + funcionAckermann(m, n));
    }
}


/**
 Propósito:
 Implementar Bubble Sort (ordenamiento por burbuja) en una clase independiente.
 Genera un arreglo aleatorio (semilla fija) y muestra antes, proceso y resultado.
*/
import java.util.Random;

public class BurbujaEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;
    private static final int TAMANO_ARREGLO = 12;
    private static final int VALOR_MAXIMO = 99;

    // Ordenamiento por burbuja (una sola responsabilidad)
    public static int ordenarBurbuja(int[] arreglo) {
        int intercambios = 0;
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                    intercambios++;
                    huboIntercambio = true;
                }
            }
            if (!huboIntercambio) {
                break;
            }
        }
        return intercambios;
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int[] arreglo = new int[TAMANO_ARREGLO];
        for (int i = 0; i < TAMANO_ARREGLO; i++) {
            arreglo[i] = generador.nextInt(VALOR_MAXIMO + 1);
        }
        System.out.println("BurbujaEjercicio - Arreglo inicial:");
        imprimirArreglo(arreglo);
        int intercambios = ordenarBurbuja(arreglo);
        System.out.println("Intercambios realizados: " + intercambios);
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arreglo);
    }

    private static void imprimirArreglo(int[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}



/**
 Propósito:
 Implementar Selection Sort en clase independiente.
*/
import java.util.Random;

public class SeleccionEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;
    private static final int TAMANO_ARREGLO = 12;
    private static final int VALOR_MAXIMO = 99;

    // Ordenamiento por selección
    public static void ordenarSeleccion(int[] arreglo) {
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            int indiceMinimo = i;
            for (int j = i + 1; j < n; j++) {
                if (arreglo[j] < arreglo[indiceMinimo]) {
                    indiceMinimo = j;
                }
            }
            if (indiceMinimo != i) {
                int temp = arreglo[i];
                arreglo[i] = arreglo[indiceMinimo];
                arreglo[indiceMinimo] = temp;
            }
        }
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int[] arreglo = new int[TAMANO_ARREGLO];
        for (int i = 0; i < TAMANO_ARREGLO; i++) {
            arreglo[i] = generador.nextInt(VALOR_MAXIMO + 1);
        }
        System.out.println("SeleccionEjercicio - Arreglo inicial:");
        imprimirArreglo(arreglo);
        ordenarSeleccion(arreglo);
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arreglo);
    }

    private static void imprimirArreglo(int[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}



/**
 Propósito:
 Implementar Insertion Sort en clase independiente.
*/
import java.util.Random;

public class InsercionEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;
    private static final int TAMANO_ARREGLO = 12;
    private static final int VALOR_MAXIMO = 99;

    // Ordenamiento por inserción
    public static int ordenarInsercion(int[] arreglo) {
        int movimientos = 0;
        for (int i = 1; i < arreglo.length; i++) {
            int clave = arreglo[i];
            int j = i - 1;
            while (j >= 0 && arreglo[j] > clave) {
                arreglo[j + 1] = arreglo[j];
                j--;
                movimientos++;
            }
            arreglo[j + 1] = clave;
        }
        return movimientos;
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int[] arreglo = new int[TAMANO_ARREGLO];
        for (int i = 0; i < TAMANO_ARREGLO; i++) {
            arreglo[i] = generador.nextInt(VALOR_MAXIMO + 1);
        }
        System.out.println("InsercionEjercicio - Arreglo inicial:");
        imprimirArreglo(arreglo);
        int movimientos = ordenarInsercion(arreglo);
        System.out.println("Movimientos realizados: " + movimientos);
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arreglo);
    }

    private static void imprimirArreglo(int[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}



/**
 Propósito:
 Implementar Merge Sort (ordenamiento por mezcla) de forma recursiva.
*/
import java.util.Random;

public class MergeSortEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;
    private static final int TAMANO_ARREGLO = 14;
    private static final int VALOR_MAXIMO = 999;

    // Merge Sort recursivo
    public static void ordenarMerge(int[] arreglo) {
        if (arreglo == null || arreglo.length < 2) {
            return;
        }
        int[] aux = new int[arreglo.length];
        ordenarMergeRec(arreglo, aux, 0, arreglo.length - 1);
    }

    private static void ordenarMergeRec(int[] arreglo, int[] aux, int izquierda, int derecha) {
        if (izquierda >= derecha) {
            return;
        }
        int medio = izquierda + (derecha - izquierda) / 2;
        ordenarMergeRec(arreglo, aux, izquierda, medio);
        ordenarMergeRec(arreglo, aux, medio + 1, derecha);
        mezclar(arreglo, aux, izquierda, medio, derecha);
    }

    private static void mezclar(int[] arreglo, int[] aux, int izquierda, int medio, int derecha) {
        for (int k = izquierda; k <= derecha; k++) {
            aux[k] = arreglo[k];
        }
        int i = izquierda;
        int j = medio + 1;
        int k = izquierda;
        while (i <= medio && j <= derecha) {
            if (aux[i] <= aux[j]) {
                arreglo[k++] = aux[i++];
            } else {
                arreglo[k++] = aux[j++];
            }
        }
        while (i <= medio) {
            arreglo[k++] = aux[i++];
        }
        // la mitad derecha ya está en su lugar si quedan elementos
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int[] arreglo = new int[TAMANO_ARREGLO];
        for (int i = 0; i < TAMANO_ARREGLO; i++) {
            arreglo[i] = generador.nextInt(VALOR_MAXIMO + 1);
        }
        System.out.println("MergeSortEjercicio - Arreglo inicial:");
        imprimirArreglo(arreglo);
        ordenarMerge(arreglo);
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arreglo);
    }

    private static void imprimirArreglo(int[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}



/**
 Propósito:
 Implementar Quick Sort (ordenamiento rápido) con partición Lomuto.
*/
import java.util.Random;

public class QuickSortEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;
    private static final int TAMANO_ARREGLO = 14;
    private static final int VALOR_MAXIMO = 999;

    // Quick Sort recursivo
    public static void ordenarQuick(int[] arreglo) {
        ordenarQuickRec(arreglo, 0, arreglo.length - 1);
    }

    private static void ordenarQuickRec(int[] arreglo, int izquierda, int derecha) {
        if (izquierda >= derecha) {
            return;
        }
        int pivote = particionar(arreglo, izquierda, derecha);
        ordenarQuickRec(arreglo, izquierda, pivote - 1);
        ordenarQuickRec(arreglo, pivote + 1, derecha);
    }

    private static int particionar(int[] arreglo, int izquierda, int derecha) {
        int pivote = arreglo[derecha];
        int i = izquierda;
        for (int j = izquierda; j < derecha; j++) {
            if (arreglo[j] <= pivote) {
                int temp = arreglo[i];
                arreglo[i] = arreglo[j];
                arreglo[j] = temp;
                i++;
            }
        }
        int temp = arreglo[i];
        arreglo[i] = arreglo[derecha];
        arreglo[derecha] = temp;
        return i;
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int[] arreglo = new int[TAMANO_ARREGLO];
        for (int i = 0; i < TAMANO_ARREGLO; i++) {
            arreglo[i] = generador.nextInt(VALOR_MAXIMO + 1);
        }
        System.out.println("QuickSortEjercicio - Arreglo inicial:");
        imprimirArreglo(arreglo);
        ordenarQuick(arreglo);
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arreglo);
    }

    private static void imprimirArreglo(int[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}



/**
 Propósito:
 Implementar Heap Sort (ordenamiento por montículo) en clase independiente.
*/
import java.util.Random;

public class HeapSortEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;
    private static final int TAMANO_ARREGLO = 14;
    private static final int VALOR_MAXIMO = 999;

    // Heap Sort
    public static void ordenarHeap(int[] arreglo) {
        int n = arreglo.length;
        // Construir heap máximo
        for (int i = n / 2 - 1; i >= 0; i--) {
            hundir(arreglo, n, i);
        }
        // Extraer elementos del heap
        for (int i = n - 1; i > 0; i--) {
            int temp = arreglo[0];
            arreglo[0] = arreglo[i];
            arreglo[i] = temp;
            hundir(arreglo, i, 0);
        }
    }

    private static void hundir(int[] arreglo, int tamano, int indice) {
        int mayor = indice;
        int izquierda = 2 * indice + 1;
        int derecha = 2 * indice + 2;
        if (izquierda < tamano && arreglo[izquierda] > arreglo[mayor]) {
            mayor = izquierda;
        }
        if (derecha < tamano && arreglo[derecha] > arreglo[mayor]) {
            mayor = derecha;
        }
        if (mayor != indice) {
            int temp = arreglo[indice];
            arreglo[indice] = arreglo[mayor];
            arreglo[mayor] = temp;
            hundir(arreglo, tamano, mayor);
        }
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int[] arreglo = new int[TAMANO_ARREGLO];
        for (int i = 0; i < TAMANO_ARREGLO; i++) {
            arreglo[i] = generador.nextInt(VALOR_MAXIMO + 1);
        }
        System.out.println("HeapSortEjercicio - Arreglo inicial:");
        imprimirArreglo(arreglo);
        ordenarHeap(arreglo);
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arreglo);
    }

    private static void imprimirArreglo(int[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}



/**
 Propósito:
 Implementar Counting Sort para enteros no negativos con rango limitado.
*/
import java.util.Random;

public class CountingSortEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;
    private static final int TAMANO_ARREGLO = 20;
    private static final int VALOR_MAXIMO = 50; // rango razonable para counting sort

    // Counting Sort (requiere valores >= 0 y rango limitado)
    public static int[] ordenarCounting(int[] arreglo, int maxValor) {
        int[] conteo = new int[maxValor + 1];
        for (int v : arreglo) {
            conteo[v]++;
        }
        int indice = 0;
        int[] resultado = new int[arreglo.length];
        for (int valor = 0; valor <= maxValor; valor++) {
            while (conteo[valor] > 0) {
                resultado[indice++] = valor;
                conteo[valor]--;
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int[] arreglo = new int[TAMANO_ARREGLO];
        for (int i = 0; i < TAMANO_ARREGLO; i++) {
            arreglo[i] = generador.nextInt(VALOR_MAXIMO + 1);
        }
        System.out.println("CountingSortEjercicio - Arreglo inicial:");
        imprimirArreglo(arreglo);
        int[] ordenado = ordenarCounting(arreglo, VALOR_MAXIMO);
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(ordenado);
    }

    private static void imprimirArreglo(int[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}


/**
 Propósito:
 Implementar Radix Sort (base 10) para enteros no negativos.
*/
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class RadixSortEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;
    private static final int TAMANO_ARREGLO = 20;
    private static final int VALOR_MAXIMO = 999;

    // Radix Sort (base 10)
    public static void ordenarRadix(int[] arreglo) {
        int max = obtenerMaximo(arreglo);
        int exp = 1;
        while (max / exp > 0) {
            contarPorDigito(arreglo, exp);
            exp *= 10;
        }
    }

    private static int obtenerMaximo(int[] arreglo) {
        int max = 0;
        for (int v : arreglo) {
            if (v > max) {
                max = v;
            }
        }
        return max;
    }

    private static void contarPorDigito(int[] arreglo, int exp) {
        int n = arreglo.length;
        int[] salida = new int[n];
        int[] conteo = new int[10];
        for (int i = 0; i < n; i++) {
            int digito = (arreglo[i] / exp) % 10;
            conteo[digito]++;
        }
        for (int i = 1; i < 10; i++) {
            conteo[i] += conteo[i - 1];
        }
        for (int i = n - 1; i >= 0; i--) {
            int digito = (arreglo[i] / exp) % 10;
            salida[conteo[digito] - 1] = arreglo[i];
            conteo[digito]--;
        }
        for (int i = 0; i < n; i++) {
            arreglo[i] = salida[i];
        }
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int[] arreglo = new int[TAMANO_ARREGLO];
        for (int i = 0; i < TAMANO_ARREGLO; i++) {
            arreglo[i] = generador.nextInt(VALOR_MAXIMO + 1);
        }
        System.out.println("RadixSortEjercicio - Arreglo inicial:");
        imprimirArreglo(arreglo);
        ordenarRadix(arreglo);
        System.out.println("Arreglo ordenado:");
        imprimirArreglo(arreglo);
    }

    private static void imprimirArreglo(int[] arreglo) {
        System.out.print("[");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}




/**
 Propósito:
 Resolver Torres de Hanoi recursivamente y mostrar los movimientos.
 Restricciones:
  - n discos debe ser razonable (p. ej. <= 10) para evitar demasiados movimientos.
*/
import java.util.Random;

public class TorresHanoiEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Imprime movimientos de Hanoi: mover n discos de origen a destino usando auxiliar
    public static void resolverHanoi(int n, char origen, char destino, char auxiliar) {
        if (n <= 0) {
            return;
        }
        if (n == 1) {
            System.out.println("Mover disco 1 de " + origen + " a " + destino);
            return;
        }
        resolverHanoi(n - 1, origen, auxiliar, destino);
        System.out.println("Mover disco " + n + " de " + origen + " a " + destino);
        resolverHanoi(n - 1, auxiliar, destino, origen);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int discos = 1 + generador.nextInt(5); // 1..5 para demostración
        System.out.println("TorresHanoiEjercicio - Discos: " + discos);
        resolverHanoi(discos, 'A', 'C', 'B');
    }
}




/**
 Propósito:
 Calcular combinaciones C(n, k) recursivamente usando la relación binomial.
 Restricciones:
  - 0 <= k <= n
*/
import java.util.Random;

public class CombinacionesEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // C(n,k) recursivo
    public static long calcularCombinacion(int n, int k) {
        if (k < 0 || k > n) {
            return 0;
        }
        if (k == 0 || k == n) {
            return 1;
        }
        return calcularCombinacion(n - 1, k - 1) + calcularCombinacion(n - 1, k);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int n = 5 + generador.nextInt(6); // 5..10
        int k = generador.nextInt(n + 1);
        System.out.println("CombinacionesEjercicio - Entrada: n = " + n + ", k = " + k);
        System.out.println("Resultado C(n,k): " + calcularCombinacion(n, k));
    }
}



/**
 Propósito:
 Generar todas las permutaciones de una cadena usando recursión.
 Restricciones:
  - Longitud de la cadena pequeña (p. ej. <= 8) para evitar explosión combinatoria.
*/
import java.util.Random;

public class PermutacionesEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Genera permutaciones recursivas acumulando prefijo
    public static void generarPermutaciones(String prefijo, String resto) {
        if (resto.length() == 0) {
            System.out.println(prefijo);
            return;
        }
        for (int i = 0; i < resto.length(); i++) {
            String nuevoPrefijo = prefijo + resto.charAt(i);
            String nuevoResto = resto.substring(0, i) + resto.substring(i + 1);
            generarPermutaciones(nuevoPrefijo, nuevoResto);
        }
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        String base = "ABCDEF";
        int longitud = 3 + generador.nextInt(3); // 3..5
        String entrada = base.substring(0, longitud);
        System.out.println("PermutacionesEjercicio - Entrada: \"" + entrada + "\"");
        generarPermutaciones("", entrada);
    }
}




/**
 Propósito:
 Generar el conjunto potencia (todos los subconjuntos) de un arreglo usando recursión.
 Restricciones:
  - Tamaño pequeño (p. ej. <= 16) para evitar 2^n grande.
*/
import java.util.Random;
import java.util.ArrayList;
import java.util.List;

public class SubconjuntosEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Genera subconjuntos recursivamente
    public static void generarSubconjuntos(int[] arreglo, int indice, List<Integer> actual) {
        if (indice == arreglo.length) {
            System.out.println(actual);
            return;
        }
        // No incluir elemento
        generarSubconjuntos(arreglo, indice + 1, actual);
        // Incluir elemento
        actual.add(arreglo[indice]);
        generarSubconjuntos(arreglo, indice + 1, actual);
        actual.remove(actual.size() - 1);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int tamano = 3 + generador.nextInt(4); // 3..6
        int[] arreglo = new int[tamano];
        for (int i = 0; i < tamano; i++) {
            arreglo[i] = generador.nextInt(10);
        }
        System.out.print("SubconjuntosEjercicio - Arreglo: [");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println("]");
        generarSubconjuntos(arreglo, 0, new ArrayList<Integer>());
    }
}




/**
 Propósito:
 Implementar búsqueda binaria recursiva en un arreglo ordenado.
 Restricciones:
  - El arreglo debe estar ordenado ascendentemente.
*/
import java.util.Random;
import java.util.Arrays;

public class BuscarBinarioRecursivoEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Búsqueda binaria recursiva: retorna índice o -1 si no existe
    public static int buscarBinario(int[] arreglo, int izquierda, int derecha, int objetivo) {
        if (izquierda > derecha) {
            return -1;
        }
        int medio = izquierda + (derecha - izquierda) / 2;
        if (arreglo[medio] == objetivo) {
            return medio;
        } else if (arreglo[medio] > objetivo) {
            return buscarBinario(arreglo, izquierda, medio - 1, objetivo);
        } else {
            return buscarBinario(arreglo, medio + 1, derecha, objetivo);
        }
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int tamano = 10;
        int[] arreglo = new int[tamano];
        for (int i = 0; i < tamano; i++) {
            arreglo[i] = generador.nextInt(50);
        }
        Arrays.sort(arreglo);
        int objetivo = arreglo[generador.nextInt(tamano)];
        System.out.print("BuscarBinarioRecursivoEjercicio - Arreglo ordenado: ");
        System.out.println(Arrays.toString(arreglo));
        System.out.println("Objetivo: " + objetivo);
        int indice = buscarBinario(arreglo, 0, arreglo.length - 1, objetivo);
        System.out.println("Resultado (índice): " + indice);
    }
}



/**
 Propósito:
 Calcular base^exponente recursivamente; soporta exponente negativo devolviendo double.
 Restricciones:
  - Si exponente negativo, base != 0.
*/
import java.util.Random;

public class PotenciaRecursivaEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Potencia recursiva que soporta exponentes negativos
    public static double calcularPotencia(double base, int exponente) {
        if (exponente == 0) {
            return 1.0;
        }
        if (exponente < 0) {
            return 1.0 / calcularPotencia(base, -exponente);
        }
        if (exponente % 2 == 0) {
            double mitad = calcularPotencia(base, exponente / 2);
            return mitad * mitad;
        } else {
            return base * calcularPotencia(base, exponente - 1);
        }
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        double base = 1 + generador.nextInt(9); // 1..9
        int exponente = -4 + generador.nextInt(9); // -4..4
        if (exponente < 0 && base == 0.0) {
            base = 2.0;
        }
        System.out.println("PotenciaRecursivaEjercicio - Entrada: base = " + base + ", exponente = " + exponente);
        System.out.println("Resultado: " + calcularPotencia(base, exponente));
    }
}



/**
 Propósito:
 Sumar recursivamente todos los números pares entre 1 y n.
 Restricciones:
  - n >= 0
*/
import java.util.Random;

public class SumaParesRangoEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Suma pares recursiva hasta n
    public static int sumarPares(int n) {
        if (n <= 0) {
            return 0;
        }
        if (n % 2 == 0) {
            return n + sumarPares(n - 1);
        } else {
            return sumarPares(n - 1);
        }
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int n = generador.nextInt(51); // 0..50
        System.out.println("SumaParesRangoEjercicio - Entrada: n = " + n);
        System.out.println("Resultado: " + sumarPares(n));
    }
}




/**
 Propósito:
 Contar recursivamente cuántas veces aparece un dígito d en el número n.
 Restricciones:
  - n >= 0, 0 <= d <= 9
*/
import java.util.Random;

public class CuentaDigitosRepetidosEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Cuenta ocurrencias del dígito d en n
    public static int contarDigito(int n, int d) {
        if (n == 0) {
            return (d == 0) ? 1 : 0;
        }
        return contarDigitoRec(n, d);
    }

    // Helper para evitar caso n==0 duplicado
    private static int contarDigitoRec(int n, int d) {
        if (n == 0) {
            return 0;
        }
        int actual = (n % 10 == d) ? 1 : 0;
        return actual + contarDigitoRec(n / 10, d);
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int numero = generador.nextInt(100000); // 0..99999
        int digito = generador.nextInt(10); // 0..9
        System.out.println("CuentaDigitosRepetidosEjercicio - Número: " + numero + ", Dígito: " + digito);
        System.out.println("Ocurrencias: " + contarDigito(numero, digito));
    }
}




/**
 Propósito:
 Eliminar duplicados consecutivos en una cadena usando recursión.
 Ejemplo: "aaabbc" -> "abc"
*/
public class EliminarDuplicadosConsecutivosEjercicio {

    // Elimina duplicados consecutivos recursivamente
    public static String eliminarDuplicados(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        }
        char primero = s.charAt(0);
        String restoProcesado = eliminarDuplicados(s.substring(1));
        if (restoProcesado.length() > 0 && restoProcesado.charAt(0) == primero) {
            return restoProcesado;
        } else {
            return primero + restoProcesado;
        }
    }

    public static void main(String[] args) {
        String[] ejemplos = { "aaabbc", "aabccdd", "abc", "", "aaaa" };
        for (String ejemplo : ejemplos) {
            System.out.println("Entrada: \"" + ejemplo + "\" -> Resultado: \"" + eliminarDuplicados(ejemplo) + "\"");
        }
    }
}




/**
 Propósito:
 Crear un árbol binario pequeño y mostrar recorridos preorden, inorden y postorden recursivos.
*/
import java.util.Random;

public class RecorrerArbolBinarioEjercicio {
    private static final Integer SEMILLA_PRUEBA = 42;

    // Nodo simple de árbol binario
    static class Nodo {
        int valor;
        Nodo izquierdo;
        Nodo derecho;
        Nodo(int v) { valor = v; }
    }

    // Construye un árbol de ejemplo recursivamente (completo hasta profundidad d)
    public static Nodo construirArbolEjemplo(int profundidad, Random generador) {
        if (profundidad <= 0) {
            return null;
        }
        Nodo raiz = new Nodo(generador.nextInt(100));
        raiz.izquierdo = construirArbolEjemplo(profundidad - 1, generador);
        raiz.derecho = construirArbolEjemplo(profundidad - 1, generador);
        return raiz;
    }

    public static void preorden(Nodo nodo) {
        if (nodo == null) return;
        System.out.print(nodo.valor + " ");
        preorden(nodo.izquierdo);
        preorden(nodo.derecho);
    }

    public static void inorden(Nodo nodo) {
        if (nodo == null) return;
        inorden(nodo.izquierdo);
        System.out.print(nodo.valor + " ");
        inorden(nodo.derecho);
    }

    public static void postorden(Nodo nodo) {
        if (nodo == null) return;
        postorden(nodo.izquierdo);
        postorden(nodo.derecho);
        System.out.print(nodo.valor + " ");
    }

    public static void main(String[] args) {
        Random generador = new Random(SEMILLA_PRUEBA);
        int profundidad = 3; // árbol pequeño para demostración
        Nodo raiz = construirArbolEjemplo(profundidad, generador);
        System.out.print("Preorden: ");
        preorden(raiz);
        System.out.println();
        System.out.print("Inorden: ");
        inorden(raiz);
        System.out.println();
        System.out.print("Postorden: ");
        postorden(raiz);
        System.out.println();
    }
}




