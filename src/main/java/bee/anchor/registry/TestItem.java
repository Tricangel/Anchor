package bee.anchor.registry;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class TestItem extends Item {
    public TestItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel) {
            level.getServer().getPlayerList().getPlayers().forEach(player1 -> {
                AnchorEntityComponents.ANCHOR.get(player1).setAnchor(player);
                player1.sendSystemMessage(Component.literal(String.valueOf(AnchorEntityComponents.ANCHOR.get(player1).isAnchor(player1))));
            });
        }

        return super.use(level, player, hand);
    }
}
