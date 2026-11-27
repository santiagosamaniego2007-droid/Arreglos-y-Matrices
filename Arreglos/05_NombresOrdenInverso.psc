// Leer cuatro nombres y mostrarlos en orden inverso.
Algoritmo NombresOrdenInverso
    Definir nombres Como Caracter
    Definir i Como Entero
    Dimension nombres[4]

    Para i <- 1 Hasta 4 Hacer
        Escribir "Ingrese un nombre:"
        Leer nombres[i]
    FinPara

    Para i <- 4 Hasta 1 Con Paso -1 Hacer
        Escribir nombres[i]
    FinPara
FinAlgoritmo
