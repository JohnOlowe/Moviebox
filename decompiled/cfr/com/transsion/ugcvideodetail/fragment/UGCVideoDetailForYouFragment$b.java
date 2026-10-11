/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailForYouFragment;
import com.transsion.ugcvideodetail.hepler.h;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import sj.a;

public final class UGCVideoDetailForYouFragment$b
implements a {
    final /* synthetic */ UGCVideoDetailForYouFragment a;

    UGCVideoDetailForYouFragment$b(UGCVideoDetailForYouFragment uGCVideoDetailForYouFragment) {
        this.a = uGCVideoDetailForYouFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(int n8, long l8, View object) {
        Throwable throwable2;
        block4: {
            block3: {
                String string2;
                Object object2;
                Object object3;
                object = this.a;
                try {
                    object3 = Result.Companion;
                    object3 = UGCVideoDetailForYouFragment.n0((UGCVideoDetailForYouFragment)object);
                    if (object3 == null) break block3;
                    object2 = object3 = ((BaseQuickAdapter)object3).getItem(n8);
                    object2 = (UGCVideo)object3;
                    if (object2 == null || (string2 = UGCVideoDetailForYouFragment.o0((UGCVideoDetailForYouFragment)object)) == null) break block3;
                }
                catch (Throwable throwable2) {
                    break block4;
                }
                object3 = ((Fragment)object).getParentFragment();
                boolean bl = object3 instanceof UGCVideoDetailBaseFragment;
                object3 = bl ? (UGCVideoDetailBaseFragment)object3 : null;
                h h9 = h.a;
                String string3 = UGCVideoDetailForYouFragment.p0((UGCVideoDetailForYouFragment)object);
                Object object4 = object3 != null ? (object = ((UGCVideoDetailBaseFragment)object3).C0()) : null;
                Object object5 = object3 != null ? (object = ((UGCVideoDetailBaseFragment)object3).A0()) : null;
                Object object6 = object3 != null ? (object = ((UGCVideoDetailBaseFragment)object3).z0()) : null;
                h9.d(string2, (UGCVideo)object2, n8, l8, string3, (String)object4, (String)object5, (String)object6);
            }
            Unit unit = Unit.a;
            Result.constructor-impl(unit);
            return;
        }
        Object object7 = ResultKt.a(throwable2);
        Result.constructor-impl(object7);
    }
}

