# 🎮 Videojuego de Harry Potter

Implementación del **Patrón Strategy** en Java mediante un sistema de combate por turnos inspirado en el universo de Harry Potter.

## 📋 Características

- Sistema de combate por turnos estilo RPG
- Implementación del patrón de diseño Strategy
- 3 personajes jugables (Harry, Ron, Hermione)
- 2 tipos de enemigos (Dementores y Mortífagos)
- Sistema de efectividad de hechizos
- Cambio dinámico de hechizos en tiempo de ejecución

## 🏗️ Estructura del Proyecto
```
src/
├── spell/          # Comportamiento de hechizos (Strategy)
├── character/      # Personajes jugables
├── enemy/          # Enemigos del juego
├── game/           # Motor del juego
└── Main.java       # Punto de entrada
```

## 🚀 Cómo Ejecutar
```bash
# Compilar
cd src
javac spell\*.java character\*.java enemy\*.java game\*.java Main.java

# Ejecutar
java Main
```

## 🎯 Patrón Strategy Implementado

El patrón Strategy se utiliza para permitir que los personajes cambien sus hechizos dinámicamente durante el combate, sin modificar su clase base.

### Componentes

- **SpellBehavior**: Interfaz que define el comportamiento de los hechizos
- **Implementaciones concretas**: ExpectoPatronum, Expelliarmus, WingardiumLeviosa
- **Character**: Clase abstracta que usa composición para delegar el comportamiento

## 👨‍💻 Autor

Javier Rodríguez

## 📚 Curso

Ingeniería de Software - Universidad Distrital Francisco José de Caldas