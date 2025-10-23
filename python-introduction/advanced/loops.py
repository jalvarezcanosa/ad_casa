def simple_for():
    for i in range(60):
        print(i)

def simple_for_with_begin():
    for i in range(93, 136):
        print(i)

def simple_for_with_step():
    for i in range(93, 136, 3):
        print(i)

def parity(bigger_than, smaller_than):
    for i in range(bigger_than + 1, smaller_than):
        if i % 2 == 0:
            print(i, "es par")
        else:
            print(i, "es impar")

def show_multiples():
    for i in range(23, 62):
        if i % 5 == 0:
            print(i)

def look_for_dino(dino):
    dinosaurios = ["Triceratops", "Tiranosaurio", "Diplodocus", "Pterodáctilo", "Velocirraptor"]
    for dinosaurio in dinosaurios:
        if dinosaurio == dino:
            return True
    return False

def find_dino2(dinosaur):
    return dinosaur in ["Triceratops", "Diplodocus", "Pterodáctilo"]

def example_length():
    list1 = ["Alice", "Bob"]
    size1 = len(list1)
    print("El tamaño de la primera lista es: " + str(size1))

    list2 = [None, None, None, None, None]
    size2 = len(list2)
    print("El tamaño de la segunda lista es: " + str(size2))

    list3 = [[1, 2], [3, 4]]
    size3 = len(list3)
    print("El tamaño de la tercera lista es: " + str(size3))

def retrieve_value(indice):
    list = [4, 8, -35, "Pepe Depura", 5]
    if len(list) < indice:
        return None
    else:
        return list[indice]

if __name__ == "__main__":
    simple_for()
    simple_for_with_begin()
    simple_for_with_step()
    parity(12, 26)
    show_multiples()
    look_for_dino("Triceratops")
    print(retrieve_value(2))