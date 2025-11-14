import json
import secrets

import bcrypt
from django.http import JsonResponse
from django.views.decorators.csrf import csrf_exempt

from idearest01app.models import CustomUser, UserSession, Category


def health_check(request):
    http_response = {"is_happy": True}
    return JsonResponse(http_response)

@csrf_exempt
def users(request):
    if request.method != 'POST':
        return JsonResponse({'error': 'HTTP method not supported'}, status=405)

    try:
        body_json = json.loads(request.body)
    except json.decoder.JSONDecodeError:
        return JsonResponse({"error": "Missing parameter"}, status=400)

    json_username = body_json['new_username']
    json_email = body_json['useremail']

    if '@' not in json_email or len(json_email) < 7:
        return JsonResponse({"error": "Email not valid"}, status=400)

    if CustomUser.objects.filter(email=json_email).exists():
        return JsonResponse({"error": "Email already registered"}, status=409)

    json_password = body_json['user_password']
    salted_and_hashed_pass = bcrypt.hashpw(json_password.encode('utf8'), bcrypt.gensalt()).decode('utf8')
    user_object = CustomUser(email=json_email, username=json_username, encrypted_password=salted_and_hashed_pass)
    user_object.save()
    return JsonResponse({"is_created": True}, status=201)  # Devolvemos al cliente un 201 Created

@csrf_exempt
def sessions(request):
    if request.method != 'POST':
        return JsonResponse({'error': 'HTTP method unsupported'}, status=405)

    try:
        body_json = json.loads(request.body)
    except json.decoder.JSONDecodeError:
        return JsonResponse({"error": "Missing parameter"}, status=400)

    json_email = body_json['email']
    json_password = body_json['user_password']

    try:
        db_user = CustomUser.objects.get(email=json_email)
    except CustomUser.DoesNotExist:
        return JsonResponse({"error": "User not found"}, status=404)

    if bcrypt.checkpw(json_password.encode('utf8'), db_user.encrypted_password.encode('utf8')):
        # json_password y db_user.encrypted_password coinciden
        random_token = secrets.token_hex(10)
        session = UserSession(person=db_user, token=random_token)
        session.save()
        return JsonResponse({"session_token": random_token}, status=201)
    else:
        return JsonResponse({"error": "Password not valid"}, status=401)

def categories(request):
    if request.method != 'GET':
        return JsonResponse({'error': 'HTTP method unsupported'}, status=405)
    else:
        json_response = []
        categories = Category.objects.all()
        for category in categories:
            json_response.append(category.__str__())
        return JsonResponse({"categories": json_response}, status=200)



