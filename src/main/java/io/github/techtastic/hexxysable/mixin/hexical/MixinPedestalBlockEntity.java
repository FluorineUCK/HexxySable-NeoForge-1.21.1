package io.github.techtastic.hexxysable.mixin.hexical;

import io.github.techtastic.hexxysable.sablecompat.SableShipAccess;
import net.minecraft.core.Vec3i;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Keeps Hexical's pedestal display entity in the Sable plot after addFreshEntity may kick it out. */
@Pseudo
@Mixin(targets = "miyucomics.hexical.feature.pedestal.PedestalBlockEntity", remap = false)
public abstract class MixinPedestalBlockEntity {
    @Shadow(remap = false)
    public abstract Vec3 getItemPosition();

    @Shadow(remap = false)
    public abstract Vec3i getNormalVector();

    @Inject(method = "renewPermanence(Lnet/minecraft/world/entity/item/ItemEntity;)V", at = @At("TAIL"), remap = false)
    private void hexxysable$restoreAfterRenew(ItemEntity entity, CallbackInfo ci) {
        // The extension receiver is authoritative: on spawn, Hexical assigns
        // heldEntity only after calling renewPermanence on the new entity.
        hexxysable$restorePlotPosition(entity);
    }

    private void hexxysable$restorePlotPosition(ItemEntity entity) {
        BlockEntity self = (BlockEntity) (Object) this;
        if (!(self.getLevel() instanceof ServerLevel level) || entity == null) {
            return;
        }
        if (SableShipAccess.INSTANCE.containing(level, self.getBlockPos()) == null) {
            return;
        }

        Vec3 displayPosition = getItemPosition();
        Vec3 entityPosition = displayPosition.subtract(Vec3.atLowerCornerOf(getNormalVector()).scale(0.1));
        entity.setPos(entityPosition);
        entity.setBoundingBox(new AABB(displayPosition, displayPosition).inflate(0.25));
    }
}
