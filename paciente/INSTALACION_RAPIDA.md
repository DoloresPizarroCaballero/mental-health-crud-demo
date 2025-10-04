# 🚀 INSTALACIÓN RÁPIDA - Sistema de Gestión de Pacientes

## ⚡ Instalación en 5 Pasos

### 1️⃣ **Instalar Java JDK 21**
```bash
# Descargar desde: https://adoptium.net/
# Verificar instalación:
java -version
```

### 2️⃣ **Instalar WAMP Server**
```bash
# Descargar desde: https://www.wampserver.com/
# Instalar y ejecutar
# Verificar que el ícono esté VERDE en la bandeja
```

### 3️⃣ **Configurar Base de Datos**
```bash
# Abrir phpMyAdmin: http://localhost/phpmyadmin
# Crear base de datos: paciente
# Ejecutar script: database_setup.sql
```

### 4️⃣ **Clonar Proyecto**
```bash
git clone https://github.com/DoloresPizarroCaballero/mental-health-crud-demo.git
cd mental-health-crud-demo/paciente
```

### 5️⃣ **Ejecutar Aplicación**
```bash
# Desde NetBeans: Run Project
# O desde terminal:
mvn exec:java -Dexec.mainClass="com.consultoriodemo.paciente.Paciente"
```

## ✅ ¡Listo! Tu aplicación está funcionando

---

## 🔧 Solución Rápida de Problemas

### ❌ Error: "Communications link failure"
**Solución:** Iniciar WAMP Server (ícono verde)

### ❌ Error: "No Persistence provider"
**Solución:** Verificar que la base de datos `paciente` exista

### ❌ Error: "Out of range value"
**Solución:** Ejecutar `database_setup.sql` para corregir tipos de datos

---

## 📱 Funcionalidades Disponibles

- ✅ **Alta de Pacientes** - Crear nuevos registros
- ✅ **Consulta de Pacientes** - Ver lista completa
- ✅ **Modificación** - Editar datos existentes
- ✅ **Eliminación** - Borrar registros
- ✅ **Validaciones** - Campos obligatorios y formatos
- ✅ **Accesibilidad** - Tooltips y navegación por teclado

---

## 🎯 Próximos Pasos

1. **Explorar** la interfaz gráfica
2. **Crear** algunos pacientes de prueba
3. **Probar** todas las funcionalidades CRUD
4. **Personalizar** según tus necesidades

---

## 📞 ¿Necesitas Ayuda?

- **Documentación completa:** `README.md`
- **Requisitos detallados:** `REQUISITOS.md`
- **Scripts de base de datos:** `database_setup.sql`
- **Issues en GitHub:** Para reportar problemas

**¡Disfruta usando tu sistema de gestión de pacientes!** 🏥✨
