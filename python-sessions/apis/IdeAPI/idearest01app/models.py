from django.db import models

class CustomUser(models.Model):
    email = models.CharField(max_length=280, unique=True)
    username = models.CharField(max_length=220)
    encrypted_password = models.CharField(max_length=120)

class UserSession(models.Model):
    person = models.ForeignKey(CustomUser, on_delete=models.CASCADE)
    token = models.CharField(unique=True, max_length=35)

class Category(models.Model):
    title = models.CharField(max_length=70, unique=True)

    def __str__(self):
        return self.title

class Idea(models.Model):
    title = models.CharField(max_length=200)
    description = models.CharField(max_length=2000)
    user = models.ForeignKey(CustomUser, on_delete=models.CASCADE)
    category = models.ForeignKey(Category, on_delete=models.CASCADE)

    def to_json(self):
        return {
            "id": self.id,
            "author_id": self.user.id,
            "idea_name": self.title,
            "description": self.description,
        }


class Comment(models.Model):
    content = models.CharField(max_length=1300)
    user = models.ForeignKey(CustomUser, on_delete=models.CASCADE)
    idea = models.ForeignKey(Idea, on_delete=models.CASCADE)

    def to_json(self):
        return {
            "id": self.id,
            "author_id": self.user.id,
            "content": self.content,
        }