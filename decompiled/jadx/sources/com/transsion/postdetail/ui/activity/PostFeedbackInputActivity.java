package com.transsion.postdetail.ui.activity;

import android.content.Intent;
import android.os.Bundle;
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
import com.google.gson.Gson;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.postdetail.R$string;
import com.transsion.postdetail.bean.ReportConfig;
import com.transsion.postdetail.bean.ReportReason;
import com.transsion.postdetail.ui.adapter.d;
import com.transsion.postdetail.ui.adapter.h;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.upload.bean.UploadFileType;
import com.transsion.upload.bean.UploadTstTokenStorageType;
import com.transsion.usercenter.setting.labelsfeedback.i;
import com.transsion.usercenter.setting.labelsfeedback.model.FBContact;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.bean.Country;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import so.e;
import zg.c;

@SourceDebugExtension
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 >2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001aB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u0018\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH@¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J)\u0010&\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010$H\u0014¢\u0006\u0004\b&\u0010'R\u001b\u0010,\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010)\u001a\u0004\b*\u0010+R\u001b\u0010.\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010)\u001a\u0004\b-\u0010\rR\u0018\u00101\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u00100R\u001b\u00105\u001a\u0002028BX\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b3\u00104R\u001b\u00108\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010)\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0002¢\u0006\f\n\u0004\b:\u0010)\u001a\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/transsion/postdetail/ui/activity/PostFeedbackInputActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lso/e;", "Lcom/transsion/usercenter/setting/labelsfeedback/i;", "<init>", "()V", "", "D0", "", "imagePath", "H0", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "z0", "()Lso/e;", "", "isStatusDark", "()Z", "isTranslucent", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/os/Bundle;)V", "Lcom/transsion/usercenter/setting/labelsfeedback/h;", "adaptor", "e", "(Lcom/transsion/usercenter/setting/labelsfeedback/h;)V", "a", "b", "k", "Landroidx/appcompat/widget/AppCompatImageView;", "imageVIew", "c", "(Lcom/transsion/usercenter/setting/labelsfeedback/h;Landroidx/appcompat/widget/AppCompatImageView;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lxo/b;", "Lkotlin/Lazy;", "y0", "()Lxo/b;", "service", "u0", "d", "Lcom/transsion/postdetail/bean/ReportConfig;", "Lcom/transsion/postdetail/bean/ReportConfig;", "reportConfig", "Lcom/transsion/usercenter/setting/labelsfeedback/model/FbDataModel;", "v0", "()Lcom/transsion/usercenter/setting/labelsfeedback/model/FbDataModel;", "fbModel", "w0", "()Lcom/transsion/usercenter/setting/labelsfeedback/h;", "footerAdapter", "Lcom/transsion/postdetail/ui/adapter/h;", "f", "x0", "()Lcom/transsion/postdetail/ui/adapter/h;", "reasonAdapter", "g", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostFeedbackInputActivity extends BaseActivity<e> implements i {

    /* renamed from: g  reason: collision with root package name */
    public static final a f58256g = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f58257a = LazyKt.b(new h());

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f58258b = LazyKt.b(new i(this));

    /* renamed from: c  reason: collision with root package name */
    private ReportConfig f58259c;

    /* renamed from: d  reason: collision with root package name */
    private final Lazy f58260d = LazyKt.b(new j());

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f58261e = LazyKt.b(new k(this));

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f58262f = LazyKt.b(new l(this));

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements cw.a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f58263a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Continuation f58264b;

        b(Continuation continuation) {
            this.f58264b = continuation;
        }

        public void a(String str, long j11, long j12) {
            Intrinsics.h(str, "localFilePath");
        }

        public void b(String str, String str2, String str3) {
            Intrinsics.h(str, "localFilePath");
            Intrinsics.h(str2, "url");
            Intrinsics.h(str3, "bucket");
            if (!this.f58263a) {
                this.f58264b.resumeWith(Result.m1constructorimpl(str2));
                this.f58263a = true;
            }
        }

        public void c(String str, String str2, String str3, UploadTstTokenStorageType uploadTstTokenStorageType) {
            if (!this.f58263a) {
                Continuation continuation = this.f58264b;
                Result.Companion companion = Result.Companion;
                continuation.resumeWith(Result.m1constructorimpl(ResultKt.a(new Exception("upload image failed: " + str2))));
                this.f58263a = true;
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit A0(PostFeedbackInputActivity postFeedbackInputActivity, fp.a aVar) {
        List h11;
        PhotoEntity photoEntity;
        String localPath;
        Intrinsics.h(aVar, "it");
        Integer e11 = aVar.e();
        if (!(e11 == null || e11.intValue() != 0 || (h11 = aVar.h()) == null || (photoEntity = (PhotoEntity) CollectionsKt.k0(h11)) == null || (localPath = photoEntity.getLocalPath()) == null)) {
            postFeedbackInputActivity.w0().k(localPath);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void B0(PostFeedbackInputActivity postFeedbackInputActivity, View view) {
        KeyboardUtils.d(postFeedbackInputActivity);
        postFeedbackInputActivity.D0();
    }

    /* access modifiers changed from: private */
    public static final boolean C0(PostFeedbackInputActivity postFeedbackInputActivity, View view, MotionEvent motionEvent) {
        KeyboardUtils.d(postFeedbackInputActivity);
        return false;
    }

    private final void D0() {
        ReportReason reportReason;
        List<ReportReason> reasons;
        Integer h11 = x0().h();
        if (h11 != null) {
            int intValue = h11.intValue();
            ReportConfig reportConfig = this.f58259c;
            if (reportConfig == null || (reasons = reportConfig.getReasons()) == null) {
                reportReason = null;
            } else {
                reportReason = (ReportReason) CollectionsKt.l0(reasons, intValue);
            }
            if (reportReason != null) {
                u0().f63330b.setEnabled(false);
                t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new PostFeedbackInputActivity$onSubmit$1(this, reportReason, (Continuation<? super PostFeedbackInputActivity$onSubmit$1>) null), 3, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final h E0(PostFeedbackInputActivity postFeedbackInputActivity) {
        List<ReportReason> list;
        ReportConfig reportConfig = postFeedbackInputActivity.f58259c;
        if (reportConfig != null) {
            list = reportConfig.getReasons();
        } else {
            list = null;
        }
        if (list == null) {
            list = CollectionsKt.l();
        }
        h hVar = new h(list);
        hVar.m(new m(postFeedbackInputActivity));
        return hVar;
    }

    /* access modifiers changed from: private */
    public static final Unit F0(PostFeedbackInputActivity postFeedbackInputActivity, ReportReason reportReason) {
        boolean z10;
        AppCompatButton appCompatButton = postFeedbackInputActivity.u0().f63330b;
        if (reportReason != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        appCompatButton.setEnabled(z10);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final xo.b G0() {
        return (xo.b) c.f2522e.a().h(xo.b.class);
    }

    /* access modifiers changed from: private */
    public final Object H0(String str, Continuation continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.c(continuation));
        cw.c.f72861a.f(str, UploadFileType.OBJECT_NAME_IMAGE, true, new b(safeContinuation));
        Object a11 = safeContinuation.a();
        if (a11 == IntrinsicsKt.f()) {
            DebugProbesKt.c(continuation);
        }
        return a11;
    }

    /* access modifiers changed from: private */
    public static final e r0(PostFeedbackInputActivity postFeedbackInputActivity) {
        return e.c(postFeedbackInputActivity.getLayoutInflater());
    }

    /* access modifiers changed from: private */
    public static final FbDataModel s0() {
        return new FbDataModel((FbTvData) null, "report", (String) null, new FBContact((Country) null, (String) null, 2, (DefaultConstructorMarker) null), (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, 2032, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: private */
    public static final com.transsion.usercenter.setting.labelsfeedback.h t0(PostFeedbackInputActivity postFeedbackInputActivity) {
        return new com.transsion.usercenter.setting.labelsfeedback.h(postFeedbackInputActivity.v0(), postFeedbackInputActivity);
    }

    /* access modifiers changed from: private */
    public final e u0() {
        return (e) this.f58258b.getValue();
    }

    /* access modifiers changed from: private */
    public final FbDataModel v0() {
        return (FbDataModel) this.f58260d.getValue();
    }

    private final com.transsion.usercenter.setting.labelsfeedback.h w0() {
        return (com.transsion.usercenter.setting.labelsfeedback.h) this.f58261e.getValue();
    }

    private final h x0() {
        return (h) this.f58262f.getValue();
    }

    /* access modifiers changed from: private */
    public final xo.b y0() {
        return (xo.b) this.f58257a.getValue();
    }

    public void a(com.transsion.usercenter.setting.labelsfeedback.h hVar) {
        Intrinsics.h(hVar, "adaptor");
        SelectImageActivity.f59382q.a(this, 0, 1, (List) null);
    }

    public void b(com.transsion.usercenter.setting.labelsfeedback.h hVar) {
        Intrinsics.h(hVar, "adaptor");
    }

    public void c(com.transsion.usercenter.setting.labelsfeedback.h hVar, AppCompatImageView appCompatImageView) {
        Intrinsics.h(hVar, "adaptor");
        Intrinsics.h(appCompatImageView, "imageVIew");
        String imagePath = v0().getImagePath();
        if (imagePath != null) {
            Glide.with((FragmentActivity) this).load(new File(imagePath)).into((ImageView) appCompatImageView);
        }
    }

    public void e(com.transsion.usercenter.setting.labelsfeedback.h hVar) {
        Intrinsics.h(hVar, "adaptor");
        KeyboardUtils.d(this);
    }

    public void initView(Bundle bundle) {
        ReportConfig reportConfig;
        String stringExtra = getIntent().getStringExtra("extra_report_config_json");
        String str = null;
        if (stringExtra != null) {
            reportConfig = (ReportConfig) new Gson().fromJson(stringExtra, new PostFeedbackInputActivity$initView$1$type$1().getType());
        } else {
            reportConfig = null;
        }
        this.f58259c = reportConfig;
        u0().f63332d.setTitleText(R$string.post_feedback_report);
        RecyclerView recyclerView = u0().f63331c;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        ReportConfig reportConfig2 = this.f58259c;
        if (reportConfig2 != null) {
            str = reportConfig2.getTitle();
        }
        recyclerView.setAdapter(new ConcatAdapter(new d(str), x0(), w0()));
        u0().f63331c.setOnTouchListener(new e(this));
        f fVar = new f(this);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, fVar);
        u0().f63330b.setEnabled(false);
        u0().f63330b.setOnClickListener(new g(this));
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void k(com.transsion.usercenter.setting.labelsfeedback.h hVar) {
        Intrinsics.h(hVar, "adaptor");
        Navigator.w(TheRouter.c("/loginapi/select_country"), this, 100, (bg.c) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i11, int i12, Intent intent) {
        Serializable serializableExtra;
        super.onActivityResult(i11, i12, intent);
        if (i12 == -1 && i11 == 100 && intent != null && (serializableExtra = intent.getSerializableExtra("countryCode")) != null && (serializableExtra instanceof Country)) {
            w0().j((Country) serializableExtra);
        }
    }

    /* renamed from: z0 */
    public e getViewBinding() {
        return u0();
    }
}
