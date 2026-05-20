# =========================================
# LEVANTAR PROYECTO SPRING BOOT
# =========================================

cd ~/proyectos/peliculas

./mvnw spring-boot:run


# =========================================
# GET TODOS
# =========================================

curl http://localhost:8080/peliculas


# =========================================
# GET POR ID
# =========================================

curl http://localhost:8080/peliculas/2


# =========================================
# POST - CREAR PELICULA
# =========================================

curl -X POST http://localhost:8080/peliculas \
-H "Content-Type: application/json" \
-d '{"titulo":"Cars","sinopsis":"kachow"}'


# =========================================
# PUT - EDITAR PELICULA
# =========================================

curl -X PUT http://localhost:8080/peliculas/2 \
-H "Content-Type: application/json" \
-d '{"titulo":"Cars 2","sinopsis":"kachow internacional"}'


# =========================================
# DELETE - BORRAR PELICULA
# =========================================

curl -X DELETE http://localhost:8080/peliculas/2


# =========================================
# DETENER SPRING
# =========================================

# CTRL + C
