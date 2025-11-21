import json
import secrets

import bcrypt
from django.http import JsonResponse
from django.views.decorators.csrf import csrf_exempt

from idearest01app.models import CustomUser, UserSession, Category, Idea, Comment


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

    try:
        json_username = body_json['new_username']
        json_email = body_json['useremail']
        json_password = body_json['user_password']
    except KeyError:
        return JsonResponse({"error": "Missing parameter"}, status=400)

    if '@' not in json_email or len(json_email) < 7:
        return JsonResponse({"error": "Email not valid"}, status=400)

    if CustomUser.objects.filter(email=json_email).exists():
        return JsonResponse({"error": "Email already registered"}, status=409)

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

    try:
        json_email = body_json['email']
        json_password = body_json['user_password']
    except KeyError:
        return JsonResponse({"error": "Missing parameter"}, status=400)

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
        categories = Category.objects.all()

        json_response = [
            {
                "cat_id": category.id,
                "title": category.title,

            }
            for category in categories
        ]
        return JsonResponse(json_response, status=200, safe=False)

@csrf_exempt
def ideas(request, category_id):
    if request.method == 'POST':
        try:
            category = Category.objects.get(id=category_id)
            body_json = json.loads(request.body)
            json_title = body_json['idea_name']
            json_description = body_json['description']
            idea = Idea()
            # ¿De quién es la idea?
            authenticated_user = __get_request_user(request)
            if authenticated_user is None:
                return JsonResponse({"error": "You did not provide a valid session token"}, status=401)
            idea.user = authenticated_user
            idea.title = json_title
            idea.description = json_description
            idea.category = category
            idea.save()
            return JsonResponse({"created": True}, status=201)
        except KeyError:
            return JsonResponse({"error": "Missing parameter in json request body"}, status=400)
        except Category.DoesNotExist:
            return JsonResponse({"error": "Category does not exist"}, status=404)

    elif request.method == 'GET':
        try:
            Category.objects.get(id=category_id)
        except Category.DoesNotExist:
            return JsonResponse({"error": "La categoría identificada por " + str(category_id) + " no existe"},
                                status=404)
        json_response = []
        ideas = Idea.objects.filter(category_id=category_id)
        for idea in ideas:
            json_response.append(idea.to_json())
        return JsonResponse(json_response, status=200, safe=False)
    else:
        return JsonResponse({'error': 'HTTP method unsupported'}, status=405)

@csrf_exempt
def comments(request, idea_id):
    if request.method == 'POST':
        try:
            idea = Idea.objects.get(id=idea_id)
            body_json = json.loads(request.body)
            json_content = body_json['content']
            comment = Comment()

            authenticated_user = __get_request_user(request)

            if authenticated_user is None:
                return JsonResponse({"error": "You did not provide a valid session token"}, status=401)
            comment.user = authenticated_user
            comment.content = json_content
            comment.idea = idea
            comment.save()
            return JsonResponse({"created": True}, status=201)
        except KeyError:
            return JsonResponse({"error": "La petición HTTP no se envió con el parámetro JSON requerido"}, status=400)
        except Idea.DoesNotExist:
            return JsonResponse({"error": "La idea identificada por "+ str(idea_id) +" no existe"}, status=404)

    if request.method == 'GET':
        try:
            Idea.objects.get(id=idea_id)
        except Idea.DoesNotExist:
            return JsonResponse({"error": "La idea identificada por " + str(idea_id) + " no existe"}, status=404)


        comments = Comment.objects.filter(idea_id=idea_id)
        json_response = [
            {
            "id": comment.id,
             "author_id": comment.user.id,
             "content": comment.content
             }
            for comment in comments
        ]
        return JsonResponse(json_response, status=200, safe=False)
    else:
        return JsonResponse({'error': 'HTTP method unsupported'}, status=405)


def __get_request_user(request):
    header_token = request.headers.get('Api-Session-Token', None)
    if header_token is None:
        return None
    try:
        db_session = UserSession.objects.get(token=header_token)
        return db_session.person
    except UserSession.DoesNotExist:
        return None


