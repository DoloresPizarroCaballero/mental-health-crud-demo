# 📋 REQUISITOS DEL SISTEMA

## 🖥️ Sistema Operativo
- **Windows 10/11** (64-bit)
- **RAM:** Mínimo 4GB, Recomendado 8GB
- **Espacio en disco:** 2GB libres

## ☕ Java Development Kit (JDK)
- **Versión:** JDK 21 o superior
- **Descarga:** [Eclipse Adoptium](https://adoptium.net/)
- **Verificación:** `java -version` debe mostrar Java 21+

## 🗄️ Base de Datos
- **WAMP Server 3.x** (Recomendado)
- **MySQL 8.0+** (Incluido en WAMP)
- **phpMyAdmin** (Incluido en WAMP)

### Alternativas a WAMP:
- **XAMPP** (Apache + MySQL + PHP)
- **MAMP** (Solo macOS)
- **MySQL Server** (Instalación independiente)

## 🛠️ Herramientas de Desarrollo
- **NetBeans 23+** (Recomendado)
- **Eclipse IDE** (Alternativa)
- **IntelliJ IDEA** (Alternativa)
- **Maven 3.6+** (Opcional)

## 🌐 Navegador Web
- **Chrome, Firefox, Edge** (Para phpMyAdmin)
- **JavaScript habilitado**

## 📦 Dependencias del Proyecto
```xml
<dependencies>
    <dependency>
        <groupId>jakarta.persistence</groupId>
        <artifactId>jakarta.persistence-api</artifactId>
        <version>3.1.0</version>
    </dependency>
    <dependency>
        <groupId>org.eclipse.persistence</groupId>
        <artifactId>eclipselink</artifactId>
        <version>4.0.2</version>
    </dependency>
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <version>8.0.33</version>
    </dependency>
</dependencies>
```

## 🔧 Configuración de Red
- **Puerto 3306:** MySQL (debe estar libre)
- **Puerto 80:** Apache (opcional, para phpMyAdmin)
- **Firewall:** Permitir conexiones locales

## 📱 Accesibilidad
- **Resolución mínima:** 1024x768
- **Teclado:** Requerido para navegación
- **Mouse:** Recomendado para mejor experiencia

## ⚡ Rendimiento
- **CPU:** Dual-core mínimo
- **RAM:** 4GB mínimo para desarrollo
- **SSD:** Recomendado para mejor rendimiento

## 🔒 Seguridad
- **Usuario MySQL:** `root` (desarrollo local)
- **Contraseña:** Vacía (configuración por defecto)
- **Conexión:** Solo localhost (127.0.0.1)

## 📋 Checklist de Instalación
- [ ] Java JDK 21+ instalado
- [ ] WAMP Server instalado y ejecutándose
- [ ] MySQL ejecutándose (ícono verde)
- [ ] Base de datos `paciente` creada
- [ ] Proyecto clonado desde GitHub
- [ ] Dependencias Maven descargadas
- [ ] Aplicación ejecutándose correctamente

## 🚨 Problemas Comunes
1. **"Communications link failure"** → WAMP no ejecutándose
2. **"No Persistence provider"** → Base de datos no existe
3. **"Out of range value"** → Tipo de dato incorrecto en BD
4. **"ClassNotFoundException"** → Dependencias no descargadas

## 📞 Soporte
- **GitHub Issues:** Para reportar problemas
- **Documentación:** README.md del proyecto
- **Scripts SQL:** Incluidos en el repositorio
