/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.view.View;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailBaseFragment;
import com.transsion.ugcvideodetail.fragment.UGCVideoDetailFragment;
import com.transsion.ugcvideodetail.hepler.e;
import com.transsion.ugcvideodetail.viewmodel.UGCVideoDetailViewModel;
import com.transsion.ugcvideodetail.widget.UGCVideoDetailPlayListView;
import com.transsion.videofloat.bean.FloatActionType;
import fo.a$b;
import fo.a$b$a;
import go.a;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import qv.i;

public final class UGCVideoDetailFragment$d
implements a$b {
    final /* synthetic */ UGCVideoDetailFragment a;

    UGCVideoDetailFragment$d(UGCVideoDetailFragment uGCVideoDetailFragment) {
        this.a = uGCVideoDetailFragment;
    }

    public void a() {
        UGCVideoDetailFragment.e1(this.a);
    }

    public boolean b() {
        Object object = this.a;
        boolean bl = UGCVideoDetailFragment.h1((UGCVideoDetailFragment)object);
        if (bl && (bl = ((m)(object = m.a)).e()) && (object = this.a.D0()) != null) {
            Object object2 = this.a;
            UGCVideoDetailViewModel uGCVideoDetailViewModel = UGCVideoDetailFragment.g1((UGCVideoDetailFragment)object2);
            object2 = UGCVideoDetailFragment.f1((UGCVideoDetailFragment)object2);
            uGCVideoDetailViewModel.c0((String)object, (String)object2);
        }
        return UGCVideoDetailFragment.h1(this.a);
    }

    public boolean c(FloatActionType floatActionType) {
        Intrinsics.h((Object)floatActionType, "actionType");
        return this.a.V0(floatActionType);
    }

    public void d(LongVodUiType longVodUiType) {
        boolean bl;
        Intrinsics.h((Object)longVodUiType, "uiType");
        this.a.O0(longVodUiType);
        Object object = LongVodUiType.MIDDLE;
        if (longVodUiType != object) {
            bl = true;
        } else {
            bl = false;
            longVodUiType = null;
        }
        object = this.a.s0();
        if (object != null) {
            ((e)object).s(bl);
        }
        this.a.m0();
        object = (i)this.a.getMViewBinding();
        if (object != null && (object = ((i)object).n) != null) {
            ((UGCVideoDetailPlayListView)object).pauseAnimatedImageSpans(bl);
        }
    }

    public View e() {
        return null;
    }

    public void f(a a9) {
        UGCVideoDetailBaseFragment.p0(this.a, null, 1, null);
    }

    public void g(boolean n8) {
        Object object = (i)this.a.getMViewBinding();
        if (object != null && (object = ((i)object).i) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    public void h(String string2) {
        a$b$a.a(this, string2);
    }

    public void onCompletion() {
        UGCVideoDetailFragment.e1(this.a);
    }
}

