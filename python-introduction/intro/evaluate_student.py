from intro.maths import sum_two_values

if __name__ == "__main__":
    nota_practica = 4
    nota_teoria = 4

    print("La nota de prácticas es:" , nota_practica)
    print("La nota de teoria es:" , nota_teoria)

    evaluacion_final = sum_two_values(nota_practica, nota_teoria)

    print("Evaluación final:", evaluacion_final)
