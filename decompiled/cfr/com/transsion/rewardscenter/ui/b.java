/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import com.transsion.rewardscenter.ui.ClaimRewardFragment;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

public final class b
implements Function1 {
    public final /* synthetic */ ClaimRewardFragment a;

    public /* synthetic */ b(ClaimRewardFragment claimRewardFragment) {
        this.a = claimRewardFragment;
    }

    public final Object invoke(Object object) {
        ClaimRewardFragment claimRewardFragment = this.a;
        object = (Pair)object;
        return ClaimRewardFragment.z0(claimRewardFragment, (Pair)object);
    }
}

