/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.KeyboardUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.ReportConfig;
import com.transsion.postdetail.bean.ReportReason;
import com.transsion.postdetail.ui.activity.PostFeedbackInputActivity$a;
import com.transsion.postdetail.ui.activity.PostFeedbackInputActivity$b;
import com.transsion.postdetail.ui.activity.PostFeedbackInputActivity$initView$1$type$1;
import com.transsion.postdetail.ui.activity.PostFeedbackInputActivity$onSubmit$1;
import com.transsion.postdetail.ui.activity.e;
import com.transsion.postdetail.ui.activity.f;
import com.transsion.postdetail.ui.activity.g;
import com.transsion.postdetail.ui.activity.h;
import com.transsion.postdetail.ui.activity.i;
import com.transsion.postdetail.ui.activity.j;
import com.transsion.postdetail.ui.activity.k;
import com.transsion.postdetail.ui.activity.l;
import com.transsion.postdetail.ui.activity.m;
import com.transsion.postdetail.ui.adapter.d;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.upload.bean.UploadFileType;
import com.transsion.usercenter.setting.labelsfeedback.model.FBContact;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.bean.Country;
import cw.c;
import fp.a;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import xo.b;

public final class PostFeedbackInputActivity
extends BaseActivity
implements com.transsion.usercenter.setting.labelsfeedback.i {
    public static final PostFeedbackInputActivity$a g;
    private final Lazy a;
    private final Lazy b;
    private ReportConfig c;
    private final Lazy d;
    private final Lazy e;
    private final Lazy f;

    static {
        PostFeedbackInputActivity$a postFeedbackInputActivity$a;
        g = postFeedbackInputActivity$a = new PostFeedbackInputActivity$a(null);
    }

    public PostFeedbackInputActivity() {
        Object object = new h();
        this.a = object = LazyKt.b((Function0)object);
        object = new i(this);
        this.b = object = LazyKt.b((Function0)object);
        object = new j();
        this.d = object = LazyKt.b((Function0)object);
        object = new k(this);
        this.e = object = LazyKt.b((Function0)object);
        object = new l(this);
        this.f = object = LazyKt.b((Function0)object);
    }

    private static final Unit A0(PostFeedbackInputActivity object, a object2) {
        int n8;
        Intrinsics.h(object2, "it");
        Integer n9 = ((a)object2).e();
        if (n9 != null && (n8 = n9.intValue()) == 0 && (object2 = ((a)object2).h()) != null && (object2 = (PhotoEntity)CollectionsKt.k0((List)object2)) != null && (object2 = ((PhotoEntity)object2).getLocalPath()) != null) {
            object = ((PostFeedbackInputActivity)object).w0();
            ((com.transsion.usercenter.setting.labelsfeedback.h)object).k((String)object2);
        }
        return Unit.a;
    }

    private static final void B0(PostFeedbackInputActivity postFeedbackInputActivity, View view) {
        KeyboardUtils.d(postFeedbackInputActivity);
        postFeedbackInputActivity.D0();
    }

    private static final boolean C0(PostFeedbackInputActivity postFeedbackInputActivity, View view, MotionEvent motionEvent) {
        KeyboardUtils.d(postFeedbackInputActivity);
        return false;
    }

    private final void D0() {
        Object object = this.x0().h();
        if (object != null) {
            int n8 = ((Number)object).intValue();
            Object object2 = this.c;
            if (object2 != null && (object2 = ((ReportConfig)object2).getReasons()) != null) {
                object = (ReportReason)CollectionsKt.l0((List)object2, n8);
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null) {
                object2 = this.u0().b;
                ((View)object2).setEnabled(false);
                LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
                PostFeedbackInputActivity$onSubmit$1 postFeedbackInputActivity$onSubmit$1 = new PostFeedbackInputActivity$onSubmit$1(this, (ReportReason)object, null);
                int n9 = 3;
                kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, postFeedbackInputActivity$onSubmit$1, n9, null);
            }
        }
    }

    private static final com.transsion.postdetail.ui.adapter.h E0(PostFeedbackInputActivity postFeedbackInputActivity) {
        Object object = postFeedbackInputActivity.c;
        object = object != null ? ((ReportConfig)object).getReasons() : null;
        if (object == null) {
            object = CollectionsKt.l();
        }
        com.transsion.postdetail.ui.adapter.h h9 = new com.transsion.postdetail.ui.adapter.h((List)object);
        object = new m(postFeedbackInputActivity);
        h9.m((Function1)object);
        return h9;
    }

    private static final Unit F0(PostFeedbackInputActivity callback, ReportReason reportReason) {
        boolean bl;
        callback = ((PostFeedbackInputActivity)callback).u0().b;
        if (reportReason != null) {
            bl = true;
        } else {
            bl = false;
            reportReason = null;
        }
        ((View)callback).setEnabled(bl);
        return Unit.a;
    }

    private static final b G0() {
        return (b)zg.c.e.a().h(b.class);
    }

    private final Object H0(String object, Continuation continuation) {
        Object object2 = IntrinsicsKt.c(continuation);
        Object object3 = new SafeContinuation((Continuation)object2);
        object2 = cw.c.a;
        UploadFileType uploadFileType = UploadFileType.OBJECT_NAME_IMAGE;
        PostFeedbackInputActivity$b postFeedbackInputActivity$b = new PostFeedbackInputActivity$b((Continuation)object3);
        boolean bl = true;
        ((c)object2).f((String)object, uploadFileType, bl, postFeedbackInputActivity$b);
        object = ((SafeContinuation)object3).a();
        object3 = IntrinsicsKt.f();
        if (object == object3) {
            DebugProbesKt.c(continuation);
        }
        return object;
    }

    public static /* synthetic */ Unit e0(PostFeedbackInputActivity postFeedbackInputActivity, a a9) {
        return PostFeedbackInputActivity.A0(postFeedbackInputActivity, a9);
    }

    public static /* synthetic */ void f0(PostFeedbackInputActivity postFeedbackInputActivity, View view) {
        PostFeedbackInputActivity.B0(postFeedbackInputActivity, view);
    }

    public static /* synthetic */ com.transsion.usercenter.setting.labelsfeedback.h g0(PostFeedbackInputActivity postFeedbackInputActivity) {
        return PostFeedbackInputActivity.t0(postFeedbackInputActivity);
    }

    public static /* synthetic */ com.transsion.postdetail.ui.adapter.h h0(PostFeedbackInputActivity postFeedbackInputActivity) {
        return PostFeedbackInputActivity.E0(postFeedbackInputActivity);
    }

    public static /* synthetic */ FbDataModel i0() {
        return PostFeedbackInputActivity.s0();
    }

    public static /* synthetic */ Unit j0(PostFeedbackInputActivity postFeedbackInputActivity, ReportReason reportReason) {
        return PostFeedbackInputActivity.F0(postFeedbackInputActivity, reportReason);
    }

    public static /* synthetic */ so.e k0(PostFeedbackInputActivity postFeedbackInputActivity) {
        return PostFeedbackInputActivity.r0(postFeedbackInputActivity);
    }

    public static /* synthetic */ b l0() {
        return PostFeedbackInputActivity.G0();
    }

    public static /* synthetic */ boolean m0(PostFeedbackInputActivity postFeedbackInputActivity, View view, MotionEvent motionEvent) {
        return PostFeedbackInputActivity.C0(postFeedbackInputActivity, view, motionEvent);
    }

    public static final /* synthetic */ so.e n0(PostFeedbackInputActivity postFeedbackInputActivity) {
        return postFeedbackInputActivity.u0();
    }

    public static final /* synthetic */ FbDataModel o0(PostFeedbackInputActivity postFeedbackInputActivity) {
        return postFeedbackInputActivity.v0();
    }

    public static final /* synthetic */ b p0(PostFeedbackInputActivity postFeedbackInputActivity) {
        return postFeedbackInputActivity.y0();
    }

    public static final /* synthetic */ Object q0(PostFeedbackInputActivity postFeedbackInputActivity, String string2, Continuation continuation) {
        return postFeedbackInputActivity.H0(string2, continuation);
    }

    private static final so.e r0(PostFeedbackInputActivity postFeedbackInputActivity) {
        return so.e.c(postFeedbackInputActivity.getLayoutInflater());
    }

    private static final FbDataModel s0() {
        FBContact fBContact = new FBContact(null, null, 2, null);
        FbDataModel fbDataModel = new FbDataModel(null, "report", null, fBContact, null, null, null, null, null, null, null, 2032, null);
        return fbDataModel;
    }

    private static final com.transsion.usercenter.setting.labelsfeedback.h t0(PostFeedbackInputActivity postFeedbackInputActivity) {
        FbDataModel fbDataModel = postFeedbackInputActivity.v0();
        com.transsion.usercenter.setting.labelsfeedback.h h9 = new com.transsion.usercenter.setting.labelsfeedback.h(fbDataModel, postFeedbackInputActivity);
        return h9;
    }

    private final so.e u0() {
        return (so.e)this.b.getValue();
    }

    private final FbDataModel v0() {
        return (FbDataModel)this.d.getValue();
    }

    private final com.transsion.usercenter.setting.labelsfeedback.h w0() {
        return (com.transsion.usercenter.setting.labelsfeedback.h)this.e.getValue();
    }

    private final com.transsion.postdetail.ui.adapter.h x0() {
        return (com.transsion.postdetail.ui.adapter.h)this.f.getValue();
    }

    private final b y0() {
        return (b)this.a.getValue();
    }

    public void a(com.transsion.usercenter.setting.labelsfeedback.h h9) {
        Intrinsics.h(h9, "adaptor");
        SelectImageActivity.q.a(this, 0, 1, null);
    }

    public void b(com.transsion.usercenter.setting.labelsfeedback.h h9) {
        Intrinsics.h(h9, "adaptor");
    }

    public void c(com.transsion.usercenter.setting.labelsfeedback.h object, AppCompatImageView appCompatImageView) {
        Object object2 = "adaptor";
        Intrinsics.h(object, (String)object2);
        Intrinsics.h(appCompatImageView, "imageVIew");
        object = this.v0().getImagePath();
        if (object != null) {
            object2 = Glide.with(this);
            File file = new File((String)object);
            object = ((RequestManager)object2).load(file);
            ((RequestBuilder)object).into(appCompatImageView);
        }
    }

    public void e(com.transsion.usercenter.setting.labelsfeedback.h h9) {
        Intrinsics.h(h9, "adaptor");
        KeyboardUtils.d(this);
    }

    public void initView(Bundle object) {
        Object object2;
        Object object3;
        object = null;
        int n8 = 1;
        Object object4 = this.getIntent().getStringExtra("extra_report_config_json");
        Object object5 = null;
        if (object4 != null) {
            object3 = new PostFeedbackInputActivity$initView$1$type$1();
            object3 = ((TypeToken)object3).getType();
            object2 = new Gson();
            object4 = (ReportConfig)((Gson)object2).fromJson((String)object4, (Type)object3);
        } else {
            object4 = null;
        }
        this.c = object4;
        object4 = this.u0().d;
        int n9 = R$string.post_feedback_report;
        ((TitleLayout)object4).setTitleText(n9);
        object4 = this.u0().c;
        object2 = ((View)object4).getContext();
        object3 = new LinearLayoutManager((Context)object2, n8, false);
        ((RecyclerView)object4).setLayoutManager((RecyclerView$m)object3);
        Object object6 = this.c;
        if (object6 != null) {
            object5 = ((ReportConfig)object6).getTitle();
        }
        object2 = new d((String)object5);
        object5 = this.x0();
        object6 = this.w0();
        Object object7 = new RecyclerView$Adapter[3];
        object7[0] = object2;
        object7[n8] = object5;
        object7[2] = object6;
        object3 = new ConcatAdapter((RecyclerView$Adapter)object7);
        ((RecyclerView)object4).setAdapter((RecyclerView$Adapter)object3);
        Object object8 = this.u0().c;
        object4 = new e(this);
        ((View)object8).setOnTouchListener((View.OnTouchListener)object4);
        f f9 = new f(this);
        object5 = object8 = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object5 = (FlowEventBus)object8;
        object2 = a.class.getName();
        Intrinsics.g(object2, "getName(...)");
        object6 = Lifecycle$State.CREATED;
        object7 = y0.c().d();
        object3 = this;
        ((FlowEventBus)object5).observeEvent(this, (String)object2, (Lifecycle$State)((Object)object6), (i0)object7, false, f9);
        ((View)this.u0().b).setEnabled(false);
        object = this.u0().b;
        object8 = new g(this);
        ((View)object).setOnClickListener((View.OnClickListener)object8);
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void k(com.transsion.usercenter.setting.labelsfeedback.h h9) {
        Intrinsics.h(h9, "adaptor");
        Navigator.w(TheRouter.c("/loginapi/select_country"), this, 100, null, 4, null);
    }

    protected void onActivityResult(int n8, int n9, Intent intent) {
        Serializable serializable;
        super.onActivityResult(n8, n9, intent);
        int n10 = -1;
        if (n9 == n10 && n8 == (n9 = 100) && intent != null && (serializable = intent.getSerializableExtra("countryCode")) != null && (n9 = serializable instanceof Country) != 0) {
            com.transsion.usercenter.setting.labelsfeedback.h h9 = this.w0();
            serializable = (Country)serializable;
            h9.j((Country)serializable);
        }
    }

    public so.e z0() {
        return this.u0();
    }
}

