package com.dolt.doltagen.utils;

import com.mojang.datafixers.util.Pair;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.BiConsumer;

public record Zipper<K, V>(ArrayList<Pair<K, V>> secretList) {
    public void forEach(BiConsumer<? super K, ? super V> consumer) {
        for (Pair<K, V> pair : secretList) {
            consumer.accept(pair.getFirst(), pair.getSecond());
        }
    }

    public static <K, V> Zipper<K, V> zip(K k1, V v1) {
        return new Zipper<>(newArrayList(Pair.of(k1, v1)));
    }

    public static <K, V> Zipper<K, V> zip(K k1, V v1, K k2, V v2) {
        return new Zipper<>(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2)));
    }

    public static <K, V> Zipper<K, V> zip(K k1, V v1, K k2, V v2, K k3, V v3) {
        return new Zipper<>(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3)));
    }

    public static <K, V> Zipper<K, V> zip(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        return new Zipper<>(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3), Pair.of(k4, v4)));
    }

    public static <K, V> Zipper<K, V> zip(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return new Zipper<>(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3), Pair.of(k4, v4), Pair.of(k5, v5)));
    }

    public Zipper<K, V> more(K k1, V v1) {
        this.secretList.addAll(newArrayList(Pair.of(k1, v1)));
        return new Zipper<>(this.secretList);
    }

    public Zipper<K, V> more(K k1, V v1, K k2, V v2) {
        this.secretList.addAll(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2)));
        return new Zipper<>(this.secretList);
    }

    public Zipper<K, V> more(K k1, V v1, K k2, V v2, K k3, V v3) {
        this.secretList.addAll(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3)));
        return new Zipper<>(this.secretList);
    }

    public Zipper<K, V> more(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        this.secretList.addAll(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3), Pair.of(k4, v4)));
        return new Zipper<>(this.secretList);
    }

    public Zipper<K, V> more(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        this.secretList.addAll(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3), Pair.of(k4, v4), Pair.of(k5, v5)));
        return new Zipper<>(this.secretList);
    }

    @SafeVarargs
    public static <E> ArrayList<E> newArrayList(E... e) {
        return new ArrayList<>(Arrays.asList(e));
    }
}
