package net.flugi.whiteboards.component;

import com.mojang.serialization.Codec;
import net.flugi.whiteboards.BigBoards;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import java.util.function.UnaryOperator;

public class ModDataComponentTypes {

    public static final DataComponentType<String> WHITEBOARD_TEXT = register("whiteboard_text", builder -> builder.persistent(Codec.STRING));


    private  static  <T>DataComponentType<T> register(String name, UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, Identifier.fromNamespaceAndPath(BigBoards.MOD_ID, name),
                builderOperator.apply(DataComponentType.builder()).build());
    }

    public static void registerDataComponentTypes() {
        BigBoards.LOGGER.info("Writing stuff on the boards");
    }

}
