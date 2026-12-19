# Fusión de exposición

Este es el repositorio personal de Leonardo Gabriel Estacio Huaricapcha (rol A) para el tema asignado al grupo 6: Exposure Fusion and Regional Queries.

El repositorio integrador del equipo con los estándares, datos y resultados completos se encuentra en [CC232-EF-G06](https://github.com/crydafan/CC232-EF-G06).

## Alcance

Para este módulo se implementará la clase `ExposureStack` usando un arreglo dinámico propio para almacenar los planos de las imágenes de entrada. A partir de esas exposiciones se realizará la fusión plana de Mertens: se normalizan los píxeles por plano a $[0, 1]$, se calculan los pesos de contraste, saturación y buena exposición; y se aplica un peso uniforme de $1/3$ en caso de suma nula. Luego se cuantiza la salida a formato PPM P3 y se entrega el mapa de calidad para las consultas de región.

Además, este repositorio cubre el generador sintético de escenas reproducibles ($32\times 32$, $64\times 64$ y $128\times 128$) con una referencia conocida y un caso de control con mínimo único para las pruebas de CS166. En cuanto a la matriz curricular, el rol A coordina e implementa las semanas 1, 3, 4 y 6, junto con la prueba de identidad antes de cuantizar el resultado usando exposiciones iguales.

## Estructura del repositorio

- `src/main/java/`: código fuente del módulo
- `src/test/java/`: pruebas unitarias y de verificación propias
- `docs/evidencia/ROL.md`: ficha de evidencia de las 13 semanas
- `docs/research/ROL.md`: ficha de investigación CS166 ("Area Minimum Queries")
- `CONTRIBUTIONS.md`: registro de tareas, archivos, pruebas y SHA
- `DECLARACIONES.md`: declaración de originalidad, fuentes y uso de IA

## Compilación y ejecución

```bash
# Compilación compatible con Java 17
javac --release 17 -d out src/main/java/**/*.java

# Ejecución del módulo y pruebas
bash run.sh --input data/demo --output results/demo
bash test.sh --case S01
```
