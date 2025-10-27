from django.http import JsonResponse

def health_check(request):
    http_response = {"is_up": True}
    return JsonResponse(http_response)

def table_of_six(request):
    http_response = []

    for i in range(6,60 + 1):
        if i % 6 == 0:
            http_response.append(i)

    return JsonResponse(http_response, safe=False)