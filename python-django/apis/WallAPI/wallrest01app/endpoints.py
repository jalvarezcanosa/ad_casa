from django.http import JsonResponse
from wallrest01app.models import Entry


def all_entries(request):
    if request.method != "GET":
        return JsonResponse({"error": "HTTP method not supported"}, status=405)
    json_response = []
    all_rows = Entry.objects.all()
    for row in all_rows:
        json_response.append(row.to_json())
    return JsonResponse(json_response, safe=False)