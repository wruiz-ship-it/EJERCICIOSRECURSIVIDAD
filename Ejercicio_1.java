
//1.Leer un numero entero y n calcular la factorial de dicho numero. 


import java.util.Scanner;

public class Ejercicio_1 {
    public static void main(String[] args) {
        System.out.println("Ingrese un numero para calcular su factorial:.\n");
        int numero = leerNumero();
        if (validarNumero(numero)) {
            int resultado = factorial(numero);
            mostrarResultado(numero, resultado);
        } else {
            System.out.println("Por favor ingrese un numero entero no negativo");
        }
    }

    public static int leerNumero() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese un numero entero: ");
        int n = scanner.nextInt();
        return n;
    }

    public static boolean validarNumero(int n) {
        return n >= 0;
    }

    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void mostrarResultado(int n, int resultado) {
        System.out.println("El factorial de " + n + " es: " + resultado);
    }
}

/**
Actúa como un profesor de programación experto que enseña buenas prácticas de código.

Necesito que resuelvas el siguiente ejercicio aplicando ESTRICTAMENTE estas reglas:

═══════════════════════════════════════════════════════════════
📋 REGLAS OBLIGATORIAS
═══════════════════════════════════════════════════════════════

1. CLEAN CODE (Código Limpio):
   ✓ Funciones pequeñas con una sola responsabilidad
   ✓ Indentación correcta y consistente
   ✓ Espacios entre operadores y después de comas
   ✓ Máximo 20-30 líneas por función
   ✓ Evitar código repetido (DRY - Don't Repeat Yourself)

2. NOMENCLATURA EN ESPAÑOL:
   ✓ TODOS los nombres deben estar en español
   ✓ Variables: camelCase (ejemploDeVariable)
   ✓ Funciones: camelCase con verbos (calcularPromedio, obtenerMaximo)
   ✓ Clases: PascalCase (EstudianteUniversitario)
   ✓ Constantes: MAYÚSCULAS_CON_GUIONES (NUMERO_MAXIMO_ESTUDIANTES)
   ✓ NO usar abreviaciones: "numeroEstudiantes" NO "numEst" o "nEst"
   ✓ Nombres descriptivos y autoexplicativos

3. NÚMEROS ALEATORIOS:
   ✓ Usar Random/Math.random() para generar datos de prueba
   ✓ Generar arrays con valores random
   ✓ Usar rangos realistas según el contexto
   ✓ Incluir semilla (seed) opcional para reproducibilidad

4. COMENTARIOS Y DOCUMENTACIÓN:
   ✓ Comentario al inicio explicando el propósito del código
   ✓ Comentarios en cada función explicando parámetros y retorno
   ✓ Comentarios inline para lógica compleja
   ✓ NO comentar lo obvio

5. ESTRUCTURA DEL CÓDIGO:
   ✓ Separar lógica en funciones reutilizables
   ✓ Función main() o método principal para ejecutar
   ✓ Validación de datos cuando sea necesario
   ✓ Manejo de casos especiales

6. SALIDA/OUTPUT:
   ✓ Mostrar los datos generados aleatoriamente
   ✓ Mostrar el proceso paso a paso (si es relevante)
   ✓ Mostrar el resultado final claramente
   ✓ Usar formato legible (tablas, separadores, etc.)
*/