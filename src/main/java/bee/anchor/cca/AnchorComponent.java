package bee.anchor.cca;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.ladysnake.cca.api.v8.component.CardinalComponent;

public class AnchorComponent implements CardinalComponent {
    private Player anchor;

    public AnchorComponent(Player anchor) {
        this.anchor = anchor;
    }

    public boolean isAnchor(Player player) {
        return this.anchor.equals(player);
    }

    public Player getAnchor() {
        return anchor;
    }

    public void setAnchor(Player anchor) {
        this.anchor = anchor;
    }

    @Override
    public void readData(ValueInput readView) {
    }

    @Override
    public void writeData(ValueOutput writeView) {

    }
}
