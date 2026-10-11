/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.PermissionUtils$b;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.R$id;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.k0;
import com.transsion.publish.api.VsMediaInfo;
import com.transsion.publish.bean.PreviewMediaConfirmEvent;
import com.transsion.publish.bean.PreviewVideoBean;
import com.transsion.publish.ui.SelectVideoActivity$a;
import com.transsion.publish.ui.SelectVideoActivity$b;
import com.transsion.publish.ui.SelectVideoActivity$initView$4;
import com.transsion.publish.ui.e1;
import com.transsion.publish.ui.f1;
import com.transsion.publish.ui.g1;
import com.transsion.publish.ui.h1;
import com.transsion.publish.ui.i1;
import com.transsion.publish.ui.j1;
import com.transsion.publish.view.CustomHeader;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hp.k;
import io.reactivex.rxjava3.android.schedulers.b;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.l;
import io.reactivex.rxjava3.core.o;
import java.util.List;
import jg.c;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import mp.f;
import qz.a;

public final class SelectVideoActivity
extends BaseActivity {
    private RecyclerView a;
    private k0 b;
    private jp.c c;
    private LinearLayout d;
    private LinearLayout e;
    private ProgressBar f;
    private int g = 1;
    private final int h;
    private io.reactivex.rxjava3.disposables.c i;
    private long j;

    public SelectVideoActivity() {
        int n8;
        this.h = n8 = y.e();
    }

    private static final Unit A0(SelectVideoActivity object, PreviewVideoBean serializable) {
        String string2 = "it";
        Intrinsics.h(serializable, string2);
        serializable = serializable.getSelect();
        if (serializable == null) {
            return Unit.a;
        }
        object = ((SelectVideoActivity)object).b;
        if (object != null) {
            ((k0)object).x((VsMediaInfo)serializable);
        }
        return Unit.a;
    }

    private final void B0() {
        Object object = this.getLogViewConfig();
        if (object != null) {
            boolean bl = true;
            ((hj.b)object).k(bl);
        }
        this.showLoading();
        this.c = object = new jp.c(this);
        object = new f1(this);
        object = io.reactivex.rxjava3.core.j.g((l)object).b(12);
        Object object2 = io.reactivex.rxjava3.android.schedulers.b.c();
        object = ((j)object).v((Scheduler)object2);
        object2 = qz.a.c();
        object = ((j)object).E((Scheduler)object2);
        object2 = new SelectVideoActivity$a(this);
        ((j)object).subscribe((o)object2);
    }

    private static final void C0(SelectVideoActivity object, io.reactivex.rxjava3.core.k k8) {
        boolean bl;
        String string2 = "emitter";
        Intrinsics.h(k8, string2);
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string3 = "SelectVideoManager";
        String string4 = "loadLocalVideo success";
        a$a.f(a$a, string3, string4, false, n8, null);
        object = ((SelectVideoActivity)object).c;
        if (object != null) {
            ((jp.c)object).a(k8);
        }
        if (!(bl = k8.isDisposed())) {
            k8.onComplete();
        }
    }

    private final void D0() {
        Object object = "android.permission.READ_EXTERNAL_STORAGE";
        Object object2 = new String[]{object};
        boolean bl = PermissionUtils.s(object2);
        if (!bl) {
            object = PermissionUtils.x(new String[]{object});
            object2 = new SelectVideoActivity$b(this);
            object = ((PermissionUtils)object).m((PermissionUtils$b)object2);
            ((PermissionUtils)object).y();
        } else {
            this.B0();
        }
    }

    public static /* synthetic */ void e0(SelectVideoActivity selectVideoActivity, io.reactivex.rxjava3.core.k k8) {
        SelectVideoActivity.C0(selectVideoActivity, k8);
    }

    public static /* synthetic */ Unit f0(SelectVideoActivity selectVideoActivity, PreviewMediaConfirmEvent previewMediaConfirmEvent) {
        return SelectVideoActivity.w0(selectVideoActivity, previewMediaConfirmEvent);
    }

    public static /* synthetic */ void g0(SelectVideoActivity selectVideoActivity, View view) {
        SelectVideoActivity.x0(selectVideoActivity, view);
    }

    public static /* synthetic */ Unit h0(SelectVideoActivity selectVideoActivity, PreviewVideoBean previewVideoBean) {
        return SelectVideoActivity.A0(selectVideoActivity, previewVideoBean);
    }

    public static /* synthetic */ Unit i0(SelectVideoActivity selectVideoActivity, View view) {
        return SelectVideoActivity.y0(selectVideoActivity, view);
    }

    private final void initData() {
        e1 e12 = new e1(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = PreviewMediaConfirmEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, e12);
    }

    private final void initView() {
        int n8 = R$id.sv_title_bar;
        Object object = (CustomHeader)this.findViewById(n8);
        Object object2 = new g1(this);
        ((CustomHeader)object).setOnBackClick((View.OnClickListener)object2);
        n8 = 0;
        object = null;
        this.s0(0);
        Object object3 = ((k)this.getMViewBinding()).b;
        Intrinsics.g(object3, "confirmTV");
        Object object4 = new h1(this);
        int n9 = 1;
        long l8 = 0L;
        jg.c.c((View)object3, l8, object4, n9, null);
        int n10 = R$id.select_video_loading;
        this.f = object2 = (ProgressBar)this.findViewById(n10);
        n10 = R$id.sv_no_content_view;
        this.d = object2 = (LinearLayout)this.findViewById(n10);
        n10 = R$id.sv_lock_view;
        this.e = object2 = (LinearLayout)this.findViewById(n10);
        n10 = R$id.sv_tv_grant;
        object2 = (TextView)this.findViewById(n10);
        if (object2 != null) {
            object3 = new i1();
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
        }
        n10 = R$id.select_video_recycler;
        this.a = object2 = (RecyclerView)this.findViewById(n10);
        object3 = new SelectVideoActivity$initView$4(this);
        this.b = object2 = new k0((Function1)object3);
        object2 = this.a;
        if (object2 != null) {
            int n11 = 4;
            int n12 = 1;
            object3 = new GridLayoutManager((Context)this, n11, n12, false);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
        }
        if ((object = this.a) != null) {
            float f9 = 2.0f;
            int n13 = a0.a(f9);
            object2 = new f(n13);
            ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        }
        if ((object = this.a) != null) {
            object2 = this.b;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
        j1 j12 = new j1(this);
        object3 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object3 = (FlowEventBus)object;
        String string2 = PreviewVideoBean.class.getName();
        Intrinsics.g(string2, "getName(...)");
        object4 = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object3).observeEvent(this, string2, (Lifecycle$State)((Object)object4), a22, false, j12);
    }

    public static /* synthetic */ void j0(View view) {
        SelectVideoActivity.z0(view);
    }

    public static final /* synthetic */ void k0(SelectVideoActivity selectVideoActivity, int n8) {
        selectVideoActivity.s0(n8);
    }

    public static final /* synthetic */ io.reactivex.rxjava3.disposables.c l0(SelectVideoActivity selectVideoActivity) {
        return selectVideoActivity.i;
    }

    public static final /* synthetic */ LinearLayout m0(SelectVideoActivity selectVideoActivity) {
        return selectVideoActivity.e;
    }

    public static final /* synthetic */ LinearLayout n0(SelectVideoActivity selectVideoActivity) {
        return selectVideoActivity.d;
    }

    public static final /* synthetic */ k0 o0(SelectVideoActivity selectVideoActivity) {
        return selectVideoActivity.b;
    }

    public static final /* synthetic */ void p0(SelectVideoActivity selectVideoActivity) {
        selectVideoActivity.v0();
    }

    public static final /* synthetic */ void q0(SelectVideoActivity selectVideoActivity) {
        selectVideoActivity.B0();
    }

    public static final /* synthetic */ void r0(SelectVideoActivity selectVideoActivity, io.reactivex.rxjava3.disposables.c c9) {
        selectVideoActivity.i = c9;
    }

    private final void s0(int n8) {
        int n9;
        int n10 = 1;
        n8 = RangesKt.f(n8, 0);
        TextView textView = ((k)this.getMViewBinding()).c;
        String string2 = "selectNumTV";
        Intrinsics.g(textView, string2);
        if (n8 > 0) {
            n9 = n10;
        } else {
            n9 = 0;
            string2 = null;
        }
        if (n9 != 0) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = 8;
        }
        textView.setVisibility(n9);
        textView = ((k)this.getMViewBinding()).c;
        n9 = R$string.video_select_num_tips;
        Object object = n8;
        Integer n11 = this.g;
        Object[] objectArray = new Object[2];
        objectArray[0] = object;
        objectArray[n10] = n11;
        object = this.getString(n9, objectArray);
        textView.setText((CharSequence)object);
    }

    private final void showLoading() {
        ProgressBar progressBar = this.f;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
    }

    private final void t0() {
        Object object = this.b;
        object = object != null && (object = ((k0)object).m()) != null ? (VsMediaInfo)CollectionsKt.k0((List)object) : null;
        if (object != null) {
            fp.a a9 = new fp.a();
            int n8 = 1;
            Object object2 = n8;
            a9.o((Integer)object2);
            Object object3 = n8;
            a9.n((Integer)object3);
            a9.u((VsMediaInfo)object);
            object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object3 = fp.a.class.getName();
            object2 = "getName(...)";
            Intrinsics.g(object3, (String)object2);
            long l8 = 0L;
            ((FlowEventBus)object).postEvent((String)object3, a9, l8);
        }
        this.finish();
    }

    private final void v0() {
        ProgressBar progressBar = this.f;
        if (progressBar != null) {
            int n8 = 8;
            progressBar.setVisibility(n8);
        }
    }

    private static final Unit w0(SelectVideoActivity selectVideoActivity, PreviewMediaConfirmEvent previewMediaConfirmEvent) {
        Intrinsics.h(previewMediaConfirmEvent, "it");
        selectVideoActivity.t0();
        return Unit.a;
    }

    private static final void x0(SelectVideoActivity selectVideoActivity, View view) {
        selectVideoActivity.finish();
    }

    private static final Unit y0(SelectVideoActivity selectVideoActivity, View view) {
        Intrinsics.h(view, "it");
        selectVideoActivity.t0();
        return Unit.a;
    }

    private static final void z0(View view) {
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
        hj.b b9 = new hj.b("select_video", false, 2, null);
        return b9;
    }

    protected void onCreate(Bundle bundle) {
        long l8;
        super.onCreate(bundle);
        this.j = l8 = System.currentTimeMillis();
        this.initView();
        this.initData();
        this.D0();
    }

    protected void onDestroy() {
        super.onDestroy();
        io.reactivex.rxjava3.disposables.c c9 = this.i;
        if (c9 != null) {
            c9.dispose();
        }
    }

    public k u0() {
        k k8 = k.c(this.getLayoutInflater());
        Intrinsics.g(k8, "inflate(...)");
        return k8;
    }
}

