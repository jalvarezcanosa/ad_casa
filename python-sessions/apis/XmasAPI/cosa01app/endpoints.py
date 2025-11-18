from django.http import JsonResponse


def wishlist(request):
    json_response = []
    json_comment = "Hola, Papá Noel, he sido una persona excelente, trabajora, estudiosa, amable y buena. Te envío mi lista de regalos. Más vale que no falte ni uno o te vas a enterar"
    json_deseos = []
    json_deseos.append("Playstation 8")
    json_deseos.append("Ordenador i9 con gráfica potente")
    json_deseos.append("Yoyó")
    json_response.append({"comment": json_comment, "deseos": json_deseos})
    return JsonResponse(json_response, safe=False)