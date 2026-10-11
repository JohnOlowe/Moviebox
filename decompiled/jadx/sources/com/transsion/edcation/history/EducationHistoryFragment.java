package com.transsion.edcation.history;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.edcation.R$string;
import com.transsion.home.p000enum.BottomTabType;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import vk.b;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH@¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010&¨\u0006*"}, d2 = {"Lcom/transsion/edcation/history/EducationHistoryFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lvk/b;", "<init>", "()V", "Landroid/view/View;", "j0", "()Landroid/view/View;", "", "isRefresh", "", "Lcom/transsion/baselib/db/video/VideoDetailPlayBean;", "i0", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/LayoutInflater;", "inflater", "m0", "(Landroid/view/LayoutInflater;)Lvk/b;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "onResume", "Lcom/transsion/edcation/history/EducationHistoryAdapter;", "a", "Lcom/transsion/edcation/history/EducationHistoryAdapter;", "mAdapter", "Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "b", "Lkotlin/Lazy;", "l0", "()Lcom/transsion/baselib/db/video/VideoDetailPlayDao;", "mVideoDetailPlayDao", "", "c", "I", "mOffset", "d", "mLimit", "Education_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class EducationHistoryFragment extends BaseFragment<b> {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public EducationHistoryAdapter f53273a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f53274b = LazyKt.b(new c());
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public int f53275c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f53276d = 10;

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object i0(boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.transsion.edcation.history.EducationHistoryFragment$fetchHistory$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.transsion.edcation.history.EducationHistoryFragment$fetchHistory$1 r0 = (com.transsion.edcation.history.EducationHistoryFragment$fetchHistory$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.edcation.history.EducationHistoryFragment$fetchHistory$1 r0 = new com.transsion.edcation.history.EducationHistoryFragment$fetchHistory$1
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0032
            if (r2 != r4) goto L_0x002a
            kotlin.ResultKt.b(r8)
            goto L_0x0050
        L_0x002a:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x0032:
            kotlin.ResultKt.b(r8)
            if (r7 == 0) goto L_0x0039
            r6.f53275c = r3
        L_0x0039:
            com.transsion.baselib.db.video.VideoDetailPlayDao r7 = r6.l0()
            int r8 = r6.f53275c
            int r2 = r6.f53276d
            com.transsion.moviedetailapi.SubjectType r5 = com.transsion.moviedetailapi.SubjectType.EDUCATION
            int r5 = r5.getValue()
            r0.label = r4
            java.lang.Object r8 = r7.i(r8, r2, r5, r0)
            if (r8 != r1) goto L_0x0050
            return r1
        L_0x0050:
            java.util.List r8 = (java.util.List) r8
            int r7 = r6.f53275c
            if (r8 == 0) goto L_0x005a
            int r3 = r8.size()
        L_0x005a:
            int r7 = r7 + r3
            r6.f53275c = r7
            if (r8 != 0) goto L_0x0064
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L_0x0064:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.edcation.history.EducationHistoryFragment.i0(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public final View j0() {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        StateView stateView = new StateView(requireContext);
        String string = getString(R$string.course_list_empy);
        Intrinsics.g(string, "getString(...)");
        stateView.showData(4, 1, false, "", string);
        String string2 = getString(R$string.course_explore_now);
        Intrinsics.g(string2, "getString(...)");
        stateView.setReTryTxt(string2);
        stateView.retry(new d(this));
        return stateView;
    }

    /* access modifiers changed from: private */
    public static final Unit k0(EducationHistoryFragment educationHistoryFragment) {
        Navigator.x(TheRouter.c("/main/tab").K("bottomTab", BottomTabType.TAB_CODE_HOME).K("topTab", "Education"), educationHistoryFragment.requireContext(), (c) null, 2, (Object) null);
        return Unit.f74408a;
    }

    private final VideoDetailPlayDao l0() {
        return (VideoDetailPlayDao) this.f53274b.getValue();
    }

    /* access modifiers changed from: private */
    public static final void n0(EducationHistoryFragment educationHistoryFragment) {
        t1 unused = k.d(v.a(educationHistoryFragment), (CoroutineContext) null, (CoroutineStart) null, new EducationHistoryFragment$initView$1$1$1(educationHistoryFragment, (Continuation<? super EducationHistoryFragment$initView$1$1$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao o0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    public void initView(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        b bVar = (b) getMViewBinding();
        if (bVar != null) {
            recyclerView = bVar.f63898b;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        EducationHistoryAdapter educationHistoryAdapter = new EducationHistoryAdapter(new ArrayList());
        this.f53273a = educationHistoryAdapter;
        if (recyclerView != null) {
            recyclerView.setAdapter(educationHistoryAdapter);
        }
        EducationHistoryAdapter educationHistoryAdapter2 = this.f53273a;
        if (educationHistoryAdapter2 != null) {
            educationHistoryAdapter2.h0().z(true);
            educationHistoryAdapter2.h0().z(true);
            educationHistoryAdapter2.h0().y(true);
            educationHistoryAdapter2.h0().D(new e(this));
        }
    }

    public void lazyLoadData() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new EducationHistoryFragment$lazyLoadData$1(this, (Continuation<? super EducationHistoryFragment$lazyLoadData$1>) null), 3, (Object) null);
    }

    /* renamed from: m0 */
    public b getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        b c11 = b.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void onResume() {
        super.onResume();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new EducationHistoryFragment$onResume$1(this, (Continuation<? super EducationHistoryFragment$onResume$1>) null), 3, (Object) null);
    }
}
