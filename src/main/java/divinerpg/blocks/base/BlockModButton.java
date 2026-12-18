package divinerpg.blocks.base;

import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import static net.minecraft.world.level.block.state.properties.BlockSetType.STONE;

public class BlockModButton extends ButtonBlock {
    // Wooden
    public BlockModButton(BlockSetType type) {super(type, 30, Properties.ofFullCopy(Blocks.OAK_BUTTON));}
    // Stone
    public BlockModButton() {super(STONE, 20, Properties.ofFullCopy(Blocks.STONE_BUTTON));}
    // Custom
    public BlockModButton(BlockSetType type, int ticksToStayPressed) {super(type, ticksToStayPressed, Properties.ofFullCopy(Blocks.STONE_BUTTON));}
}