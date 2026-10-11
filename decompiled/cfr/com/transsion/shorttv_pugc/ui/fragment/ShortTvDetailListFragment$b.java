/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import java.util.List;
import kotlin.collections.CollectionsKt;
import ut.a;

public final class ShortTvDetailListFragment$b
implements bt.a {
    final /* synthetic */ ShortTvDetailListFragment a;

    ShortTvDetailListFragment$b(ShortTvDetailListFragment shortTvDetailListFragment) {
        this.a = shortTvDetailListFragment;
    }

    public void a(int n8, long l8, View object) {
        object = ShortTvDetailListFragment.p0(this.a);
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            Object object2;
            ShortTvDetailListFragment shortTvDetailListFragment = this.a;
            int n9 = object.size();
            if (n9 < n8) {
                return;
            }
            a a9 = ut.a.a;
            Object object3 = object2 = CollectionsKt.l0((List)object, n8);
            object3 = (ShorttvModel$UGCVideo)object2;
            object2 = ShortTvDetailListFragment.r0(shortTvDetailListFragment);
            if (object2 == null) {
                object2 = "";
            }
            String string2 = "";
            a9.d(l8, (ShorttvModel$UGCVideo)object3, string2, (String)object2);
        }
    }
}

