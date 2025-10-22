def make_question():
    question = """
¿Cuál es la universidad más antigua de Europa, fundada en 1088, que sigue en funcionamiento actualmente?

a) Universidad de París
b) Universidad de Bolonia
c) Universidad de Oxford    
"""
    print(question)
    choice = input("Escoge tu respuesta (a, b ó c): ")
    while choice != 'a' and choice != 'b' and choice != 'c':
        choice = input("¿Serías tan amable de escoger una respuesta válida (a, b ó c)?: ")
    if choice == 'b':
        print("¡ENHORABUENA! ¡HAS ACERTADO! Ganaste 129 puntos")
    else:
        print("¡Fallaste! Pero no pasa nada, ¡sigue intentándolo!")

def make_question2():
    question2 = """
¿Cuál es el resultado de SUMAR estos números?
466
570
"""
    print(question2)
    try:
        answer = int(input("Dime tu respuesta: "))
        if answer == 1036:
            print("Has acertado, ¡enhorabuena!")
        else:
            print("Parece que esa respuesta no es correcta, ¡no te rindas!")
    except ValueError:
        print("¡No has introducido un número válido!")


if __name__ == '__main__':
    make_question()
    make_question2()
