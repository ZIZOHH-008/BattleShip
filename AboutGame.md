## Game
- Cada jugador coloca sus barcos en un tablero de coordenadas y luego intenta adivinar la ubicación de los barcos del
  oponente para hundirlos.
- 2 tableros de 10x10


<br>


### Tablero de posición
- Representa el territorio del jugador humano, en él se distribuye su flota antes de comenzar la partida y sólo será de
  observación.
- Verá la posición de sus barcos y los disparos de su oponente en su territorio, pero no podrá realizar ningún cambio
  ni disparo en él.


<br>


### Tablero principal
- Representa el territorio del jugador máquina, donde tiene desplegada su flota.
- Será aquí donde se desarrollen los disparos del jugador humano tratando de hundir los barcos enemigos.
- Este tablero aparecerá en la pantalla del jugador una vez comience la partida y en él quedarán registrados todos
  sus movimientos, reflejando tanto los disparos al agua como los barcos tocados y hundidos en tiempo real.


<br>


### Elementos juego
Cada jugador tiene una flota de 10 barcos de diferente tamaño:
- **1 portaaviones:** 4 casillas.
- **2 submarinos:** 3 casillas
- **3 destructores:** 2 casillas
- **4 fragatas:** 1 casilla


<br>


### Movimientos/Terminología
- **Agua:** Cuando se dispara sobre una casilla donde no está colocado ningún barco enemigo. En el tablero principal
  del jugador aparecerá una X. Pasa el turno a su oponente.
- **Tocado:** Cuando se dispara en una casilla en la que está ubicado un barco enemigo que ocupa 2 o más casillas,
  se destruirá sólo una parte del barco. En el tablero del jugador aparecerá esa parte del barco con una marca indicativa
  de que ha sido tocado. El jugador vuelve a disparar.
- **Hundido:** si se dispara en una casilla en la que está ubicado una fragata (1 casilla) u otro barco con el resto de
  las casillas tocadas, el barco se hundirá. Aparecerá en el tablero principal del jugador, el barco completo con la
  marca indicativa de que ha sido hundido. El jugador puede volver a disparar

