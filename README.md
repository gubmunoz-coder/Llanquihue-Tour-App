Llanquihue Tour App
Descripción
Llanquihue Tour App es una aplicación desarrollada en Java utilizando Programación Orientada a Objetos. El sistema permite gestionar distintas entidades de una agencia de turismo mediante herencia, interfaces, polimorfismo y colecciones genéricas.

La aplicación incorpora una interfaz gráfica básica desarrollada con JOptionPane para facilitar el ingreso y visualización de datos.

Funcionalidades
Registrar empleados.
Registrar guías turísticos.
Gestionar entidades mediante una colección polimórfica.
Aplicar herencia entre clases.
Utilizar una interfaz común para todas las entidades registrables.
Identificar tipos de objetos mediante instanceof.
Mostrar información mediante una interfaz gráfica.
Estructura del Proyecto
Paquete model
Direccion
Persona
Empleado
GuiaTuristico
ColaboradorExterno
Registrable (interfaz)
Paquete data
GestorEntidades
Paquete ui
MenuGUI
Paquete app
Main
Conceptos de Programación Orientada a Objetos Aplicados
Interfaz
La interfaz Registrable define el método:

String mostrarResumen();
que es implementado por todas las entidades del sistema.

Herencia
Se utiliza una jerarquía basada en la clase Persona.

Persona
│
├── Empleado
├── GuiaTuristico
└── ColaboradorExterno
Polimorfismo
Las entidades se almacenan en una colección:

ArrayList<Registrable>
permitiendo gestionar distintos tipos de objetos de forma uniforme.

instanceof
Se utiliza el operador instanceof para identificar el tipo específico de cada entidad durante la ejecución.

Requisitos
Java JDK 17 o superior.
IntelliJ IDEA.
Ejecución
Abrir el proyecto en IntelliJ IDEA.
Ejecutar la clase:
app.Main
Utilizar las opciones del menú gráfico para:
Agregar empleados.
Agregar guías turísticos.
Visualizar entidades registradas.
Salir del sistema.
Autor
[Gubica muñoz ]
