class ChatBot:
    def __init__(self):
        self.name = "Gaia"
        print("ChatBot creado")

    def test_hello(self):
        print("¡Hola!")

    def test_one_param(self, number):
        print("Tu número es: " + str(number))

    def substract_numbers(self, number1, number2):
        print(str(f"{number1} - {number2}"))
