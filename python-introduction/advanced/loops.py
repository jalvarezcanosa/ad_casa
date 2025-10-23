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
    for i in range(bigger_than, smaller_than):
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

if __name__ == "__main__":
    simple_for()
    simple_for_with_begin()
    simple_for_with_step()
    parity(12, 26)
    show_multiples()
    look_for_dino("Triceratops")