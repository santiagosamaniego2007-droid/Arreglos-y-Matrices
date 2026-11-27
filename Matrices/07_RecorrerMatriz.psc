// Leer y mostrar una matriz de dos filas y tres columnas.
Algoritmo RecorrerMatriz
    Definir numeros, i, j Como Entero
    Dimension numeros[2,3]

    Para i <- 1 Hasta 2 Hacer
        Para j <- 1 Hasta 3 Hacer
            Escribir "Ingrese un numero:"
            Leer numeros[i,j]
        FinPara
    FinPara

    Para i <- 1 Hasta 2 Hacer
        Para j <- 1 Hasta 3 Hacer
            Escribir Sin Saltar numeros[i,j], " "
        FinPara
        Escribir ""
    FinPara
FinAlgoritmo
