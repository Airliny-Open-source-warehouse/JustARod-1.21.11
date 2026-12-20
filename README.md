# 只是根棍子 — JustARod (Minecraft 1.21.11 Fabric 适配版)

> **来源与版权声明（GPL-3.0）**
> - **原项目仓库**：[CSneko/justARod](https://github.com/CSneko/justARod)
> - **原作者**：CrystalNeko（@CSneko）及原项目贡献者（IgnoreLicensesCN、cleep5564、LingyiBit0 等）
> - **开源协议**：本项目沿用原项目的 **GNU General Public License v3.0 (GPL-3.0)** 协议，完整协议文本见根目录 [LICENSE.txt](LICENSE.txt)。
> - **修改说明（2026-12-20）**：本仓库为非官方 **Minecraft 1.21.11（Fabric / Java 21）** 向下回溯适配分支，基于上游 `master` 分支（`1.5.4`，原目标版本 MC 26.1.2）进行兼容性修改，保留全部最新玩法与特性。如有侵权或原项目维护者要求，将第一时间配合处理。

---

## 模组介绍

**JustARod（只是根棍子）** 是 [More_end_rod](https://github.com/CSneko/More_end_rod/) 模组的续作，以 [toNeko](https://github.com/CSneko/toNeko) 作为前置，可以理解为 toNeko 的大型拓展附属模组喵！

### 主要玩法与内容
- 🔮 **丰富拓展道具与互动机制**：延续并大幅扩展末地烛系列玩法，包含多种特殊功能道具、医疗与状态系统、趣味指令与实体交互。
- 🧩 **身体拆卸与分屏视角**：支持身体部位拆卸与独立视角观察，详细玩法、按键与指令见 [docs/body-disassembly.md](docs/body-disassembly.md)。
- 🐾 **反向驯服与史莱姆生态**：支持野生史莱姆驯服、吞噬与管理界面、宠物互动等，详见 [docs/reverse-taming.md](docs/reverse-taming.md)。
- 🐛 **生物生态、体内维度与特殊模型**：包含体内维度（`justarod:inside_body`）、复眼渲染、特殊 3D 物品模型（Fumo 玩偶等）以及能量电池联动（内置 TeamReborn Energy API）。

---

## Minecraft 1.21.11（Fabric）运行环境与前置依赖

| 依赖项 | 推荐版本 | 说明 |
| :--- | :--- | :--- |
| **Minecraft** | `1.21.11` | 必装 |
| **Java** | `Java 21` | 必装 |
| **Fabric Loader** | `>= 0.18.1`（如 `0.18.4` / `0.20.1`） | 必装 |
| **Fabric API** | `0.141.7+1.21.11` | 必装 |
| **Fabric Language Kotlin** | `1.14.x+kotlin.2.x`（1.21.11 版） | 必装 |
| **GeckoLib** | `5.4.5` ~ `5.4.7`（Fabric 1.21.11） | 必装 |
| **toNeko（1.21.11 适配版）** | `2.0.4+1.21.11`（[前往下载](https://github.com/Airliny-Open-source-warehouse/toNeko-1.21.11/releases)） | **必装前置** |
| **ModMenu** | `17.0.1` | 可选（游戏内配置界面） |

> 成品 JAR 已内置 `teamreborn:energy 4.2.0`，无需单独安装。请直接前往本仓库 [Releases](https://github.com/Airliny-Open-source-warehouse/JustARod-1.21.11/releases) 下载 `JustARod-fabric-1.5.4+1.21.11.jar`，并同时安装对应版本的 [toNeko 1.21.11 适配版](https://github.com/Airliny-Open-source-warehouse/toNeko-1.21.11/releases)。

---

## 本次 1.21.11 适配主要修改
1. 构建环境由 MC 26.1.2（Java 25、`loom-no-remap`）切换为 MC 1.21.11（Java 21、`dev.architectury.loom` + Mojang 官方映射重映射至 Intermediary），`justarod.accessWideners.accessWidener` 适配 `named` → `intermediary` 命名空间。
2. 回退 26.1 API 变更至 1.21.11：`GuiGraphicsExtractor` → `GuiGraphics`、`ClientCommands` → `ClientCommandManager`、`KeyMappingHelper` → `KeyBindingHelper`、`PayloadTypeRegistry.playS2C/playC2S`、`FabricItemGroup`/`ItemGroupEvents`、`START_WORLD_TICK`/`END_WORLD_TICK`、`FluidRenderHandlerRegistry`、`LightTexture`、`software.bernie.geckolib`、`SpecialModelRenderer`（含 `ItemDisplayContext` 与非泛型 `Unbaked`）以及 `teamreborn:energy 4.2.0`。
3. 修复全部客户端/服务端 Mixin 目标与签名（`Camera#setup`、`GameRenderer#bobView`/`getFov`/`renderItemInHand`、`Gui#renderCrosshair`、`EntityRenderDispatcher#submit`、`SlimeInteractMixin#interact` 等），并通过 `:common:verifyMixins` 校验。
4. 修复维度数据包 `data/justarod/dimension_type/inside_body.json`，移除 26.1 专属字段（`minecraft:visual/ambient_light_color` 与 `default_clock`），解决创建世界卡死问题。

## 从源码构建

需要 **Java 21**，并先从 [toNeko-1.21.11](https://github.com/Airliny-Open-source-warehouse/toNeko-1.21.11) 构建出 `toneko-common` / `toneko-fabric` 放入 `libs/` 目录（本仓库已包含对应的 1.21.11 依赖文件）：

```bash
./gradlew :common:remapJar :fabric:remapJar
```

构建产物位于 `fabric/build/libs/JustARod-fabric-1.5.4+1.21.11.jar`。

---

## 开源协议

本项目严格遵循 **GNU General Public License v3.0 (GPL-3.0)** 开源协议，与原项目 [CSneko/justARod](https://github.com/CSneko/justARod) 保持一致。详见 [LICENSE.txt](LICENSE.txt)。
