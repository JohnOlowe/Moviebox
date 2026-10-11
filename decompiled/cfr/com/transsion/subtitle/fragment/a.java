/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.subtitle.fragment.AudioSelectListFragment;
import p6.d;

public final class a
implements d {
    public final /* synthetic */ AudioSelectListFragment a;
    public final /* synthetic */ com.transsion.subtitle.adapter.a b;

    public /* synthetic */ a(AudioSelectListFragment audioSelectListFragment, com.transsion.subtitle.adapter.a a9) {
        this.a = audioSelectListFragment;
        this.b = a9;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        AudioSelectListFragment audioSelectListFragment = this.a;
        com.transsion.subtitle.adapter.a a9 = this.b;
        AudioSelectListFragment.f0(audioSelectListFragment, a9, baseQuickAdapter, view, n8);
    }
}

