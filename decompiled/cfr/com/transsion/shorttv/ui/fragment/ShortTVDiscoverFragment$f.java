/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import android.content.Context;
import androidx.recyclerview.widget.GridLayoutManager$c;
import com.transsion.shorttv.base.widget.SafeRecyclerView;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.adapter.h;
import com.transsion.shorttv.ui.fragment.ShortTVDiscoverFragment;
import kotlin.jvm.internal.Intrinsics;
import xs.a;

public final class ShortTVDiscoverFragment$f
extends GridLayoutManager$c {
    final /* synthetic */ ShortTVDiscoverFragment e;
    final /* synthetic */ SafeRecyclerView f;

    ShortTVDiscoverFragment$f(ShortTVDiscoverFragment shortTVDiscoverFragment, SafeRecyclerView safeRecyclerView) {
        this.e = shortTVDiscoverFragment;
        this.f = safeRecyclerView;
    }

    public int f(int n8) {
        Object object;
        h h9 = this.e.S0();
        if (h9 != null && (object = (a)h9.f0(n8)) != null && (object = ((a)object).b()) != null) {
            object = ((Subject)object).getNonAdDelegate();
        } else {
            n8 = 0;
            object = null;
        }
        int n9 = 1;
        if (object != null) {
            n8 = n9;
        } else {
            n8 = 0;
            object = null;
        }
        Context context = this.f.getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(context, string2);
        boolean bl = ds.a.a(context);
        if (!bl || n8 != 0) {
            n9 = 2;
        }
        return n9;
    }
}

