/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import ak.e;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.StateView;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baseui.util.b;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.moviedetailapi.bean.PlayUrl;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsnet.downloader.DownloadManagerApi;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.adapter.w0;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.widget.j;
import com.transsnet.downloader.widget.k;
import com.transsnet.downloader.widget.l;
import com.transsnet.downloader.widget.m;
import com.transsnet.downloader.widget.n;
import com.transsnet.downloader.widget.o;
import com.transsnet.downloader.widget.p;
import ig.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import nh.n$a;
import p6.d;
import py.u0;

public final class DownloadPanelForYouFootView
extends ConstraintLayout
implements nh.n {
    private final u0 a;
    private final Lazy b;
    private w0 c;
    private Function0 d;
    private e e;
    private View f;

    public DownloadPanelForYouFootView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public DownloadPanelForYouFootView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    /*
     * Enabled aggressive block sorting
     */
    public DownloadPanelForYouFootView(Context object, AttributeSet object2, int n8) {
        String string2 = "context";
        Intrinsics.h(object, string2);
        super((Context)object, (AttributeSet)object2, n8);
        object = new k();
        this.b = object = LazyKt.b((Function0)object);
        object = this.getContext();
        int n9 = R$layout.layout_download_for_you_footview;
        View.inflate((Context)object, n9, this);
        object = u0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        object2 = this.getContext();
        n8 = object2 instanceof vl.b;
        n9 = n8 != 0 && (n9 = (int)((object2 = (vl.b)object2).i() ? 1 : 0)) != 0 ? 88 : 80;
        n9 = dk.a.b(n9);
        this.setPadding(0, 0, 0, n9);
        this.u();
        object = ((u0)object).g;
        object2 = new l(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    private final ry.a getDownloadReport() {
        return (ry.a)this.b.getValue();
    }

    private final View getForYouNoNetView() {
        View view = this.f;
        if (view == null) {
            Object object = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(object, string2);
            view = new StateView((Context)object);
            String string3 = "";
            String string4 = "";
            int n8 = 1;
            int n9 = 6;
            object = view;
            ((StateView)view).showData(n8, n9, false, string3, string4);
            object = new m(this);
            ((StateView)view).retry((Function0)object);
            this.f = view;
        }
        view = this.f;
        Intrinsics.e(view);
        return view;
    }

    public static /* synthetic */ Unit h(DownloadPanelForYouFootView downloadPanelForYouFootView, int n8) {
        return DownloadPanelForYouFootView.t(downloadPanelForYouFootView, n8);
    }

    public static /* synthetic */ ry.a i() {
        return DownloadPanelForYouFootView.q();
    }

    public static /* synthetic */ void j(AppCompatImageView appCompatImageView, DownloadPanelForYouFootView downloadPanelForYouFootView) {
        DownloadPanelForYouFootView.x(appCompatImageView, downloadPanelForYouFootView);
    }

    public static /* synthetic */ void k(DownloadPanelForYouFootView downloadPanelForYouFootView, View view) {
        DownloadPanelForYouFootView.o(downloadPanelForYouFootView, view);
    }

    public static /* synthetic */ void l(DownloadPanelForYouFootView downloadPanelForYouFootView, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        DownloadPanelForYouFootView.v(downloadPanelForYouFootView, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void m(DownloadPanelForYouFootView downloadPanelForYouFootView) {
        DownloadPanelForYouFootView.setData$lambda$6(downloadPanelForYouFootView);
    }

    public static /* synthetic */ Unit n(DownloadPanelForYouFootView downloadPanelForYouFootView) {
        return DownloadPanelForYouFootView.r(downloadPanelForYouFootView);
    }

    private static final void o(DownloadPanelForYouFootView object, View view) {
        ((DownloadPanelForYouFootView)object).w();
        object = ((DownloadPanelForYouFootView)object).d;
        if (object != null) {
            object.invoke();
        }
    }

    private final void p() {
        ViewPropertyAnimator viewPropertyAnimator = this.a.c.animate();
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    private static final ry.a q() {
        ry.a a9 = new ry.a();
        return a9;
    }

    private static final Unit r(DownloadPanelForYouFootView object) {
        object = ((DownloadPanelForYouFootView)object).d;
        if (object != null) {
            object.invoke();
        }
        return Unit.a;
    }

    private final void s(Subject object) {
        int n8;
        Object object2 = ((Subject)object).getSubjectType();
        Object object3 = SubjectType.SHORT_TV;
        int n9 = object3.getValue();
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n9) {
            object3 = DownloadManagerApi.j.a();
            object2 = this.getContext();
            Intrinsics.f(object2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            Object object4 = object2;
            object4 = (FragmentActivity)object2;
            String string2 = DownloadPageType.DOWNLOAD.getPageName();
            String string3 = ((Subject)object).getOps();
            DownloadManagerApi.e0((DownloadManagerApi)object3, (FragmentActivity)object4, string2, "", string3, "download_subject", false, (Subject)object, null, null, 384, null);
            return;
        }
        n8 = ((Subject)object).isJumpBrowser() ? 1 : 0;
        if (n8 != 0) {
            if ((object = ((Subject)object).getPlayUrl()) != null && (object = ((PlayUrl)object).getPlayUrl()) != null) {
                ak.k.i((String)object);
            }
        } else {
            n8 = ((Subject)object).isJumpWebview() ? 1 : 0;
            n9 = 0;
            object3 = null;
            if (n8 != 0) {
                if ((object = ((Subject)object).getPlayUrl()) != null && (object = ((PlayUrl)object).getPlayUrl()) != null) {
                    n8 = 1;
                    ak.k.h((String)object, null, n8, null);
                }
            } else {
                int n10;
                object2 = TheRouter.c("/movie/detail");
                Object object5 = ((Subject)object).getSubjectType();
                if (object5 != null) {
                    n10 = (Integer)object5;
                } else {
                    object5 = SubjectType.MOVIE;
                    n10 = ((SubjectType)((Object)object5)).getValue();
                }
                object2 = ((Navigator)object2).F("subject_type", n10);
                String string4 = ((Subject)object).getSubjectId();
                object2 = ((Navigator)object2).K("id", string4);
                object5 = "ops";
                object = ((Subject)object).getOps();
                object = ((Navigator)object2).K((String)object5, (String)object);
                object2 = this.getContext();
                n10 = 2;
                Navigator.x((Navigator)object, (Context)object2, null, n10, null);
            }
        }
    }

    private static final void setData$lambda$6(DownloadPanelForYouFootView object) {
        object = ((DownloadPanelForYouFootView)object).e;
        if (object != null) {
            ((e)object).e();
        }
    }

    private static final Unit t(DownloadPanelForYouFootView downloadPanelForYouFootView, int n8) {
        Object object = downloadPanelForYouFootView.c;
        if (object != null) {
            Object object2 = object = ((BaseQuickAdapter)object).f0(n8);
            object2 = (Subject)object;
            if (object2 != null) {
                ry.a a9 = downloadPanelForYouFootView.getDownloadReport();
                String string2 = DownloadPageType.DOWNLOAD.getPageName();
                a9.a(string2, (Subject)object2, n8, -1);
                return Unit.a;
            }
        }
        return Unit.a;
    }

    private final void u() {
        RecyclerView recyclerView = this.a.d;
        w0 w02 = null;
        recyclerView.setNestedScrollingEnabled(false);
        Context context = recyclerView.getContext();
        Context context2 = recyclerView.getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(context2, string2);
        int n8 = com.transsion.baseui.util.b.a(context2);
        n8 = n8 != 0 ? 4 : 3;
        Object object = new NpaGridLayoutManager(context, n8);
        recyclerView.setLayoutManager((RecyclerView$m)object);
        int n9 = dk.a.b(8);
        n8 = dk.a.b(12);
        object = new a(n9, n8, 0, 0);
        recyclerView.addItemDecoration((RecyclerView$l)object);
        object = new ArrayList();
        w02 = new w0((List)object);
        object = new p(this);
        w02.w1((d)object);
        this.c = w02;
        recyclerView.setAdapter(w02);
    }

    private static final void v(DownloadPanelForYouFootView object, BaseQuickAdapter object2, View object3, int n8) {
        Intrinsics.h(object2, "adapter");
        String string2 = "view";
        Intrinsics.h(object3, string2);
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        boolean bl = object2 instanceof Subject;
        if (bl) {
            object2 = (Subject)object2;
            ((DownloadPanelForYouFootView)object).s((Subject)object2);
            object = ((DownloadPanelForYouFootView)object).getDownloadReport();
            object3 = DownloadPageType.DOWNLOAD.getPageName();
            ((ry.a)object).b((String)object3, (Subject)object2, n8);
        }
    }

    private final void w() {
        Object object = this.a.c;
        ((View)object).animate().cancel();
        ViewPropertyAnimator viewPropertyAnimator = ((View)object).animate();
        long l8 = 1000L;
        viewPropertyAnimator.setDuration(l8);
        float f9 = ((View)object).getRotation();
        float f10 = 360.0f;
        viewPropertyAnimator.rotation(f9 += f10);
        Object object2 = new AccelerateDecelerateInterpolator();
        viewPropertyAnimator.setInterpolator((TimeInterpolator)object2);
        object2 = new o((AppCompatImageView)object, this);
        object = viewPropertyAnimator.withEndAction((Runnable)object2);
        if (object != null) {
            ((ViewPropertyAnimator)object).start();
        }
    }

    private static final void x(AppCompatImageView appCompatImageView, DownloadPanelForYouFootView downloadPanelForYouFootView) {
        float f9 = appCompatImageView.getRotation();
        int n8 = 1135869952;
        float f10 = 360.0f;
        float f11 = f9 - f10;
        float f12 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
        if (f12 >= 0) {
            f9 = appCompatImageView.getRotation();
            n8 = 360;
            f10 = n8;
            appCompatImageView.setRotation(f9 -= f10);
        }
        downloadPanelForYouFootView.w();
    }

    public final void configChange() {
        w0 w02 = this.c;
        if (w02 != null) {
            w02.notifyDataSetChanged();
        }
    }

    public final void initBrowseReport(RecyclerView recyclerView) {
        e e9;
        RecyclerView recyclerView2 = this.a.d;
        j j8 = new j(this);
        this.e = e9 = new e(recyclerView, recyclerView2, 0.5f, j8);
    }

    protected void onAttachedToWindow() {
        boolean bl;
        boolean bl2;
        super.onAttachedToWindow();
        w0 w02 = this.c;
        if (w02 != null && (bl2 = w02.q0()) == (bl = true)) {
            return;
        }
        nh.m.a.l(this);
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        String string2 = "network";
        Intrinsics.h(object, string2);
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        object = this.d;
        if (object != null) {
            object.invoke();
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nh.m.a.m(this);
    }

    public void onDisconnected() {
    }

    public final void onPageResume() {
        e e9 = this.e;
        if (e9 != null) {
            e9.e();
        }
    }

    public final void setData(List object) {
        Object object2 = "data";
        Intrinsics.h(object, (String)object2);
        this.p();
        int n8 = object.size();
        Context context = this.getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(context, string2);
        int n9 = com.transsion.baseui.util.b.a(context);
        n9 = n9 != 0 ? 4 : 3;
        n9 = n8 % n9;
        string2 = null;
        n9 = RangesKt.f(n9, 0);
        object = CollectionsKt.K0((Iterable)object, n8 -= n9);
        object2 = this.c;
        if (object2 != null) {
            object = (Collection)object;
            ((BaseQuickAdapter)object2).n1((Collection)object);
        }
        object = this.a.b;
        Intrinsics.g(object, "groupRefresh");
        jg.c.k((View)object);
        nh.m.a.m(this);
        object = new n(this);
        this.postDelayed((Runnable)object, 500L);
    }

    public final void setRefreshClickCallback(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.d = function0;
    }

    public final void showNoNetView() {
        boolean bl;
        this.p();
        Object object = this.c;
        if (object != null) {
            object = ((BaseQuickAdapter)object).getData();
        } else {
            bl = false;
            object = null;
        }
        object = (Collection)object;
        if (object != null && !(bl = object.isEmpty())) {
            return;
        }
        nh.m.a.l(this);
        object = this.a.b;
        Object object2 = "groupRefresh";
        Intrinsics.g(object, (String)object2);
        jg.c.g((View)object);
        object = this.c;
        if (object != null) {
            object2 = this.getForYouNoNetView();
            ((BaseQuickAdapter)object).Y0((View)object2);
        }
    }
}

