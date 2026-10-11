/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import st.j;

public final class ShortTvDetailListFragment$downloadListener$1
implements j {
    final /* synthetic */ ShortTvDetailListFragment a;

    ShortTvDetailListFragment$downloadListener$1(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.a = shortTvDetailListFragment;
    }

    public void a(String string2, int n8) {
        Object object = ShortTvDetailListFragment.s0(this.a);
        n8 = Intrinsics.c(string2, object) ? 1 : 0;
        if (n8 == 0) {
            return;
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this.a);
        object = this.a;
        ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1 shortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1 = new ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1((ShortTvDetailListFragment)object, string2, null);
        i.d(lifecycleCoroutineScope, null, null, shortTvDetailListFragment$downloadListener$1$onDownloadSuccess$1, 3, null);
    }
}

