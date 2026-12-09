package com.dolt.doltagen.utils;

import net.minecraft.resources.ResourceLocation;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class DoltStringUtil {
    public static ResourceLocation[] strings(Function<String, ResourceLocation> func, String... strings) {
        return Arrays.stream(strings).map(func).toArray(ResourceLocation[]::new);
    }
}
