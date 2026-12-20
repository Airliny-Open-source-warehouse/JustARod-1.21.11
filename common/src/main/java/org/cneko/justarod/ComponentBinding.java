package org.cneko.justarod;

import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 26.1.2 兼容性修复：
 * 配方解析要求结果物品的默认组件已绑定（Item.CODEC_WITH_BOUND_COMPONENTS →
 * Holder.areComponentsBound()）。组件绑定 pass（DATA_COMPONENT_INITIALIZERS.build(lookup).apply()）
 * 只为“存在于 lookup 中的物品”创建绑定；在 Forgified Fabric API 的环境下，
 * 服务器资源加载使用的 lookup 不含模组物品，导致所有以模组物品为结果的配方
 * 在解析时报 "Item xxx does not have components yet" 而被拒载。
 *
 * 修复：直接基于活注册表（BuiltInRegistries.REGISTRY，含模组物品）构建 RegistryAccess
 * 并执行绑定。PendingComponents.apply() 只是 holder.bindComponents(map)，幂等可重复执行。
 */
public final class ComponentBinding {
    private static final Logger LOGGER = LoggerFactory.getLogger("JustARodComponentBinding");

    private ComponentBinding() {
    }

    /**
     * 组件绑定 + 一次资源重载，必须在数据包（含 #minecraft:damage_type/is_fire 等标签）
     * 加载完成之后执行。
     *
     * <p>如果在 mod 初始化阶段（Fabric 的 ModInitializer、NeoForge 的 FMLCommonSetupEvent）
     * 调用 {@link #bindAll()}，标签尚未加载，Item.Properties.fireResistant() 解析标签时会抛
     * {@code IllegalStateException: Missing tag TagKey[minecraft:damage_type / minecraft:is_fire]}，
     * 导致整批绑定中止并留下 element == null 的半成品条目；客户端随后联机时会在
     * DataComponentInitializers$BakedEntry.apply 抛 NPE 直接崩溃。</p>
     */
    public static void bindAndReload(net.minecraft.server.MinecraftServer server) {
        // 1.21.11: item components are bound during registration; no reload workaround needed.
    }

    public static void bindAll() {
        // 1.21.11: no-op
    }

    public static void reloadRecipesAfterStart(net.minecraft.server.MinecraftServer server) {
        // 1.21.11: no-op
    }

    private static boolean checkBound(String id) {
        return true;
    }
}
