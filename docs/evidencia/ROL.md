# Ficha de Evidencia

**Integrante:** Leonardo Gabriel Estacio Huaricapcha  
**Repositorio:** `CC232-EF-G06-Rol-A`  
**Semanas coordinadas:** S01, S03, S04, S06

## Resumen de módulos y verificación

| Semana | Estructura / Operación | Archivo | Prueba en `src/test/java/dev/crydafan/Tests.java` | SHA |
| --- | --- | --- | --- | --- |
| S01 | `ExposureStack.appendFrame` (arreglo dinámico con crecimiento geométrico desde capacidad $1$) | `src/main/java/dev/crydafan/fusion/ExposureStack.java` | `testExposureStack` ($5$ inserciones $\to$ capacidad $8$, $3$ redimensionamientos) | `7ab71ef14a823a28b5b095372cc2d9179a8f717e` |
| S03 | `RegionQueue` (pila LIFO, cola circular FIFO y deque) | `src/main/java/dev/crydafan/fusion/RegionQueue.java` | `testRegionQueue` | `e811c38a089a3f9eda0531947526249ca62a3355` |
| S04 | `RegionOrder.findWindow` (BST con `root`, `parent`, `n` e `inorder`) | `src/main/java/dev/crydafan/fusion/RegionOrder.java` | `testRegionOrder` | `e16affb07e7c9219de2f67b65f1fe5022d13df97` |
| S06 | `BalancedRegions.indexWindows` (AVL con rotaciones LL/RR/LR/RL y verificador de balance) | `src/main/java/dev/crydafan/fusion/BalancedRegions.java` | `testBalancedRegions` | `86f6df35a995b7655cd5fd948158a52590038c89` |

## Fusión plana de Mertens y PPM P3

- Validación de cabecera `P3`, comentarios `#`, `maxval == 255` y escritura en `PpmParser.java` / `PpmIO.java` (`b65ba26e0c5defe8b08e0b35fb6085b4d32c7732`).
- `MertensFusion.fuse`: normalización a $[0, 1]$, escala de grises $0.299R + 0.587G + 0.114B$, Laplaciano $3 \times 3$ con *clamp-to-edge*, saturación, exposición ($\sigma = 0.2$), suma nula $\to 1/3$ y mapa de calidad $Q = (W_0 + W_1 + W_2)/3$ (`132a5cbc7f2b2123feddbe3ee7b28f3119a9ef1c`).
- Verificación de identidad con $3$ exposiciones iguales en `testMertensIdentity`.

## Ejecución

```bash
bash test.sh
# Salida esperada: ROL_A_TESTS_OK
```
