package com.transsion.usercenter.setting.feedback;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.bumptech.glide.Glide;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.publish.api.PhotoEntity;
import com.transsion.publish.ui.SelectImageActivity;
import com.transsion.usercenter.R$color;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.labelsfeedback.model.FbTvData;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.loginapi.bean.Country;
import fw.i1;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.y0;
import xw.e;
import xw.f;
import xw.g;
import xw.h;
import xw.i;

@SourceDebugExtension
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00108\u001a\u0002058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u0006:"}, d2 = {"Lcom/transsion/usercenter/setting/feedback/UserSettingFeedbackActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/i1;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "isStatusDark", "()Z", "isTranslucent", "m0", "()Lfw/i1;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "initView", "t0", "w0", "l0", "n0", "Lfp/a;", "operationMenu", "v0", "(Lfp/a;)V", "a", "Lfw/i1;", "mBinding", "Lxw/c;", "b", "Lxw/c;", "mUserFeedbackViewModel", "Lcom/transsion/publish/api/PhotoEntity;", "c", "Lcom/transsion/publish/api/PhotoEntity;", "photoEntity", "", "d", "Ljava/lang/String;", "feedbackFromPage", "e", "subjectId", "Lcom/transsnet/loginapi/bean/Country;", "f", "Lcom/transsnet/loginapi/bean/Country;", "mCountry", "Landroid/text/InputFilter$LengthFilter;", "g", "Landroid/text/InputFilter$LengthFilter;", "mLengthFilter", "h", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UserSettingFeedbackActivity extends BaseActivity<i1> {

    /* renamed from: h  reason: collision with root package name */
    public static final a f69507h = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public i1 f69508a;

    /* renamed from: b  reason: collision with root package name */
    private xw.c f69509b;

    /* renamed from: c  reason: collision with root package name */
    private PhotoEntity f69510c;

    /* renamed from: d  reason: collision with root package name */
    private String f69511d = "SETTINGS";

    /* renamed from: e  reason: collision with root package name */
    private String f69512e;

    /* renamed from: f  reason: collision with root package name */
    private Country f69513f;

    /* renamed from: g  reason: collision with root package name */
    private final InputFilter.LengthFilter f69514g = new c();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class c extends InputFilter.LengthFilter {
        c() {
            super(500);
        }

        public CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) {
            int i15;
            int i16 = 0;
            if (charSequence != null) {
                try {
                    i15 = charSequence.length();
                } catch (Exception unused) {
                }
            } else {
                i15 = 0;
            }
            if (spanned != null) {
                i16 = spanned.length();
            }
            if (i15 + i16 > getMax()) {
                uh.b.f35468a.d(R$string.user_setting_feedback_max_len_tips);
            }
            return charSequence;
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69516a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69516a = function1;
        }

        public final Function a() {
            return this.f69516a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f69516a.invoke(obj);
        }
    }

    private final void initView() {
        i1 i1Var = (i1) getMViewBinding();
        this.f69508a = i1Var;
        if (i1Var != null) {
            AppCompatEditText appCompatEditText = i1Var.f73313c;
            Intrinsics.g(appCompatEditText, "etDesc");
            appCompatEditText.addTextChangedListener(new b(this));
            InputFilter[] filters = i1Var.f73313c.getFilters();
            Intrinsics.g(filters, "getFilters(...)");
            List O0 = ArraysKt.O0(filters);
            O0.add(0, this.f69514g);
            i1Var.f73313c.setFilters((InputFilter[]) O0.toArray(new InputFilter[0]));
            TitleLayout titleLayout = i1Var.f73318h;
            String string = getString(R$string.user_setting_feedback);
            Intrinsics.g(string, "getString(...)");
            titleLayout.setTitleText(string);
            i1Var.f73312b.setOnClickListener(new f(this));
            i1Var.getRoot().setOnClickListener(new g(this));
            i1Var.f73315e.setOnClickListener(new h(this));
            i1Var.f73320j.setOnClickListener(new i(this));
        }
    }

    private final void n0() {
        e eVar = new e(this);
        String name = fp.a.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, Lifecycle.State.CREATED, y0.c().d(), false, eVar);
    }

    /* access modifiers changed from: private */
    public static final Unit o0(UserSettingFeedbackActivity userSettingFeedbackActivity, fp.a aVar) {
        Intrinsics.h(aVar, "it");
        Integer e11 = aVar.e();
        if (e11 != null && e11.intValue() == 0) {
            userSettingFeedbackActivity.v0(aVar);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void p0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        Navigator.x(TheRouter.c("/profile/user_center_labels_feedback").K("feedback_from_page", "SETTINGS").I("TV_DATA", new FbTvData("1", 1, 1)), userSettingFeedbackActivity, (bg.c) null, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void q0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        KeyboardUtils.d(userSettingFeedbackActivity);
    }

    /* access modifiers changed from: private */
    public static final void r0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        SelectImageActivity.f59382q.a(userSettingFeedbackActivity, 0, 1, (List) null);
    }

    /* access modifiers changed from: private */
    public static final void s0(UserSettingFeedbackActivity userSettingFeedbackActivity, View view) {
        Navigator.w(TheRouter.c("/loginapi/select_country"), userSettingFeedbackActivity, 100, (bg.c) null, 4, (Object) null);
    }

    private final void t0() {
        xw.c cVar = (xw.c) new v0((androidx.lifecycle.y0) this).a(xw.c.class);
        cVar.f().j(this, new d(new xw.d(this)));
        this.f69509b = cVar;
    }

    /* access modifiers changed from: private */
    public static final Unit u0(UserSettingFeedbackActivity userSettingFeedbackActivity, String str) {
        if (TextUtils.isEmpty(str)) {
            userSettingFeedbackActivity.w0();
            return Unit.f74408a;
        }
        userSettingFeedbackActivity.getClass();
        uh.b.f35468a.d(R$string.upload_success);
        userSettingFeedbackActivity.l0();
        userSettingFeedbackActivity.finish();
        return Unit.f74408a;
    }

    private final void v0(fp.a aVar) {
        String localPath;
        List h11 = aVar.h();
        if (h11 != null && !h11.isEmpty()) {
            this.f69510c = (PhotoEntity) h11.get(0);
            i1 i1Var = (i1) getMViewBinding();
            AppCompatImageView appCompatImageView = i1Var.f73316f;
            Intrinsics.g(appCompatImageView, "ivAddImage");
            jg.c.g(appCompatImageView);
            PhotoEntity photoEntity = this.f69510c;
            if (photoEntity != null && (localPath = photoEntity.getLocalPath()) != null) {
                Glide.with((FragmentActivity) this).load(new File(localPath)).into((ImageView) i1Var.f73315e);
            }
        }
    }

    private final void w0() {
        l0();
        uh.b.f35468a.d(R$string.upload_failed);
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* renamed from: m0 */
    public i1 getViewBinding() {
        i1 c11 = i1.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i11, int i12, Intent intent) {
        Serializable serializableExtra;
        super.onActivityResult(i11, i12, intent);
        if (i11 == 100 && i12 == -1 && intent != null && (serializableExtra = intent.getSerializableExtra("countryCode")) != null && (serializableExtra instanceof Country)) {
            Country country = (Country) serializableExtra;
            this.f69513f = country;
            String country_s = country.getCountry_s();
            String code = country.getCode();
            ((i1) getMViewBinding()).f73320j.setText(country_s + " + " + code);
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("feedback_from_page");
        if (stringExtra == null) {
            stringExtra = "SETTINGS";
        }
        this.f69511d = stringExtra;
        this.f69512e = getIntent().getStringExtra("subject_id");
        initView();
        t0();
        n0();
    }

    private final void l0() {
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ UserSettingFeedbackActivity f69515a;

        public b(UserSettingFeedbackActivity userSettingFeedbackActivity) {
            this.f69515a = userSettingFeedbackActivity;
        }

        public void afterTextChanged(Editable editable) {
            int i11;
            AppCompatButton appCompatButton;
            AppCompatTextView appCompatTextView;
            AppCompatTextView appCompatTextView2;
            boolean z10 = true;
            if (editable != null) {
                i11 = editable.length();
            } else {
                i11 = 0;
            }
            String string = this.f69515a.getString(R$string.user_setting_feedback_max_len, new Object[]{Integer.valueOf(i11)});
            Intrinsics.g(string, "getString(...)");
            if (i11 < 500) {
                i1 k02 = this.f69515a.f69508a;
                if (!(k02 == null || (appCompatTextView2 = k02.f73319i) == null)) {
                    appCompatTextView2.setText(string);
                }
            } else {
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(androidx.core.content.b.getColor(this.f69515a, R$color.base_color_FA5546));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                spannableStringBuilder.setSpan(foregroundColorSpan, 0, 3, 33);
                i1 k03 = this.f69515a.f69508a;
                if (!(k03 == null || (appCompatTextView = k03.f73319i) == null)) {
                    appCompatTextView.setText(spannableStringBuilder);
                }
            }
            i1 k04 = this.f69515a.f69508a;
            if (k04 != null && (appCompatButton = k04.f73312b) != null) {
                if (i11 < 1) {
                    z10 = false;
                }
                appCompatButton.setEnabled(z10);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
