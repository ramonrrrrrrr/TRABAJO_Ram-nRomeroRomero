Gestión del trabajo mío:
Este es mi proyecto de clase para simular el sistema interno de gestión de proyectos de una empresa simulada, está hecho en Java intentando aplicar lo básico que hemos visto.
Todavía estoy aprendiendo a programar y me ha costado bastante montar toda la lógica, pero cumplir, cumple.

El programa hace
-Gestión de empleados: Hay una clase padre abstracta (Empleado) y tres tipos de trabajadores que heredan de ella:
-DesarrolladorJunior: Solo puede estar en 1 proyecto activo a la vez y puede tener un Senior como tutor.
-DesarrolladorSenior: Puede estar en varios proyectos sin repetirse y cobra un extra por hora según su especialidad.
-ProjectManager: Lidera varios proyectos, revisa si se pasan del presupuesto y calcula el riesgo del proyecto (ALTO, MEDIO o BAJO).
-Proyectos y Tareas: La clase ProyectoSoftware controla todo (el equipo, las tareas, los costes y el progreso). Las tareas (Tarea) pasan por estados (PENDIENTE, EN_PROCESO, FINALIZADA) y calculan su coste según las horas trabajadas y quién las haga.

En mi caso está hecho y comprobado en VS Code, main es para comprobar todo y ejecutar el código para saber que funciona y los demás son el UML y modelo que serían las clases del programa.
