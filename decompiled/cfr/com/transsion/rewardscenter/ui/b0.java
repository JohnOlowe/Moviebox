/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenterapi.Redeem;
import kotlin.jvm.functions.Function1;

public final class b0
implements Function1 {
    public final /* synthetic */ RewardsCenterFragment a;

    public /* synthetic */ b0(RewardsCenterFragment rewardsCenterFragment) {
        this.a = rewardsCenterFragment;
    }

    public final Object invoke(Object object) {
        RewardsCenterFragment rewardsCenterFragment = this.a;
        object = (Redeem)object;
        return RewardsCenterFragment.t0(rewardsCenterFragment, (Redeem)object);
    }
}

