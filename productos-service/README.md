# Productos Service — Análisis SonarQube
> **Unidad 10 · Post-Contenido 1** · Patrones de Diseño de Software · 2026

## Descripción
Proyecto Spring Boot con código intencionalmente imperfecto para ejecutar un análisis estático con SonarQube y documentar los hallazgos encontrados.

---

## Prerrequisitos
- JDK 21
- Maven 3.9+
- Docker Desktop (corriendo)
- VS Code con Java Extension Pack (o IntelliJ IDEA)
- Git configurado localmente

---

## Cómo ejecutar el proyecto

### 1. Levantar SonarQube con Docker
```bash
docker run -d \
  --name sonarqube \
  -p 9000:9000 \
  -e SONAR_ES_BOOTSTRAP_CHECKS_DISABLE=true \
  sonarqube:community

# Verificar que corra
docker ps

# Ver logs (esperar "SonarQube is operational")
docker logs -f sonarqube
```
Acceder a http://localhost:9000 → usuario: `admin` / contraseña: `admin` (te pedirá cambiarla).

### 2. Crear proyecto en SonarQube
1. Dashboard → **Projects → Create Project → Manually**
2. Nombre: `productos-service` · Project Key: `com.universidad:productos-service`
3. **Generate Token** → copiar el token generado

### 3. Compilar y ejecutar pruebas
```bash
mvn clean verify
```

### 4. Ejecutar análisis SonarQube
```bash
# Reemplazar TU_TOKEN con el token copiado en el paso 2
mvn sonar:sonar -Dsonar.token=TU_TOKEN

# O en un solo comando:
mvn clean verify sonar:sonar -Dsonar.token=TU_TOKEN
```

### 5. Ver resultados
Abrir: http://localhost:9000/dashboard?id=com.universidad%3Aproductos-service

---

## Estado inicial del análisis

> ⚠️ **Completar esta tabla con los valores reales del dashboard de SonarQube después de ejecutar el análisis.**

| Categoría        | Cantidad | Rating |
|------------------|----------|--------|
| Bugs             | X        | ?      |
| Vulnerabilidades | X        | ?      |
| Code Smells      | X        | ?      |
| Cobertura        | X%       | —      |

---

## Hallazgos principales identificados

### Bug 1: [nombre del bug]
- **Archivo:** ProductoService.java, línea X
- **Descripción:** [descripción del problema detectado por SonarQube]
- **Severidad:** Critical / Major / Minor

### Bug 2: [nombre del bug]
- **Archivo:** ProductoController.java, línea X
- **Descripción:** [descripción]
- **Severidad:** Critical / Major / Minor

### Code Smell 1: [nombre]
- **Archivo:** ProductoService.java, línea X
- **Descripción:** [descripción]

### Code Smell 2: [nombre]
- **Archivo:** Producto.java, línea X
- **Descripción:** [descripción]

### Code Smell 3: [nombre]
- **Archivo:** [archivo], línea X
- **Descripción:** [descripción]

---

## Capturas del dashboard

> Agregar las capturas en la carpeta `docs/` y referenciarlas aquí.

![Dashboard SonarQube](docs/sonar-dashboard.png)
![Detalle Bugs](docs/sonar-bugs.png)
![Detalle Code Smells](docs/sonar-smells.png)

---

## Problemas de calidad intencionales en el código

Los siguientes problemas fueron insertados deliberadamente para el ejercicio:

| Clase | Problema | Tipo |
|-------|----------|------|
| `Producto.java` | `nombre` sin `@Column(nullable=false)` | Bug |
| `Producto.java` | Lógica de negocio en entidad JPA | Code Smell |
| `Producto.java` | Rama inalcanzable en `getEstado()` | Code Smell |
| `ProductoService.java` | Inyección por campo (`@Autowired`) | Code Smell |
| `ProductoService.java` | Método con alta complejidad ciclomática | Code Smell |
| `ProductoService.java` | Uso de `equals("")` en vez de `isBlank()` | Code Smell |
| `ProductoService.java` | `buscar()` retorna `null` | Bug |
| `ProductoController.java` | No maneja producto no encontrado (404) | Bug |
