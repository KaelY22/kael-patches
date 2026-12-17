# Kael Patches

Parches universales para Morphe, para las apps de Kael.

## Incluye

- **Rename App**: cambia `android:label` de la app al nombre indicado en la opción `App name` (por ejemplo `Instagram ⌬`).

## Uso

Fuente para Morphe Manager:

```
https://raw.githubusercontent.com/KaelY22/kael-patches/main/patches-bundle.json
```

Bundle directo: [patches-1.0.0.mpp](https://github.com/KaelY22/kael-patches/releases/download/1.0.0/patches-1.0.0.mpp)

## Compilar

```bash
./gradlew :patches:build
```

El `.mpp` queda en `patches/build/libs/`.

## Créditos

Basado en `RenameAppPatch` y `ManifestUtils` de [Nai's Extra Patches](https://github.com/Nai64/Nai64ExtraPatches), GPLv3.
