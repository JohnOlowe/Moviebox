/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.edcation.R$string;
import com.transsion.edcation.history.EducationHistoryAdapter;
import com.transsion.edcation.history.EducationHistoryFragment$fetchHistory$1;
import com.transsion.edcation.history.EducationHistoryFragment$initView$1$1$1;
import com.transsion.edcation.history.EducationHistoryFragment$lazyLoadData$1;
import com.transsion.edcation.history.EducationHistoryFragment$onResume$1;
import com.transsion.edcation.history.c;
import com.transsion.edcation.history.d;
import com.transsion.edcation.history.e;
import com.transsion.moviedetailapi.SubjectType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import r6.f;
import vk.b;

public final class EducationHistoryFragment
extends BaseFragment {
    private EducationHistoryAdapter a;
    private final Lazy b;
    private int c;
    private int d;

    public EducationHistoryFragment() {
        Object object = new c();
        this.b = object = LazyKt.b((Function0)object);
        this.d = 10;
    }

    public static /* synthetic */ VideoDetailPlayDao a0() {
        return EducationHistoryFragment.o0();
    }

    public static /* synthetic */ void b0(EducationHistoryFragment educationHistoryFragment) {
        EducationHistoryFragment.n0(educationHistoryFragment);
    }

    public static /* synthetic */ Unit c0(EducationHistoryFragment educationHistoryFragment) {
        return EducationHistoryFragment.k0(educationHistoryFragment);
    }

    public static final /* synthetic */ Object d0(EducationHistoryFragment educationHistoryFragment, boolean bl, Continuation continuation) {
        return educationHistoryFragment.i0(bl, continuation);
    }

    public static final /* synthetic */ View e0(EducationHistoryFragment educationHistoryFragment) {
        return educationHistoryFragment.j0();
    }

    public static final /* synthetic */ EducationHistoryAdapter f0(EducationHistoryFragment educationHistoryFragment) {
        return educationHistoryFragment.a;
    }

    public static final /* synthetic */ int g0(EducationHistoryFragment educationHistoryFragment) {
        return educationHistoryFragment.d;
    }

    public static final /* synthetic */ int h0(EducationHistoryFragment educationHistoryFragment) {
        return educationHistoryFragment.c;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object i0(boolean var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof EducationHistoryFragment$fetchHistory$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (EducationHistoryFragment$fetchHistory$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new EducationHistoryFragment$fetchHistory$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 0;
        var9_9 = 1;
        if (var6_6 == 0) ** GOTO lbl23
        if (var6_6 == var9_9) {
            ResultKt.b(var2_2);
        } else {
            var10_10 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var10_10;
lbl23:
            // 1 sources

            ResultKt.b(var2_2);
            if (var1_1) {
                this.c = 0;
            }
            var10_11 = this.l0();
            var11_12 = this.c;
            var6_6 = this.d;
            var12_13 = SubjectType.EDUCATION;
            var13_14 = var12_13.getValue();
            var4_4.label = var9_9;
            var2_2 = var10_11.i(var11_12, var6_6, var13_14, var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        var2_2 = (List)var2_2;
        var1_1 = this.c;
        if (var2_2 != null) {
            var7_7 = var2_2.size();
        }
        this.c = (int)(var1_1 += var7_7);
        if (var2_2 == null) {
            var2_2 = new ArrayList();
        }
        return var2_2;
    }

    private final View j0() {
        Object object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        StateView stateView = new StateView((Context)object);
        int n8 = R$string.course_list_empy;
        String string2 = this.getString(n8);
        String string3 = "getString(...)";
        Intrinsics.g(string2, string3);
        object = stateView;
        stateView.showData(4, 1, false, "", string2);
        n8 = R$string.course_explore_now;
        object = this.getString(n8);
        Intrinsics.g(object, string3);
        stateView.setReTryTxt((String)object);
        object = new d(this);
        stateView.retry((Function0)object);
        return stateView;
    }

    private static final Unit k0(EducationHistoryFragment object) {
        Navigator navigator = TheRouter.c("/main/tab").K("bottomTab", "HOME").K("topTab", "Education");
        object = ((Fragment)object).requireContext();
        Navigator.x(navigator, (Context)object, null, 2, null);
        return Unit.a;
    }

    private final VideoDetailPlayDao l0() {
        return (VideoDetailPlayDao)this.b.getValue();
    }

    private static final void n0(EducationHistoryFragment educationHistoryFragment) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(educationHistoryFragment);
        EducationHistoryFragment$initView$1$1$1 educationHistoryFragment$initView$1$1$1 = new EducationHistoryFragment$initView$1$1$1(educationHistoryFragment, null);
        i.d(lifecycleCoroutineScope, null, null, educationHistoryFragment$initView$1$1$1, 3, null);
    }

    private static final VideoDetailPlayDao o0() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).D1();
    }

    public void initView(View object, Bundle object2) {
        ArrayList arrayList;
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (b)this.getMViewBinding();
        object = object != null ? ((b)object).b : null;
        if (object != null) {
            arrayList = this.getContext();
            object2 = new LinearLayoutManager((Context)((Object)arrayList));
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        }
        arrayList = new ArrayList();
        this.a = object2 = new EducationHistoryAdapter(arrayList);
        if (object != null) {
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
        if ((object = this.a) != null) {
            object2 = ((BaseQuickAdapter)object).h0();
            boolean bl = true;
            ((f)object2).z(bl);
            ((BaseQuickAdapter)object).h0().z(bl);
            ((BaseQuickAdapter)object).h0().y(bl);
            object = ((BaseQuickAdapter)object).h0();
            object2 = new e(this);
            ((f)object).D((p6.f)object2);
        }
    }

    public void lazyLoadData() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        EducationHistoryFragment$lazyLoadData$1 educationHistoryFragment$lazyLoadData$1 = new EducationHistoryFragment$lazyLoadData$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, educationHistoryFragment$lazyLoadData$1, 3, null);
    }

    public b m0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = vk.b.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void onResume() {
        super.onResume();
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        EducationHistoryFragment$onResume$1 educationHistoryFragment$onResume$1 = new EducationHistoryFragment$onResume$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, educationHistoryFragment$onResume$1, 3, null);
    }
}

