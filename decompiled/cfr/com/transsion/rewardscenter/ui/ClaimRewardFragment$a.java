/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.os.Bundle;
import com.transsion.rewardscenter.ui.ClaimRewardFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ClaimRewardFragment$a {
    private ClaimRewardFragment$a() {
    }

    public /* synthetic */ ClaimRewardFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ClaimRewardFragment a(String string2) {
        Intrinsics.h(string2, "prizeId");
        ClaimRewardFragment claimRewardFragment = new ClaimRewardFragment();
        Bundle bundle = new Bundle();
        bundle.putString("prize_id", string2);
        claimRewardFragment.setArguments(bundle);
        return claimRewardFragment;
    }
}

