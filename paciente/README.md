# 🏥 Sistema de Gestión de Pacientes - Mental Health CRUD Demo

## 📋 Descripción
Sistema completo de gestión de pacientes desarrollado en Java con interfaz gráfica Swing, persistencia JPA y base de datos MySQL. Incluye funcionalidades CRUD completas, validaciones en tiempo real y características de accesibilidad.

## 🚀 Tecnologías Utilizadas
- **Java 21** - Lenguaje de programación
- **Swing** - Interfaz gráfica de usuario
- **JPA (Jakarta Persistence)** - Persistencia de datos
- **EclipseLink 4.0.2** - Implementación de JPA
- **MySQL** - Base de datos
- **Maven** - Gestión de dependencias y construcción
- **WAMP Server** - Servidor web local (Apache + MySQL + PHP)

## 📁 Estructura del Proyecto
```
paciente/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/consultoriodemo/paciente/
│   │   │       ├── gui/           # Interfaz gráfica
│   │   │       │   ├── Principal.java
│   │   │       │   ├── AltaPaciente.java
│   │   │       │   ├── ConsultaPaciente.java
│   │   │       │   └── ModifPaciente.java
│   │   │       ├── logica/        # Lógica de negocio
│   │   │       │   ├── Controladora.java
│   │   │       │   ├── Paciente.java
│   │   │       │   └── Validador.java
│   │   │       └── persistencia/  # Capa de persistencia
│   │   │           ├── ControladoraPersistencia.java
│   │   │           └── PacienteJpaController.java
│   │   └── resources/
│   │       └── META-INF/
│   │           └── persistence.xml
│   └── test/
├── pom.xml
└── README.md
```

## 🛠️ Requisitos Previos

