/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenterapi.Lottery;
import kotlin.jvm.functions.Function1;

public final class y
implements Function1 {
    public final /* synthetic */ RewardsCenterFragment a;

    public /* synthetic */ y(RewardsCenterFragment rewardsCenterFragment) {
        this.a = rewardsCenterFragment;
    }

    public final Object invoke(Object object) {
        RewardsCenterFragment rewardsCenterFragment = this.a;
        object = (Lottery)object;
        return RewardsCenterFragment.B0(rewardsCenterFragment, (Lottery)object);
    }
}

