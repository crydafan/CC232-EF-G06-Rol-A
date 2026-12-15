# Contribuciones

| Fecha | Tarea realizada | Archivos afectados | Prueba / Verificación | SHA (personal / integrado) |
| --- | --- | --- | --- | --- |
| 2026-12-02 | Definición de roles, estándar (PPM P3, fusión plana de Mertens, mapa de calidad, desempate, manejo de errores, datos y plan de pruebas) | `README.md` | Revisión de contratos con el grupo | `e29a9a35085600a81d37e3d661a1cad86047d914` |
| 2026-12-02 | Creación del repositorio privado con estructura inicial | - | - | `ef4cdc0eb11bc60743fcafe81f97755a3db71387` |
| 2026-12-03 | Alineación de compilación Maven a JDK 17 | `pom.xml` | `javac --release 17` | `d83e2aa023672f1593225bdb4c86d0e158e020ff` |
| 2026-12-07 | Validación de comentarios `#`, `maxval == 255` y escritura PPM P3 | `src/main/java/dev/crydafan/ppm/PpmParser.java`, `src/main/java/dev/crydafan/ppm/PpmIO.java` | `javac --release 17` | `b65ba26e0c5defe8b08e0b35fb6085b4d32c7732` |
| 2026-12-09 | Implementación de `ExposureStack` con crecimiento geométrico (S01) | `src/main/java/dev/crydafan/fusion/ExposureStack.java` | `javac --release 17` | `7ab71ef14a823a28b5b095372cc2d9179a8f717e` |
| 2026-12-09 | Estructura base y escala de grises en `MertensFusion` | `src/main/java/dev/crydafan/fusion/MertensFusion.java` | `javac --release 17` | `a09c6ff18337ca667e3ef2b7ed3651393567a4c9` |
| 2026-12-11 | Pesos de contraste, saturación y exposición en `MertensFusion` | `src/main/java/dev/crydafan/fusion/MertensFusion.java` | `javac --release 17` | `4ef0908e6379ac56105edfa7eb282490d97a66dd` |
| 2026-12-11 | Fusión plana completa y mapa de calidad `Q` | `src/main/java/dev/crydafan/fusion/MertensFusion.java` | `javac --release 17` | `132a5cbc7f2b2123feddbe3ee7b28f3119a9ef1c` |
| 2026-12-11 | Pila enlazada `TileStack` en `RegionQueue` | `src/main/java/dev/crydafan/fusion/RegionQueue.java` | `javac --release 17` | `dd144f9f8f8bca1612ef9954bea783dbb002e0f8` |
| 2026-12-12 | Cola circular FIFO en `RegionQueue` | `src/main/java/dev/crydafan/fusion/RegionQueue.java` | `javac --release 17` | `6e71a806b4acc1ddb542d9a7f409511d3a4172d5` |
| 2026-12-12 | Deque circular en `RegionQueue` | `src/main/java/dev/crydafan/fusion/RegionQueue.java` | `javac --release 17` | `e811c38a089a3f9eda0531947526249ca62a3355` |
| 2026-12-13 | BST `RegionOrder` con búsqueda e inorder | `src/main/java/dev/crydafan/fusion/RegionOrder.java` | `javac --release 17` | `e16affb07e7c9219de2f67b65f1fe5022d13df97` |
| 2026-12-13 | Árbol AVL `BalancedRegions` con verificador de balance | `src/main/java/dev/crydafan/fusion/BalancedRegions.java` | `javac --release 17` | `86f6df35a995b7655cd5fd948158a52590038c89` |
| 2026-12-14 | Pruebas unitarias falsables y script `test.sh` | `src/test/java/dev/crydafan/Tests.java`, `test.sh`, `.gitignore` | `bash test.sh` (`ROL_A_TESTS_OK`) | `7e7950feb797693e312da87c69d56319a5f4240a` |
