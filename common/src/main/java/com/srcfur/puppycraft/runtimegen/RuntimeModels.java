package com.srcfur.puppycraft.runtimegen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.resources.Identifier;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class RuntimeModels {
    private static final Map<Identifier, Supplier<JsonObject>> ITEMS =
            Collections.synchronizedMap(new LinkedHashMap<>());
    private static final Map<Identifier, Supplier<JsonObject>> MODELS =
            Collections.synchronizedMap(new LinkedHashMap<>());

    public static void item(Identifier id, Supplier<JsonObject> json) {
        ITEMS.put(id, json);
    }

    public static void model(Identifier id, Supplier<JsonObject> json) {
        MODELS.put(id, json);
    }

    /** Flat sprite item. Layers are texture ids such as "mymod:item/ruby". */
    public static void generated(Identifier item, String... layers) {
        flat(item, "minecraft:item/generated", layers);
    }

    /** Tool/sword style. */
    public static void handheld(Identifier item, String... layers) {
        flat(item, "minecraft:item/handheld", layers);
    }

    private static void flat(Identifier item, String parent, String[] layers) {
        Identifier modelId = Identifier.fromNamespaceAndPath(item.getNamespace(), "item/" + item.getPath());

        model(modelId, () -> {
            JsonObject textures = new JsonObject();
            for (int i = 0; i < layers.length; i++) {
                textures.addProperty("layer" + i, layers[i]);
            }
            JsonObject json = new JsonObject();
            json.addProperty("parent", parent);
            json.add("textures", textures);
            return json;
        });

        item(item, () -> {
            JsonObject model = new JsonObject();
            model.addProperty("type", "minecraft:model");
            model.addProperty("model", modelId.toString());
            model.add("tints", new JsonArray());
            JsonObject json = new JsonObject();
            json.add("model", model);
            return json;
        });
    }

    public static Map<Identifier, Supplier<JsonObject>> items() {
        synchronized (ITEMS) {
            return new LinkedHashMap<>(ITEMS);
        }
    }

    public static Map<Identifier, Supplier<JsonObject>> models() {
        synchronized (MODELS) {
            return new LinkedHashMap<>(MODELS);
        }
    }

    private RuntimeModels() {}
}
