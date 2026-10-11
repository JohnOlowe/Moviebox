/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.R$id;
import com.transsion.publish.adapter.b0;
import com.transsion.publish.adapter.x;
import com.transsion.publish.api.AudioEntity;
import com.transsion.publish.ui.SelectMusicActivity$a;
import com.transsion.publish.ui.SelectMusicActivity$b;
import com.transsion.publish.ui.SelectMusicActivity$c;
import com.transsion.publish.ui.SelectMusicActivity$d;
import com.transsion.publish.ui.a1;
import com.transsion.publish.ui.b1;
import com.transsion.publish.ui.c1;
import com.transsion.publish.ui.z0;
import com.transsion.publish.view.CustomHeader;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import hp.f;
import io.reactivex.rxjava3.android.schedulers.b;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.k;
import io.reactivex.rxjava3.core.l;
import io.reactivex.rxjava3.core.o;
import io.reactivex.rxjava3.disposables.c;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import mp.d;
import qz.a;

public final class SelectMusicActivity
extends BaseActivity {
    public static final SelectMusicActivity$a k;
    private RecyclerView a;
    private b0 b;
    private jp.a c;
    private LinearLayout d;
    private LinearLayout e;
    private ProgressBar f;
    private d g;
    private final String h;
    private c i;
    private String j;

    static {
        SelectMusicActivity$a selectMusicActivity$a;
        k = selectMusicActivity$a = new SelectMusicActivity$a(null);
    }

    public SelectMusicActivity() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        String string2 = n8 < n9 ? "android.permission.WRITE_EXTERNAL_STORAGE" : "android.permission.READ_MEDIA_AUDIO";
        this.h = string2;
    }

    private static final void A0(SelectMusicActivity object, k k8) {
        boolean bl;
        String string2 = "emitter";
        Intrinsics.h(k8, string2);
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string3 = "SelectMusicManager";
        String string4 = "loadLocalMusic success";
        a$a.f(a$a, string3, string4, false, n8, null);
        object = ((SelectMusicActivity)object).c;
        if (object != null) {
            ((jp.a)object).a(k8);
        }
        if (!(bl = k8.isDisposed())) {
            k8.onComplete();
        }
    }

    private final void B0() {
        Object object = this.b;
        object = object != null ? ((b0)object).i() : null;
        if (object == null) {
            this.finish();
            return;
        }
        fp.a a9 = new fp.a();
        Object object2 = 2;
        a9.o((Integer)object2);
        object2 = 1;
        a9.n((Integer)object2);
        a9.k((AudioEntity)object);
        object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = fp.a.class.getName();
        Intrinsics.g(object2, "getName(...)");
        ((FlowEventBus)object).postEvent((String)object2, a9, 0L);
        this.finish();
    }

    private final void C0() {
        Object object = this.h;
        boolean bl = PermissionUtils.s((String[])(object = new String[]{object}));
        if (!bl) {
            object = this.h;
            object = PermissionUtils.x(new String[]{object});
            SelectMusicActivity$d selectMusicActivity$d = new SelectMusicActivity$d(this);
            object = ((PermissionUtils)object).m(selectMusicActivity$d);
            ((PermissionUtils)object).y();
        } else {
            this.z0();
        }
    }

    public static /* synthetic */ void e0(SelectMusicActivity selectMusicActivity, View view) {
        SelectMusicActivity.w0(selectMusicActivity, view);
    }

    public static /* synthetic */ void f0(SelectMusicActivity selectMusicActivity, View view) {
        SelectMusicActivity.x0(selectMusicActivity, view);
    }

    public static /* synthetic */ void g0(View view) {
        SelectMusicActivity.y0(view);
    }

    public static /* synthetic */ void h0(SelectMusicActivity selectMusicActivity, k k8) {
        SelectMusicActivity.A0(selectMusicActivity, k8);
    }

    public static final /* synthetic */ c i0(SelectMusicActivity selectMusicActivity) {
        return selectMusicActivity.i;
    }

    private final void initView() {
        int n8 = R$id.sv_title_bar;
        Object object = (CustomHeader)this.findViewById(n8);
        Object object2 = new z0(this);
        ((CustomHeader)object).setOnBackClick((View.OnClickListener)object2);
        object2 = new a1(this);
        ((CustomHeader)object).setOnEditClick((View.OnClickListener)object2);
        n8 = R$id.select_video_loading;
        object = (ProgressBar)this.findViewById(n8);
        this.f = object;
        n8 = R$id.sv_no_content_view;
        object = (LinearLayout)this.findViewById(n8);
        this.d = object;
        n8 = R$id.sv_lock_view;
        object = (LinearLayout)this.findViewById(n8);
        this.e = object;
        n8 = R$id.sv_tv_grant;
        object = (TextView)this.findViewById(n8);
        if (object != null) {
            object2 = new b1();
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        n8 = R$id.select_video_recycler;
        object = (RecyclerView)this.findViewById(n8);
        this.a = object;
        this.b = object = new b0();
        object = this.a;
        if (object != null) {
            object2 = new LinearLayoutManager(this);
            ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        }
        if ((object = this.a) != null) {
            object2 = this.b;
            ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object2);
        }
        n8 = y.b();
        float f9 = 3.0f;
        int n9 = a0.a(f9) * 5;
        n8 = (n8 - n9) / 6;
        object2 = this.a;
        if (object2 != null) {
            ((View)object2).setPadding(0, 0, 0, n8);
        }
        if ((object = this.b) != null) {
            object2 = new SelectMusicActivity$b(this);
            ((b0)object).p((x)object2);
        }
    }

    public static final /* synthetic */ LinearLayout j0(SelectMusicActivity selectMusicActivity) {
        return selectMusicActivity.e;
    }

    public static final /* synthetic */ d k0(SelectMusicActivity selectMusicActivity) {
        return selectMusicActivity.g;
    }

    public static final /* synthetic */ b0 l0(SelectMusicActivity selectMusicActivity) {
        return selectMusicActivity.b;
    }

    public static final /* synthetic */ LinearLayout m0(SelectMusicActivity selectMusicActivity) {
        return selectMusicActivity.d;
    }

    public static final /* synthetic */ String n0(SelectMusicActivity selectMusicActivity) {
        return selectMusicActivity.j;
    }

    public static final /* synthetic */ RecyclerView o0(SelectMusicActivity selectMusicActivity) {
        return selectMusicActivity.a;
    }

    public static final /* synthetic */ void p0(SelectMusicActivity selectMusicActivity) {
        selectMusicActivity.v0();
    }

    public static final /* synthetic */ void q0(SelectMusicActivity selectMusicActivity) {
        selectMusicActivity.z0();
    }

    public static final /* synthetic */ void r0(SelectMusicActivity selectMusicActivity, c c9) {
        selectMusicActivity.i = c9;
    }

    public static final /* synthetic */ void s0(SelectMusicActivity selectMusicActivity, d d9) {
        selectMusicActivity.g = d9;
    }

    private final void showLoading() {
        ProgressBar progressBar = this.f;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
    }

    public static final /* synthetic */ void t0(SelectMusicActivity selectMusicActivity, String string2) {
        selectMusicActivity.j = string2;
    }

    private final void v0() {
        ProgressBar progressBar = this.f;
        if (progressBar != null) {
            int n8 = 8;
            progressBar.setVisibility(n8);
        }
    }

    private static final void w0(SelectMusicActivity selectMusicActivity, View view) {
        selectMusicActivity.finish();
    }

    private static final void x0(SelectMusicActivity selectMusicActivity, View view) {
        selectMusicActivity.B0();
    }

    private static final void y0(View view) {
        PermissionUtils.v();
    }

    private final void z0() {
        Object object = this.getLogViewConfig();
        if (object != null) {
            boolean bl = true;
            ((hj.b)object).k(bl);
        }
        this.showLoading();
        this.c = object = new jp.a(this);
        object = new c1(this);
        object = io.reactivex.rxjava3.core.j.g((l)object).b(12);
        Object object2 = io.reactivex.rxjava3.android.schedulers.b.c();
        object = ((j)object).v((Scheduler)object2);
        object2 = qz.a.c();
        object = ((j)object).E((Scheduler)object2);
        object2 = new SelectMusicActivity$c(this);
        ((j)object).subscribe((o)object2);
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
        hj.b b9 = new hj.b("select_music", false, 2, null);
        return b9;
    }

    protected void onActivityResult(int n8, int n9, Intent intent) {
        super.onActivityResult(n8, n9, intent);
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.initView();
        this.C0();
    }

    protected void onDestroy() {
        super.onDestroy();
        Object object = this.i;
        if (object != null) {
            object.dispose();
        }
        if ((object = this.g) != null) {
            ((d)object).f();
        }
    }

    public void onPause() {
        super.onPause();
        Object object = this.g;
        if (object != null) {
            ((d)object).c();
        }
        if ((object = this.b) != null) {
            ((b0)object).o();
        }
    }

    public f u0() {
        f f9 = hp.f.c(this.getLayoutInflater());
        Intrinsics.g(f9, "inflate(...)");
        return f9;
    }
}

