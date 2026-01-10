package net.tree.scribesandscribbles.Item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.tree.scribesandscribbles.ScribesAndScribbles;
import net.tree.scribesandscribbles.block.ModBlocks;

public class ModItemGroups {

    public static final ItemGroup GUNKONITE_ITEMS_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(ScribesAndScribbles.MOD_ID, "gunkonite_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.GUNKONITE))
                    .displayName(Text.translatable("itemgroup.scribesandscribbles.gunkonite_items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.GUNKONITE);
                        entries.add(ModBlocks.GUNKONITE_BLOCK);
                    })

                    .build());
//can copypaste above
    public static void registerItemGroups() {
        ScribesAndScribbles.LOGGER.info("Registering Item Groups for "+ ScribesAndScribbles.MOD_ID);
    }

}
