## Next
- Revisar HU-5 (carperta Saved)
- HU-6
- Usar hilos
- "Facade" para Game
- Buscar y poner bookmark a excepciones marcadas, no marcadas y propias.
- El menú de Instrucciones en AlertBox.java
- TextFields de Position y Game view
- Agrandar letreros de PositionView 

- Cada uno Ramas, Commits y PR
- Bookmark en cada cosa a exponer
- Javadoc (último, Rama Con y Sin Javadoc)



<br>



## H5 - Guardar progreso
- El sistema guarda automáticamente el estado del juego tras cada jugada, ya sea realizada por el jugador o por la máquina.

- El estado guardado incluye:
    - Tablero: El estado completo del tablero actual, serializado para facilitar su
    recuperación.
    - Jugador: Nickname del jugador y cantidad de barcos hundidos.
    - Máquina: Estado del tablero de la máquina, si aplica.

- Los archivos de guardado deben cumplir con los siguientes requisitos:
    - **Archivos serializables:** para el estado del tablero, de modo que pueda
    recuperarse fácilmente al reanudar el juego.
    - **Archivos planos** para almacenar información como el nickname del jugador
    y el estado de los barcos hundidos.

- Se valida que, al cerrar y reabrir el juego, este continúa desde el estado exacto en
  que se encontraba, sin pérdida de datos.


  

## H6 - Inicio del juego
- Al volver a iniciar sesión, el sistema debe consultar al usuario si desea cargar el archivo de guardado más reciente o iniciar un nuevo juego. 
    - Si el usuario desea
    iniciar un juego nuevo, se debe iniciar el juego desde la colocación de los barcos.
    - En caso contrario, debe continuar en el último juego guardado y restaura el estado exacto en el que se encontraba el jugador.
- Verificar que si el estado del último juego guardado ya terminó debe iniciar uno nuevo.



<br>
<br>



## _Developers_
- Brian Rodríguez - 2420014
- Juan Manuel Parra - 2538414
- Nicolas Martinez Mendez - 2541072