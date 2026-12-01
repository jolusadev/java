# Proyecto Java
En esta práctica aprenderemos a trabajar de manera básica con proyectos de Java. Utilizaremos `maven` como gestor de dependencias y gestor de proyectos.

## Referencias
- [JUnit](https://junit.org/junit5/docs/current/user-guide/#overview-getting-started)
- [Introducción a Maven](https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html)
- [VS Code - Test Runner for Java Extension](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-test)

## Compilación e instalación de dependencias
Antes de poder testear el programa, es necesario instalar su **dependencias**: librerías de código que el programa necesita para poder funcionar o para poder ser testeado.

A diferencia de Node, Java no incluye ningún gestor de dependencias por defecto: es necesario instalarlo por separado. En proyectos de Java hay dos gestores que son los más utilizados: `Maven` y `Gradle`. Nosotros utilizaremos `Maven`. En `Codespaces` está ya instalado y disponible para su utilización.

Java es un lenguaje que requiere un paso de **compilación previa**. Ese paso se puede realizar a través de `Maven`, mediante el siguiente comando:
```
mvn compile
```

`Maven` realizará también la descarga e instalación de dependencias. Dichas dependencias están definidas en el **archivo de configuración del proyecto**, `pom.xml`. Este fichero utiliza el lenguaje **XML**.

A diferencia de `npm`, `Maven` instala las dependencias de manera **centralizada** en la carpeta `~/.m2`, dentro del directorio personal del usuario.

Los resultados de la compilación del proyecto, los ficheros ejecutables, se generan en la carpeta `target` del proyecto. Observa que el fichero `.gitignore` incluye una línea para ignorar esa carpeta a la hora de añadir cambios al repositorio. Ello se debe a que, al igual que ocurre con NodeJS y el resto de proyectos de desarrollo, **las dependencias no se deben almacenar en el control de versiones**, ya que pueden ser fácilmente descargadas e instaladas de nuevo por el gestor de paquetes leyendo el archivo de configuración del proyecto.

En nuestro caso, este proyecto solo incluye dependencias para poder realizar los tests. Comprueba el fichero `pom.xml` y observa que hay dependencias relacionadas con el framework `junit`, una librería de test de Java. Las dependencias de Java se definen a través de **artefactos** definidos en **grupos**.

Observa también que el código de la aplicación junto con el de los tests se almacena dentro de la carpeta **src**. En Java es habitual crear una estructura de subcarpetas que hagan referencia al nombre de dominio de la aplicación, como por ejemplo `src/main/java/com/mycompany/app/`. De manera similar, el código de los tests estará en `src/test/java/com/mycompany/app/`.

## Ejecución de tests desde la consola
La ejecución de tests en proyectos de Java con Maven se realiza mediante el comando:
```bash
mvn test
```

A diferencia de Node, el lanzamiento de los tests realizará automáticamente la **instalación de dependencias** y la **compilación** del proyecto si no se han realizado dichos pasos antes.

Se pueden añadir más ficheros de test en la carpeta `src/test`.

## Ejecución de tests y depuración en el IDE
Para ejecutar los tests en Java, puedes instalar la extensión [Test Runner for Java Extension](https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-test). Ella te permitirá realizar los tests en modo normal o en modo **depuración**, con puntos de ruptura.

![Extensión Java VS Code](./imagenes/extension_java.png)

## Desarrollo guiado por test (repaso)
La metodología de [Desarrollo Guiado por Pruebas](https://es.wikipedia.org/wiki/Desarrollo_guiado_por_pruebas) consiste en los siguientes pasos:

1. Elegir una funcionalidad que se desea añadir
2. Escribir un test que compruebe el funcionamiento del código que implementará esa funcionalidad. Dicho test deberá tener en cuenta todos los posibles **casos de uso**
3. Comprobar que el test falla. Lógico, el código ni siquiera existe...
4. Crear el código para pasar el test
5. Comprobar que se pasan **todos los tests**
6. Refactorizar el código (eliminar duplicidades, etc.)
7. Volver a comprobar que se pasan todos los tests

## Tarea
- Clona este proyecto en el entorno de **CodeSpaces**.
- Inspecciona el código.
- Instala la **versión 17** de Java en Codespaces (por defecto está la versión 11). Para ello, ejecuta el comando `sdk install java 17.0.13-zulu` y contesta `Y` (`Yes`) cuando te pregunte si quieres usar esa versión por defecto.
- Lanza los tests desde la consola. Comprueba que se **instalan las dependencias**, se **compila** el proyecto y se **ejecutan los tests**. Haz una captura de pantalla.
- Crea un punto de ruptura en el fichero `src/main/java/com/mycompany/app/App.java` para interrumpir la ejecución de una de las funciones de suma o resta.
- Instala la extensión `Test Runner for Java` en Codespaces. Para que se active la extensión y se vea el icono de ejecución de test, pulsa en la parte inferior y activa Java:
  ![Activar Java en Codespaces](./imagenes/activar_java_codespaces.png)
- Ejecuta los tests desde el IDE a través de la extensión `Test Runner for Java`. Comprueba que la ejecución se detiene en el punto de ruptura. Haz una captura de pantalla.
- Añade dos nuevos tests al archivo `src/test/java/com/mycompany/app/AppTest.java`. Dichos tests deben comprobar el correcto funcionamiento de las funciones `multiplicacion` y `division`. Guarda los cambios en el repositorio. Observa que las funciones de test incorporan el código `@Test` arriba de su definición: ese código es una [anotación](https://es.wikipedia.org/wiki/Anotación_Java).
- Ejecuta de nuevo el comando de test y comprueba que falla. Haz una captura de pantalla.
- Modifica el código del fichero `src/main/java/com/mycompany/app/App.java`. Añade dos nuevas funciones, `multiplicacion` y `division`. Crea la lógica necesaria para que dichas funciones realicen las correspondientes operaciones matemáticas y devuelvan el resultado.
- Ejecuta una vez más los tests y comprueba que esta vez funcionan. Haz una captura de pantalla.

## Instrucciones de entrega
Sube los cambios de código al repositorio. Además, crea un documento PDF con las capturas pedidas. Súbelo al repositorio. Crea un **issue** y nómbrame mediante `@albertofuentes74`.
