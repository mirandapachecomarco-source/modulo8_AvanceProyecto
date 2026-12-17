# Avance proyecto Modulo 8

API REST de recetas construida con Spring Boot, Spring Data JPA y Java 17. El esquema selecciona cuatro tablas de la imagen: `usuarios`, `recetas`, `almacen_ingredientes` y `receta_detalle`. La tabla `cuenta` se deja fuera.

## Ejecutar

En Windows, desde esta carpeta:

```powershell
.\mvnw.cmd spring-boot:run
```

La configuracion predeterminada usa una base H2 persistente en `data/avance_recetas`. La consola de H2 esta disponible en `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:file:./data/avance_recetas`, usuario `sa`, contrasena vacia). Para usar MariaDB, crea la base `avance_proyecto_mod8`, configura `DB_URL`, `DB_USER` y `DB_PASSWORD`, y ejecuta con el perfil `mariadb`:

```powershell
$env:DB_USER = "root"
$env:DB_PASSWORD = "tu-clave"
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=mariadb"
```

## CRUD y relaciones

Cada recurso ofrece `GET /`, `GET /{id}`, `POST /`, `PUT /{id}` y `DELETE /{id}`:

| Recurso | Ruta | Relaciones |
|---|---|---|
| Usuarios | `/api/usuarios` | Usuario creador de recetas |
| Recetas (API principal) | `/api/recetas` | Cada receta requiere un usuario creador existente |
| Ingredientes | `/api/almacen-ingredientes` | Ingredientes usados en detalles |
| Detalles de receta | `/api/receta-detalles` | Requiere una receta y un ingrediente existentes |

Las solicitudes `POST` y `PUT` validan campos obligatorios, longitudes, fechas, cantidades y costos. La API responde `400` con los errores de validacion, `404` para recursos o relaciones inexistentes y `409` si se intenta eliminar un registro que sigue relacionado.

## Prueba con cURL

Con la aplicacion en ejecucion, abre otra terminal de PowerShell. Este auxiliar guarda el JSON en UTF-8 sin BOM para que `curl.exe` lo envie sin modificar las comillas:

```powershell
function Invoke-CurlJson($method, $url, $data) {
    $file = [IO.Path]::GetTempFileName()
    try {
        $json = $data | ConvertTo-Json -Compress
        [IO.File]::WriteAllText($file, $json, [Text.UTF8Encoding]::new($false))
        $raw = curl.exe -sS -w "`nSTATUS:%{http_code}" -X $method $url `
            -H "Content-Type: application/json" --data-binary "@$file"
        $text = $raw -join "`n"
        $parts = $text -split "`nSTATUS:"
        return [pscustomobject]@{
            Status = [int]$parts[-1]
            Data = $parts[0] | ConvertFrom-Json
        }
    } finally {
        Remove-Item $file -Force
    }
}

$usuario = (Invoke-CurlJson POST "http://localhost:8080/api/usuarios" @{
    nombre = "Ana Torres"; puesto = "Chef"; fechaIngreso = "2024-01-15"
}).Data
$ingrediente = (Invoke-CurlJson POST "http://localhost:8080/api/almacen-ingredientes" @{
    nombre = "Harina"; precio = 28.50; cantidad = 5000
}).Data
$receta = (Invoke-CurlJson POST "http://localhost:8080/api/recetas" @{
    nombre = "Pan casero"; ingrediente = "Harina"; cantidad = 500
    medida = "gramos"; procedimiento = "Mezclar, amasar y hornear hasta dorar."
    costoReceta = 35; idUsuarioCreador = $usuario.id
})
$receta # Status 201 y respuesta con el id del usuario creador
curl.exe -i "http://localhost:8080/api/recetas/$($receta.Data.id)"

$detalle = Invoke-CurlJson POST "http://localhost:8080/api/receta-detalles" @{
    idReceta = $receta.Data.id; idIngrediente = $ingrediente.id
    cantidad = 500; unidadMedida = "gramos"
}

# Ejemplo de validacion: debe responder HTTP 400 con detalles de campos invalidos.
$invalida = Invoke-CurlJson POST "http://localhost:8080/api/recetas" @{
    nombre = ""; cantidad = -1
}
$invalida
```

`POST` devuelve `201 Created` y una cabecera `Location`; `GET` devuelve `200 OK`. Para actualizar se envia un `PUT` con el mismo formato de JSON del `POST`; eliminar con `DELETE` devuelve `204 No Content`.
