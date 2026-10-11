/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter;

import com.transsion.rewardscenter.RewardsCenterProvider;
import com.transsion.rewardscenterapi.IRewardsCenterApi;

public abstract class c {
    public static final IRewardsCenterApi a() {
        RewardsCenterProvider rewardsCenterProvider = new RewardsCenterProvider();
        return rewardsCenterProvider;
    }
}

