/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.PermissionUtils$b;
import com.blankj.utilcode.util.a0;
import com.tn.lib.view.layoutmanager.NpaGridLayoutManager;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.R$id;
import com.transsion.publish.R$string;
import com.transsion.publish.adapter.e0;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.bean.BigImageBean;
import com.transsion.publish.bean.PreviewMediaConfirmEvent;
import com.transsion.publish.n;
import com.transsion.publish.ui.ClippingImageActivity;
import com.transsion.publish.ui.ClippingImageActivity$a;
import com.transsion.publish.ui.SelectImageActivity$a;
import com.transsion.publish.ui.SelectImageActivity$b;
import com.transsion.publish.ui.SelectImageActivity$c;
import com.transsion.publish.ui.SelectImageActivity$initView$5;
import com.transsion.publish.ui.i0;
import com.transsion.publish.ui.j0;
import com.transsion.publish.ui.k0;
import com.transsion.publish.ui.l0;
import com.transsion.publish.ui.m0;
import com.transsion.publish.ui.n0;
import com.transsion.publish.ui.o0;
import com.transsion.publish.ui.p0;
import com.transsion.publish.ui.q0;
import com.transsion.publish.view.CustomHeader;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import f.e;
import f.g$d;
import f.g$f;
import f.j;
import fp.a;
import hp.d;
import io.reactivex.rxjava3.android.schedulers.b;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.k;
import io.reactivex.rxjava3.core.l;
import io.reactivex.rxjava3.core.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import jg.c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import lg.a$a;
import mp.f;
import mp.g;

