## Next
- Arreglar TextAreas
- PositionController y PositionView
- Marcar de rojo todo el cuerpo del barco eliminado
- Después de iniciado el juego los barcos no pueden ser movidos ni modificados.
- Comprobar las condiciones de victoria y derrota y final view.

- Implementar la visualización del tablero del oponente para verificación previa.
- Guardar el estado de la partida después de cada jugada.
- Guardar nickname y barcos hundidos.
- Serializar los tableros.
- Detectar si existe una partida guardada.
- Permitir continuar una partida o comenzar una nueva.
- Evitar recuperar partidas que ya terminaron.

- Que cuando haga un tocado, elija una a los lados


<br>


## Desiciones
- "Factory method" para ShipFactory
- "Facade" para Game
- "Strategy" para la IA de ShootStrategy y RandomShot
- A futuro, Memento, Observer, Iterator

- Caché con persistencia. Serialización, tener en cuenta atributos
- Archivos serializables pueden no tener extension


<br>


## H3 - Visualización del tablero de posición del oponente
- Existe una opción o función que permita mostrar el tablero de posición del oponente (con todos los barcos ubicados).
- La visualización debe ser clara y mostrar la disposición de la flota del oponente.
- Esta opción debe estar disponible únicamente para fines de verificación y no
durante el juego normal (es decir, la opción está disponible solo antes de iniciar el juego).

  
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
- UX y UI.
- MVC

- Implementar una estructura de datos (Pilas, Colas, Listas, Tablas).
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