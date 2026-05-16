package com.robertx22.library_of_exile.recipe;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.robertx22.library_of_exile.main.ExileLog;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.recipes.RecipeBuilder;
import net.neoforged.fml.loading.FMLPaths;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Supplier;

public class RecipeGenerator {

    // the id is really just used to make sure this list isnt infinitely added upon with game reloads or something
    static HashMap<String, List<Supplier<RecipeBuilder>>> map = new HashMap<>();

    static HashMap<String, List<Supplier<ConditionalRecipeData>>> forgeConditional = new HashMap<>();


    public static void addConditional(String modid, Supplier<ConditionalRecipeData> sup) {
        if (!forgeConditional.containsKey(modid)) {
            forgeConditional.put(modid, new ArrayList<>());
        }
        forgeConditional.get(modid).add(sup);
    }


    public static void addRecipe(String modid, Supplier<RecipeBuilder> sup) {
        if (!map.containsKey(modid)) {
            map.put(modid, new ArrayList<>());
        }
        map.get(modid).add(sup);
    }

    public static final Gson GSON = (new GsonBuilder()).setPrettyPrinting().create();

    public RecipeGenerator() {


    }

    protected static Path getBasePath() {
        return FMLPaths.GAMEDIR.get();
    }

    protected static Path movePath(Path target) {
        String movedpath = target.toString();
        movedpath = movedpath.replace("run", "src/generated/resources");
        return Paths.get(movedpath);
    }

    private static Path resolve(Path path, String modid, String id) {
        return path.resolve("data/" + modid + "/recipes/" + id + ".json");
    }


    public static void generateAll(CachedOutput cache, String modid) {
    }

}
