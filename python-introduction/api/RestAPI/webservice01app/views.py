from django.shortcuts import render
from django.http import HttpResponse

def my_first_view(request):
    return HttpResponse("Hola a todo el mundo, ahora bien hecho")

def emperors(request):
    html = """
        <html>
          <body>
            <h1>Probando, probando...</h1>
            <p>En esta página se muestran tres emperadores romanos</p>
            <ul>
              <li>Tiberio</li>
              <li>Calígula</li>
              <li>Nerón</li>
            </ul>
          </body>
        </html>
        """
    return HttpResponse(html)
