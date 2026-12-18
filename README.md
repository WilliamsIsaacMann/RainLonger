# Longer Rain

Rain lasts longer (or shorter) - configurable duration, including endless rain or endless clear skies.

## What it does

- Scales how long each rain event lasts (`rain_multiplier`).
- Optional floor/cap on the duration (`min_rain_ticks` / `max_rain_ticks`, 0 = off).
- `always_rain`: rain never stops. `never_rain`: it never rains.
- A multiplier below 1 makes rain shorter - "infinitely short" is `never_rain` (or a tiny multiplier).

## Configuration (`config/rainlonger.json`)

```json
{
  "enabled": true,
  "rain_multiplier": 3.0,
  "min_rain_ticks": 0,
  "max_rain_ticks": 0,
  "always_rain": false,
  "never_rain": false
}
```

One Minecraft day is 24000 ticks; vanilla rain lasts 12000-24000 ticks by default.

## Supported versions

One Gradle project per loader/version: Minecraft 1.12.2, 1.20.1, 1.21.1, 1.21.11 and 26.3 on
Fabric, Forge and NeoForge (all 10 combinations build green on CI).

## Building

Builds run only on GitHub Actions (`.github/workflows/build.yml`).

## How it is implemented

- Shared core in every variant: `RainRules` (pure duration math), `RainConfig`
  (`rainlonger.json`), plus a JUnit test.
- Each loader variant has a `RainLongerMod` entry point and a `RainHandler` that ticks the
  overworld:
  - 1.12.2 Forge: `TickEvent.WorldTickEvent` + `WorldInfo` rain setters.
  - 1.20.1 / 1.21.1 / 1.21.11: `ServerLevel.setWeatherParameters(...)` (Fabric:
    `ServerTickEvents.END_WORLD_TICK`; Forge: `TickEvent.LevelTickEvent`; NeoForge:
    `LevelTickEvent.Post`).
  - 26.3: `ServerLevel.getWeatherData()` with `WeatherData.setRaining/setRainTime` (Fabric:
    `ServerTickEvents.END_LEVEL_TICK`).