public final class SelectImageActivity
extends BaseActivity {
    public static final SelectImageActivity$a q;
    private final String a;
    private RecyclerView b;
    private e0 c;
    private jp.b d;
    private LinearLayout e;
    private LinearLayout f;
    private ProgressBar g;
    private List h;
    private io.reactivex.rxjava3.disposables.c i;
    private long j;
    private int k;
    private int l;
    private androidx.activity.result.b m;
    private androidx.activity.result.b n;
    private androidx.activity.result.b o;
    private boolean p;

    static {
        SelectImageActivity$a selectImageActivity$a;
        q = selectImageActivity$a = new SelectImageActivity$a(null);
    }

    public SelectImageActivity() {
        int n8;
        String string2;
        this.a = string2 = "ImageSelect";
        this.l = n8 = 1;
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 33;
        if (n9 >= n10) {
            n8 = 0;
            string2 = null;
        }
        this.p = n8;
    }

    private final void A0(Intent object) {
        int n8;
        int n9;
        Object object2;
        Object object3 = "clip_result";
        if (object != null && (object2 = ((Intent)object).getExtras()) != null && (n9 = ((BaseBundle)object2).containsKey((String)object3)) == 0) {
            this.finish();
            return;
        }
        if (object != null && (object = ((Intent)object).getExtras()) != null) {
            object = ((Bundle)object).getSerializable((String)object3);
        } else {
            n8 = 0;
            object = null;
        }
        if (object == null) {
            a$a.f(lg.a.a, "clip_result", "null...", false, 4, null);
            this.finish();
            return;
        }
        n9 = object instanceof PhotoEntity;
        if (n9 != 0) {
            Object object4 = lg.a.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("result:");
            ((StringBuilder)object2).append(object);
            String string2 = ((StringBuilder)object2).toString();
            int n10 = 4;
            String string3 = "clip_result";
            a$a.f((a$a)object4, string3, string2, false, n10, null);
            n9 = this.k;
            int n11 = 5;
            if (n9 != 0 && n9 != n11) {
                object2 = new Intent();
                object = ((PhotoEntity)object).getLocalPath();
                ((Intent)object2).putExtra((String)object3, (String)object);
                n8 = -1;
                this.setResult(n8, (Intent)object2);
            } else {
                object3 = new a();
                object2 = n11;
                ((a)object3).o((Integer)object2);
                n9 = 1;
                object2 = n9;
                ((a)object3).n((Integer)object2);
                object = (PhotoEntity)object;
                ((a)object3).l((PhotoEntity)object);
                object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                object2 = a.class.getName();
                object4 = "getName(...)";
                Intrinsics.g(object2, (String)object4);
                long l8 = 0L;
                ((FlowEventBus)object).postEvent((String)object2, object3, l8);
            }
        }
        this.finish();
    }

    private final void C0() {
        ProgressBar progressBar = this.g;
        if (progressBar != null) {
            int n8 = 8;
            progressBar.setVisibility(n8);
        }
        if ((progressBar = this.g) != null) {
            jg.c.g(progressBar);
        }
    }

    private final void D0() {
        Object object = this.o;
        if (object != null) {
            return;
        }
        object = new j();
        n0 n02 = new n0(this);
        this.o = object = this.registerForActivityResult((f.a)object, n02);
    }

    private static final void E0(SelectImageActivity selectImageActivity, ActivityResult parcelable) {
        Intrinsics.h(parcelable, "result");
        parcelable = parcelable.getData();
        selectImageActivity.A0((Intent)parcelable);
    }

    private static final Unit F0(SelectImageActivity selectImageActivity, PreviewMediaConfirmEvent previewMediaConfirmEvent) {
        Intrinsics.h(previewMediaConfirmEvent, "it");
        selectImageActivity.M0();
        return Unit.a;
    }

    private static final Unit G0(SelectImageActivity object, BigImageBean object2) {
        int n8;
        int n9;
        Intrinsics.h(object2, "it");
        Object object3 = ((BigImageBean)object2).getFrom();
        List list2 = null;
        if (object3 != null && (n9 = ((Integer)object3).intValue()) == (n8 = 3)) {
            object3 = ((BigImageBean)object2).getOperator();
            if (object3 != null && (n9 = ((Integer)object3).intValue()) == (n8 = 2)) {
                object2 = ((SelectImageActivity)object).c;
                if (object2 != null) {
                    ((e0)object2).n();
                }
                if ((object2 = ((SelectImageActivity)object).c) != null) {
                    ((e0)object2).x();
                }
                if ((object = ((SelectImageActivity)object).c) != null) {
                    ((RecyclerView$Adapter)object).notifyDataSetChanged();
                }
                return Unit.a;
            }
            object3 = ((SelectImageActivity)object).c;
            if (object3 != null) {
                ((e0)object3).n();
            }
            if ((object3 = ((SelectImageActivity)object).c) != null) {
                ((e0)object3).x();
            }
            if ((object3 = ((SelectImageActivity)object).c) != null) {
                list2 = ((e0)object3).q();
            }
            object2 = ((BigImageBean)object2).getSelect();
            ((SelectImageActivity)object).y0(list2, (List)object2);
            object = ((SelectImageActivity)object).c;
            if (object != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
            return Unit.a;
        }
        object3 = ((BigImageBean)object2).getFrom();
        if (object3 == null || (n9 = ((Integer)object3).intValue()) != (n8 = 1)) {
            return Unit.a;
        }
        object3 = ((BigImageBean)object2).getOperator();
        if (object3 != null && (n9 = ((Integer)object3).intValue()) == n8) {
            object3 = ((SelectImageActivity)object).c;
            if (object3 != null) {
                ((e0)object3).n();
            }
            if ((object3 = ((SelectImageActivity)object).c) != null) {
                ((e0)object3).x();
            }
            if ((object3 = ((SelectImageActivity)object).c) != null) {
                list2 = ((e0)object3).q();
            }
            object2 = ((BigImageBean)object2).getSelect();
            super.y0(list2, (List)object2);
            object = ((SelectImageActivity)object).c;
            if (object != null) {
                ((RecyclerView$Adapter)object).notifyDataSetChanged();
            }
        }
        return Unit.a;
    }

    private static final void H0(SelectImageActivity selectImageActivity, View view) {
        selectImageActivity.finish();
    }

    private static final Unit I0(SelectImageActivity selectImageActivity, View view) {
        Intrinsics.h(view, "it");
        selectImageActivity.M0();
        return Unit.a;
    }

    private static final void J0(View view) {
        PermissionUtils.v();
    }

    private final void K0() {
        Object object = this.getLogViewConfig();
        if (object != null) {
            boolean bl = true;
            ((hj.b)object).k(bl);
        }
        this.showLoading();
        this.d = object = new jp.b(this);
        object = new m0(this);
        object = io.reactivex.rxjava3.core.j.g((l)object).b(12);
        Object object2 = io.reactivex.rxjava3.android.schedulers.b.c();
        object = ((io.reactivex.rxjava3.core.j)object).v((Scheduler)object2);
        object2 = qz.a.c();
        object = ((io.reactivex.rxjava3.core.j)object).E((Scheduler)object2);
        object2 = new SelectImageActivity$b(this);
        ((io.reactivex.rxjava3.core.j)object).subscribe((o)object2);
    }

    private static final void L0(SelectImageActivity object, k k8) {
        boolean bl;
        String string2 = "emitter";
        Intrinsics.h(k8, string2);
        a$a a$a = lg.a.a;
        int n8 = 4;
        String string3 = "SelectVideoManager";
        String string4 = "loadLocalVideo success";
        a$a.f(a$a, string3, string4, false, n8, null);
        object = ((SelectImageActivity)object).d;
        if (object != null) {
            ((jp.b)object).a(k8);
        }
        if (!(bl = k8.isDisposed())) {
            k8.onComplete();
        }
    }

    private final void M0() {
        int n8;
        Object object = this.c;
        object = object != null ? ((e0)object).r() : null;
        Collection collection = object;
        collection = (Collection)object;
        if (collection != null && (n8 = collection.isEmpty()) == 0) {
            n8 = this.k;
            String string2 = null;
            if (n8 == 0) {
                object = new a();
                Object object2 = 0;
                ((a)object).o((Integer)object2);
                n8 = 1;
                object2 = n8;
                ((a)object).n((Integer)object2);
                collection = CollectionsKt.U0(collection);
                ((a)object).r((List)collection);
                collection = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                object2 = a.class.getName();
                string2 = "getName(...)";
                Intrinsics.g(object2, string2);
                long l8 = 0L;
                ((FlowEventBus)((Object)collection)).postEvent((String)object2, object, l8);
                this.finish();
            } else if ((object = ((PhotoEntity)object.get(0)).getLocalPath()) != null) {
                int n9 = this.k;
                this.P0((String)object, n9);
            }
            return;
        }
        this.finish();
    }

    private final void N0(List object) {
        boolean bl;
        a a9 = new a();
        Object object2 = this.k;
        a9.o((Integer)object2);
        int n8 = 1;
        Object object3 = n8;
        a9.n((Integer)object3);
        object3 = new ArrayList();
        a9.r((List)object3);
        object = object.iterator();
        while (bl = object.hasNext()) {
            object3 = (Uri)object.next();
            Object object4 = new PhotoEntity();
            Object object5 = mp.g.a.b(this, (Uri)object3);
            if (object5 != null) {
                String string2 = ((gp.a)object5).c();
                ((PhotoEntity)object4).setLocalPath(string2);
                string2 = ((gp.a)object5).e();
                ((PhotoEntity)object4).setImageTitle(string2);
                int n9 = ((gp.a)object5).f();
                ((PhotoEntity)object4).setWidth(n9);
                n9 = ((gp.a)object5).b();
                ((PhotoEntity)object4).setHeight(n9);
                long l8 = ((gp.a)object5).d();
                ((PhotoEntity)object4).setImageSize(l8);
            }
            if ((object5 = a9.h()) != null) {
                object5.add(object4);
            }
            object4 = Result.Companion;
            object4 = ((Context)this).getContentResolver();
            ((ContentResolver)object4).takePersistableUriPermission((Uri)object3, n8);
            object3 = Unit.a;
            try {
                Result.constructor-impl(object3);
            }
            catch (Throwable throwable) {
                object4 = Result.Companion;
                object3 = ResultKt.a(throwable);
                Result.constructor-impl(object3);
            }
        }
        object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = a.class.getName();
        Intrinsics.g(object2, "getName(...)");
        ((FlowEventBus)object).postEvent((String)object2, a9, 0L);
        this.finish();
    }

    private final void O0() {
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 34;
        Object object = n8 >= n9 ? "android.permission.READ_MEDIA_VISUAL_USER_SELECTED" : (n8 >= (n9 = 33) ? "android.permission.READ_MEDIA_IMAGES" : "android.permission.READ_EXTERNAL_STORAGE");
        Object object2 = new String[]{object};
        n9 = PermissionUtils.s(object2) ? 1 : 0;
        if (n9 == 0) {
            object = PermissionUtils.x(new String[]{object});
            object2 = new SelectImageActivity$c(this);
            object = ((PermissionUtils)object).m((PermissionUtils$b)object2);
            ((PermissionUtils)object).y();
        } else {
            this.K0();
        }
    }

    private final void P0(String string2, int n8) {
        ClippingImageActivity$a clippingImageActivity$a = ClippingImageActivity.j;
        androidx.activity.result.b b9 = this.o;
        clippingImageActivity$a.a(this, string2, n8, b9);
    }

    private final void Q0() {
        int n8 = this.l;
        int n9 = 1;
        if (n8 > n9) {
            Object object = new e(n8);
            Object object2 = new p0(this);
            this.m = object2 = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
            if (object2 != null) {
                object = g$d.a;
                int n10 = 14;
                object = androidx.activity.result.f.b((g$f)object, 0, false, null, n10, null);
                ((androidx.activity.result.b)object2).a(object);
            }
        } else {
            Object object = new f.b();
            Object object3 = new q0(this);
            this.n = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object3);
            if (object != null) {
                object3 = "image/*";
                ((androidx.activity.result.b)object).a(object3);
            }
        }
    }

    private static final void R0(SelectImageActivity selectImageActivity, List list2) {
        Intrinsics.h(list2, "data");
        a$a a$a = lg.a.a;
        String string2 = selectImageActivity.a;
        int n8 = selectImageActivity.k;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("imageSelect keyType:");
        charSequence.append(n8);
        charSequence.append(", data\uff1a");
        charSequence.append(list2);
        charSequence = charSequence.toString();
        a$a.f(a$a, string2, (String)charSequence, false, 4, null);
        selectImageActivity.N0(list2);
    }

    private static final void S0(SelectImageActivity selectImageActivity, Uri object) {
        Object object2 = lg.a.a;
        String string2 = selectImageActivity.a;
        int n8 = selectImageActivity.k;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "singleSelect keyType:";
        stringBuilder.append(string3);
        stringBuilder.append(n8);
        stringBuilder.append(", uri\uff1a");
        stringBuilder.append(object);
        String string4 = stringBuilder.toString();
        int n9 = 4;
        stringBuilder = null;
        a$a.f((a$a)object2, string2, string4, false, n9, null);
        if (object == null) {
            selectImageActivity.finish();
            return;
        }
        int n10 = selectImageActivity.k;
        if (n10 == 0) {
            object = CollectionsKt.e(object);
            selectImageActivity.N0((List)object);
        } else {
            object2 = mp.g.a;
            if ((object = ((g)object2).b(selectImageActivity, (Uri)object)) != null && (object = ((gp.a)object).c()) != null) {
                n10 = selectImageActivity.k;
                selectImageActivity.P0((String)object, n10);
            }
        }
    }

    public static /* synthetic */ void e0(SelectImageActivity selectImageActivity, Uri uri) {
        SelectImageActivity.S0(selectImageActivity, uri);
    }

    public static /* synthetic */ void f0(SelectImageActivity selectImageActivity, List list2) {
        SelectImageActivity.R0(selectImageActivity, list2);
    }

    public static /* synthetic */ void g0(View view) {
        SelectImageActivity.J0(view);
    }

    public static /* synthetic */ void h0(SelectImageActivity selectImageActivity, View view) {
        SelectImageActivity.H0(selectImageActivity, view);
    }

    public static /* synthetic */ Unit i0(SelectImageActivity selectImageActivity, PreviewMediaConfirmEvent previewMediaConfirmEvent) {
        return SelectImageActivity.F0(selectImageActivity, previewMediaConfirmEvent);
    }

    private final void initData() {
        o0 o02 = new o0(this);
        FlowEventBus flowEventBus = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        String string2 = PreviewMediaConfirmEvent.class.getName();
        Intrinsics.g(string2, "getName(...)");
        Lifecycle$State lifecycle$State = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        flowEventBus.observeEvent(this, string2, lifecycle$State, a22, false, o02);
    }

    private final void initView() {
        Object object;
        int n9;
        Object object2 = this.h;
        Object object3 = null;
        if (object2 != null) {
            object2 = ((Iterable)object2).iterator();
            while ((n9 = object2.hasNext()) != 0) {
                object = (PhotoEntity)object2.next();
                boolean n8 = ((PhotoEntity)object).isAdd();
                if (!n8) continue;
                object3 = object;
            }
        }
        if (object3 != null && (object2 = this.h) != null) {
            object2.remove(object3);
        }
        int n8 = R$id.sv_title_bar;
        object2 = (CustomHeader)this.findViewById(n8);
        object3 = new i0(this);
        ((CustomHeader)object2).setOnBackClick((View.OnClickListener)object3);
        object2 = this.h;
        object3 = null;
        if (object2 != null) {
            n8 = object2.size();
        } else {
            n8 = 0;
            object2 = null;
        }
        this.z0(n8);
        object = ((d)this.getMViewBinding()).b;
        Intrinsics.g(object, "confirmTV");
        Object object4 = new j0(this);
        int n10 = 1;
        long l8 = 0L;
        jg.c.c((View)object, l8, object4, n10, null);
        n8 = R$id.select_video_loading;
        this.g = object2 = (ProgressBar)this.findViewById(n8);
        n8 = R$id.sv_no_content_view;
        this.e = object2 = (LinearLayout)this.findViewById(n8);
        n8 = R$id.sv_lock_view;
        this.f = object2 = (LinearLayout)this.findViewById(n8);
        n8 = R$id.sv_tv_grant;
        object2 = (TextView)this.findViewById(n8);
        if (object2 != null) {
            object = new k0();
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        n8 = R$id.select_video_recycler;
        this.b = object2 = (RecyclerView)this.findViewById(n8);
        object = new SelectImageActivity$initView$5(this);
        this.c = object2 = new e0((Function1)object);
        n9 = this.k;
        ((e0)object2).y(n9, this);
        object2 = this.c;
        if (object2 != null) {
            n9 = this.l;
            ((e0)object2).z(n9);
        }
        if ((object2 = this.b) != null) {
            int n11 = 4;
            int n12 = 1;
            object = new NpaGridLayoutManager((Context)this, n11, n12, false);
            ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object);
        }
        if ((object2 = this.b) != null) {
            float f9 = 2.0f;
            n9 = a0.a(f9);
            object3 = new f(n9);
            ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
        }
        if ((object2 = this.b) != null) {
            object3 = this.c;
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        }
        l0 l02 = new l0(this);
        object = object2 = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object = (FlowEventBus)object2;
        String string2 = BigImageBean.class.getName();
        Intrinsics.g(string2, "getName(...)");
        object4 = Lifecycle$State.CREATED;
        a2 a22 = y0.c().d();
        ((FlowEventBus)object).observeEvent(this, string2, (Lifecycle$State)((Object)object4), a22, false, l02);
    }

    public static /* synthetic */ void j0(SelectImageActivity selectImageActivity, ActivityResult activityResult) {
        SelectImageActivity.E0(selectImageActivity, activityResult);
    }

    public static /* synthetic */ Unit k0(SelectImageActivity selectImageActivity, BigImageBean bigImageBean) {
        return SelectImageActivity.G0(selectImageActivity, bigImageBean);
    }

    public static /* synthetic */ void l0(SelectImageActivity selectImageActivity, k k8) {
        SelectImageActivity.L0(selectImageActivity, k8);
    }

    public static /* synthetic */ Unit m0(SelectImageActivity selectImageActivity, View view) {
        return SelectImageActivity.I0(selectImageActivity, view);
    }

    public static final /* synthetic */ void n0(SelectImageActivity selectImageActivity, List list2, List list3) {
        selectImageActivity.y0(list2, list3);
    }

    public static final /* synthetic */ void o0(SelectImageActivity selectImageActivity, int n8) {
        selectImageActivity.z0(n8);
    }

    public static final /* synthetic */ io.reactivex.rxjava3.disposables.c p0(SelectImageActivity selectImageActivity) {
        return selectImageActivity.i;
    }

    public static final /* synthetic */ LinearLayout q0(SelectImageActivity selectImageActivity) {
        return selectImageActivity.f;
    }

    public static final /* synthetic */ LinearLayout r0(SelectImageActivity selectImageActivity) {
        return selectImageActivity.e;
    }

    public static final /* synthetic */ List s0(SelectImageActivity selectImageActivity) {
        return selectImageActivity.h;
    }

    private final void showLoading() {
        ProgressBar progressBar = this.g;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        if ((progressBar = this.g) != null) {
            jg.c.k(progressBar);
        }
    }

    public static final /* synthetic */ ProgressBar t0(SelectImageActivity selectImageActivity) {
        return selectImageActivity.g;
    }

    public static final /* synthetic */ e0 u0(SelectImageActivity selectImageActivity) {
        return selectImageActivity.c;
    }

    public static final /* synthetic */ void v0(SelectImageActivity selectImageActivity) {
        selectImageActivity.C0();
    }

    public static final /* synthetic */ void w0(SelectImageActivity selectImageActivity) {
        selectImageActivity.K0();
    }

    public static final /* synthetic */ void x0(SelectImageActivity selectImageActivity, io.reactivex.rxjava3.disposables.c c9) {
        selectImageActivity.i = c9;
    }

    private final void y0(List list2, List object) {
        block11: {
            boolean bl;
            Object object2;
            boolean bl2;
            block10: {
                bl2 = true;
                if (object == null) break block10;
                object2 = object;
                object2 = (Collection)((Object)object);
                bl = object2.isEmpty();
                if (bl == bl2) break block11;
            }
            object2 = list2;
            object2 = list2;
            if (object2 != null && !(bl = object2.isEmpty()) && object != null) {
                boolean bl3;
                object = ((Iterable)((Object)object)).iterator();
                bl = false;
                object2 = null;
                while (bl3 = object.hasNext()) {
                    Object object3 = object.next();
                    boolean bl4 = bl + 1;
                    if (bl < false) {
                        CollectionsKt.u();
                    }
                    object3 = (PhotoEntity)object3;
                    if (list2 != null) {
                        boolean bl5;
                        object2 = list2;
                        object2 = ((Iterable)list2).iterator();
                        while (bl5 = object2.hasNext()) {
                            String string2;
                            boolean bl6;
                            String string3;
                            Object object4 = (PhotoEntity)object2.next();
                            if (object4 != null) {
                                string3 = ((PhotoEntity)object4).getLocalPath();
                            } else {
                                bl6 = false;
                                string3 = null;
                            }
                            if (!(bl6 = Intrinsics.c(string3, string2 = ((PhotoEntity)object3).getLocalPath()))) continue;
                            ((PhotoEntity)object4).setEnableSelect(bl2);
                            object4 = this.c;
                            if (object4 == null) continue;
                            ((e0)object4).A((PhotoEntity)object3);
                        }
                    }
                    bl = bl4;
                }
            }
        }
    }

    private final void z0(int n8) {
        int n9 = 1;
        TextView textView = ((d)this.getMViewBinding()).c;
        Intrinsics.g(textView, "selectNumTV");
        int n10 = n8 > 0 ? n9 : 0;
        n10 = n10 != 0 ? 0 : 8;
        textView.setVisibility(n10);
        textView = ((d)this.getMViewBinding()).c;
        n10 = R$string.image_select_num_tips;
        Object object = n8;
        Integer n11 = this.l;
        Object[] objectArray = new Object[2];
        objectArray[0] = object;
        objectArray[n9] = n11;
        object = this.getString(n10, objectArray);
        textView.setText((CharSequence)object);
    }

    public d B0() {
        d d9 = hp.d.c(this.getLayoutInflater());
        Intrinsics.g(d9, "inflate(...)");
        return d9;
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
        hj.b b9 = new hj.b("select_image", false, 2, null);
        return b9;
    }

    protected void onActivityResult(int n8, int n9, Intent intent) {
        super.onActivityResult(n8, n9, intent);
        a$a a$a = lg.a.a;
        String string2 = this.a;
        n9 = this.k;
        Object object = intent != null ? intent.getData() : null;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "onActivityResult keyType:";
        stringBuilder.append(string3);
        stringBuilder.append(n9);
        stringBuilder.append(", requestCodeP:");
        stringBuilder.append(n8);
        String string4 = ", data:";
        stringBuilder.append(string4);
        stringBuilder.append(object);
        object = stringBuilder.toString();
        int n10 = 4;
        stringBuilder = null;
        a$a.f(a$a, string2, (String)object, false, n10, null);
        n9 = 10002;
        if (n8 != n9) {
            return;
        }
        this.A0(intent);
    }

    protected void onCreate(Bundle object) {
        int n8;
        long l8;
        super.onCreate((Bundle)object);
        this.j = l8 = System.currentTimeMillis();
        this.l = n8 = this.getIntent().getIntExtra("key_limited", 1);
        this.k = n8 = this.getIntent().getIntExtra("key_type", 0);
        object = this.getIntent();
        String string2 = "key_list";
        n8 = ((Intent)object).hasExtra(string2) ? 1 : 0;
        if (n8 != 0) {
            object = this.getIntent().getSerializableExtra(string2);
            string2 = "null cannot be cast to non-null type kotlin.collections.MutableList<com.transsion.publish.api.PhotoEntity>";
            Intrinsics.f(object, string2);
            this.h = object = TypeIntrinsics.c(object);
        }
        if ((n8 = (int)(this.p ? 1 : 0)) != 0) {
            this.initView();
            this.initData();
            this.O0();
        } else {
            this.Q0();
            n8 = com.transsion.baseui.R$id.llRootView;
            object = this.findViewById(n8);
            string2 = "findViewById(...)";
            Intrinsics.g(object, string2);
            jg.c.h((View)object);
        }
        this.D0();
    }

    protected void onDestroy() {
        super.onDestroy();
        io.reactivex.rxjava3.disposables.c c9 = this.i;
        if (c9 != null) {
            c9.dispose();
        }
        com.transsion.publish.n.b.a().d();
    }
}

