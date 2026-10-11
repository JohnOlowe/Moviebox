/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.fragment.tab.TrendingUGCFragment;
import com.transsion.moviedetailapi.bean.PostItemType;
import hl.a;
import hl.d;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import rl.c;

public final class TrendingUGCFragment$c
implements a {
    final /* synthetic */ TrendingUGCFragment a;

    TrendingUGCFragment$c(TrendingUGCFragment trendingUGCFragment) {
        this.a = trendingUGCFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        Exception exception2;
        block6: {
            String string2;
            Object object2;
            block5: {
                try {
                    object = this.a;
                    object = TrendingUGCFragment.K0((TrendingUGCFragment)object);
                    object2 = null;
                    string2 = "mainAdapter";
                    if (object != null) break block5;
                    Intrinsics.z(string2);
                    object = null;
                }
                catch (Exception exception2) {
                    break block6;
                }
            }
            object = ((BaseQuickAdapter)object).getData();
            object = object.get(n8);
            object = (OperateItem)object;
            Object object3 = ((OperateItem)object).getType();
            Object object4 = PostItemType.UGC_SINGLE_IMAGE;
            boolean bl = Intrinsics.c(object3, object4 = object4.getValue());
            if (bl) {
                object2 = c.a;
                ((c)object2).e(n8, l8, (OperateItem)object);
                return;
            }
            object = this.a;
            if ((object = TrendingUGCFragment.L0((TrendingUGCFragment)object)) == null) return;
            object3 = this.a;
            if ((object3 = TrendingUGCFragment.K0((TrendingUGCFragment)object3)) == null) {
                Intrinsics.z(string2);
            } else {
                object2 = object3;
            }
            object2 = ((BaseQuickAdapter)object2).getData();
            object2 = CollectionsKt.l0((List)object2, n8);
            object2 = (OperateItem)object2;
            ((d)object).a((OperateItem)object2, n8, l8);
            return;
        }
        String string3 = exception2.getMessage();
        if (string3 == null) return;
        a$a a$a = lg.a.a;
        int n9 = 4;
        String string4 = "reportExposure";
        Object var9_12 = null;
        a$a.f(a$a, string4, string3, false, n9, null);
    }
}

