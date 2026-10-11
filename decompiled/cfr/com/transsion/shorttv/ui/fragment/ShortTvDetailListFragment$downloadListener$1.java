/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1;
import js.e;
import js.k;
import js.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import qs.m;

public final class ShortTvDetailListFragment$downloadListener$1
implements m {
    final /* synthetic */ ShortTvDetailListFragment a;

    ShortTvDetailListFragment$downloadListener$1(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.a = shortTvDetailListFragment;
    }

    public void a(String object, int n8) {
        int n9;
        Object object2;
        Object object3 = ShortTvDetailListFragment.z0(this.a);
        boolean bl = Intrinsics.c(object, object3);
        if (!bl) {
            return;
        }
        object3 = ShortTvDetailListFragment.y0(this.a).s0();
        if (object3 != null) {
            object2 = this.a.getActivity();
            object3.l((FragmentActivity)object2, (String)object, n8);
        }
        object = ShortTvDetailListFragment.w0(this.a);
        bl = false;
        object3 = null;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            block8: {
                boolean bl2;
                object = ((Iterable)object).iterator();
                while (bl2 = object.hasNext()) {
                    Object object4 = object2 = object.next();
                    object4 = (k)object2;
                    boolean bl3 = object4 instanceof e;
                    if (!bl3 || (n9 = ((e)(object4 = (e)object4)).c()) != n8) continue;
                    break block8;
                }
                bl2 = false;
                object2 = null;
            }
            object2 = (k)object2;
        } else {
            boolean bl4 = false;
            object2 = null;
        }
        object2 = (e)object2;
        if (object2 != null) {
            object = this.a;
            n8 = l.a((e)object2) ? 1 : 0;
            if (n8 != 0) {
                Integer n10 = (Integer)ShortTvDetailListFragment.y0((ShortTvDetailListFragment)object).j0().f();
                n9 = ((e)object2).c();
                if (n10 == null || (n8 = n10.intValue()) != n9) {
                    LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)object);
                    ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1 shortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1 = new ShortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1((e)object2, (ShortTvDetailListFragment)object, null);
                    int n11 = 3;
                    i.d(lifecycleCoroutineScope, null, null, shortTvDetailListFragment$downloadListener$1$onDownloadSuccess$2$1, n11, null);
                }
            }
        }
    }
}

