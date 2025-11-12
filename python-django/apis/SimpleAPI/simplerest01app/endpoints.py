import datetime
import json

from django.http import JsonResponse
from django.views.decorators.csrf import csrf_exempt


def health_check(request):
    http_response = {"is_up": True}
    return JsonResponse(http_response)

def table_of_six(request):
    http_response = []

    for i in range(6,60 + 1):
        if i % 6 == 0:
            http_response.append(i)

    return JsonResponse(http_response, safe=False)

def multiplication_table(request, number):
    http_response = []

    print("El usuario ha visitado la tabla del " + number)

    if number == "one":
        for i in range(1,10 + 1):
            if i % 1 == 0:
                http_response.append(i)
        return JsonResponse(http_response, safe=False)
    elif number == "two":
        for i in range(2, 20 + 1):
            if i % 2 == 0:
                http_response.append(i)
        return JsonResponse(http_response, safe=False)
    elif number == "three":
        for i in range(3, 30 + 1):
            if i % 3 == 0:
                http_response.append(i)
        return JsonResponse(http_response, safe=False)
    elif number == "four":
        for i in range(4, 40 + 1):
            if i % 4 == 0:
                http_response.append(i)
        return JsonResponse(http_response, safe=False)
    elif number == "five":
        for i in range(5, 50 + 1):
            if i % 5 == 0:
                http_response.append(i)
        return JsonResponse(http_response, safe=False)
    elif number == "six":
        for i in range(6, 60 + 1):
            if i % 6 == 0:
                http_response.append(i)
        return JsonResponse(http_response, safe=False)
    elif number == "seven":
        for i in range(7, 70 + 1):
            if i % 7 == 0:
                http_response.append(i)
        return JsonResponse(http_response, safe=False)
    elif number == "eight":
        for i in range(8, 80 + 1):
            if i % 8 == 0:
                http_response.append(i)
        return JsonResponse(http_response, safe=False)
    elif number == "nine":
        for i in range(9, 90 + 1):
            if i % 1 == 0:
                http_response.append(i)
        return JsonResponse(http_response, safe=False)
    elif number == "ten":
        for i in range(10, 100 + 1):
            if i % 10 == 0:
                http_response.append(i)
        return JsonResponse(http_response, safe=False)
    else:
        error_response = {"error": "Number invalid. Only one to ten are supported"}
        return JsonResponse(error_response, status=404)

def multiply_number_improved(request, number):
    result = []
    for i in range(1, 11):
        result.append(number * i)
    return JsonResponse(result, safe=False)

def multiplication_table_query_param(request):
    number = request.GET.get("j", None)

    if number is not None:
        try:
            number_int = int(number)
        except ValueError:
            return JsonResponse({"error": "Parameter 'j' must be a number"}, status=400)
        result = []
        for i in range(1, 11):
            result.append(number_int * i)
        return JsonResponse(result, safe=False)
    else:
        return JsonResponse({"error": "Missing 'j' parameter"}, status=400)

def is_prime_number(request, number):
    if number == 0:
        return JsonResponse({"error": "Parameter must be a number greater than 0"}, status=400)
    elif number == 1:
        return JsonResponse({"is_prime": True})
    elif number == 2:
        return JsonResponse({"is_prime": True})
    elif number % 2 == 0:
        return JsonResponse({"is_prime": False})
    for i in range(3, int(number ** 0.5) + 1, 2):
        if number % i == 0:
            return JsonResponse({"is_prime": False})
    return JsonResponse({"is_prime": True})

def years_since(request):
    year = request.GET.get("k", None)
    current_year = datetime.datetime.now().year

    if year is None:
        return JsonResponse({"error": "Missing required 'k' parameter"}, status=400)

    try:
        year_int = int(year)
    except ValueError:
        return JsonResponse({"error": "Parameter must be a valid number"}, status = 400)

    if year_int > current_year:
        return JsonResponse({"error": "Years in the future are invalid"}, status=400)

    N =  current_year - year_int
    return JsonResponse({"years": N})

@csrf_exempt
def resource_example(request, number):
    if request.method != 'POST':
        return JsonResponse({"error": "HTTP method not supported"}, status=405)
    if len(request.body) == 0:
        return JsonResponse({"message": "You have sent a POST to the resource " + str(number)})

    http_body = json.loads(request.body)
    client_mood = http_body.get("mood", "No mood")
    return JsonResponse(
        {"message": "You have sent a POST to the resource " + str(number) + " and your mood is " + client_mood})

@csrf_exempt
def preferred_animal(request):
    if request.method != 'POST':
        return JsonResponse({"error": "HTTP method not supported"}, status=405)
    if len(request.body) == 0:
        return JsonResponse({"message": "The body must have something"}, status=400)

    http_body = json.loads(request.body)

    if "name" not in http_body:
        return JsonResponse({"error": 'JSON no es válido (no contiene la clave "name")'}, status=400)

    name_animal = http_body.get("name", "No animal")

    if name_animal == "Cat":
        return JsonResponse({"message": "That is nice! Seven lives will make it"})

    return JsonResponse({"message": "Alright! Have a nice day"})

@csrf_exempt
def example(request):
    if request.method == "GET":
        message = "Reading some data, huh?"
    elif request.method == "POST":
        message = "This should create a new thing!"
    elif request.method == "PUT":
        message = "You can update any element with this"
    elif request.method == "DELETE":
        message = "This will remove one or many elements, for sure!"
    else:
        # Esta línea nunca se ejecutará si el verbo HTTP no es GET, POST, PUT o DELETE
        return JsonResponse({"error": "HTTP method not allowed"}, status=405)
    # Flujo normal
    return JsonResponse({"message": message})
