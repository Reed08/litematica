package fi.dy.masa.litematica.mixin.entity;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import fi.dy.masa.litematica.util.invoker.IEntityInvoker;
import net.minecraft.world.entity.Entity;

@Mixin(Entity.class)
public abstract class MixinEntity implements IEntityInvoker
{
    // 26.4: Entity.wasTouchingWater was replaced by EntityFluidInteraction trackers; the toggle is disabled.

    public MixinEntity()
    {
        super();
    }

    @Override
    public void litematica$toggleTouchingWater(boolean toggle)
    {
    }
}
