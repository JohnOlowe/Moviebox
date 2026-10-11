/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$r;
import com.transsion.usercenter.me.MeFragment;
import kotlin.jvm.internal.Intrinsics;

public final class MeFragment$b
extends RecyclerView$r {
    final /* synthetic */ MeFragment a;

    MeFragment$b(MeFragment meFragment) {
        this.a = meFragment;
    }

    public void onScrolled(RecyclerView object, int n8, int n9) {
        String string2 = "recyclerView";
        Intrinsics.h(object, string2);
        super.onScrolled((RecyclerView)object, n8, n9);
        if (n9 != 0) {
            MeFragment.v0(this.a);
            object = this.a;
            MeFragment.u0((MeFragment)object);
        }
    }
}

