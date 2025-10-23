from django.http import JsonResponse

def my_first_endpoint(request):
    json_dictionary = {
        "has_been_successful": True,
        "message": "Ha ido bien"
    }
    return JsonResponse(json_dictionary)

def my_not_found_endpoint(request):
    json_dictionary = {
        "message": "No encontrado"
    }
    return JsonResponse(json_dictionary, status=404)

def my_list_endpoint(request):
    animals = [
        "Focha común (Fulica atra)",
        "Fartet (Aphanius iberus)",
        "Samaruc (Valencia hispanica)"
    ]
    return JsonResponse(animals, safe=False)

