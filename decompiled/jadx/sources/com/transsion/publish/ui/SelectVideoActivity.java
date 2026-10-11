package com.transsion.publish.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.R$id;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.k0;
import com.transsion.publish.api.VsMediaInfo;
import com.transsion.publish.bean.PreviewMediaConfirmEvent;
import com.transsion.publish.bean.PreviewVideoBean;
import com.transsion.publish.view.CustomHeader;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hp.k;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.o;
import java.util.List;
import jp.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.y0;
import lg.a;
import mp.f;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0017\u0010<\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b9\u00107\u001a\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/transsion/publish/ui/SelectVideoActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lhp/k;", "<init>", "()V", "", "initData", "D0", "initView", "t0", "B0", "showLoading", "v0", "", "size", "s0", "(I)V", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "u0", "()Lhp/k;", "onDestroy", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Landroidx/recyclerview/widget/RecyclerView;", "a", "Landroidx/recyclerview/widget/RecyclerView;", "videoRecycler", "Lcom/transsion/publish/adapter/k0;", "b", "Lcom/transsion/publish/adapter/k0;", "videoAdapter", "Ljp/c;", "c", "Ljp/c;", "selectVideoManager", "Landroid/widget/LinearLayout;", "d", "Landroid/widget/LinearLayout;", "noContentView", "e", "lockView", "Landroid/widget/ProgressBar;", "f", "Landroid/widget/ProgressBar;", "selectVideoLoading", "g", "I", "maxLimit", "h", "getScreenWidth", "()I", "screenWidth", "Lio/reactivex/rxjava3/disposables/c;", "i", "Lio/reactivex/rxjava3/disposables/c;", "disposable", "", "j", "J", "showDuration", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class SelectVideoActivity extends BaseActivity<k> {

    /* renamed from: a  reason: collision with root package name */
    private RecyclerView f59427a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public k0 f59428b;

    /* renamed from: c  reason: collision with root package name */
    private c f59429c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public LinearLayout f59430d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public LinearLayout f59431e;

    /* renamed from: f  reason: collision with root package name */
    private ProgressBar f59432f;

    /* renamed from: g  reason: collision with root package name */
    private int f59433g = 1;

    /* renamed from: h  reason: collision with root package name */
    private final int f59434h = y.e();
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public io.reactivex.rxjava3.disposables.c f59435i;

    /* renamed from: j  reason: collision with root package name */
    private long f59436j;

    /* compiled from: source */
    public static final class a implements o {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectVideoActivity f59437a;

        a(SelectVideoActivity selectVideoActivity) {
            this.f59437a = selectVideoActivity;
        }

        /* renamed from: a */
        public void onNext(List list) {
            Intrinsics.h(list, "t");
            if (list.isEmpty()) {
                LinearLayout n02 = this.f59437a.f59430d;
                if (n02 != null) {
                    n02.setVisibility(0);
                }
            } else {
                k0 o02 = this.f59437a.f59428b;
                if (o02 != null) {
                    o02.addData(list);
                }
            }
            this.f59437a.v0();
        }

        public void onComplete() {
            LinearLayout n02;
            k0 o02;
            io.reactivex.rxjava3.disposables.c l02 = this.f59437a.f59435i;
            if (l02 != null) {
                l02.dispose();
            }
            this.f59437a.v0();
            if ((this.f59437a.f59428b == null || ((o02 = this.f59437a.f59428b) != null && o02.getItemCount() == 0)) && (n02 = this.f59437a.f59430d) != null) {
                n02.setVisibility(0);
            }
        }

        public void onError(Throwable th2) {
            Intrinsics.h(th2, "e");
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "SelectVideoManager", "onError e:" + th2, false, 4, (Object) null);
        }

        public void onSubscribe(io.reactivex.rxjava3.disposables.c cVar) {
            Intrinsics.h(cVar, "d");
            this.f59437a.f59435i = cVar;
        }
    }

    /* compiled from: source */
    public static final class b implements PermissionUtils.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SelectVideoActivity f59438a;

        b(SelectVideoActivity selectVideoActivity) {
            this.f59438a = selectVideoActivity;
        }

        public void onDenied() {
            LinearLayout m02 = this.f59438a.f59431e;
            if (m02 != null) {
                m02.setVisibility(0);
            }
        }

        public void onGranted() {
            LinearLayout m02 = this.f59438a.f59431e;
            if (m02 != null) {
                m02.setVisibility(8);
            }
            this.f59438a.B0();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit A0(SelectVideoActivity selectVideoActivity, PreviewVideoBean previewVideoBean) {
        Intrinsics.h(previewVideoBean, "it");
        VsMediaInfo select = previewVideoBean.getSelect();
        if (select == null) {
            return Unit.f74408a;
        }
        k0 k0Var = selectVideoActivity.f59428b;
        if (k0Var != null) {
            k0Var.x(select);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void B0() {
        hj.b logViewConfig = getLogViewConfig();
        if (logViewConfig != null) {
            logViewConfig.k(true);
        }
        showLoading();
        this.f59429c = new c(this);
        j.g(new f1(this)).b(12).v(io.reactivex.rxjava3.android.schedulers.b.c()).E(qz.a.c()).subscribe(new a(this));
    }

    /* access modifiers changed from: private */
    public static final void C0(SelectVideoActivity selectVideoActivity, io.reactivex.rxjava3.core.k kVar) {
        Intrinsics.h(kVar, "emitter");
        a.C0299a.f(lg.a.f27369a, "SelectVideoManager", "loadLocalVideo success", false, 4, (Object) null);
        c cVar = selectVideoActivity.f59429c;
        if (cVar != null) {
            cVar.a(kVar);
        }
        if (!kVar.isDisposed()) {
            kVar.onComplete();
        }
    }

    private final void D0() {
        if (!PermissionUtils.s("android.permission.READ_EXTERNAL_STORAGE")) {
            PermissionUtils.x("android.permission.READ_EXTERNAL_STORAGE").m(new b(this)).y();
        } else {
            B0();
        }
    }

    private final void initData() {
        e1 e1Var = new e1(this);
        String name = PreviewMediaConfirmEvent.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, e1Var);
    }

    private final void initView() {
        ((CustomHeader) findViewById(R$id.sv_title_bar)).setOnBackClick(new g1(this));
        s0(0);
        TextView textView = ((k) getMViewBinding()).f61978b;
        Intrinsics.g(textView, "confirmTV");
        jg.c.c(textView, 0, new h1(this), 1, (Object) null);
        this.f59432f = (ProgressBar) findViewById(R$id.select_video_loading);
        this.f59430d = (LinearLayout) findViewById(R$id.sv_no_content_view);
        this.f59431e = (LinearLayout) findViewById(R$id.sv_lock_view);
        TextView textView2 = (TextView) findViewById(R$id.sv_tv_grant);
        if (textView2 != null) {
            textView2.setOnClickListener(new i1());
        }
        this.f59427a = (RecyclerView) findViewById(R$id.select_video_recycler);
        this.f59428b = new k0(new SelectVideoActivity$initView$4(this));
        RecyclerView recyclerView = this.f59427a;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager((Context) this, 4, 1, false));
        }
        RecyclerView recyclerView2 = this.f59427a;
        if (recyclerView2 != null) {
            recyclerView2.addItemDecoration(new f(a0.a(2.0f)));
        }
        RecyclerView recyclerView3 = this.f59427a;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.f59428b);
        }
        j1 j1Var = new j1(this);
        String name = PreviewVideoBean.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, j1Var);
    }

    /* access modifiers changed from: private */
    public final void s0(int i11) {
        boolean z10;
        int i12;
        int f11 = RangesKt.f(i11, 0);
        TextView textView = ((k) getMViewBinding()).f61979c;
        Intrinsics.g(textView, "selectNumTV");
        if (f11 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i12 = 0;
        } else {
            i12 = 8;
        }
        textView.setVisibility(i12);
        ((k) getMViewBinding()).f61979c.setText(getString(R$string.video_select_num_tips, new Object[]{Integer.valueOf(f11), Integer.valueOf(this.f59433g)}));
    }

    private final void showLoading() {
        ProgressBar progressBar = this.f59432f;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
    }

    private final void t0() {
        VsMediaInfo vsMediaInfo;
        List m11;
        k0 k0Var = this.f59428b;
        if (k0Var == null || (m11 = k0Var.m()) == null) {
            vsMediaInfo = null;
        } else {
            vsMediaInfo = (VsMediaInfo) CollectionsKt.k0(m11);
        }
        if (vsMediaInfo != null) {
            fp.a aVar = new fp.a();
            aVar.o(1);
            aVar.n(1);
            aVar.u(vsMediaInfo);
            String name = fp.a.class.getName();
            Intrinsics.g(name, "getName(...)");
            ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, aVar, 0);
        }
        finish();
    }

    /* access modifiers changed from: private */
    public final void v0() {
        ProgressBar progressBar = this.f59432f;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit w0(SelectVideoActivity selectVideoActivity, PreviewMediaConfirmEvent previewMediaConfirmEvent) {
        Intrinsics.h(previewMediaConfirmEvent, "it");
        selectVideoActivity.t0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void x0(SelectVideoActivity selectVideoActivity, View view) {
        selectVideoActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final Unit y0(SelectVideoActivity selectVideoActivity, View view) {
        Intrinsics.h(view, "it");
        selectVideoActivity.t0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void z0(View view) {
        PermissionUtils.v();
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("select_video", false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f59436j = System.currentTimeMillis();
        initView();
        initData();
        D0();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        io.reactivex.rxjava3.disposables.c cVar = this.f59435i;
        if (cVar != null) {
            cVar.dispose();
        }
    }

    /* renamed from: u0 */
    public k getViewBinding() {
        k c11 = k.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
