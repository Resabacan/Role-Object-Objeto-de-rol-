# Role Object — TendaK 2WD

## Problema y caso de uso
El carrito inteligente TendaK puede asumir responsabilidades opcionales según la tarea: recibir órdenes de conducción manual o ejecutar una rutina de exploración con prevención de obstáculos. Una misma unidad física conserva su identidad aunque se activen o retiren esas capacidades.

## Patrón aplicado
**Role Object** separa la identidad estable (`DispositivoTendaK`) de los comportamientos opcionales (`RolTendaK`). La entidad administra una colección de roles activos. Cada rol implementa el contrato común y encapsula su propia operación.

En esta demostración local:
- `RolConduccionManual` interpreta una orden de avance.
- `RolExploracionSegura` ejecuta una comprobación simulada de distancia.
- Una misma instancia `DispositivoTendaK` tiene ambos roles activos y ejecuta cada comportamiento.

No se controla hardware real ni se necesita red.

## Cómo se asignan y consultan los roles
- `agregarRol(rol)` registra un rol usando su identificador; si ya existe uno con ese identificador, lo reemplaza.
- `obtenerRol(id)` permite consultar un rol activo.
- `tieneRol(id)` comprueba su presencia.
- `quitarRol(id)` retira la responsabilidad sin cambiar la identidad del dispositivo.
- `ejecutarRol(id)` solicita a la entidad que ejecute el rol registrado.

## Role Object frente a Strategy
**Role Object** permite que una entidad combine varios roles simultáneamente, cada uno representando una responsabilidad o faceta opcional de esa entidad. **Strategy** normalmente permite intercambiar un algoritmo para una misma tarea o decisión. En este ejemplo, conducción manual y exploración segura son capacidades diferentes que pueden coexistir, no alternativas excluyentes de un único algoritmo.

## Estructura de carpetas
```text
src/
└── mx/com/cuh/tendak/
    ├── entidad/DispositivoTendaK.java
    ├── rol/RolTendaK.java
    ├── rol/RolConduccionManual.java
    ├── rol/RolExploracionSegura.java
    └── app/Principal.java
docs/
├── flujo_agentico.md
├── infografia_patron.png
└── uml/
    ├── diagrama_clases.svg
    └── diagrama_secuencia.svg
```

## Requisitos
- JDK 17 o superior (el código usa características compatibles con Java moderno).
- Terminal o Eclipse IDE.
- No requiere dependencias externas.

## Ejecutar desde la terminal
Desde la raíz del repositorio:

```bash
mkdir bin
javac -encoding UTF-8 -d bin src/mx/com/cuh/tendak/rol/*.java src/mx/com/cuh/tendak/entidad/*.java src/mx/com/cuh/tendak/app/*.java
java -cp bin mx.com.cuh.tendak.app.Principal
```

En Windows PowerShell se pueden ejecutar los mismos comandos. En Eclipse, importar el proyecto como proyecto Java y ejecutar `Principal.java`.

## Resultado esperado
La salida muestra el identificador estable del carrito, los dos roles activos y la ejecución de ambas operaciones. Después retira el rol de conducción manual y comprueba que el rol de exploración continúa activo.
