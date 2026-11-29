# Mini-buscador de productos

Proyecto integrador de Estructura de Datos. El programa carga 10 000 productos en Java y compara cuánto tarda en buscar el mismo código por tres métodos: búsqueda secuencial, búsqueda binaria y tabla hash con exploración lineal.

## Informe y capturas

- [Informe del proyecto en PDF](https://raw.githubusercontent.com/mahued73/estructura-de-datos/main/mini-buscador/reporte/Estructura_de_Datos_Proyecto_Integrador_MiniBuscador_20261202.pdf)
- [Captura de la tabla hash en Visual Studio Code](https://raw.githubusercontent.com/mahued73/estructura-de-datos/main/mini-buscador/evidencias/tabla-hash-vscode.jpg). Se ve cómo se calcula el índice inicial y cómo avanza la inserción si la casilla está ocupada.
- [Captura del duelo de búsquedas en Visual Studio Code](https://raw.githubusercontent.com/mahued73/estructura-de-datos/main/mini-buscador/evidencias/duelo-vscode.jpg). La consola reúne los resultados con `TAM = 15013` y `TAM = 10007`.

## Compilar y ejecutar

Abre la carpeta `mini-buscador` en Visual Studio Code. Con `javac` y `java` disponibles en PowerShell, ejecuta estos comandos desde la terminal de esa carpeta.

```powershell
New-Item -ItemType Directory -Force out | Out-Null
javac -encoding UTF-8 -d out src/Main.java src/Producto.java src/TablaHash.java
java -cp out Main
```

1. Elige `1` para cargar los 10 000 productos. La opción `2` muestra los primeros 15 si quieres consultar otros códigos.
2. Entra a la opción `3` y busca `30000`. El programa debe encontrar el producto y mostrar los tiempos de los tres métodos en nanosegundos.
3. Vuelve a la opción `3` y prueba con `99999`. Debe aparecer el mensaje de que el producto no se encontró, junto con los tres tiempos de búsqueda.
4. Usa la opción `4` para ver el tamaño de la tabla, cuántos productos se guardaron y el total de colisiones. Sal con `5`.

## Repetir la prueba con una tabla más pequeña

En [TablaHash.java](https://raw.githubusercontent.com/mahued73/estructura-de-datos/main/mini-buscador/src/TablaHash.java), cambia `TAM` de `15013` a `10007`. Vuelve a compilar, inicia el programa y repite la carga y las consultas con los mismos códigos. Así puedes comparar las dos ejecuciones con los mismos datos.

| Tamaño de la tabla | Productos guardados | Colisiones durante la carga |
| ---: | ---: | ---: |
| 15 013 | 10 000 | 999 |
| 10 007 | 10 000 | 9 982 |

Con `TAM = 10007` quedaron siete casillas libres. Al cambiar el tamaño también cambió el módulo con el que se calcula el índice inicial. En esta prueba se recorrieron más casillas ocupadas antes de encontrar un lugar para insertar los productos. El contador de colisiones corresponde a la carga. Para la defensa, compara aparte los tiempos de los tres métodos para cada código. Esos tiempos pueden variar entre ejecuciones.

## Archivos del programa

- [Producto.java](https://raw.githubusercontent.com/mahued73/estructura-de-datos/main/mini-buscador/src/Producto.java) guarda el código, el nombre y el precio.
- [TablaHash.java](https://raw.githubusercontent.com/mahued73/estructura-de-datos/main/mini-buscador/src/TablaHash.java) calcula el índice y recorre las casillas para insertar o buscar productos.
- [Main.java](https://raw.githubusercontent.com/mahued73/estructura-de-datos/main/mini-buscador/src/Main.java) carga los datos, muestra el menú y mide las búsquedas con `System.nanoTime()`.

