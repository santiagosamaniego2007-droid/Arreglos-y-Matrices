// Representar los pupitres de un aula con una matriz.
Algoritmo MatrizPupitres
    Definir pupitres, i, j, contador Como Entero
    Dimension pupitres[2,3]

    contador <- 1

    Para i <- 1 Hasta 2 Hacer
        Para j <- 1 Hasta 3 Hacer
            pupitres[i,j] <- contador
            contador <- contador + 1
        FinPara
    FinPara

    Para i <- 1 Hasta 2 Hacer
        Para j <- 1 Hasta 3 Hacer
            Escribir "Fila: ", i, " Columna: ", j
            Escribir "Pupitre: ", pupitres[i,j]
        FinPara
    FinPara
FinAlgoritmo
