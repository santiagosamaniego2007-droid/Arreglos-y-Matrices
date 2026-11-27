// Leer tres calificaciones y calcular su promedio.
Algoritmo PromedioNotas
    Definir notas, suma, promedio Como Real
    Definir i Como Entero
    Dimension notas[3]

    suma <- 0

    Para i <- 1 Hasta 3 Hacer
        Escribir "Ingrese la nota ", i
        Leer notas[i]
        suma <- suma + notas[i]
    FinPara

    promedio <- suma / 3
    Escribir "Promedio: ", promedio
FinAlgoritmo
