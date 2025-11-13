from django.db import models

class CustomUser(models.Model):
    email = models.CharField(max_length=280, unique=True)
    username = models.CharField(max_length=220)
    encrypted_password = models.CharField(max_length=120)

class UserSession(models.Model):
    person = models.ForeignKey(CustomUser, on_delete=models.CASCADE)
    token = models.CharField(unique=True, max_length=35)

