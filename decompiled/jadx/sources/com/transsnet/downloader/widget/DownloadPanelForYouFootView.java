package com.transsnet.downloader.widget;

import ak.e;
import ak.k;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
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
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import nh.m;
import nh.n;
import py.u0;
import ry.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\r¢\u0006\u0004\b\u0019\u0010\u000fJ\u001b\u0010\u001c\u001a\u00020\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010 \u001a\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\r0\u001e¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\r¢\u0006\u0004\b&\u0010\u000fJ\u000f\u0010'\u001a\u00020\rH\u0014¢\u0006\u0004\b'\u0010\u000fJ\u000f\u0010(\u001a\u00020\rH\u0014¢\u0006\u0004\b(\u0010\u000fJ\r\u0010)\u001a\u00020\r¢\u0006\u0004\b)\u0010\u000fJ\u001f\u0010.\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u0010\u000fR\u0014\u00104\u001a\u0002018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058BX\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006I"}, d2 = {"Lcom/transsnet/downloader/widget/DownloadPanelForYouFootView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lnh/n;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "res", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "u", "()V", "Lcom/transsion/moviedetailapi/bean/Subject;", "item", "s", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "w", "p", "Landroid/view/View;", "getForYouNoNetView", "()Landroid/view/View;", "configChange", "", "data", "setData", "(Ljava/util/List;)V", "Lkotlin/Function0;", "callback", "setRefreshClickCallback", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/recyclerview/widget/RecyclerView;", "parentRecyclerView", "initBrowseReport", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onPageResume", "onAttachedToWindow", "onDetachedFromWindow", "showNoNetView", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onDisconnected", "Lpy/u0;", "a", "Lpy/u0;", "viewBinding", "Lry/a;", "b", "Lkotlin/Lazy;", "getDownloadReport", "()Lry/a;", "downloadReport", "Lcom/transsnet/downloader/adapter/w0;", "c", "Lcom/transsnet/downloader/adapter/w0;", "movieRecAdapter", "d", "Lkotlin/jvm/functions/Function0;", "refreshCallback", "Lak/e;", "e", "Lak/e;", "exposureTracker", "f", "Landroid/view/View;", "noNetView", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DownloadPanelForYouFootView extends ConstraintLayout implements n {

    /* renamed from: a  reason: collision with root package name */
    private final u0 f72076a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f72077b;

    /* renamed from: c  reason: collision with root package name */
    private w0 f72078c;

    /* renamed from: d  reason: collision with root package name */
    private Function0 f72079d;

    /* renamed from: e  reason: collision with root package name */
    private e f72080e;

    /* renamed from: f  reason: collision with root package name */
    private View f72081f;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadPanelForYouFootView(Context context) {
        this(context, (AttributeSet) null);
        Intrinsics.h(context, "context");
    }

    private final a getDownloadReport() {
        return (a) this.f72077b.getValue();
    }

    private final View getForYouNoNetView() {
        if (this.f72081f == null) {
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            StateView stateView = new StateView(context);
            stateView.showData(1, 6, false, "", "");
            stateView.retry(new m(this));
            this.f72081f = stateView;
        }
        View view = this.f72081f;
        Intrinsics.e(view);
        return view;
    }

    /* access modifiers changed from: private */
    public static final void o(DownloadPanelForYouFootView downloadPanelForYouFootView, View view) {
        downloadPanelForYouFootView.w();
        Function0 function0 = downloadPanelForYouFootView.f72079d;
        if (function0 != null) {
            function0.invoke();
        }
    }

    private final void p() {
        ViewPropertyAnimator animate = this.f72076a.f76652c.animate();
        if (animate != null) {
            animate.cancel();
        }
    }

    /* access modifiers changed from: private */
    public static final a q() {
        return new a();
    }

    /* access modifiers changed from: private */
    public static final Unit r(DownloadPanelForYouFootView downloadPanelForYouFootView) {
        Function0 function0 = downloadPanelForYouFootView.f72079d;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.f74408a;
    }

    private final void s(Subject subject) {
        int i11;
        String playUrl;
        String playUrl2;
        Integer subjectType = subject.getSubjectType();
        int value = SubjectType.SHORT_TV.getValue();
        if (subjectType != null && subjectType.intValue() == value) {
            DownloadManagerApi a11 = DownloadManagerApi.f2153j.a();
            Context context = getContext();
            Intrinsics.f(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            DownloadManagerApi.e0(a11, (FragmentActivity) context, DownloadPageType.DOWNLOAD.getPageName(), "", subject.getOps(), "download_subject", false, subject, (String) null, (Boolean) null, 384, (Object) null);
        } else if (subject.isJumpBrowser()) {
            PlayUrl playUrl3 = subject.getPlayUrl();
            if (playUrl3 != null && (playUrl2 = playUrl3.getPlayUrl()) != null) {
                k.i(playUrl2);
            }
        } else if (subject.isJumpWebview()) {
            PlayUrl playUrl4 = subject.getPlayUrl();
            if (playUrl4 != null && (playUrl = playUrl4.getPlayUrl()) != null) {
                k.h(playUrl, (String) null, 1, (Object) null);
            }
        } else {
            Navigator c11 = TheRouter.c("/movie/detail");
            Integer subjectType2 = subject.getSubjectType();
            if (subjectType2 != null) {
                i11 = subjectType2.intValue();
            } else {
                i11 = SubjectType.MOVIE.getValue();
            }
            Navigator.x(c11.F("subject_type", i11).K("id", subject.getSubjectId()).K("ops", subject.getOps()), getContext(), (c) null, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void setData$lambda$6(DownloadPanelForYouFootView downloadPanelForYouFootView) {
        e eVar = downloadPanelForYouFootView.f72080e;
        if (eVar != null) {
            eVar.e();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit t(DownloadPanelForYouFootView downloadPanelForYouFootView, int i11) {
        Subject subject;
        w0 w0Var = downloadPanelForYouFootView.f72078c;
        if (w0Var == null || (subject = (Subject) w0Var.f0(i11)) == null) {
            return Unit.f74408a;
        }
        downloadPanelForYouFootView.getDownloadReport().a(DownloadPageType.DOWNLOAD.getPageName(), subject, i11, -1);
        return Unit.f74408a;
    }

    private final void u() {
        int i11;
        RecyclerView recyclerView = this.f72076a.f76653d;
        recyclerView.setNestedScrollingEnabled(false);
        Context context = recyclerView.getContext();
        Context context2 = recyclerView.getContext();
        Intrinsics.g(context2, "getContext(...)");
        if (b.a(context2)) {
            i11 = 4;
        } else {
            i11 = 3;
        }
        recyclerView.setLayoutManager(new NpaGridLayoutManager(context, i11));
        recyclerView.addItemDecoration(new ig.a(dk.a.b(8), dk.a.b(12), 0, 0));
        w0 w0Var = new w0(new ArrayList());
        w0Var.w1(new p(this));
        this.f72078c = w0Var;
        recyclerView.setAdapter(w0Var);
    }

    /* access modifiers changed from: private */
    public static final void v(DownloadPanelForYouFootView downloadPanelForYouFootView, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        if (item instanceof Subject) {
            Subject subject = (Subject) item;
            downloadPanelForYouFootView.s(subject);
            downloadPanelForYouFootView.getDownloadReport().b(DownloadPageType.DOWNLOAD.getPageName(), subject, i11);
        }
    }

    private final void w() {
        AppCompatImageView appCompatImageView = this.f72076a.f76652c;
        appCompatImageView.animate().cancel();
        ViewPropertyAnimator animate = appCompatImageView.animate();
        animate.setDuration(1000);
        animate.rotation(appCompatImageView.getRotation() + 360.0f);
        animate.setInterpolator(new AccelerateDecelerateInterpolator());
        ViewPropertyAnimator withEndAction = animate.withEndAction(new o(appCompatImageView, this));
        if (withEndAction != null) {
            withEndAction.start();
        }
    }

    /* access modifiers changed from: private */
    public static final void x(AppCompatImageView appCompatImageView, DownloadPanelForYouFootView downloadPanelForYouFootView) {
        if (appCompatImageView.getRotation() >= 360.0f) {
            appCompatImageView.setRotation(appCompatImageView.getRotation() - ((float) 360));
        }
        downloadPanelForYouFootView.w();
    }

    public final void configChange() {
        w0 w0Var = this.f72078c;
        if (w0Var != null) {
            w0Var.notifyDataSetChanged();
        }
    }

    public final void initBrowseReport(RecyclerView recyclerView) {
        this.f72080e = new e(recyclerView, this.f72076a.f76653d, 0.5f, new j(this));
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w0 w0Var = this.f72078c;
        if (w0Var == null || !w0Var.q0()) {
            m.f34545a.l(this);
        }
    }

    public void onConnected() {
        n.a.a(this);
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m.f34545a.m(this);
    }

    public final void onPageResume() {
        e eVar = this.f72080e;
        if (eVar != null) {
            eVar.e();
        }
    }

    public final void setData(List<? extends Subject> list) {
        int i11;
        Intrinsics.h(list, "data");
        p();
        int size = list.size();
        Context context = getContext();
        Intrinsics.g(context, "getContext(...)");
        if (b.a(context)) {
            i11 = 4;
        } else {
            i11 = 3;
        }
        List K0 = CollectionsKt.K0(list, size - RangesKt.f(size % i11, 0));
        w0 w0Var = this.f72078c;
        if (w0Var != null) {
            w0Var.n1(K0);
        }
        Group group = this.f72076a.f76651b;
        Intrinsics.g(group, "groupRefresh");
        jg.c.k(group);
        m.f34545a.m(this);
        postDelayed(new n(this), 500);
    }

    public final void setRefreshClickCallback(Function0<Unit> function0) {
        Intrinsics.h(function0, "callback");
        this.f72079d = function0;
    }

    public final void showNoNetView() {
        List<Object> list;
        p();
        w0 w0Var = this.f72078c;
        if (w0Var != null) {
            list = w0Var.getData();
        } else {
            list = null;
        }
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            m.f34545a.l(this);
            Group group = this.f72076a.f76651b;
            Intrinsics.g(group, "groupRefresh");
            jg.c.g(group);
            w0 w0Var2 = this.f72078c;
            if (w0Var2 != null) {
                w0Var2.Y0(getForYouNoNetView());
            }
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public DownloadPanelForYouFootView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.h(context, "context");
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
        Function0 function0 = this.f72079d;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DownloadPanelForYouFootView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Intrinsics.h(context, "context");
        this.f72077b = LazyKt.b(new k());
        View.inflate(getContext(), R$layout.layout_download_for_you_footview, this);
        u0 a11 = u0.a(this);
        Intrinsics.g(a11, "bind(...)");
        this.f72076a = a11;
        Context context2 = getContext();
        setPadding(0, 0, 0, dk.a.b((!(context2 instanceof vl.b) || !((vl.b) context2).i()) ? 80 : 88));
        u();
        a11.f76656g.setOnClickListener(new l(this));
    }

    public void onDisconnected() {
    }
}
