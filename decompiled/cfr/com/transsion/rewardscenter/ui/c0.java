/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import com.transsion.rewardscenter.ui.RewardsCenterFragment;
import com.transsion.rewardscenterapi.Task;
import kotlin.jvm.functions.Function1;

public final class c0
implements Function1 {
    public final /* synthetic */ RewardsCenterFragment a;

    public /* synthetic */ c0(RewardsCenterFragment rewardsCenterFragment) {
        this.a = rewardsCenterFragment;
    }

    public final Object invoke(Object object) {
        RewardsCenterFragment rewardsCenterFragment = this.a;
        object = (Task)object;
        return RewardsCenterFragment.A0(rewardsCenterFragment, (Task)object);
    }
}

