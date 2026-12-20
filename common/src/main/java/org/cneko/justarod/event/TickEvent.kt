package org.cneko.justarod.event

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents
import org.cneko.justarod.api.ImpactModel

class TickEvent {
    companion object{
        fun init() {
            ServerTickEvents.START_WORLD_TICK.register(ServerTickEvents.StartWorldTick { world ->
                if (world.dimension() == org.cneko.justarod.body.BodyWorld.DIMENSION && !org.cneko.justarod.config.JRConfig.isInsideBodyEnabled()) return@StartWorldTick
                for (player in world.players()) {
                    if (ImpactModel.isEnable(player)){
                        ImpactModel.tick(player)
                    }
                }
            })

            ServerTickEvents.END_WORLD_TICK.register(ServerTickEvents.EndWorldTick { world ->
                if (world.dimension() == org.cneko.justarod.body.BodyWorld.DIMENSION && !org.cneko.justarod.config.JRConfig.isInsideBodyEnabled()) return@EndWorldTick
                YuriKissManager.onWorldTick(world)
            })


        }
    }
}
