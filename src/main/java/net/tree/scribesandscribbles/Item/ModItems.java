package net.tree.scribesandscribbles.Item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.tree.scribesandscribbles.ScribesAndScribbles;

public class ModItems {

    public static final Item GUNKONITE = registerItem("gunkonite", new Item(new Item.Settings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(ScribesAndScribbles.MOD_ID, name), item);
    }

    public static void registerModItems() {
        ScribesAndScribbles.LOGGER.info("Registering Mod Items for" + ScribesAndScribbles.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(GUNKONITE);
        });
    }

}
