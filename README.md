# Ian_Mery_Aplicando_polimorfismo_y_colecciones_genericas_S7

📋 Descripción del Proyecto:

Sistema Java para la gestión de clases UnidadOperativa, CentroCultivo y PlantaProceso

🏗️ Estructura del Proyecto:

```bash
root/
└── src/
    ├── data/
    │   └── GestorUnidades.java
    ├── model/
    │   └── CentroCultivo.java
    │   └── PlantaProceso.java
    │   └── UnidadOperativa.java
    └── ui/
        └── Main.java
```

❓ Clases Implementadas:

GestorUnidades = Creacion de Centros de cultivo y Plantas de Proceso.

CentroCultivo = Clase para generar Centros de Cultivo, extiende a la clase UnidadOperativa.

PlantaProceso = Clase para generar Plantas de Proceso, extiende a la clase UnidadOperativa.

UnidadOperativa = Superclase de la cual heredan CentroCultivo y PlantaProceso.

Main = Se encarga de ejecutar a GestorUnidades para generar los datos y mostrarlos en consola.



🖱️ Como ejecutar:

Para utilizar se ejecuta el archivo Main.java para ver los resultados en terminal.
