package org.cneko.justarod.packet;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public class JRPackets {
    public static void init(){
        PayloadTypeRegistry.playS2C().register(DisassemblyViewPayload.ID, DisassemblyViewPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(DisassemblyActionPayload.ID, DisassemblyActionPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(DisassemblyStatePayload.ID, DisassemblyStatePayload.CODEC);
        PayloadTypeRegistry.playC2S().register(PetActionPayload.ID, PetActionPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(PetMenuPayload.ID, PetMenuPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(PetStatePayload.ID, PetStatePayload.CODEC);
        PayloadTypeRegistry.playS2C().register(EmpathyReactionPayload.ID, EmpathyReactionPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(EndRodGunShotPayload.ID, EndRodGunShotPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(FrictionPayload.ID, FrictionPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(FullHeatPayload.ID, FullHeatPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(JRSyncPayload.ID, JRSyncPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(MatePayload.ID, MatePayload.CODEC);
        PayloadTypeRegistry.playC2S().register(PassiveMatingPayload.ID, PassiveMatingPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(RavennPassiveMatingPayload.ID,RavennPassiveMatingPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(BDSMPayload.ID, BDSMPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(MedicalPayload.ID, MedicalPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(XRayScanScreenPayload.ID, XRayScanScreenPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(InjectableFluidPayload.ID, InjectableFluidPayload.CODEC);
        // ===== 驯服史莱姆 =====
        PayloadTypeRegistry.playC2S().register(SlimeContainerActionPayload.ID, SlimeContainerActionPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(BodyTravelPayload.ID, BodyTravelPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(SlimeEntityListPayload.ID, SlimeEntityListPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(SlimeMenuContextPayload.ID, SlimeMenuContextPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(SlimeContentsPayload.ID, SlimeContentsPayload.CODEC);
        // 手动「吞噬」技能状态（冷却 / 附近可吞目标数 / 放大动画进度）
        PayloadTypeRegistry.playS2C().register(SlimeDevourStatePayload.ID, SlimeDevourStatePayload.CODEC);
        PayloadTypeRegistry.playS2C().register(SlimeCaptivityStatePayload.ID, SlimeCaptivityStatePayload.CODEC);
        PayloadTypeRegistry.playS2C().register(SlimeFloatingPositionsPayload.ID, SlimeFloatingPositionsPayload.CODEC);
        // ===== 蛔虫感染 & 粉白蛔虫娘 =====
        PayloadTypeRegistry.playS2C().register(AscarisVisualEventPayload.ID, AscarisVisualEventPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(AscarisActionPayload.ID, AscarisActionPayload.CODEC);
        // ===== 蛆娘第一人称感官入侵与贴贴管理 =====
        PayloadTypeRegistry.playS2C().register(MaggotVisualEventPayload.ID, MaggotVisualEventPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(MaggotActionPayload.ID, MaggotActionPayload.CODEC);
    }
}
