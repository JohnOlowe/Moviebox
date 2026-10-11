/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenterapi.User;
import kotlin.jvm.functions.Function1;

public final class a0
implements Function1 {
    public final /* synthetic */ RewardsCenterFragment a;

    public /* synthetic */ a0(RewardsCenterFragment rewardsCenterFragment) {
        this.a = rewardsCenterFragment;
    }

    public final Object invoke(Object object) {
        RewardsCenterFragment rewardsCenterFragment = this.a;
        object = (User)object;
        return RewardsCenterFragment.K0(rewardsCenterFragment, (User)object);
    }
}

