## Next
- El errror al tratar de arrastrar el barco en la grid

- Guardar el estado de view para pasarlo a GameView
- Mostrar el tablero principal del oponente.
- Permitir seleccionar una celda para disparar.
- Conectar los disparos con Game.
- Mostrar agua, tocado y hundido.
- Implementar el cambio de turno.
- Implementar los disparos de la máquina.
- Implementar la colocación aleatoria de barcos de la máquina.
- Comprobar las condiciones de victoria y derrota.

<br>



## Desiciones
- "Factory method" para ShipFactory
  - Abstract Factory sirve para familias de objetos (aquí solo hay una familia). Builder es para objetos con muchos parámetros opcionales
  
- "Facade" para Game
  - Decorator o Adapter se sentirían forzados, porque no hay una interfaz incompatible que adaptar  ni comportamiento que envolver.
  
- "Strategy" para la IA de ShootStrategy y RandomShot
- A futuro, Memento, Observer, Iterator

- Caché con persistencia. Serialización, tener en cuenta atributos
- Archivos serializables pueden no tener extension


<br>
<br>



## H1 - Colocar barcos
- El jugador puede seleccionar y arrastrar barcos en el tablero de posición.
- los barcos pueden ser colocados horizontal o verticalmente.
- El sistema debe validar que los barcos no se superpongan ni salgan del tablero.
- Después de iniciado el juego los barcos no pueden ser movidos ni modificados.
- Los barcos son visibles en la interfaz, y el tablero refleja con precisión la disposición de la flota del jugador.



## H2 - Disparos
- El jugador puede seleccionar una celda en el tablero principal para disparar.
- El sistema indica si el disparo es agua, tocado o hundido.
- Los disparos se registran correctamente en el tablero principal con las marcas adecuadas
(X para agua, indicador de tocado, y símbolo de hundido)
- Los resultados de los disparos se muestran en el tablero en tiempo real.
- El turno del jugador termina si el disparo es agua; si es tocado o hundido, puede seguir disparando.



## H3 - Visualización del tablero de posición del oponente
- Existe una opción o función que permita mostrar el tablero de posición del oponente
  (con todos los barcos ubicados).
- La visualización debe ser clara y mostrar la disposición de la flota del oponente.
- Esta opción debe estar disponible únicamente para fines de verificación y no
durante el juego normal (es decir, la opción está disponible solo antes de iniciar el
juego).




## H4 - Implementación de la inteligencia artificial de la máquina
- La máquina coloca sus barcos aleatoriamente siguiendo las reglas del juego.
- La máquina selecciona casillas de disparo de manera aleatoria durante su turno.
- Los disparos de la máquina se realizan y se registran de manera coherente con las
    reglas del juego.
- La máquina responde adecuadamente a los disparos del jugador humano, indicando agua, tocado o hundido.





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