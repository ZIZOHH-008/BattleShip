## Next
- Implementar la visualización del tablero del oponente para verificación previa.
- Guardar el estado de la partida después de cada jugada.
- Guardar nickname y barcos hundidos.
- Serializar los tableros.
- Detectar si existe una partida guardada.
- Permitir continuar una partida o comenzar una nueva.
- Evitar recuperar partidas que ya terminaron.

- Instrucciones
- TextFields
- Agrandar letreros PositionView


<br>


## Desiciones
- ~~"Factory method" para ShipFactory~~
- ~~"Strategy" para la IA de ShootStrategy y RandomShot~~
- "Facade" para Game

- Caché con persistencia. Serialización, tener en cuenta atributos
- Archivos serializables pueden no tener extension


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


## _Transversales_
- ~~Implementar una estructura de datos (Pilas, Colas, Listas, Tablas)~~.
- Cada uno Ramas, Commits y PR
- excepciones de Java marcadas, no marcadas y propias.
- Implementar archivos planos (nickname y cantidad de barcos hundidos) y serializables
(tableros)
- Implementar figuras 2D para los barcos y elementos del juego (agua, tocado y
hundido).
- Implementa un patrón de diseño creacional, estructural y de comportamiento (Diferente a MVC y Singleton)
- Javadoc


<br>
<br>


## _Developers_
- Brian Rodríguez - 2420014
- Juan Manuel Parra - 2538414
- Nicolas Martinez Mendez - 2541072