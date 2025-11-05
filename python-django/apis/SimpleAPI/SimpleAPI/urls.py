"""
URL configuration for SimpleAPI project.

The `urlpatterns` list routes URLs to views. For more information please see:
    https://docs.djangoproject.com/en/5.2/topics/http/urls/
Examples:
Function views
    1. Add an import:  from my_app import views
    2. Add a URL to urlpatterns:  path('', views.home, name='home')
Class-based views
    1. Add an import:  from other_app.views import Home
    2. Add a URL to urlpatterns:  path('', Home.as_view(), name='home')
Including another URLconf
    1. Import the include() function: from django.urls import include, path
    2. Add a URL to urlpatterns:  path('blog/', include('blog.urls'))
"""
from django.contrib import admin
from django.urls import path

from simplerest01app import endpoints

urlpatterns = [
    path('admin/', admin.site.urls),
    path('health', endpoints.health_check),
    path('multiplication_table_six', endpoints.table_of_six),
    path('multiplication/<number>', endpoints.multiplication_table),
    path('v2/multiplication/<int:number>', endpoints.multiply_number_improved),
    path('v3/multiplication', endpoints.multiplication_table_query_param),
    path('prime/<int:number>', endpoints.is_prime_number),
    path('years_since', endpoints.years_since),
    path('resource/<int:number>', endpoints.resource_example),
    path('preferred_animal', endpoints.preferred_animal),
    path('example', endpoints.example),
]
