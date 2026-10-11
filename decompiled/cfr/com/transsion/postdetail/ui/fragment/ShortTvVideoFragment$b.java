/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import androidx.activity.u;
import androidx.fragment.app.FragmentActivity;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment;

public final class ShortTvVideoFragment$b
extends u {
    final /* synthetic */ ShortTvVideoFragment a;

    ShortTvVideoFragment$b(ShortTvVideoFragment shortTvVideoFragment) {
        this.a = shortTvVideoFragment;
        super(true);
    }

    public void handleOnBackPressed() {
        FragmentActivity fragmentActivity = this.a.getActivity();
        if (fragmentActivity != null) {
            fragmentActivity.finish();
        }
    }
}

