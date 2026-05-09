package bee.anchor.mixin;

import bee.anchor.cca.AnchorComponent;
import bee.anchor.registry.AnchorEntityComponents;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stat;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.monster.piglin.PiglinAi;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChestBlock.class)
public abstract class ExampleMixin {
	@Shadow
	protected abstract @Nullable MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos);

	@Shadow
	protected abstract Stat<Identifier> getOpenChestStat();

	@Inject(at = @At("HEAD"), method = "useWithoutItem", cancellable = true)
	private void init(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult, CallbackInfoReturnable<InteractionResult> cir) {
		AnchorComponent component = AnchorEntityComponents.ANCHOR.get(player);

		if (!component.isAnchor(player)) {
			level = component.getAnchor().level();
			if (level instanceof ServerLevel serverLevel) {
				MenuProvider menuProvider = this.getMenuProvider(state, level, pos);
				if (menuProvider != null) {
					player.openMenu(menuProvider);
					player.awardStat(this.getOpenChestStat());
					PiglinAi.angerNearbyPiglins(serverLevel, player, true);
				}
			}
			cir.setReturnValue(InteractionResult.SUCCESS);
		}

	}
}