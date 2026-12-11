# Flujo agéntico de trabajo — Role Object

## Objetivo
Diseñar, implementar y validar una demostración Java del patrón Role Object aplicada al carrito inteligente TendaK 2WD. La solución debía mantener una identidad única y permitir varias responsabilidades opcionales simultáneas.

## Entradas
- Enunciado y criterios de aceptación de la actividad.
- Contexto del proyecto personal TendaK 2WD.
- Requisitos de entrega: Java, README, UML SVG, infografía y evidencia de validación.

## Pasos realizados
1. Se identificó la entidad estable: el dispositivo TendaK, representado por su número de serie.
2. Se definió el contrato común `RolTendaK` para consultar identidad del rol y ejecutar su comportamiento.
3. Se diseñó `DispositivoTendaK` para agregar, consultar, enumerar, ejecutar y retirar roles.
4. Se implementaron dos responsabilidades independientes: conducción manual y exploración segura.
5. Se preparó un caso de ejecución en el que ambas responsabilidades permanecen activas en la misma entidad.
6. Se agregó el retiro de un rol para comprobar que la identidad y los demás roles no se modifican.
7. Se elaboraron README, diagramas UML en SVG e infografía.
8. Se compiló el código con `javac` y se ejecutó `Principal` para comprobar el resultado.

## Agentes o herramientas utilizadas
- Asistencia de IA: apoyo para estructurar el diseño, redactar documentación y elaborar diagramas.
- JDK (`javac` y `java`): compilación y ejecución local.
- Python: creación de archivos de documentación, infografía y paquete ZIP.
- Revisión humana: comprobación de que los nombres, el caso de uso, las salidas y los entregables correspondan a la consigna.

## Archivos generados
- `src/`: interfaz de rol, entidad base, dos roles concretos y clase principal.
- `README.md`: problema, patrón, estructura, requisitos y ejecución.
- `docs/uml/diagrama_clases.svg`: participantes y relaciones del patrón.
- `docs/uml/diagrama_secuencia.svg`: asignación y ejecución de roles.
- `docs/infografia_patron.png`: definición, funcionamiento, usos, ventajas y limitaciones.
- `VALIDACION_EJECUCION.txt`: evidencia de compilación y salida de ejemplo.

## Validación humana
Antes de entregar, el equipo debe:
- Abrir los dos SVG en un navegador y verificar que textos y flechas sean legibles.
- Ejecutar los comandos del README en su propio equipo.
- Confirmar que se muestran dos roles activos en una misma instancia.
- Verificar que retirar conducción manual no elimine exploración segura.
- Revisar la redacción y adaptar la infografía a la identidad visual del equipo si se requiere.
- Subir el contenido a un repositorio Git y entregar su URL en Classroom.

## Alcance y límites
La demostración simula comportamientos en consola; no envía órdenes a motores ni lee sensores físicos. La validación de software no sustituye la revisión del equipo ni las pruebas sobre el hardware.
