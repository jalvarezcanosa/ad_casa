from django.http import JsonResponse


def wishlist(request):
    json_comment = "Hola, Papá Noel, he sido una persona excelente, trabajora, estudiosa, amable y buena. Te envío mi lista de regalos. Más vale que no falte ni uno o te vas a enterar"
    json_deseos = ["Playstation 8", "Ordenador i9 con gráfica potente", "Yoyó"]
    json_response = {"comentario": json_comment, "deseos": json_deseos}
    return JsonResponse(json_response, safe=False)