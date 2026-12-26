package bott.crystals.mixin;

import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MultiPlayerGameMode.class)
public class CrystalAttackMixin {
    // TAIL: the normal attack packet has already been sent to the server.
    @Inject(method = "attack", at = @At("TAIL"))
    private void bott$removeCrystal(Player player, Entity target, CallbackInfo ci) {
        if (!(target instanceof EndCrystal) || player.isSpectator()) return;
        // With Weakness a hit may do no damage, so wait for the server instead.
        if (player.hasEffect(MobEffects.WEAKNESS)) return;
        target.discard();
    }
}
