/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenterapi.Rule;
import kotlin.jvm.functions.Function1;

public final class d0
implements Function1 {
    public final /* synthetic */ RewardsCenterFragment a;

    public /* synthetic */ d0(RewardsCenterFragment rewardsCenterFragment) {
        this.a = rewardsCenterFragment;
    }

    public final Object invoke(Object object) {
        RewardsCenterFragment rewardsCenterFragment = this.a;
        object = (Rule)object;
        return RewardsCenterFragment.C0(rewardsCenterFragment, (Rule)object);
    }
}

