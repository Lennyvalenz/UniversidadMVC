package com.mycompany.promediocalificaciones;

import java.util.Scanner;

public class PromedioCalificaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double suma = 0;
        double promedio;

        // Pedir 10 calificaciones
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingresa la calificación " + i + ": ");
            double calificacion = sc.nextDouble();
            suma = suma + calificacion;
        }

        // Calcular promedio
        promedio = suma / 10;

        // Mostrar resultado
        System.out.println("El promedio es: " + promedio);
    }
}