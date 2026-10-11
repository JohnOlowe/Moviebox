/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.Lifecycle$State;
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
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.usercenter.R$color;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.labelsfeedback.LabelsFeedbackActivity$a;
import com.transsion.usercenter.setting.labelsfeedback.LabelsFeedbackActivity$onCreate$5;
import com.transsion.usercenter.setting.labelsfeedback.c;
import com.transsion.usercenter.setting.labelsfeedback.d;
import com.transsion.usercenter.setting.labelsfeedback.h;
import com.transsion.usercenter.setting.labelsfeedback.i;
import com.transsion.usercenter.setting.labelsfeedback.j;
import com.transsion.usercenter.setting.labelsfeedback.k;
import com.transsion.usercenter.setting.labelsfeedback.l;
import com.transsion.usercenter.setting.labelsfeedback.m;
import com.transsion.usercenter.setting.labelsfeedback.model.FBContact;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOption;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsion.usercenter.setting.labelsfeedback.n;
import com.transsion.usercenter.setting.labelsfeedback.o;
import com.transsion.usercenter.setting.labelsfeedback.p;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.bean.Country;
import fw.e;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import uh.b;
import uh.b$a;
import zw.a;

public final class LabelsFeedbackActivity
extends BaseActivity
implements d,
i,
a {
    public static final LabelsFeedbackActivity$a e;
    private final Lazy a;
    private FbDataModel b;
    private final Lazy c;
    private final Lazy d;

    static {
        LabelsFeedbackActivity$a labelsFeedbackActivity$a;
        e = labelsFeedbackActivity$a = new LabelsFeedbackActivity$a(null);
    }

    public LabelsFeedbackActivity() {
        Object object = new n(this);
        this.a = object = LazyKt.b((Function0)object);
        object = new o(this);
        this.c = object = LazyKt.b((Function0)object);
        object = new p(this);
        this.d = object = LazyKt.b((Function0)object);
    }

    private final boolean A0() {
        return false;
    }

    public static /* synthetic */ c e0(LabelsFeedbackActivity labelsFeedbackActivity) {
        return LabelsFeedbackActivity.v0(labelsFeedbackActivity);
    }

    public static /* synthetic */ void f0(LabelsFeedbackActivity labelsFeedbackActivity, View view) {
        LabelsFeedbackActivity.y0(labelsFeedbackActivity, view);
    }

    public static /* synthetic */ e g0(LabelsFeedbackActivity labelsFeedbackActivity) {
        return LabelsFeedbackActivity.o0(labelsFeedbackActivity);
    }

    public static /* synthetic */ Unit h0(LabelsFeedbackActivity labelsFeedbackActivity, fp.a a9) {
        return LabelsFeedbackActivity.x0(labelsFeedbackActivity, a9);
    }

    public static /* synthetic */ h i0(LabelsFeedbackActivity labelsFeedbackActivity) {
        return LabelsFeedbackActivity.p0(labelsFeedbackActivity);
    }

    public static /* synthetic */ boolean j0(LabelsFeedbackActivity labelsFeedbackActivity, View view, MotionEvent motionEvent) {
        return LabelsFeedbackActivity.w0(labelsFeedbackActivity, view, motionEvent);
    }

    public static final /* synthetic */ c k0(LabelsFeedbackActivity labelsFeedbackActivity) {
        return labelsFeedbackActivity.s0();
    }

    public static final /* synthetic */ FbDataModel l0(LabelsFeedbackActivity labelsFeedbackActivity) {
        return labelsFeedbackActivity.b;
    }

    private final void m0(fp.a object) {
        if ((object = ((fp.a)object).h()) != null) {
            boolean bl = object.isEmpty();
            if (bl) {
                return;
            }
            h h9 = this.r0();
            object = ((PhotoEntity)object.get(0)).getLocalPath();
            h9.k((String)object);
        }
    }

    private final FbDataModel n0(Bundle bundle) {
        FbDataModel fbDataModel;
        Object object;
        LabelsFeedbackActivity labelsFeedbackActivity = this;
        Object object2 = bundle;
        if (bundle != null && (object2 = (FbDataModel)bundle.getParcelable((String)(object = "feedback_save_model"))) != null) {
            object = FbOption.Companion.a(this);
            ((FbDataModel)object2).fillOption((List)object);
            return object2;
        }
        object2 = FBSender.a.f();
        if (object2 != null) {
            object = FbOption.Companion.a(labelsFeedbackActivity);
            ((FbDataModel)object2).fillOption((List)object);
            return object2;
        }
        object2 = this.getIntent();
        object = "feedback_from_page";
        if ((object2 = ((Intent)object2).getStringExtra((String)object)) == null) {
            object2 = "SETTINGS";
        }
        Object object3 = object2;
        String string2 = this.getIntent().getStringExtra("subject_id");
        String string3 = this.getIntent().getStringExtra("ugc_video_id");
        object2 = this.getIntent();
        object = "TV_DATA";
        object2 = ((Intent)object2).getParcelableExtra((String)object);
        boolean bl = object2 instanceof FbTvData;
        Object object4 = null;
        object2 = bl ? (FbTvData)object2 : null;
        FBContact fBContact = new FBContact(null, null, 2, null);
        object = fbDataModel;
        object4 = object2;
        object2 = fbDataModel;
        fbDataModel = new FbDataModel((FbTvData)object4, (String)object3, string2, fBContact, null, null, null, null, null, string3, null, 1520, null);
        object = FbOption.Companion.a(labelsFeedbackActivity);
        fbDataModel.fillOption((List)object);
        return fbDataModel;
    }

    private static final e o0(LabelsFeedbackActivity labelsFeedbackActivity) {
        return fw.e.c(labelsFeedbackActivity.getLayoutInflater());
    }

    private static final h p0(LabelsFeedbackActivity labelsFeedbackActivity) {
        FbDataModel fbDataModel = labelsFeedbackActivity.b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            fbDataModel = null;
        }
        h h9 = new h(fbDataModel, labelsFeedbackActivity);
        return h9;
    }

    private final e q0() {
        return (e)this.a.getValue();
    }

    private final h r0() {
        return (h)this.c.getValue();
    }

    private final c s0() {
        return (c)this.d.getValue();
    }

    private final void u0() {
        KeyboardUtils.d(this);
    }

    private static final c v0(LabelsFeedbackActivity labelsFeedbackActivity) {
        FbDataModel fbDataModel = labelsFeedbackActivity.b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            fbDataModel = null;
        }
        c c9 = new c(fbDataModel);
        c9.l(labelsFeedbackActivity);
        c9.k(labelsFeedbackActivity);
        return c9;
    }

    private static final boolean w0(LabelsFeedbackActivity labelsFeedbackActivity, View view, MotionEvent motionEvent) {
        labelsFeedbackActivity.u0();
        return false;
    }

    private static final Unit x0(LabelsFeedbackActivity labelsFeedbackActivity, fp.a a9) {
        int n8;
        Intrinsics.h(a9, "it");
        Integer n9 = a9.e();
        if (n9 != null && (n8 = n9.intValue()) == 0) {
            labelsFeedbackActivity.m0(a9);
        }
        return Unit.a;
    }

    private static final void y0(LabelsFeedbackActivity labelsFeedbackActivity, View view) {
        labelsFeedbackActivity.u0();
        labelsFeedbackActivity.z0();
    }

    private final void z0() {
        long l8;
        boolean n8 = this.A0();
        if (n8) {
            return;
        }
        Object object = com.transsion.baseui.util.c.a;
        Object object2 = this.q0().c;
        int n9 = ((View)object2).getId();
        boolean bl = ((com.transsion.baseui.util.c)object).a(n9, l8 = 1000L);
        if (bl) {
            return;
        }
        object = this.b;
        n9 = 0;
        object2 = null;
        Object object3 = "model";
        if (object == null) {
            Intrinsics.z((String)object3);
            boolean bl2 = false;
            object = null;
        }
        if ((object = ((FbDataModel)object).getTips()) != null) {
            object2 = uh.b.a;
            int n10 = (Integer)object;
            ((b$a)object2).d(n10);
            return;
        }
        object = uh.b.a;
        int n11 = R$string.feedback_tips_send;
        ((b$a)object).d(n11);
        object = FBSender.a;
        FbDataModel fbDataModel = this.b;
        if (fbDataModel == null) {
            Intrinsics.z((String)object3);
        } else {
            object2 = fbDataModel;
        }
        object3 = this.getApplication();
        Intrinsics.g(object3, "getApplication(...)");
        ((FBSender)object).k((FbDataModel)object2, (Application)object3);
        this.finish();
    }

    public void a(h h9) {
        String string2 = "adaptor";
        Intrinsics.h(h9, string2);
        boolean bl = this.A0();
        if (bl) {
            return;
        }
        SelectImageActivity.q.a(this, 0, 1, null);
    }

    public void b(h object) {
        boolean bl;
        Intrinsics.h(object, "adaptor");
        object = this.q0().c;
        FbDataModel fbDataModel = this.b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            bl = false;
            fbDataModel = null;
        }
        bl = fbDataModel.getCanSubmit();
        ((View)object).setEnabled(bl);
    }

    public void c(h object, AppCompatImageView appCompatImageView) {
        Object object2 = "adaptor";
        Intrinsics.h(object, (String)object2);
        Intrinsics.h(appCompatImageView, "imageVIew");
        object = this.b;
        if (object == null) {
            Intrinsics.z("model");
            object = null;
        }
        if ((object = ((FbDataModel)object).getImagePath()) != null) {
            object2 = Glide.with(this);
            File file = new File((String)object);
            object = ((RequestManager)object2).load(file);
            ((RequestBuilder)object).into(appCompatImageView);
        }
    }

    public void e(h h9) {
        Intrinsics.h(h9, "adaptor");
        this.u0();
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void k(h h9) {
        Intrinsics.h(h9, "adaptor");
        Navigator.w(TheRouter.c("/loginapi/select_country"), this, 100, null, 4, null);
    }

    public void m(c object) {
        boolean bl;
        Intrinsics.h(object, "adaptor");
        this.u0();
        object = this.q0().c;
        FbDataModel fbDataModel = this.b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            bl = false;
            fbDataModel = null;
        }
        bl = fbDataModel.getCanSubmit();
        ((View)object).setEnabled(bl);
    }

    protected void onActivityResult(int n8, int n9, Intent intent) {
        Serializable serializable;
        super.onActivityResult(n8, n9, intent);
        int n10 = -1;
        if (n9 != n10) {
            return;
        }
        n9 = 100;
        if (n8 != n9) {
            return;
        }
        if (intent != null && (serializable = intent.getSerializableExtra("countryCode")) != null) {
            n9 = serializable instanceof Country;
            if (n9 == 0) {
                return;
            }
            h h9 = this.r0();
            serializable = (Country)serializable;
            h9.j((Country)serializable);
        }
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.b = object = this.n0((Bundle)object);
        object = this.q0().d;
        int bl = R$string.user_setting_feedback;
        ((TitleLayout)object).setTitleText(bl);
        object = this.q0().b;
        Object object2 = ((View)object).getContext();
        int n8 = 1;
        Object object3 = new LinearLayoutManager((Context)object2, n8, false);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object3);
        object2 = new j();
        Object object4 = this.s0();
        Object object5 = this.r0();
        RecyclerView$Adapter[] recyclerView$AdapterArray = new RecyclerView$Adapter[3];
        recyclerView$AdapterArray[0] = object2;
        recyclerView$AdapterArray[n8] = object4;
        recyclerView$AdapterArray[2] = object5;
        object3 = new ConcatAdapter(recyclerView$AdapterArray);
        ((RecyclerView)object).setAdapter((RecyclerView$Adapter)object3);
        object = this.q0().b;
        object3 = new k(this);
        ((View)object).setOnTouchListener((View.OnTouchListener)object3);
        l l8 = new l(this);
        object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        Object object6 = fp.a.class.getName();
        Intrinsics.g(object6, "getName(...)");
        object4 = Lifecycle$State.CREATED;
        object5 = y0.c().d();
        recyclerView$AdapterArray = null;
        Object object7 = this;
        ((FlowEventBus)object2).observeEvent(this, (String)object6, (Lifecycle$State)((Object)object4), (i0)object5, false, l8);
        object = this.q0().c;
        object3 = this.b;
        object2 = null;
        if (object3 == null) {
            Intrinsics.z("model");
            boolean bl2 = false;
            object3 = null;
        }
        boolean bl3 = ((FbDataModel)object3).getCanSubmit();
        ((View)object).setEnabled(bl3);
        object = this.q0().c;
        object3 = new m(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object7 = v.a(this);
        object6 = y0.c();
        object5 = new LabelsFeedbackActivity$onCreate$5(this, null);
        kotlinx.coroutines.i.d((n0)object7, (CoroutineContext)object6, null, (Function2)object5, 2, null);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        FbDataModel fbDataModel = this.b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            fbDataModel = null;
        }
        bundle.putParcelable("feedback_save_model", fbDataModel);
        super.onSaveInstanceState(bundle);
    }

    public int statusColor() {
        return R$color.pair_FFFFFF2;
    }

    public e t0() {
        return this.q0();
    }
}

