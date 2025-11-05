from django.db import models

# Create your models here.
class Entry(models.Model):
    title = models.CharField(max_length=140)
    content = models.CharField(max_length=2000)
    publication_date = models.DateTimeField(auto_now=True)

class Comment(models.Model): # Nuevo modelo
    content = models.CharField(max_length=1400)
    entry = models.ForeignKey(Entry, on_delete=models.CASCADE)
