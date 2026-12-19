# Protocolo experimental

## Ejecución reproducible (JDK 17, `-Xmx512m`)

```bash
bash test.sh
```

La campaña completa y la corrida externa $128 \times 128$ se ejecutan en [CC232-EF-G06](https://github.com/crydafan/CC232-EF-G06):

```bash
bash benchmark.sh results/raw
bash run.sh \
  --exp0 data/external/exp0.ppm \
  --exp1 data/external/exp1.ppm \
  --exp2 data/external/exp2.ppm \
  --regions data/external/regions.csv \
  --out results/external
```

## Diseño

- Lectura y validación PPM P3 (`PpmParser`, `PpmIO`): cabecera, comentarios `#`, dimensiones coincidentes y `maxval = 255`.
- Fusión plana de Mertens (`MertensFusion`): normalización a $[0, 1]$, contraste, saturación, exposición, respaldo $1/3$ si la suma de pesos es $\le 10^{-12}$ y cuantización a P3.
- Prueba de identidad con tres exposiciones iguales antes de cuantizar.
- Estructuras del rol: `ExposureStack` (S01), `RegionQueue` (S03), `RegionOrder` (S04) y `BalancedRegions` (S06).
- Escenas sintéticas del integrador: $32 \times 32$, $64 \times 64$ y $128 \times 128$ en regímenes `normal`, `structured` y `adversarial`.

## Observaciones

- `bash test.sh` valida en local el parseo PPM, la fusión plana, el mapa de calidad $Q(x, y)$ y las cuatro estructuras propias del rol.
- Las métricas de `flat_fusion` frente a `mean_exposure` (píxeles saturados y rango global de $Q$) se registran en `results/raw/fusion_comparison.csv` del repositorio integrado.
