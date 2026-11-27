# Métodos de búsqueda en Java

En esta práctica de la Unidad 6 de Estructura de Datos buscamos dos valores en un arreglo de calificaciones y dos en un arreglo de folios. El primer arreglo está desordenado, así que empezamos en la primera posición y avanzamos hasta encontrar el valor o llegar al final. El segundo ya está ordenado de menor a mayor, lo que permite dejar como máximo la mitad del tramo pendiente después de una comparación sin coincidencia.

| Archivo | Datos que usa | Qué hace el método |
| --- | --- | --- |
| `PracticaBusquedaSecuencial.java` | Calificaciones: `{78, 92, 65, 88, 95, 70}` | Compara desde el primer elemento y se detiene al encontrar la primera coincidencia. |
| `PracticaBusquedaBinaria.java` | Folios: `{102, 115, 128, 140, 156, 173, 190, 205}` | Compara con el elemento central del tramo en revisión y conserva solo el lado donde podría estar la clave. |

Los dos programas devuelven el **índice**, que empieza en cero. Si la clave no aparece, devuelven `-1`. Una coincidencia en el índice `3`, por ejemplo, está en el cuarto lugar.

## Obtener los archivos

**Desde OneDrive.** En la carpeta de la tarea del **29 de noviembre** de Estructura de Datos, descarga `Fuentes_Metodos_de_Busqueda_20261129.zip`. En Windows, haz clic derecho en el ZIP, elige **Extraer todo** y abre la carpeta extraída. Ahí deben estar el README y los dos archivos `.java`. Abre la carpeta extraída, no el ZIP.

**Desde GitHub.** Descarga el repositorio con **Code → Download ZIP**, descomprímelo y abre la carpeta [metodos-de-busqueda](https://github.com/mahued73/estructura-de-datos/tree/main/metodos-de-busqueda). Si tienes Git, la alternativa es clonar el repositorio desde PowerShell:

```powershell
git clone https://github.com/mahued73/estructura-de-datos.git
Set-Location .\estructura-de-datos\metodos-de-busqueda
```

La compilación no necesita Git ni una conexión a internet cuando ya tienes los fuentes.

## Compilar y ejecutar desde VS Code

1. En **Archivo → Abrir carpeta**, selecciona la carpeta que contiene los dos archivos `.java`. Después abre **Terminal → Nueva terminal** y elige **PowerShell** si aparece otro perfil.
2. Comprueba que la terminal encuentre Java y el compilador. Los ejemplos se verificaron con **OpenJDK 21**. Si `java` funciona pero `javac` no, revisa que tengas instalado el **JDK**, que su carpeta `bin` esté en el `PATH` y que hayas reiniciado VS Code después de configurarlo.

   ```powershell
   java -version
   javac -version
   ```

3. Confirma que estás en la carpeta correcta. El comando debe mostrar ambos archivos.

   ```powershell
   Get-ChildItem -Name *.java
   ```

4. Compila las dos clases en un solo comando. Si todo está bien, el compilador regresa al indicador de PowerShell sin mostrar errores y genera los dos archivos `.class` en la misma carpeta.

   ```powershell
   javac -encoding UTF-8 PracticaBusquedaSecuencial.java PracticaBusquedaBinaria.java
   ```

5. Ejecuta cada práctica. En estos comandos se usa el nombre de la clase, sin `.java` ni `.class`. La opción `-cp .` indica que Java debe buscar las clases compiladas en la carpeta actual.

   ```powershell
   java -cp . PracticaBusquedaSecuencial
   java -cp . PracticaBusquedaBinaria
   ```

No hace falta instalar una extensión de Java en VS Code para seguir estos pasos. Los mismos comandos de compilación y ejecución funcionan en PowerShell fuera del editor.

## Qué aparece en la consola

`PracticaBusquedaSecuencial`:

```text
Posicion de 88: 3
Posicion de 100: -1
```

`PracticaBusquedaBinaria`:

```text
Indice de 173: 5
Indice de 130: -1
```

La búsqueda secuencial compara `88` con `78`, `92`, `65` y finalmente `88`. Ahí termina, en el índice `3`. Para decidir que `100` no está, sí revisa las seis calificaciones.

La binaria empieza con los índices del `0` al `7`. Al buscar `173`, revisa primero el índice `3`, donde está `140`. Como `173` es mayor, pasa al tramo del `4` al `7`. El nuevo punto medio es el índice `5` y ahí encuentra el folio. La búsqueda de `130` revisa los valores `140`, `115` y `128`, en ese orden. Después ya no queda un tramo por revisar y el método devuelve `-1`.

## Qué cambia entre los dos métodos

Con pocas calificaciones y sin ordenar, recorrer el arreglo completo es una opción sencilla. La binaria reduce el tramo en cada vuelta, pero depende del orden: descartar un lado con los datos revueltos podría eliminar justo el valor que se busca. Si hay muchos folios ya ordenados y se van a consultar varias veces, esa reducción sí se aprovecha.

| Método | Mejor caso | Caso promedio | Peor caso |
| --- | --- | --- | --- |
| Secuencial | `Θ(1)`, coincide el primer elemento. | `Θ(n)` | `Θ(n)`, por ejemplo si la clave no existe. |
| Binaria | `Θ(1)`, coincide el primer punto medio. | `Θ(log n)` | `Θ(log n)`, cuando hay que seguir reduciendo el tramo hasta terminar. |

En la columna de promedio se supone que, cuando la clave está presente, todas las posiciones son igual de probables. La tabla cuenta el tiempo de **buscar**. No incluye ordenar antes el arreglo de folios, porque en la práctica ya se proporciona ordenado.

## Reporte y capturas

- [Reporte en PDF](https://github.com/mahued73/estructura-de-datos/blob/main/metodos-de-busqueda/reporte/Estructura_de_Datos_Metodos_de_Busqueda_20261129_AhuedCortes_M.pdf)
- [Ejecución de la búsqueda secuencial en VS Code](https://github.com/mahued73/estructura-de-datos/blob/main/metodos-de-busqueda/evidencias/Evidencia_VSCode_Busqueda_Secuencial.jpg)
- [Ejecución de la búsqueda binaria en VS Code](https://github.com/mahued73/estructura-de-datos/blob/main/metodos-de-busqueda/evidencias/Evidencia_VSCode_Busqueda_Binaria.jpg)
