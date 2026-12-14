package com.dolt.doltagen.utils;

import com.mojang.datafixers.util.Pair;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;

public record Zip<K, V>(ArrayList<Pair<K, V>> secretList) {
    public void forEach(BiConsumer<? super K, ? super V> consumer) {
        for (Pair<K, V> pair : secretList) {
            consumer.accept(pair.getFirst(), pair.getSecond());
        }
    }

    public static <K, V> Zip<K, V> of(K k1, V v1) {
        return new Zip<>(newArrayList(Pair.of(k1, v1)));
    }

    public static <K, V> Zip<K, V> of(K k1, V v1, K k2, V v2) {
        return new Zip<>(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2)));
    }

    public static <K, V> Zip<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3) {
        return new Zip<>(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3)));
    }

    public static <K, V> Zip<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        return new Zip<>(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3), Pair.of(k4, v4)));
    }

    public static <K, V> Zip<K, V> of(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        return new Zip<>(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3), Pair.of(k4, v4), Pair.of(k5, v5)));
    }

    public static <K, V> Zip<K, V> zip(Iterable<K> kCol, V... v) {
        ArrayList<Pair<K, V>> list = newArrayList();
        Iterator<V> vIter = Arrays.stream(v).iterator();
        Iterator<K> kIter = kCol.iterator();
        while (vIter.hasNext()) {
            if (!kIter.hasNext()) {
                throw new IllegalArgumentException("Argument mismatch, more things in vList than in kList");
            } list.add(Pair.of(kIter.next(), vIter.next()));
        }
        if (kIter.hasNext()){
            throw new IllegalArgumentException("Argument mismatch, more things in kList than in vList");
        }
        return new Zip<>(list);
    }

    public Zip<K, V> more(K k1, V v1) {
        this.secretList.addAll(newArrayList(Pair.of(k1, v1)));
        return new Zip<>(this.secretList);
    }

    public Zip<K, V> more(K k1, V v1, K k2, V v2) {
        this.secretList.addAll(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2)));
        return new Zip<>(this.secretList);
    }

    public Zip<K, V> more(K k1, V v1, K k2, V v2, K k3, V v3) {
        this.secretList.addAll(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3)));
        return new Zip<>(this.secretList);
    }

    public Zip<K, V> more(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4) {
        this.secretList.addAll(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3), Pair.of(k4, v4)));
        return new Zip<>(this.secretList);
    }

    public Zip<K, V> more(K k1, V v1, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        this.secretList.addAll(newArrayList(Pair.of(k1, v1), Pair.of(k2, v2), Pair.of(k3, v3), Pair.of(k4, v4), Pair.of(k5, v5)));
        return new Zip<>(this.secretList);
    }

    @SafeVarargs
    private static <E> ArrayList<E> newArrayList(E... e) {
        return new ArrayList<>(Arrays.asList(e));
    }
}
