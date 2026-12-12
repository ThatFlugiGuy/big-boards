package net.flugi.whiteboards.item;

//import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.flugi.whiteboards.BigBoards;
import net.flugi.whiteboards.component.ModDataComponentTypes;
import net.flugi.whiteboards.item.custom.WhiteboardItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import java.util.function.Function;

public class ModItems {

    public static final Item WHITEBOARD = register("whiteboard", WhiteboardItem::new, new Item.Properties()
            .component(ModDataComponentTypes.WHITEBOARD_TEXT, ""));

    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, BigBoards.id(name));
        T item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }



    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register((itemGroup) -> itemGroup.accept((ModItems.WHITEBOARD)));
    }

}
