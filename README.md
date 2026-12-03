# Kata 5
__Autora__: Elena Díaz Batista  
__Enlace a video explicativo__: https://drive.google.com/file/d/1uZmhtK-wM2YF_jCg2E3ilcNUxMHtsFzs/view?usp=sharing 

---

## 1. Objetivo de la entrega
El objetivo principal de esta kata es configurar NGINX como balanceador de carga
para enrutar peticiones HTTP hacia distintos upstreams, utilizando Consul para el registro
de servicios, comprobación de salud (/health). De este modo, se permite dar de alta y de baja réplicas
sin detener ni recargar la configuración de NGINX mientras los clientes siguen consumiendo las mismas URL públicas.

---

## 2. Requisitos y configuración
### Dependencias y entorno de desarrollo
__JDK__: Oracle OpenJDK 25.0.1  
__IDE Recomendado__: IntelliJ IDEA  
__Sistema de Construcción__: Maven  
__Sistema de Control de Versiones__: Git    
__depencias usadas__: gson versión 2.14.0 y javalin versión 7.2.4   
__NGINX__: 1.27-alpine   
__Consul__: 2.1.0 (HashiCorp)

### Paquete base
El código fuente se encuentra en el paquete:   
kata5
- El cliente y el servicio cada uno tiene su propio paquete kata5

---

## 3. Estructura del proyecto y clases principales
### fibonacci-client
- __Clase Main__: hace request sucesivos a las URL con un parámetro n
  aleatorio, imprime el resultado y dice que instancia del webserver le antendió

### fibonacci-service
- __Clase Webservice__: crea un servidor con un host y port pasados por parámetro, atendeindo a las rutas, también
 registra el werbservice en consul
- __Clase Main__: crea e inicia un webservice con los argumentos

### load-balancer
- __Compose.yaml__: configuración de los puertos, el consul y nginx
- __Start.sh__: comandos para ejecutar los servicios
- __Webservice.conf__: configuración de rutas de nginx

---

## 4. Compilación y ejecución
Desde IntelliJ IDEA:
1. Abrir Docker desktop
2. Abrir una terminal en la carpeta load-balancer de kata5 en IntelliJ IDEA.
3. ejecutar el comando: docker compose up -d --wait
5. Ejecutar la clase Main de fibonacci-client utilizando el icono de ejecución del entorno.
6. Activar los servicios (ejecutar cada uno en una terminal diferente):
* java -jar ../fibonacci-service/target/fibonacci-service-1.0.jar v1-1 localhost 8081 http://localhost:8500 fibonacci_service_v1 &
* java -jar ../fibonacci-service/target/fibonacci-service-1.0.jar v1-2 localhost 8082 http://localhost:8500 fibonacci_service_v1 &
* java -jar ../fibonacci-service/target/fibonacci-service-1.0.jar v2-1 localhost 8091 http://localhost:8500 fibonacci_service_v2 &
* java -jar ../fibonacci-service/target/fibonacci-service-1.0.jar v2-2 localhost 8092 http://localhost:8500 fibonacci_service_v2 &

---

## 5. puertos y topología de red
Todos los contenedores operan dentro de una misma red interna de Docker
- Nginx: puerto host 8080, puerto interno 80
- Consul: puerto host 8500, puerto interno 8500, 8600
- Réplicas upstream versión 1: puertos internos 8081, 8082
- Réplicas upstream versión 2: puertos internos 8091, 8092
  
---

## 6. Correspondencias entre rutas, upstream y consul
- versión 1:  
      *ruta*: /api/v1/fibonacci/  
      *upstream*: fibonacci_1  
      *servicio consul*: fibonacci_service_v1  
- versión 2:  
      *ruta*: /api/v2/fibonacci/  
      *upstream*: fibonacci_2  
      *servicio consul*: fibonacci_service_v2
  
---

## 7. Flujo Git y repetición
La kata se ha repetido 3 veces, visibles en las distintas ramas develop_numeroDeRepeticion

---

## 8. Verificación de funcionamiento
La verificación se realizó en el video explicativo





