/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.content.Intent;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.rewardscenter.R$id;
import com.transsion.rewardscenter.ui.ClaimRewardActivity$a;
import com.transsion.rewardscenter.ui.ClaimRewardActivity$b;
import com.transsion.rewardscenter.ui.ClaimRewardFragment;
import kotlin.jvm.internal.Intrinsics;
import vp.a;

public final class ClaimRewardActivity
extends BaseNewActivity {
    public static final ClaimRewardActivity$a i;
    public static final int j;

    static {
        ClaimRewardActivity$a claimRewardActivity$a;
        i = claimRewardActivity$a = new ClaimRewardActivity$a(null);
        j = BaseNewActivity.h;
    }

    public a F0() {
        a a9 = a.c(this.getLayoutInflater());
        Intrinsics.g(a9, "inflate(...)");
        return a9;
    }

    public final void G0() {
        this.setResult(-1);
        this.finish();
    }

    public String i0() {
        return "";
    }

    public void n0() {
    }

    public void o0() {
        Object object = this.getIntent();
        Object object2 = "prize_id";
        if ((object = ((Intent)object).getStringExtra((String)object2)) == null) {
            object = "";
        }
        object2 = this.getSupportFragmentManager();
        Intrinsics.g(object2, "getSupportFragmentManager(...)");
        object2 = ((FragmentManager)object2).p();
        Intrinsics.g(object2, "beginTransaction()");
        int n8 = R$id.fl_content;
        object = ClaimRewardFragment.h.a((String)object);
        ((w)object2).t(n8, (Fragment)object, "ClaimRewardFragment");
        ((w)object2).j();
    }

    public void p0() {
        OnBackPressedDispatcher onBackPressedDispatcher = this.getOnBackPressedDispatcher();
        ClaimRewardActivity$b claimRewardActivity$b = new ClaimRewardActivity$b(this);
        onBackPressedDispatcher.i(this, claimRewardActivity$b);
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}

