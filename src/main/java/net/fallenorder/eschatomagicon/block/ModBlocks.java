package net.fallenorder.eschatomagicon.block;

import net.fallenorder.eschatomagicon.Eschatomagicon;
import net.fallenorder.eschatomagicon.block.custom.AomaruBushBlock;
import net.fallenorder.eschatomagicon.block.tutorial.SoundBlock;
import net.fallenorder.eschatomagicon.item.ModItems;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks
{
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Eschatomagicon.MODID);

    public static final RegistryObject<Block> AKANITE_ORE = registerBlock("akanite_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops(), UniformInt.of(3, 6)));

    public static final RegistryObject<Block> DEEPSLATE_AKANITE_ORE = registerBlock("deepslate_akanite_ore",
            () -> new DropExperienceBlock(BlockBehaviour.Properties.of().strength(3f).requiresCorrectToolForDrops(), UniformInt.of(4, 7)));

    public static final RegistryObject<Block> AKATINE_BLOCK = registerBlock("akanite_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(2f).requiresCorrectToolForDrops()));

    public static final RegistryObject<Block> SOUND_BLOCK = registerBlock("sound_block",
            () -> new SoundBlock(BlockBehaviour.Properties.of().strength(2.5f)));

    public static final RegistryObject<Block> AOMARU_BUSH = registerBlock("aomaru_bush",
            () -> new AomaruBushBlock(BlockBehaviour.Properties.copy(Blocks.GRASS).noOcclusion().offsetType(BlockBehaviour.OffsetType.XZ)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block)
    {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block)
    {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus)
    {
        BLOCKS.register(eventBus);
    }
}
