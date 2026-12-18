package com.dolt.doltagen.other;

import com.dolt.doltagen.Doltagen;
import com.teamabnormals.blueprint.common.world.storage.tracking.IDataManager;
import com.teamabnormals.blueprint.common.world.storage.tracking.TrackedData;
import com.teamabnormals.blueprint.common.world.storage.tracking.TrackedDataManager;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.entity.player.Player;

public class DoltTrackedData {
    public static final TrackedData<Integer> TICKS_OUTSIDE_LAW = TrackedData.Builder.create(ByteBufCodecs.INT, () -> -1).enablePersistence().build();
    public static final TrackedData<Boolean> INITIAL = TrackedData.Builder.create(ByteBufCodecs.BOOL, () -> false).enablePersistence().build();


    public static void registerTrackedData() {
        TrackedDataManager.INSTANCE.registerData(Doltagen.rl("last_broke_law"), TICKS_OUTSIDE_LAW);
        TrackedDataManager.INSTANCE.registerData(Doltagen.rl("just_joined"), INITIAL);
    }

    public static void incrementTick(Player player) {
        IDataManager data = (IDataManager) player;
        int hi = data.getValue(TICKS_OUTSIDE_LAW);
        data.setValue(TICKS_OUTSIDE_LAW, hi + 1);
    }

    public static void markWarned(Player player) {
        IDataManager data = (IDataManager) player;
        data.setValue(INITIAL, true);
    }

    public static void resetTick(Player player) {
        IDataManager data = (IDataManager) player;
        data.setValue(TICKS_OUTSIDE_LAW, -1);
    }
}
