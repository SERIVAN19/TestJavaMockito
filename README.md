# 🧪 Dominando las Pruebas Unitarias en Java con Mockito

Repositorio de estudio sobre **Pruebas Unitarias en Java** utilizando **JUnit 5** y **Mockito**.

El objetivo de este proyecto es comprender cómo escribir pruebas unitarias efectivas, aislar dependencias mediante objetos simulados (*Mocks*) y aplicar buenas prácticas para garantizar la calidad del código.

---

# 📖 Descripción

Las pruebas unitarias permiten validar el comportamiento de una unidad de código de forma independiente, facilitando el mantenimiento, la detección temprana de errores y el desarrollo de aplicaciones más robustas.

En este proyecto se desarrollan ejemplos prácticos utilizando **JUnit 5** como framework de pruebas y **Mockito** para la creación y configuración de objetos simulados.

---

# 🚀 Temas estudiados

## ✔ Fundamentos de las pruebas unitarias

* ¿Qué son las pruebas unitarias?
* Beneficios de realizar pruebas
* Pirámide de pruebas
* Buenas prácticas

---

## ✔ JUnit 5

* Estructura de una prueba
* Ciclo de vida de los tests
* Assertions
* Organización de casos de prueba

---

## ✔ Mockito

* Creación de Mocks
* Simulación del comportamiento de dependencias
* Configuración de respuestas
* Verificación de interacciones
* Inyección de dependencias

---

## ✔ Anotaciones de Mockito

* `@Mock`
* `@InjectMocks`
* `@Spy`
* `@Captor`
* `@ExtendWith(MockitoExtension.class)`

---

## ✔ Métodos más utilizados

* `when()`
* `thenReturn()`
* `thenThrow()`
* `verify()`
* `times()`
* `never()`
* `any()`
* `eq()`
* `doReturn()`
* `doThrow()`
* `doNothing()`

---

## ✔ Escenarios de prueba

* Casos exitosos
* Manejo de excepciones
* Verificación de llamadas a métodos
* Validación de resultados esperados
* Simulación de dependencias externas

---

# 🛠 Tecnologías utilizadas

* Java
* JUnit 5
* Mockito
* Maven
* IntelliJ IDEA

---

# 📂 Estructura del proyecto

```text
src
│
├── main
│   └── java
│
└── test
    └── java
        ├── services
        ├── repositories
        ├── mocks
        └── examples
```

> *La estructura puede variar según el avance del proyecto.*

---

# ▶ Ejecutar las pruebas

Clonar el repositorio:

```bash
git clone https://github.com/TU_USUARIO/nombre-del-repositorio.git
```

Ingresar al proyecto:

```bash
cd nombre-del-repositorio
```

Ejecutar todas las pruebas con Maven:

```bash
mvn test
```

O desde IntelliJ IDEA ejecutando cada clase de prueba individualmente.

---

# 🎯 Objetivo

Este repositorio fue desarrollado con el propósito de fortalecer los conocimientos sobre pruebas unitarias en Java, comprendiendo cómo utilizar Mockito para desacoplar componentes y verificar el comportamiento de las clases de manera aislada.

---

# 📚 Conceptos clave

Durante el desarrollo del proyecto se ponen en práctica conceptos como:

* Aislamiento de dependencias
* Mocking
* Stubbing
* Verificación de comportamiento
* Cobertura de pruebas
* Código mantenible
* Desarrollo orientado a pruebas (TDD)

---

# 📖 Recursos de aprendizaje

Este proyecto fue desarrollado tomando como referencia el siguiente tutorial de YouTube:

**Dominando las Pruebas Unitarias en Java | Mockito**

https://www.youtube.com/watch?v=0VivFIbTZ3c

---

# 🔮 Próximas mejoras

Este repositorio seguirá creciendo con nuevos ejemplos sobre:

* Parameterized Tests
* Nested Tests
* TestContainers
* Integration Testing
* Spring Boot Test
* MockMvc
* @WebMvcTest
* @DataJpaTest
* JaCoCo (Cobertura de código)
* TDD (Test Driven Development)

---

# 👨‍💻 Autor

**Sergio Iván Bueno Ardila**

Java Full Stack Developer

Apasionado por el desarrollo de aplicaciones Java, Spring Boot y las buenas prácticas de ingeniería de software.

* GitHub: https://github.com/SERIVAN19
* LinkedIn: https://www.linkedin.com/in/sergio-iv%C3%A1n-bueno-ardila/
