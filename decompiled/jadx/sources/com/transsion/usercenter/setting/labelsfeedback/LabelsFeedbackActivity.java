package com.transsion.usercenter.setting.labelsfeedback;

import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.bumptech.glide.Glide;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.util.c;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.usercenter.R$color;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.labelsfeedback.model.FBContact;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOption;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import uh.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0001*B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0007J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0011J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u0011J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0015¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020\bH\u0014¢\u0006\u0004\b\"\u0010 J\u0017\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\r2\u0006\u0010$\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\r2\u0006\u0010$\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010+\u001a\u00020\r2\u0006\u0010$\u001a\u00020'H\u0016¢\u0006\u0004\b+\u0010)J\u0017\u0010,\u001a\u00020\r2\u0006\u0010$\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010)J\u001f\u0010/\u001a\u00020\r2\u0006\u0010$\u001a\u00020'2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J)\u00105\u001a\u00020\r2\u0006\u00101\u001a\u00020\u001c2\u0006\u00102\u001a\u00020\u001c2\b\u00104\u001a\u0004\u0018\u000103H\u0014¢\u0006\u0004\b5\u00106R\u001b\u00109\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b*\u00107\u001a\u0004\b8\u0010\u001aR\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b+\u0010:R\u001b\u0010>\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b/\u00107\u001a\u0004\b<\u0010=R\u001b\u0010A\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b9\u00107\u001a\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/transsion/usercenter/setting/labelsfeedback/LabelsFeedbackActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/e;", "Lcom/transsion/usercenter/setting/labelsfeedback/d;", "Lcom/transsion/usercenter/setting/labelsfeedback/i;", "Lzw/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lcom/transsion/usercenter/setting/labelsfeedback/model/FbDataModel;", "n0", "(Landroid/os/Bundle;)Lcom/transsion/usercenter/setting/labelsfeedback/model/FbDataModel;", "", "u0", "", "A0", "()Z", "Lfp/a;", "operationMenu", "m0", "(Lfp/a;)V", "z0", "isStatusDark", "isTranslucent", "t0", "()Lfw/e;", "isChangeStatusBar", "", "statusColor", "()I", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Lcom/transsion/usercenter/setting/labelsfeedback/c;", "adaptor", "m", "(Lcom/transsion/usercenter/setting/labelsfeedback/c;)V", "Lcom/transsion/usercenter/setting/labelsfeedback/h;", "e", "(Lcom/transsion/usercenter/setting/labelsfeedback/h;)V", "a", "b", "k", "Landroidx/appcompat/widget/AppCompatImageView;", "imageVIew", "c", "(Lcom/transsion/usercenter/setting/labelsfeedback/h;Landroidx/appcompat/widget/AppCompatImageView;)V", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lkotlin/Lazy;", "q0", "d", "Lcom/transsion/usercenter/setting/labelsfeedback/model/FbDataModel;", "model", "r0", "()Lcom/transsion/usercenter/setting/labelsfeedback/h;", "footerAdaptor", "s0", "()Lcom/transsion/usercenter/setting/labelsfeedback/c;", "listAdaptor", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LabelsFeedbackActivity extends BaseActivity<e> implements d, i, zw.a {

    /* renamed from: e  reason: collision with root package name */
    public static final a f69522e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f69523a = LazyKt.b(new n(this));
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public FbDataModel f69524b;

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69525c = LazyKt.b(new o(this));

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f69526d = LazyKt.b(new p(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final boolean A0() {
        return false;
    }

    private final void m0(fp.a aVar) {
        List h11 = aVar.h();
        if (h11 != null && !h11.isEmpty()) {
            r0().k(((PhotoEntity) h11.get(0)).getLocalPath());
        }
    }

    private final FbDataModel n0(Bundle bundle) {
        FbTvData fbTvData;
        FbDataModel fbDataModel;
        Bundle bundle2 = bundle;
        if (bundle2 == null || (fbDataModel = (FbDataModel) bundle2.getParcelable("feedback_save_model")) == null) {
            FbDataModel f11 = FBSender.f2150a.f();
            if (f11 != null) {
                f11.fillOption(FbOption.Companion.a(this));
                return f11;
            }
            String stringExtra = getIntent().getStringExtra("feedback_from_page");
            if (stringExtra == null) {
                stringExtra = "SETTINGS";
            }
            String str = stringExtra;
            String stringExtra2 = getIntent().getStringExtra("subject_id");
            String stringExtra3 = getIntent().getStringExtra("ugc_video_id");
            Parcelable parcelableExtra = getIntent().getParcelableExtra("TV_DATA");
            if (parcelableExtra instanceof FbTvData) {
                fbTvData = (FbTvData) parcelableExtra;
            } else {
                fbTvData = null;
            }
            FbTvData fbTvData2 = fbTvData;
            FbDataModel fbDataModel2 = r2;
            FbDataModel fbDataModel3 = new FbDataModel(fbTvData2, str, stringExtra2, new FBContact((Country) null, (String) null, 2, (DefaultConstructorMarker) null), (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, stringExtra3, (String) null, 1520, (DefaultConstructorMarker) null);
            fbDataModel2.fillOption(FbOption.Companion.a(this));
            return fbDataModel2;
        }
        fbDataModel.fillOption(FbOption.Companion.a(this));
        return fbDataModel;
    }

    /* access modifiers changed from: private */
    public static final e o0(LabelsFeedbackActivity labelsFeedbackActivity) {
        return e.c(labelsFeedbackActivity.getLayoutInflater());
    }

    /* access modifiers changed from: private */
    public static final h p0(LabelsFeedbackActivity labelsFeedbackActivity) {
        FbDataModel fbDataModel = labelsFeedbackActivity.f69524b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            fbDataModel = null;
        }
        return new h(fbDataModel, labelsFeedbackActivity);
    }

    private final e q0() {
        return (e) this.f69523a.getValue();
    }

    private final h r0() {
        return (h) this.f69525c.getValue();
    }

    /* access modifiers changed from: private */
    public final c s0() {
        return (c) this.f69526d.getValue();
    }

    private final void u0() {
        KeyboardUtils.d(this);
    }

    /* access modifiers changed from: private */
    public static final c v0(LabelsFeedbackActivity labelsFeedbackActivity) {
        FbDataModel fbDataModel = labelsFeedbackActivity.f69524b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            fbDataModel = null;
        }
        c cVar = new c(fbDataModel);
        cVar.l(labelsFeedbackActivity);
        cVar.k(labelsFeedbackActivity);
        return cVar;
    }

    /* access modifiers changed from: private */
    public static final boolean w0(LabelsFeedbackActivity labelsFeedbackActivity, View view, MotionEvent motionEvent) {
        labelsFeedbackActivity.u0();
        return false;
    }

    /* access modifiers changed from: private */
    public static final Unit x0(LabelsFeedbackActivity labelsFeedbackActivity, fp.a aVar) {
        Intrinsics.h(aVar, "it");
        Integer e11 = aVar.e();
        if (e11 != null && e11.intValue() == 0) {
            labelsFeedbackActivity.m0(aVar);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void y0(LabelsFeedbackActivity labelsFeedbackActivity, View view) {
        labelsFeedbackActivity.u0();
        labelsFeedbackActivity.z0();
    }

    private final void z0() {
        if (!A0() && !c.f52699a.a(q0().f73237c.getId(), 1000)) {
            FbDataModel fbDataModel = this.f69524b;
            FbDataModel fbDataModel2 = null;
            if (fbDataModel == null) {
                Intrinsics.z("model");
                fbDataModel = null;
            }
            Integer tips = fbDataModel.getTips();
            if (tips != null) {
                b.f35468a.d(tips.intValue());
                return;
            }
            b.f35468a.d(R$string.feedback_tips_send);
            FBSender fBSender = FBSender.f2150a;
            FbDataModel fbDataModel3 = this.f69524b;
            if (fbDataModel3 == null) {
                Intrinsics.z("model");
            } else {
                fbDataModel2 = fbDataModel3;
            }
            Application application = getApplication();
            Intrinsics.g(application, "getApplication(...)");
            fBSender.k(fbDataModel2, application);
            finish();
        }
    }

    public void a(h hVar) {
        Intrinsics.h(hVar, "adaptor");
        if (!A0()) {
            SelectImageActivity.f59382q.a(this, 0, 1, (List) null);
        }
    }

    public void b(h hVar) {
        Intrinsics.h(hVar, "adaptor");
        AppCompatButton appCompatButton = q0().f73237c;
        FbDataModel fbDataModel = this.f69524b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            fbDataModel = null;
        }
        appCompatButton.setEnabled(fbDataModel.getCanSubmit());
    }

    public void c(h hVar, AppCompatImageView appCompatImageView) {
        Intrinsics.h(hVar, "adaptor");
        Intrinsics.h(appCompatImageView, "imageVIew");
        FbDataModel fbDataModel = this.f69524b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            fbDataModel = null;
        }
        String imagePath = fbDataModel.getImagePath();
        if (imagePath != null) {
            Glide.with((FragmentActivity) this).load(new File(imagePath)).into((ImageView) appCompatImageView);
        }
    }

    public void e(h hVar) {
        Intrinsics.h(hVar, "adaptor");
        u0();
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

    public void k(h hVar) {
        Intrinsics.h(hVar, "adaptor");
        Navigator.w(TheRouter.c("/loginapi/select_country"), this, 100, (bg.c) null, 4, (Object) null);
    }

    public void m(c cVar) {
        Intrinsics.h(cVar, "adaptor");
        u0();
        AppCompatButton appCompatButton = q0().f73237c;
        FbDataModel fbDataModel = this.f69524b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            fbDataModel = null;
        }
        appCompatButton.setEnabled(fbDataModel.getCanSubmit());
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i11, int i12, Intent intent) {
        Serializable serializableExtra;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == 100 && intent != null && (serializableExtra = intent.getSerializableExtra("countryCode")) != null && (serializableExtra instanceof Country)) {
            r0().j((Country) serializableExtra);
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f69524b = n0(bundle);
        q0().f73238d.setTitleText(R$string.user_setting_feedback);
        RecyclerView recyclerView = q0().f73236b;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setAdapter(new ConcatAdapter(new j(), s0(), r0()));
        q0().f73236b.setOnTouchListener(new k(this));
        l lVar = new l(this);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, lVar);
        AppCompatButton appCompatButton = q0().f73237c;
        FbDataModel fbDataModel = this.f69524b;
        if (fbDataModel == null) {
            Intrinsics.z("model");
            fbDataModel = null;
        }
        appCompatButton.setEnabled(fbDataModel.getCanSubmit());
        q0().f73237c.setOnClickListener(new m(this));
        t1 unused = k.d(v.a(this), y0.c(), (CoroutineStart) null, new LabelsFeedbackActivity$onCreate$5(this, (Continuation<? super LabelsFeedbackActivity$onCreate$5>) null), 2, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        FbDataModel fbDataModel = this.f69524b;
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

    /* renamed from: t0 */
    public e getViewBinding() {
        return q0();
    }
}
