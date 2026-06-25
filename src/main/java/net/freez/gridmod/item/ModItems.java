package net.freez.gridmod.item;

import net.freez.gridmod.GridMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(GridMod.MOD_ID);
    public static final DeferredItem<Item> BIT = ITEMS.register("bit",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> BYTE = ITEMS.register("byte",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}
