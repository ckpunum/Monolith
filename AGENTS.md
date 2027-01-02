\# Repository Guidelines



\## Project Overview



Monolith DLC is a Fabric client mod for Minecraft 26.3 (dev.monolith.dlc). The codebase is Java based (classes and mixins) on Gradle (build.gradle, gradle.properties, settings.gradle). Currently at base scaffolding stage; some files and folders are empty stubs.



\## Architecture \& Data Flow



\* Entrypoint: MonolithDLC initializes core systems, event bus, hooks, and module registry.

\* Event flow: mixins in mixin/ intercept client, entity, network, and render points and dispatch into core/Bus and hooks/ (TickHook, PacketHook, WorldRenderHook, HudHook).

\* Modules: core/Module, core/Category, and core/Modules registry, grouped under modules/{combat,display,miscellaneous,movement,player}.

\* Settings: typed value primitives in values/ (Value, BooleanValue, NumberValue, ModeValue) attached to modules.



\## Key Directories



Base package: dev.monolith.dlc



\* core/: Bus, Category, Module, Modules.

\* hooks/: HudHook, PacketHook, TickHook, WorldRenderHook.

\* mixin/:

&#x20; \* client/: KeyboardMixin, MinecraftClientMixin.

&#x20; \* entity/: ClientPlayerEntityMixin.

&#x20; \* network/: ClientConnectionMixin.

&#x20; \* render/: InGameHudMixin, WorldRendererMixin.

\* modules/: combat/, display/, miscellaneous/, movement/, player/.

\* values/: BooleanValue, ModeValue, NumberValue, Value.

\* resources/: mod metadata, mixin configs, access wideners, assets.



\## Development Commands



./gradlew runClient

./gradlew build

./gradlew check



\## Code Conventions \& Common Patterns



\* Zero code comments: do not write hints, explanations, or comments inside code files. Output only clean, compilable code with zero errors.

\* Scope: stay strictly within the requested task. Do not add unrequested abstractions, extra files, or unrelated edits.

\* Mixins: keep bytecode hooks minimal; delegate gameplay, rendering, and packet logic to hooks/, core/, or modules/.

\* Modules and values: bind settings via values/ types; register every module in Modules and assign a Category.

\* Naming: match existing package and class names (\*Mixin, \*Hook, \*Value). Do not invent duplicate base classes or unused stubs.

\* Stubs: fill only the files needed for the task; leave unrelated empty scaffolding untouched unless explicitly asked.



\## Adding Things



\* Module: create class in modules/<category>/ extending Module, wire values/ fields, register in Modules.

\* Hook: add callback or dispatch in hooks/ and trigger it from the corresponding mixin/ class and core/Bus.

\* Mixin: add class under mixin/<area>/ and register it in the Fabric mixin JSON under resources/.

