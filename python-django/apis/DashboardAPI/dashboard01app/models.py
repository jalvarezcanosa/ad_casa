from django.db import models

# Create your models here.
class Dashboard(models.Model):
    title = models.CharField(max_length=140)
    summary = models.CharField(max_length=2000)

    def to_json(self):
        return {
            "id": self.id,
            "title": self.title,
            "summary": self.summary
        }


class Question(models.Model):
    dashboard = models.ForeignKey(Dashboard, on_delete=models.CASCADE)
    title = models.CharField(max_length=140)
    summary = models.CharField(max_length=2000)
    publication_date = models.DateTimeField(auto_now=True)

    def to_json(self):
        return {
            "id": self.id,
            "title": self.title,
            "summary": self.summary,
            "publication_date": self.publication_date
        }

class Answer(models.Model):
    question = models.ForeignKey(Question, on_delete=models.CASCADE)
    content = models.CharField(max_length=2000)
    publication_date = models.DateTimeField(auto_now=True)

    def to_json(self):
        return{
            "summary": self.content,
            "publication_date": self.publication_date
        }
