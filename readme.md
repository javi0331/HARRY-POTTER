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

### Diagrama UML 📂

[![](https://mermaid.ink/img/pako:eNrFV99v2jAQ_lci7yW0gKAFmkao0lZQ-9BtVXmoNPFyJEeImtjIdrqylv7tOyf8CEmgWqW1eQn2d3f-bH93F56ZJ3xkLvMiUGoQQiAhHnOLHg4xqjl4aKk5RpH1nE2bJzW2Rmb6G87gMRQyD5un3w-5Rjkl_4uLXejYA6VTZ7tmPYrQL8ABZugPIkAWIy1DHpRtBhBDYAxooS26LLK8J2eQfpjEN0hEFRSZfiydn14SJeoO5yDF5zIZPplYIcg4UZ_PxNPiFrQUPIk_g8zqVVS-NwMJHum4rP7LKihTPkyUNlhR-F8yamn8AkKcrBlCpGcVQAxP11XYbgKq_Kiw_Q1ZO6NQN4dQKxjNKV2FjLOTHnKMF3XLF8kkwpo1ESJC4AUPtTr59ar2zqjysjQ84OomDIUqE3MOe8FQfY3CR3ON1ZT8UM0jWNi1o4J3SXXXIOXiVuiKKzzOYXZt3wpvLXAn-D2CinBRir-F3h_-GmUcCo5XEnhQtYdd_F8X2pMRaHRRzoZhcfpjM8FgoDV4D7fiNxbVn5LLK79S_lQi6E4eOCpl1FNZRnxUngwnWJZXCmcU7E22vTcDDoi8JIMBxsh1uQEfrwH74Ebf2udbKhwg6NkQqpJoC_0PCnv0GdCvsjyvaHbIg5BjkWVj5AHnxF5l7wJ6Eyr9urnPV4vatl4UbIz4JnT1EV6KJN9bshqpyeUqa03lq25kjna6TqrT1z2VreFBRN8OdJzD6ZTaJekjPb4NuXqWhLVVzT58YLuto__SbJY_lPZa5r9h9hrlPy8OGuU6f57htr_2XxqNfLWuxLcVtdp9txjmF8pKV2q1TpkKYC3laoqCbEbl_rs1aDYvsnj50GZyY5IBOaEeUcz96CYgq7NAhj5zpxAprLOYdgpmzFKlj5me0a7GzKWfPk4hifSYjfmS_ObAfwkRM1fLhDylSILZepDMfdru6g_BxgK5jzJVOXNPO900BHOf2RNz293zptM5Oel0er1eq93rEbpg7vlZ06Fhq-N0Wqetbu9sWWd_0kVbzbNe23FOnXbXcc47ne5JnaEf0vF_X_0lMa_lX2Afnz4?type=png)](https://mermaid.live/edit#pako:eNrFV99v2jAQ_lci7yW0gKAFmkao0lZQ-9BtVXmoNPFyJEeImtjIdrqylv7tOyf8CEmgWqW1eQn2d3f-bH93F56ZJ3xkLvMiUGoQQiAhHnOLHg4xqjl4aKk5RpH1nE2bJzW2Rmb6G87gMRQyD5un3w-5Rjkl_4uLXejYA6VTZ7tmPYrQL8ABZugPIkAWIy1DHpRtBhBDYAxooS26LLK8J2eQfpjEN0hEFRSZfiydn14SJeoO5yDF5zIZPplYIcg4UZ_PxNPiFrQUPIk_g8zqVVS-NwMJHum4rP7LKihTPkyUNlhR-F8yamn8AkKcrBlCpGcVQAxP11XYbgKq_Kiw_Q1ZO6NQN4dQKxjNKV2FjLOTHnKMF3XLF8kkwpo1ESJC4AUPtTr59ar2zqjysjQ84OomDIUqE3MOe8FQfY3CR3ON1ZT8UM0jWNi1o4J3SXXXIOXiVuiKKzzOYXZt3wpvLXAn-D2CinBRir-F3h_-GmUcCo5XEnhQtYdd_F8X2pMRaHRRzoZhcfpjM8FgoDV4D7fiNxbVn5LLK79S_lQi6E4eOCpl1FNZRnxUngwnWJZXCmcU7E22vTcDDoi8JIMBxsh1uQEfrwH74Ebf2udbKhwg6NkQqpJoC_0PCnv0GdCvsjyvaHbIg5BjkWVj5AHnxF5l7wJ6Eyr9urnPV4vatl4UbIz4JnT1EV6KJN9bshqpyeUqa03lq25kjna6TqrT1z2VreFBRN8OdJzD6ZTaJekjPb4NuXqWhLVVzT58YLuto__SbJY_lPZa5r9h9hrlPy8OGuU6f57htr_2XxqNfLWuxLcVtdp9txjmF8pKV2q1TpkKYC3laoqCbEbl_rs1aDYvsnj50GZyY5IBOaEeUcz96CYgq7NAhj5zpxAprLOYdgpmzFKlj5me0a7GzKWfPk4hifSYjfmS_ObAfwkRM1fLhDylSILZepDMfdru6g_BxgK5jzJVOXNPO900BHOf2RNz293zptM5Oel0er1eq93rEbpg7vlZ06Fhq-N0Wqetbu9sWWd_0kVbzbNe23FOnXbXcc47ne5JnaEf0vF_X_0lMa_lX2Afnz4)

## 👨‍💻 Autor

Javier Rodríguez

## 📚 Curso

Modelos de programación - Universidad Distrital Francisco José de Caldas