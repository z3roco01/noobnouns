package z3roco01.noobnouns.mixin;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.ContainerUser;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.scores.PlayerTeam;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import z3roco01.noobnouns.Noobnouns;
import z3roco01.noobnouns.nouns.NounStore;
import z3roco01.noobnouns.nouns.ServerNounStore;
import z3roco01.noobnouns.util.StringUtil;

@Mixin(Player.class)
public abstract class PlayerEntityMixin extends Avatar implements ContainerUser {
    @Shadow
    protected abstract MutableComponent decorateDisplayNameComponent(MutableComponent nameComponent);

    protected PlayerEntityMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @Inject(method = "getName", at = @At("RETURN"), cancellable = true)
    private void getName(CallbackInfoReturnable<Component> cir) {
        if(level().isClientSide())
            return;
        String formattedName = Noobnouns.nounStore.applyFormat(NounStore.FormatType.FORMAT, (ServerPlayer)(Object)this);

        cir.setReturnValue(Component.literal(formattedName));
    }

    @Inject(method = "getPlainTextName", at = @At("RETURN"), cancellable = true)
    private void getPlainTextName(CallbackInfoReturnable<String> cir) {
        if(level().isClientSide())
            return;
        String formattedName = Noobnouns.nounStore.applyFormat(NounStore.FormatType.FORMAT, (ServerPlayer) (Object)this);

        formattedName = StringUtil.sterilise(formattedName);

        cir.setReturnValue(formattedName);
        cir.cancel();
    }

    @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
    private void getDisplayName(CallbackInfoReturnable<Component> cir) {
        if(level().isClientSide())
            return;
        String formattedName = Noobnouns.nounStore.applyFormat(NounStore.FormatType.FORMAT, (ServerPlayer) (Object)this);

        cir.setReturnValue(decorateDisplayNameComponent(PlayerTeam.formatNameForTeam(getTeam(), Component.literal(formattedName))));
        cir.cancel();
    }
}
