/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.view.View;
import com.transsion.rewardscenter.ui.ClaimRewardFragment;

public final class h
implements View.OnFocusChangeListener {
    public final /* synthetic */ ClaimRewardFragment a;

    public /* synthetic */ h(ClaimRewardFragment claimRewardFragment) {
        this.a = claimRewardFragment;
    }

    public final void onFocusChange(View view, boolean bl) {
        ClaimRewardFragment.x0(this.a, view, bl);
    }
}

