/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import android.app.Application;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.u;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.player.longvideo.ui.TestLongVodFragment$a;
import com.transsion.player.longvideo.ui.TestLongVodFragment$initView$2;
import com.transsion.player.longvideo.ui.u0;
import fo.a;
import ho.o;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class TestLongVodFragment
extends BaseFragment {
    private a a;
    private final Lazy b;

    public TestLongVodFragment() {
        Object object = new u0();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ VideoDetailPlayDao a0() {
        return TestLongVodFragment.d0();
    }

    public static final /* synthetic */ a b0(TestLongVodFragment testLongVodFragment) {
        return testLongVodFragment.a;
    }

    private static final VideoDetailPlayDao d0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public o c0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = o.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View object, Bundle bundle) {
        Intrinsics.h(object, "view");
        object = (o)this.getMViewBinding();
        object = object != null ? ((o)object).e : null;
        this.a = object;
        object = (o)this.getMViewBinding();
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        TestLongVodFragment$initView$2 testLongVodFragment$initView$2 = new TestLongVodFragment$initView$2(null);
        i.d(lifecycleCoroutineScope, null, null, testLongVodFragment$initView$2, 3, null);
        object = new TestLongVodFragment$a(this);
        this.requireActivity().getOnBackPressedDispatcher().i(this, (u)object);
    }

    public void lazyLoadData() {
    }

    public void onPause() {
        super.onPause();
        a a9 = this.a;
        if (a9 != null) {
            a9.onViewPause();
        }
    }

    public void onResume() {
        super.onResume();
        a a9 = this.a;
        if (a9 != null) {
            a9.onViewResume();
        }
    }

    public void onStop() {
        super.onStop();
        a a9 = this.a;
        if (a9 != null) {
            a9.onSaveHistory();
        }
    }
}

