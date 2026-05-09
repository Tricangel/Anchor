package bee.anchor.registry;

import bee.anchor.Anchor;
import bee.anchor.cca.AnchorComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentFactoryRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentInitializer;

public class AnchorEntityComponents implements EntityComponentInitializer {

    public static ComponentKey<AnchorComponent> ANCHOR =
            ComponentRegistry.getOrCreate(Identifier.fromNamespaceAndPath(Anchor.MOD_ID, "anchor"), AnchorComponent.class);

    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry entityComponentFactoryRegistry) {
        entityComponentFactoryRegistry.registerFor(Player.class, ANCHOR, AnchorComponent::new);

    }
}
