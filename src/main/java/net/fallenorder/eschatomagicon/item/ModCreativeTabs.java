package net.fallenorder.eschatomagicon.item;

import net.fallenorder.eschatomagicon.Eschatomagicon;
import net.fallenorder.eschatomagicon.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs
{
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Eschatomagicon.MODID);

    public static final RegistryObject<CreativeModeTab> ESCHATOMAGICON = CREATIVE_MODE_TABS.register("eschatomagicon",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.AETHER.get()))
                    .title(Component.translatable("creativetab.eschatomagicon_tab"))
                    .displayItems((pParameters, pOutput) ->
                    {
                        pOutput.accept(ModItems.AETHER.get());
                        pOutput.accept(ModItems.SOLID_AETHER.get());
                        pOutput.accept(ModItems.AETHER_INGOT.get());
                        pOutput.accept(ModItems.AETHER_WASTE_INGOT.get());

                        pOutput.accept(ModItems.AKANID_INGOT.get());
                        pOutput.accept(ModItems.AONITE_INGOT.get());

                        pOutput.accept(ModItems.AKANITE_INGOT.get());
                        pOutput.accept(ModItems.AKANITE_NUGGET.get());
                        pOutput.accept(ModItems.RAW_AKANITE.get());
                        pOutput.accept(ModBlocks.AKATINE_BLOCK.get());

                        pOutput.accept(ModBlocks.AKANITE_ORE.get());
                        pOutput.accept(ModBlocks.DEEPSLATE_AKANITE_ORE.get());

                        pOutput.accept(ModItems.AOMARU.get());
                        pOutput.accept(ModBlocks.AOMARU_BUSH.get());

                        pOutput.accept(ModItems.ORE_DETECTOR.get());
                        pOutput.accept(ModBlocks.SOUND_BLOCK.get());
                    })
                    .build());

    public static void register(IEventBus eventBus)
    {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
