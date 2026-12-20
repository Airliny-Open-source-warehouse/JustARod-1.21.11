package org.cneko.justarod.client.renderer.armor;

import software.bernie.geckolib.model.DefaultedItemGeoModel;
import software.bernie.geckolib.renderer.GeoArmorRenderer;
import software.bernie.geckolib.renderer.base.GeoRenderState;
import software.bernie.geckolib.renderer.base.RenderPassInfo;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import org.cneko.justarod.item.armor.RodArmorItem;
import org.cneko.toneko.common.mod.misc.ToNekoEnchantments;
import org.cneko.toneko.common.mod.util.EnchantmentUtil;

import static org.cneko.justarod.Justarod.MODID;

public class RodArmorRenderer<T extends RodArmorItem<T>> extends GeoArmorRenderer<T, RodArmorRenderer.RodArmorGeoState> {
    public static class RodArmorGeoState extends HumanoidRenderState implements GeoRenderState {
        private final java.util.Map<software.bernie.geckolib.constant.dataticket.DataTicket<?>, Object> geckolibData = new it.unimi.dsi.fastutil.objects.Reference2ObjectOpenHashMap<>();
        @Override public java.util.Map<software.bernie.geckolib.constant.dataticket.DataTicket<?>, Object> getDataMap() { return geckolibData; }
    }
    /** 当前渲染的物品堆（capture 阶段写入渲染状态） */
    public static final software.bernie.geckolib.constant.dataticket.DataTicket<ItemStack> ITEM_STACK =
            software.bernie.geckolib.constant.dataticket.DataTicket.create("justarod:armor_item_stack", ItemStack.class);
    /** 当前穿戴者实体（capture 阶段写入渲染状态） */
    public static final software.bernie.geckolib.constant.dataticket.DataTicket<Entity> WEARER_ENTITY =
            software.bernie.geckolib.constant.dataticket.DataTicket.create("justarod:armor_wearer", Entity.class);

    public RodArmorRenderer(String id) {
        super(new DefaultedItemGeoModel<>(Identifier.fromNamespaceAndPath(MODID, "armor/" + id)));
    }

    @Override
    public RodArmorGeoState createRenderState(T item,
            software.bernie.geckolib.renderer.GeoArmorRenderer.RenderData data) {
        return new RodArmorGeoState();
    }

    @Override
    public void captureDefaultRenderState(T item, software.bernie.geckolib.renderer.GeoArmorRenderer.RenderData data,
                                          RodArmorGeoState state, float partialTick) {
        super.captureDefaultRenderState(item, data, state, partialTick);
        state.addGeckolibData(ITEM_STACK, data.itemStack());
        state.addGeckolibData(WEARER_ENTITY, data.entity());
    }

    @Override
    public boolean firePreRenderEvent(RenderPassInfo<RodArmorGeoState> info, SubmitNodeCollector collector) {
        boolean proceed = super.firePreRenderEvent(info, collector);
        if (proceed) {
            PoseStack poseStack = info.poseStack();
            ItemStack stack = info.renderState().getOrDefaultGeckolibData(ITEM_STACK, ItemStack.EMPTY);

            // 如果有反转附魔：旋转180度并位移
            if (!stack.isEmpty() && EnchantmentUtil.hasEnchantment(ToNekoEnchantments.REVERSION.identifier(), stack)) {
                poseStack.mulPose(Axis.XN.rotationDegrees(180.0F));
                poseStack.translate(0.0, -1.5, -0.0625);
            }
        }
        return proceed;
    }
}
