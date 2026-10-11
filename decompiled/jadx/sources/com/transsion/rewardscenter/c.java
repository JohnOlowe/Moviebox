package com.transsion.rewardscenter;

import com.transsion.rewardscenterapi.IRewardsCenterApi;

/* compiled from: source */
public abstract class c {
    public static final IRewardsCenterApi a() {
        return new RewardsCenterProvider();
    }
}
