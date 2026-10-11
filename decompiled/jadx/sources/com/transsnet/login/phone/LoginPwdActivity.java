package com.transsnet.login.phone;

import ak.x;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import ck.h;
import com.blankj.utilcode.util.KeyboardUtils;
import com.cloud.tmc.integration.event.EventConstants;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.Credentials;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.util.q;
import com.transsion.memberapi.IPremiumApi;
import com.transsnet.login.R$string;
import com.transsnet.login.country.LoginSelectCountryActivity;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.phone.widget.LoginPwdEditText;
import com.transsnet.login.w;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.Country;
import com.transsnet.loginapi.bean.UserInfo;
import f.j;
import f.k;
import hj.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import zy.g;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u0019\u0010\u001c\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0011J\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u0019\u0010 \u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b$\u0010!J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0014¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0016H\u0016¢\u0006\u0004\b(\u0010\u0018J\u000f\u0010)\u001a\u00020\u0016H\u0016¢\u0006\u0004\b)\u0010\u0018J\u000f\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00108\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010@\u001a\u00020=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001d\u0010I\u001a\u0004\u0018\u00010D8BX\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001d\u0010N\u001a\u0004\u0018\u00010J8BX\u0002¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bL\u0010MR&\u0010S\u001a\u0012\u0012\u0004\u0012\u00020\u000e0Oj\b\u0012\u0004\u0012\u00020\u000e`P8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010U\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bT\u0010BR\u001e\u0010Z\u001a\n\u0012\u0004\u0012\u00020W\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001e\u0010]\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\\\u0010YR\u001e\u0010_\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010V8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b^\u0010YR\u0014\u0010c\u001a\u00020`8\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u00107¨\u0006f"}, d2 = {"Lcom/transsnet/login/phone/LoginPwdActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lzy/g;", "<init>", "()V", "", "initData", "J0", "b1", "O0", "Lcom/transsnet/loginapi/bean/Country;", "country", "m1", "(Lcom/transsnet/loginapi/bean/Country;)V", "", "phoneNum", "n1", "(Ljava/lang/String;)V", "D0", "showLoading", "I0", "E0", "", "C0", "()Z", "F0", "G0", "msg", "l1", "H0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "M0", "()Lzy/g;", "initView", "onResume", "onPause", "onDestroy", "isTranslucent", "isStatusDark", "getPageName", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsnet/login/phone/LoginPhoneViewModel;", "a", "Lcom/transsnet/login/phone/LoginPhoneViewModel;", "mLoginPhoneViewModel", "b", "Lcom/transsnet/loginapi/bean/Country;", "mCountry", "c", "Z", "mCheckPhoneNumFinished", "Lck/h;", "d", "Lck/h;", "mBaseLoadingDialog", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "e", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "requestBody", "f", "Ljava/lang/String;", "oldUid", "Lcom/transsion/memberapi/IPremiumApi;", "g", "Lkotlin/Lazy;", "K0", "()Lcom/transsion/memberapi/IPremiumApi;", "iMemberApi", "Lcom/transsnet/loginapi/ILoginApi;", "h", "L0", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "i", "Ljava/util/ArrayList;", "existPhoneNumList", "j", "source", "Landroidx/activity/result/b;", "Landroidx/activity/result/IntentSenderRequest;", "k", "Landroidx/activity/result/b;", "requestPhoneLaunch", "Landroid/content/Intent;", "l", "requestCountryLaunch", "m", "loginLaunch", "Ljava/lang/Runnable;", "n", "Ljava/lang/Runnable;", "mRunnable", "o", "isLoginEnable", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LoginPwdActivity extends BaseActivity<g> {

    /* renamed from: a  reason: collision with root package name */
    private LoginPhoneViewModel f72402a;

    /* renamed from: b  reason: collision with root package name */
    private Country f72403b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f72404c;

    /* renamed from: d  reason: collision with root package name */
    private h f72405d;

    /* renamed from: e  reason: collision with root package name */
    private LoginSmsCodeRequest f72406e = new LoginSmsCodeRequest();

    /* renamed from: f  reason: collision with root package name */
    private String f72407f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f72408g = LazyKt.b(new w0());

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f72409h = LazyKt.b(new c0());

    /* renamed from: i  reason: collision with root package name */
    private ArrayList f72410i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private String f72411j;

    /* renamed from: k  reason: collision with root package name */
    private androidx.activity.result.b f72412k;

    /* renamed from: l  reason: collision with root package name */
    private androidx.activity.result.b f72413l;

    /* renamed from: m  reason: collision with root package name */
    private androidx.activity.result.b f72414m;

    /* renamed from: n  reason: collision with root package name */
    private final Runnable f72415n = new d0(this);

    /* renamed from: o  reason: collision with root package name */
    private boolean f72416o;

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72419a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72419a = function1;
        }

        public final Function a() {
            return this.f72419a;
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
            this.f72419a.invoke(obj);
        }
    }

    private final boolean C0() {
        if (this.f72403b != null) {
            return true;
        }
        return false;
    }

    private final void D0() {
        try {
            HintRequest build = new HintRequest.Builder().setPhoneNumberIdentifierSupported(true).build();
            Intrinsics.g(build, "build(...)");
            PendingIntent hintPickerIntent = Credentials.getClient((Activity) this).getHintPickerIntent(build);
            Intrinsics.g(hintPickerIntent, "getHintPickerIntent(...)");
            IntentSenderRequest a11 = new IntentSenderRequest.a(hintPickerIntent).a();
            androidx.activity.result.b bVar = this.f72412k;
            if (bVar != null) {
                bVar.a(a11);
            }
        } catch (Exception unused) {
            this.f72404c = true;
            KeyboardUtils.i(((g) getMViewBinding()).f77693g);
        }
    }

    /* access modifiers changed from: private */
    public final void E0() {
        boolean z10;
        if (!C0() || !F0() || !G0()) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f72416o = z10;
    }

    private final boolean F0() {
        int i11;
        Editable text = ((g) getMViewBinding()).f77693g.getText();
        if (text != null) {
            i11 = text.length();
        } else {
            i11 = 0;
        }
        if (i11 > 0) {
            return true;
        }
        return false;
    }

    private final boolean G0() {
        return ((g) getMViewBinding()).f77694h.isCanClickNext();
    }

    /* access modifiers changed from: private */
    public final void H0() {
        ((g) getMViewBinding()).f77700n.setVisibility(8);
    }

    private final void I0() {
        h hVar = this.f72405d;
        if (hVar != null) {
            hVar.dismiss();
        }
    }

    private final void J0() {
        String str;
        showLoading();
        this.f72406e.setPhone(String.valueOf(((g) getMViewBinding()).f77693g.getText()));
        LoginSmsCodeRequest loginSmsCodeRequest = this.f72406e;
        Country country = this.f72403b;
        if (country != null) {
            str = country.getCode();
        } else {
            str = null;
        }
        loginSmsCodeRequest.setCc(str);
        ArrayList arrayList = this.f72410i;
        String cc2 = this.f72406e.getCc();
        String phone = this.f72406e.getPhone();
        if (arrayList.contains(cc2 + phone)) {
            LoginPhoneViewModel loginPhoneViewModel = this.f72402a;
            if (loginPhoneViewModel != null) {
                loginPhoneViewModel.E(this.f72406e, 2);
                return;
            }
            return;
        }
        LoginPhoneViewModel loginPhoneViewModel2 = this.f72402a;
        if (loginPhoneViewModel2 != null) {
            loginPhoneViewModel2.q(this.f72406e);
        }
    }

    private final IPremiumApi K0() {
        return (IPremiumApi) this.f72408g.getValue();
    }

    private final ILoginApi L0() {
        return (ILoginApi) this.f72409h.getValue();
    }

    /* access modifiers changed from: private */
    public static final IPremiumApi N0() {
        return (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
    }

    private final void O0() {
        this.f72413l = registerForActivityResult(new j(), new l0(this));
        this.f72412k = registerForActivityResult(new k(), new n0(this));
        this.f72414m = registerForActivityResult(new j(), new o0(this));
    }

    /* access modifiers changed from: private */
    public static final void P0(LoginPwdActivity loginPwdActivity, ActivityResult activityResult) {
        Intent data;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1 && (data = activityResult.getData()) != null) {
            Serializable serializableExtra = data.getSerializableExtra("countryCode");
            if (serializableExtra instanceof Country) {
                loginPwdActivity.m1((Country) serializableExtra);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void Q0(LoginPwdActivity loginPwdActivity, ActivityResult activityResult) {
        Intent data;
        String str;
        LoginPhoneViewModel loginPhoneViewModel;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1 && (data = activityResult.getData()) != null) {
            Credential credential = (Credential) data.getParcelableExtra(Credential.EXTRA_KEY);
            if (credential != null) {
                str = credential.getId();
            } else {
                str = null;
            }
            if (!(str == null || (loginPhoneViewModel = loginPwdActivity.f72402a) == null)) {
                loginPhoneViewModel.r(str);
            }
        }
        loginPwdActivity.f72404c = true;
    }

    /* access modifiers changed from: private */
    public static final void R0(LoginPwdActivity loginPwdActivity, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            loginPwdActivity.setResult(-1);
            loginPwdActivity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void S0(g gVar, View view) {
        TransformationMethod transformationMethod;
        int i11;
        AppCompatImageView appCompatImageView = gVar.f77691e;
        appCompatImageView.setSelected(!appCompatImageView.isSelected());
        LoginPwdEditText loginPwdEditText = gVar.f77694h;
        if (gVar.f77691e.isSelected()) {
            transformationMethod = HideReturnsTransformationMethod.getInstance();
        } else {
            transformationMethod = new bz.a();
        }
        loginPwdEditText.setTransformationMethod(transformationMethod);
        LoginPwdEditText loginPwdEditText2 = gVar.f77694h;
        Editable text = loginPwdEditText2.getText();
        if (text != null) {
            i11 = text.length();
        } else {
            i11 = 0;
        }
        loginPwdEditText2.setSelection(i11);
    }

    /* access modifiers changed from: private */
    public static final void T0(LoginPwdActivity loginPwdActivity, View view) {
        if (!loginPwdActivity.C0()) {
            uh.b.f35468a.d(R$string.login_select_country_code_tips);
        } else if (!loginPwdActivity.F0()) {
            uh.b.f35468a.d(R$string.login_phone_err);
        } else {
            loginPwdActivity.J0();
        }
    }

    /* access modifiers changed from: private */
    public static final void U0(LoginPwdActivity loginPwdActivity, View view) {
        Intent intent = new Intent();
        intent.putExtra("KEY_LOGIN_TYPE", "EMAIL");
        Unit unit = Unit.f74408a;
        loginPwdActivity.setResult(10086, intent);
        loginPwdActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void V0(LoginPwdActivity loginPwdActivity, View view) {
        String str;
        String str2;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.login_net_err);
        } else if (!loginPwdActivity.C0()) {
            loginPwdActivity.l1(loginPwdActivity.getString(R$string.login_select_country_code_tips));
        } else if (!loginPwdActivity.F0()) {
            loginPwdActivity.l1(loginPwdActivity.getString(R$string.login_phone_err));
        } else if (!loginPwdActivity.G0()) {
            loginPwdActivity.l1(loginPwdActivity.getString(R$string.login_account_err));
        } else {
            loginPwdActivity.showLoading();
            LoginSmsCodeRequest loginSmsCodeRequest = loginPwdActivity.f72406e;
            Editable text = ((g) loginPwdActivity.getMViewBinding()).f77693g.getText();
            if (text == null || (str = text.toString()) == null) {
                str = "";
            }
            loginSmsCodeRequest.setPhone(str);
            LoginSmsCodeRequest loginSmsCodeRequest2 = loginPwdActivity.f72406e;
            Country country = loginPwdActivity.f72403b;
            if (country != null) {
                str2 = country.getCode();
            } else {
                str2 = null;
            }
            loginSmsCodeRequest2.setCc(str2);
            loginPwdActivity.f72406e.setPassword(lh.a.f34404a.d(String.valueOf(((g) loginPwdActivity.getMViewBinding()).f77694h.getText())));
            LoginPhoneViewModel loginPhoneViewModel = loginPwdActivity.f72402a;
            if (loginPhoneViewModel != null) {
                loginPhoneViewModel.J(loginPwdActivity.f72406e);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void W0(LoginPwdActivity loginPwdActivity, View view) {
        loginPwdActivity.onBackPressed();
    }

    /* access modifiers changed from: private */
    public static final void X0(LoginPwdActivity loginPwdActivity, View view) {
        KeyboardUtils.d(loginPwdActivity);
    }

    /* access modifiers changed from: private */
    public static final void Y0(LoginPwdActivity loginPwdActivity, View view) {
        ((g) loginPwdActivity.getMViewBinding()).f77693g.clearFocus();
        androidx.activity.result.b bVar = loginPwdActivity.f72413l;
        if (bVar != null) {
            bVar.a(new Intent(loginPwdActivity, LoginSelectCountryActivity.class));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(LoginPwdActivity loginPwdActivity, boolean z10, String str) {
        loginPwdActivity.l1(str);
        loginPwdActivity.E0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void a1(g gVar, LoginPwdActivity loginPwdActivity, View view) {
        gVar.f77693g.setText((CharSequence) null);
        loginPwdActivity.f72406e.setPhone((String) null);
    }

    private final void b1() {
        LoginPhoneViewModel loginPhoneViewModel = (LoginPhoneViewModel) new v0((y0) this).a(LoginPhoneViewModel.class);
        this.f72402a = loginPhoneViewModel;
        if (loginPhoneViewModel != null) {
            loginPhoneViewModel.y().j(this, new b(new e0(this)));
            loginPhoneViewModel.C().j(this, new b(new f0(this)));
            loginPhoneViewModel.B().j(this, new b(new g0(this)));
            loginPhoneViewModel.A().j(this, new b(new h0(this)));
            loginPhoneViewModel.G().j(this, new b(new i0(this)));
            loginPhoneViewModel.u().j(this, new b(new j0(this)));
            loginPhoneViewModel.t().j(this, new b(new k0(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit c1(LoginPwdActivity loginPwdActivity, Country country) {
        loginPwdActivity.m1(country);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d1(LoginPwdActivity loginPwdActivity, String str) {
        loginPwdActivity.n1(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit e1(LoginPwdActivity loginPwdActivity, UserInfo userInfo) {
        IPremiumApi K0;
        loginPwdActivity.I0();
        if (userInfo != null) {
            KeyboardUtils.d(loginPwdActivity);
            loginPwdActivity.setResult(-1);
            loginPwdActivity.finish();
        }
        HashMap hashMap = new HashMap();
        hashMap.put("is_login", "true");
        String str = loginPwdActivity.f72411j;
        if (str != null) {
            hashMap.put(EventConstants.KEY_SOURCE, str);
        }
        String str2 = loginPwdActivity.f72407f;
        if (!(str2 == null || str2.length() == 0 || (K0 = loginPwdActivity.K0()) == null)) {
            String str3 = loginPwdActivity.f72407f;
            Intrinsics.e(str3);
            K0.p(str3);
        }
        i.f61672a.p(loginPwdActivity.getPageName(), hashMap);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit f1(LoginPwdActivity loginPwdActivity, String str) {
        if (str != null) {
            loginPwdActivity.l1(str);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("error_code", String.valueOf(str));
        String str2 = loginPwdActivity.f72411j;
        if (str2 != null) {
            hashMap.put(EventConstants.KEY_SOURCE, str2);
        }
        i.f61672a.p(loginPwdActivity.getPageName(), hashMap);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit g1(LoginPwdActivity loginPwdActivity, LoginSmsCodeRequest loginSmsCodeRequest) {
        loginPwdActivity.I0();
        if (loginSmsCodeRequest != null) {
            Intent intent = new Intent(loginPwdActivity, LoginPhoneCodeActivity.class);
            intent.putExtra("requestData", loginPwdActivity.f72406e);
            LoginCheckPhoneExistResult loginCheckPhoneExistResult = new LoginCheckPhoneExistResult();
            loginCheckPhoneExistResult.setReset(true);
            intent.putExtra("checkPhoneData", loginCheckPhoneExistResult);
            intent.putExtra(EventConstants.KEY_SOURCE, loginPwdActivity.f72411j);
            androidx.activity.result.b bVar = loginPwdActivity.f72414m;
            if (bVar != null) {
                bVar.a(intent);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h1(LoginPwdActivity loginPwdActivity, LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        if (loginCheckPhoneExistResult == null) {
            loginPwdActivity.I0();
        } else if (loginCheckPhoneExistResult.getExists()) {
            ArrayList arrayList = loginPwdActivity.f72410i;
            String cc2 = loginPwdActivity.f72406e.getCc();
            String phone = loginPwdActivity.f72406e.getPhone();
            arrayList.add(cc2 + phone);
            LoginPhoneViewModel loginPhoneViewModel = loginPwdActivity.f72402a;
            if (loginPhoneViewModel != null) {
                loginPhoneViewModel.E(loginPwdActivity.f72406e, 2);
            }
        } else {
            loginPwdActivity.I0();
            uh.b.f35468a.e(loginPwdActivity.getString(R$string.login_phone_not_exist));
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit i1(LoginPwdActivity loginPwdActivity, String str) {
        loginPwdActivity.l1(str);
        return Unit.f74408a;
    }

    private final void initData() {
        String str;
        int i11;
        HashMap g11;
        Intent intent = getIntent();
        if (intent == null || (str = intent.getStringExtra(EventConstants.KEY_SOURCE)) == null) {
            str = null;
        } else {
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                String str2 = (String) g11.put(EventConstants.KEY_SOURCE, str);
            }
        }
        this.f72411j = str;
        Country country = this.f72403b;
        if (country == null) {
            LoginPhoneViewModel loginPhoneViewModel = this.f72402a;
            if (loginPhoneViewModel != null) {
                loginPhoneViewModel.w();
            }
            l1(getString(R$string.login_select_country_code_tips));
        } else {
            m1(country);
        }
        String phone = this.f72406e.getPhone();
        if (phone == null) {
            D0();
        } else {
            this.f72404c = true;
        }
        ((g) getMViewBinding()).f77693g.setText(phone);
        AppCompatEditText appCompatEditText = ((g) getMViewBinding()).f77693g;
        if (phone != null) {
            i11 = phone.length();
        } else {
            i11 = 0;
        }
        appCompatEditText.setSelection(i11);
        ArrayList arrayList = this.f72410i;
        String cc2 = this.f72406e.getCc();
        String phone2 = this.f72406e.getPhone();
        arrayList.add(cc2 + phone2);
    }

    /* access modifiers changed from: private */
    public static final ILoginApi j1() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final void k1(LoginPwdActivity loginPwdActivity) {
        View view;
        String phone = loginPwdActivity.f72406e.getPhone();
        if (phone == null || phone.length() == 0) {
            view = ((g) loginPwdActivity.getMViewBinding()).f77693g;
        } else {
            view = ((g) loginPwdActivity.getMViewBinding()).f77694h;
        }
        view.clearFocus();
        view.requestFocus();
        KeyboardUtils.i(view);
    }

    private final void l1(String str) {
        if (str == null) {
            H0();
            return;
        }
        ((g) getMViewBinding()).f77700n.setText(str);
        ((g) getMViewBinding()).f77700n.setVisibility(0);
    }

    private final void m1(Country country) {
        String str;
        if (country != null) {
            this.f72403b = country;
            String country_s = country.getCountry_s();
            String code = country.getCode();
            ((g) getMViewBinding()).f77698l.setText(country_s + " + " + code);
            CharSequence text = ((g) getMViewBinding()).f77700n.getText();
            if (text != null) {
                str = text.toString();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, getString(R$string.login_select_country_code_tips))) {
                H0();
            }
        }
        E0();
    }

    private final void n1(String str) {
        ((g) getMViewBinding()).f77693g.setText(str);
    }

    private final void showLoading() {
        if (this.f72405d == null) {
            this.f72405d = new h(this);
        }
        h hVar = this.f72405d;
        if (hVar != null) {
            hVar.show();
        }
    }

    /* renamed from: M0 */
    public g getViewBinding() {
        g c11 = g.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "password_login";
    }

    public void initView(Bundle bundle) {
        Object serializableExtra = getIntent().getSerializableExtra("requestData");
        if (serializableExtra == null) {
            serializableExtra = this.f72406e;
        }
        Intrinsics.f(serializableExtra, "null cannot be cast to non-null type com.transsnet.login.phone.bean.LoginSmsCodeRequest");
        LoginSmsCodeRequest loginSmsCodeRequest = (LoginSmsCodeRequest) serializableExtra;
        this.f72406e = loginSmsCodeRequest;
        loginSmsCodeRequest.setAuthType(0);
        this.f72403b = (Country) getIntent().getSerializableExtra(PlaceTypes.COUNTRY);
        g gVar = (g) getMViewBinding();
        gVar.f77692f.setSelected(true);
        gVar.f77692f.setOnClickListener(new b0(this));
        gVar.f77688b.setOnClickListener(new m0(this));
        gVar.getRoot().setOnClickListener(new p0(this));
        gVar.f77698l.setOnClickListener(new q0(this));
        AppCompatEditText appCompatEditText = gVar.f77693g;
        Intrinsics.g(appCompatEditText, "etPhone");
        appCompatEditText.addTextChangedListener(new a(this, gVar));
        gVar.f77694h.setEnableStatusChangeListener(new r0(this));
        gVar.f77689c.setOnClickListener(new s0(gVar, this));
        gVar.f77691e.setOnClickListener(new t0(gVar));
        gVar.f77697k.setOnClickListener(new u0(this));
        AppCompatTextView appCompatTextView = gVar.f77690d;
        Intrinsics.g(appCompatTextView, "btnEmail");
        q.c(appCompatTextView, (float) com.blankj.utilcode.util.i.e(8.0f));
        gVar.f77690d.setOnClickListener(new v0(this));
        w wVar = w.f72508a;
        AppCompatTextView appCompatTextView2 = ((g) getMViewBinding()).f77699m;
        Intrinsics.g(appCompatTextView2, "tvPrivacy");
        wVar.a(this, appCompatTextView2);
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        String str;
        UserInfo i11;
        super.onCreate(bundle);
        ILoginApi L0 = L0();
        if (L0 == null || (i11 = L0.i()) == null) {
            str = null;
        } else {
            str = i11.getUserId();
        }
        this.f72407f = str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LoginPwdActivity: oldUid -> ");
        sb2.append(str);
        O0();
        b1();
        initData();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        androidx.activity.result.b bVar = this.f72412k;
        if (bVar != null) {
            bVar.c();
        }
        androidx.activity.result.b bVar2 = this.f72413l;
        if (bVar2 != null) {
            bVar2.c();
        }
        androidx.activity.result.b bVar3 = this.f72414m;
        if (bVar3 != null) {
            bVar3.c();
        }
        I0();
    }

    public void onPause() {
        super.onPause();
        ((g) getMViewBinding()).f77693g.removeCallbacks(this.f72415n);
    }

    public void onResume() {
        super.onResume();
        if (this.f72404c) {
            ((g) getMViewBinding()).f77693g.postDelayed(this.f72415n, 500);
        }
    }

    /* compiled from: source */
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginPwdActivity f72417a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ g f72418b;

        public a(LoginPwdActivity loginPwdActivity, g gVar) {
            this.f72417a = loginPwdActivity;
            this.f72418b = gVar;
        }

        public void afterTextChanged(Editable editable) {
            int i11;
            this.f72417a.E0();
            this.f72417a.H0();
            AppCompatImageButton appCompatImageButton = this.f72418b.f77689c;
            if (editable == null || editable.length() == 0) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            appCompatImageButton.setVisibility(i11);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