### 1. **Java Development Kit (JDK)**
- **Versión:** JDK 21 o superior
- **Descarga:** [Eclipse Adoptium](https://adoptium.net/) o [Oracle JDK](https://www.oracle.com/java/technologies/downloads/)

### 2. **WAMP Server**
- **Versión:** WAMP Server 3.x o superior
- **Descarga:** [WampServer](https://www.wampserver.com/)
- **Incluye:** Apache, MySQL, PHP y phpMyAdmin

### 3. **IDE (Opcional pero recomendado)**
- **NetBeans 23** - Recomendado para este proyecto
- **Eclipse** - Alternativa
- **IntelliJ IDEA** - Alternativa

## 📦 Instalación y Configuración

### Paso 1: Instalar WAMP Server
1. **Descargar** WAMP Server desde [wampserver.com](https://www.wampserver.com/)
2. **Instalar** siguiendo las instrucciones del instalador
3. **Iniciar** WAMP Server
4. **Verificar** que el ícono en la bandeja del sistema esté **VERDE**

### Paso 2: Configurar Base de Datos
1. **Abrir** phpMyAdmin desde WAMP: `http://localhost/phpmyadmin`
2. **Crear** nueva base de datos llamada `paciente`
3. **Seleccionar** charset `utf8mb4_unicode_ci`

### Paso 3: Clonar el Repositorio
```bash
git clone https://github.com/DoloresPizarroCaballero/mental-health-crud-demo.git
cd mental-health-crud-demo/paciente
```

### Paso 4: Configurar Variables de Entorno
- **JAVA_HOME:** Apuntar a tu instalación de JDK 21
- **PATH:** Incluir `%JAVA_HOME%\bin`

## 🚀 Ejecución de la Aplicación

### Método 1: Desde NetBeans (Recomendado)
1. **Abrir** NetBeans
2. **File** → **Open Project** → Seleccionar carpeta `paciente`
3. **Clic derecho** en el proyecto → **Run**

### Método 2: Desde Línea de Comandos
```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn exec:java -Dexec.mainClass="com.consultoriodemo.paciente.Paciente"
```

### Método 3: JAR Ejecutable
```bash
# Crear JAR ejecutable
mvn clean package

# Ejecutar JAR
java -jar target/paciente-1.0-SNAPSHOT.jar
```

## ⚠️ Solución de Problemas Comunes

### Error: "Communications link failure"
**Causa:** WAMP Server no está ejecutándose
**Solución:**
1. **Iniciar** WAMP Server
2. **Verificar** que el ícono esté verde en la bandeja
3. **Verificar** que MySQL esté ejecutándose en puerto 3306

### Error: "No Persistence provider for EntityManager"
**Causa:** Problema con la configuración de JPA
**Solución:**
1. **Verificar** que `persistence.xml` esté en `src/main/resources/META-INF/`
2. **Verificar** que la base de datos `paciente` exista
3. **Reiniciar** la aplicación

### Error: "Out of range value for column 'NUMEROIDENTIFICACION'"
**Causa:** Tipo de dato incorrecto en la base de datos
**Solución:**
1. **Ejecutar** el script SQL incluido en el proyecto
2. **Verificar** que la columna sea `BIGINT`

## 📊 Funcionalidades

### ✅ CRUD Completo
- **Crear** nuevos pacientes
- **Leer** lista de pacientes
- **Actualizar** datos existentes
- **Eliminar** pacientes

### ✅ Validaciones
- **Campos obligatorios**
- **Formato de documentos** (DNI, Pasaporte, CUIT/CUIL)
- **Límites de caracteres**
- **Prevención de duplicados**

### ✅ Accesibilidad
- **Tooltips** informativos
- **Mnemonics** para navegación por teclado
- **Navegación** por Tab
- **Iconos** Unicode para mejor UX

### ✅ Interfaz Optimizada
- **Diseño** responsive
- **Botones** uniformes
- **Colores** consistentes
- **Layout** optimizado

## 🔧 Configuración de Base de Datos

### Estructura de la Tabla `paciente`
```sql
CREATE TABLE paciente (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellido VARCHAR(50) NOT NULL,
    tipoIdentificacion VARCHAR(20) NOT NULL,
    numeroIdentificacion BIGINT NOT NULL,
    diagnostico VARCHAR(200),
    cud VARCHAR(20),
    UNIQUE KEY unique_documento (tipoIdentificacion, numeroIdentificacion)
);
```

### Script de Corrección (si es necesario)
```sql
-- Ejecutar si la columna NUMEROIDENTIFICACION es INT en lugar de BIGINT
ALTER TABLE paciente MODIFY COLUMN numeroIdentificacion BIGINT;
```

## 📝 Uso de la Aplicación

### 1. **Ventana Principal**
- **Alta Paciente:** Crear nuevo paciente
- **Consulta:** Ver lista de pacientes
- **Salir:** Cerrar aplicación

### 2. **Alta de Paciente**
- **Completar** todos los campos obligatorios
- **Validar** formato de documento
- **Guardar** paciente

### 3. **Consulta de Pacientes**
- **Ver** lista completa
- **Modificar** paciente existente
- **Eliminar** paciente

### 4. **Modificación**
- **Editar** datos del paciente
- **Validar** cambios
- **Guardar** modificaciones

## 🤝 Contribuciones

1. **Fork** el proyecto
2. **Crear** rama para nueva funcionalidad (`git checkout -b feature/nueva-funcionalidad`)
3. **Commit** cambios (`git commit -m 'Agregar nueva funcionalidad'`)
4. **Push** a la rama (`git push origin feature/nueva-funcionalidad`)
5. **Crear** Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver `LICENSE` para más detalles.

## 👥 Autor

**Dolores Pizarro Caballero**
- **GitHub:** [@DoloresPizarroCaballero](https://github.com/DoloresPizarroCaballero)
- **Proyecto:** Sistema de Gestión de Pacientes

## 📞 Soporte

Si encuentras algún problema o tienes preguntas:
1. **Revisar** la sección de "Solución de Problemas"
2. **Crear** un Issue en GitHub
3. **Describir** el problema detalladamente

---

## 🎯 Resumen de Requisitos

| Componente | Versión | Estado |
|------------|---------|--------|
| Java JDK | 21+ | ✅ Requerido |
| WAMP Server | 3.x+ | ✅ Requerido |
| MySQL | 8.0+ | ✅ Incluido en WAMP |
| Maven | 3.6+ | ✅ Opcional |
| NetBeans | 23+ | ✅ Recomendado |

**¡Listo para usar!** 🚀
