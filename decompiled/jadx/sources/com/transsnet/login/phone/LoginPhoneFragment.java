package com.transsnet.login.phone;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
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
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.baseui.util.q;
import com.transsnet.login.LoginActivity;
import com.transsnet.login.R$string;
import com.transsnet.login.constant.LoginType;
import com.transsnet.login.country.LoginSelectCountryActivity;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.w;
import com.transsnet.loginapi.bean.Country;
import f.k;
import hj.i;
import java.io.Serializable;
import java.util.HashMap;
import jg.c;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import zy.j;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J!\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\r\u0010\"\u001a\u00020\f¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001e\u0010A\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001e\u0010D\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010@R\u001e\u0010F\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010=8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bE\u0010@R\u0014\u0010J\u001a\u00020G8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006K"}, d2 = {"Lcom/transsnet/login/phone/LoginPhoneFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lzy/j;", "<init>", "()V", "", "initViewModel", "initLaunch", "Lcom/transsnet/loginapi/bean/Country;", "country", "H0", "(Lcom/transsnet/loginapi/bean/Country;)V", "", "phoneNum", "I0", "(Ljava/lang/String;)V", "p0", "showLoading", "q0", "Landroid/view/LayoutInflater;", "inflater", "r0", "(Landroid/view/LayoutInflater;)Lzy/j;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "onResume", "initView", "onPause", "onDestroy", "getPageName", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsnet/login/phone/LoginPhoneViewModel;", "a", "Lcom/transsnet/login/phone/LoginPhoneViewModel;", "mLoginPhoneViewModel", "b", "Lcom/transsnet/loginapi/bean/Country;", "mCountry", "", "c", "Z", "mCheckPhoneNumFinished", "Lck/h;", "d", "Lck/h;", "mBaseLoadingDialog", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "e", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "requestBody", "f", "Ljava/lang/String;", "source", "Landroidx/activity/result/b;", "Landroidx/activity/result/IntentSenderRequest;", "g", "Landroidx/activity/result/b;", "requestPhoneLaunch", "Landroid/content/Intent;", "h", "requestCountryLaunch", "i", "loginLaunch", "Ljava/lang/Runnable;", "j", "Ljava/lang/Runnable;", "mRunnable", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LoginPhoneFragment extends BaseFragment<j> {

    /* renamed from: a  reason: collision with root package name */
    private LoginPhoneViewModel f72353a;

    /* renamed from: b  reason: collision with root package name */
    private Country f72354b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f72355c;

    /* renamed from: d  reason: collision with root package name */
    private h f72356d;

    /* renamed from: e  reason: collision with root package name */
    private final LoginSmsCodeRequest f72357e = new LoginSmsCodeRequest();

    /* renamed from: f  reason: collision with root package name */
    private String f72358f;

    /* renamed from: g  reason: collision with root package name */
    private androidx.activity.result.b f72359g;

    /* renamed from: h  reason: collision with root package name */
    private androidx.activity.result.b f72360h;

    /* renamed from: i  reason: collision with root package name */
    private androidx.activity.result.b f72361i;

    /* renamed from: j  reason: collision with root package name */
    private final Runnable f72362j = new l(this);

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72365a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72365a = function1;
        }

        public final Function a() {
            return this.f72365a;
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
            this.f72365a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(LoginPhoneFragment loginPhoneFragment) {
        AppCompatEditText appCompatEditText;
        j jVar = (j) loginPhoneFragment.getMViewBinding();
        if (jVar != null && (appCompatEditText = jVar.f77720f) != null) {
            appCompatEditText.clearFocus();
            appCompatEditText.requestFocus();
            KeyboardUtils.i(appCompatEditText);
        }
    }

    /* access modifiers changed from: private */
    public static final void B0(LoginPhoneFragment loginPhoneFragment, j jVar, View view) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        String str;
        AppCompatTextView appCompatTextView3;
        AppCompatTextView appCompatTextView4;
        i.f61672a.p(loginPhoneFragment.getPageName(), new HashMap());
        if (loginPhoneFragment.f72354b == null) {
            j jVar2 = (j) loginPhoneFragment.getMViewBinding();
            if (!(jVar2 == null || (appCompatTextView4 = jVar2.f77724j) == null)) {
                appCompatTextView4.setText(R$string.login_select_country_code_tips);
            }
            j jVar3 = (j) loginPhoneFragment.getMViewBinding();
            if (jVar3 != null && (appCompatTextView3 = jVar3.f77724j) != null) {
                c.k(appCompatTextView3);
                return;
            }
            return;
        }
        Editable text = jVar.f77720f.getText();
        if (text == null || text.length() == 0) {
            j jVar4 = (j) loginPhoneFragment.getMViewBinding();
            if (!(jVar4 == null || (appCompatTextView2 = jVar4.f77724j) == null)) {
                appCompatTextView2.setText(R$string.login_phone_err);
            }
            j jVar5 = (j) loginPhoneFragment.getMViewBinding();
            if (jVar5 != null && (appCompatTextView = jVar5.f77724j) != null) {
                c.k(appCompatTextView);
            }
        } else if (m.f34545a.e()) {
            loginPhoneFragment.showLoading();
            loginPhoneFragment.f72357e.setPhone(String.valueOf(jVar.f77720f.getText()));
            LoginSmsCodeRequest loginSmsCodeRequest = loginPhoneFragment.f72357e;
            Country country = loginPhoneFragment.f72354b;
            if (country != null) {
                str = country.getCode();
            } else {
                str = null;
            }
            loginSmsCodeRequest.setCc(str);
            LoginPhoneViewModel loginPhoneViewModel = loginPhoneFragment.f72353a;
            if (loginPhoneViewModel != null) {
                loginPhoneViewModel.q(loginPhoneFragment.f72357e);
            }
        } else {
            uh.b.f35468a.d(R$string.login_net_err);
        }
    }

    /* access modifiers changed from: private */
    public static final void C0(LoginPhoneFragment loginPhoneFragment, View view) {
        loginPhoneFragment.requireActivity().finish();
    }

    /* access modifiers changed from: private */
    public static final void D0(LoginPhoneFragment loginPhoneFragment, View view) {
        KeyboardUtils.d(loginPhoneFragment.requireActivity());
    }

    /* access modifiers changed from: private */
    public static final void E0(j jVar, LoginPhoneFragment loginPhoneFragment, View view) {
        jVar.f77720f.clearFocus();
        KeyboardUtils.e(jVar.f77720f);
        androidx.activity.result.b bVar = loginPhoneFragment.f72360h;
        if (bVar != null) {
            bVar.a(new Intent(loginPhoneFragment.getContext(), LoginSelectCountryActivity.class));
        }
    }

    /* access modifiers changed from: private */
    public static final void F0(LoginPhoneFragment loginPhoneFragment, View view) {
        FragmentActivity activity = loginPhoneFragment.getActivity();
        if (activity != null && (activity instanceof LoginActivity)) {
            ((LoginActivity) activity).e0(LoginType.EMAIL);
        }
    }

    /* access modifiers changed from: private */
    public static final void G0(j jVar, View view) {
        jVar.f77720f.setText("");
        jVar.f77717c.setVisibility(8);
    }

    private final void H0(Country country) {
        CharSequence charSequence;
        j jVar;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        if (country != null) {
            this.f72354b = country;
            String str = country.getCountry_s() + " + " + country.getCode();
            j jVar2 = (j) getMViewBinding();
            if (!(jVar2 == null || (appCompatTextView3 = jVar2.f77722h) == null)) {
                appCompatTextView3.setText(str);
            }
            j jVar3 = (j) getMViewBinding();
            if (jVar3 == null || (appCompatTextView2 = jVar3.f77724j) == null) {
                charSequence = null;
            } else {
                charSequence = appCompatTextView2.getText();
            }
            if (Intrinsics.c(charSequence, getString(R$string.login_select_country_code_tips)) && (jVar = (j) getMViewBinding()) != null && (appCompatTextView = jVar.f77724j) != null) {
                c.g(appCompatTextView);
            }
        }
    }

    private final void I0(String str) {
        AppCompatEditText appCompatEditText;
        int i11;
        AppCompatEditText appCompatEditText2;
        j jVar = (j) getMViewBinding();
        if (!(jVar == null || (appCompatEditText2 = jVar.f77720f) == null)) {
            appCompatEditText2.setText(str);
        }
        j jVar2 = (j) getMViewBinding();
        if (jVar2 != null && (appCompatEditText = jVar2.f77720f) != null) {
            if (str != null) {
                i11 = str.length();
            } else {
                i11 = 0;
            }
            appCompatEditText.setSelection(i11);
        }
    }

    private final void initLaunch() {
        this.f72360h = registerForActivityResult(new f.j(), new o(this));
        this.f72359g = registerForActivityResult(new k(), new p(this));
        this.f72361i = registerForActivityResult(new f.j(), new q(this));
    }

    private final void initViewModel() {
        LoginPhoneViewModel loginPhoneViewModel = (LoginPhoneViewModel) new v0((y0) this).a(LoginPhoneViewModel.class);
        this.f72353a = loginPhoneViewModel;
        if (loginPhoneViewModel != null) {
            loginPhoneViewModel.y().j(getViewLifecycleOwner(), new b(new x(this)));
            loginPhoneViewModel.C().j(getViewLifecycleOwner(), new b(new y(this)));
            loginPhoneViewModel.G().j(getViewLifecycleOwner(), new b(new z(this, loginPhoneViewModel)));
            loginPhoneViewModel.u().j(getViewLifecycleOwner(), new b(new m(this, loginPhoneViewModel)));
            loginPhoneViewModel.t().j(this, new b(new n(this)));
        }
    }

    private final void p0() {
        AppCompatEditText appCompatEditText;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            try {
                HintRequest build = new HintRequest.Builder().setPhoneNumberIdentifierSupported(true).build();
                Intrinsics.g(build, "build(...)");
                PendingIntent hintPickerIntent = Credentials.getClient((Activity) activity).getHintPickerIntent(build);
                Intrinsics.g(hintPickerIntent, "getHintPickerIntent(...)");
                IntentSenderRequest a11 = new IntentSenderRequest.a(hintPickerIntent).a();
                androidx.activity.result.b bVar = this.f72359g;
                if (bVar != null) {
                    bVar.a(a11);
                }
            } catch (Exception unused) {
                this.f72355c = true;
                j jVar = (j) getMViewBinding();
                if (jVar != null) {
                    appCompatEditText = jVar.f77720f;
                } else {
                    appCompatEditText = null;
                }
                Intrinsics.e(appCompatEditText);
                KeyboardUtils.i(appCompatEditText);
            }
        }
    }

    private final void q0() {
        h hVar = this.f72356d;
        if (hVar != null) {
            hVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(LoginPhoneFragment loginPhoneFragment, ActivityResult activityResult) {
        Intent data;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1 && (data = activityResult.getData()) != null) {
            Serializable serializableExtra = data.getSerializableExtra("countryCode");
            if (serializableExtra instanceof Country) {
                loginPhoneFragment.H0((Country) serializableExtra);
            }
        }
    }

    private final void showLoading() {
        if (this.f72356d == null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            this.f72356d = new h(requireContext);
        }
        h hVar = this.f72356d;
        if (hVar != null) {
            hVar.show();
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(LoginPhoneFragment loginPhoneFragment, ActivityResult activityResult) {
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
            if (!(str == null || (loginPhoneViewModel = loginPhoneFragment.f72353a) == null)) {
                loginPhoneViewModel.r(str);
            }
        }
        loginPhoneFragment.f72355c = true;
    }

    /* access modifiers changed from: private */
    public static final void u0(LoginPhoneFragment loginPhoneFragment, ActivityResult activityResult) {
        FragmentActivity activity;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1 && (activity = loginPhoneFragment.getActivity()) != null) {
            activity.setResult(-1);
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final Unit v0(LoginPhoneFragment loginPhoneFragment, Country country) {
        loginPhoneFragment.H0(country);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit w0(LoginPhoneFragment loginPhoneFragment, String str) {
        loginPhoneFragment.I0(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit x0(LoginPhoneFragment loginPhoneFragment, LoginPhoneViewModel loginPhoneViewModel, LoginSmsCodeRequest loginSmsCodeRequest) {
        LoginCheckPhoneExistResult loginCheckPhoneExistResult;
        loginPhoneFragment.q0();
        if (!(loginSmsCodeRequest == null || (loginCheckPhoneExistResult = (LoginCheckPhoneExistResult) loginPhoneViewModel.u().f()) == null)) {
            Intent intent = new Intent(loginPhoneFragment.requireContext(), LoginPhoneCodeActivity.class);
            intent.putExtra("requestData", loginSmsCodeRequest);
            intent.putExtra("checkPhoneData", loginCheckPhoneExistResult);
            intent.putExtra(EventConstants.KEY_SOURCE, loginPhoneFragment.f72358f);
            androidx.activity.result.b bVar = loginPhoneFragment.f72361i;
            if (bVar != null) {
                bVar.a(intent);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit y0(LoginPhoneFragment loginPhoneFragment, LoginPhoneViewModel loginPhoneViewModel, LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        if (loginCheckPhoneExistResult == null) {
            loginPhoneFragment.q0();
        } else if (!loginCheckPhoneExistResult.getExists() || !loginCheckPhoneExistResult.getHasPassword()) {
            if (!loginCheckPhoneExistResult.getExists() || loginCheckPhoneExistResult.getHasPassword()) {
                LoginPhoneViewModel.F(loginPhoneViewModel, loginPhoneFragment.f72357e, 0, 2, (Object) null);
            } else {
                loginPhoneViewModel.E(loginPhoneFragment.f72357e, 2);
            }
            return Unit.f74408a;
        } else {
            loginPhoneFragment.q0();
            Intent intent = new Intent(loginPhoneFragment.requireContext(), LoginPwdActivity.class);
            intent.putExtra("requestData", loginPhoneFragment.f72357e);
            intent.putExtra(PlaceTypes.COUNTRY, loginPhoneFragment.f72354b);
            intent.putExtra(EventConstants.KEY_SOURCE, loginPhoneFragment.f72358f);
            androidx.activity.result.b bVar = loginPhoneFragment.f72361i;
            if (bVar != null) {
                bVar.a(intent);
            }
            com.tn.lib.widget.toast.core.h.f33286a.k(R$string.login_existed);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z0(LoginPhoneFragment loginPhoneFragment, String str) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        if (str != null) {
            j jVar = (j) loginPhoneFragment.getMViewBinding();
            if (!(jVar == null || (appCompatTextView2 = jVar.f77724j) == null)) {
                appCompatTextView2.setText(str);
            }
            j jVar2 = (j) loginPhoneFragment.getMViewBinding();
            if (!(jVar2 == null || (appCompatTextView = jVar2.f77724j) == null)) {
                c.k(appCompatTextView);
            }
        }
        return Unit.f74408a;
    }

    public final String getPageName() {
        return "phone_enter";
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public void lazyLoadData() {
        LoginPhoneViewModel loginPhoneViewModel = this.f72353a;
        if (loginPhoneViewModel != null) {
            loginPhoneViewModel.w();
        }
        p0();
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void onDestroy() {
        super.onDestroy();
        androidx.activity.result.b bVar = this.f72359g;
        if (bVar != null) {
            bVar.c();
        }
        androidx.activity.result.b bVar2 = this.f72360h;
        if (bVar2 != null) {
            bVar2.c();
        }
        androidx.activity.result.b bVar3 = this.f72361i;
        if (bVar3 != null) {
            bVar3.c();
        }
        q0();
    }

    public void onPause() {
        AppCompatEditText appCompatEditText;
        super.onPause();
        j jVar = (j) getMViewBinding();
        if (jVar != null && (appCompatEditText = jVar.f77720f) != null) {
            appCompatEditText.removeCallbacks(this.f72362j);
        }
    }

    public void onResume() {
        j jVar;
        AppCompatEditText appCompatEditText;
        super.onResume();
        if (this.f72355c && (jVar = (j) getMViewBinding()) != null && (appCompatEditText = jVar.f77720f) != null) {
            appCompatEditText.postDelayed(this.f72362j, 500);
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        String str;
        HashMap g11;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString(EventConstants.KEY_SOURCE)) == null) {
            str = null;
        } else {
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                String str2 = (String) g11.put(EventConstants.KEY_SOURCE, str);
            }
        }
        this.f72358f = str;
        this.f72357e.setAuthType(0);
        j jVar = (j) getMViewBinding();
        if (jVar != null) {
            jVar.f77719e.setSelected(true);
            jVar.f77719e.setOnClickListener(new r(this, jVar));
            jVar.f77716b.setOnClickListener(new s(this));
            jVar.getRoot().setOnClickListener(new t(this));
            jVar.f77722h.setOnClickListener(new u(jVar, this));
            AppCompatEditText appCompatEditText = jVar.f77720f;
            Intrinsics.g(appCompatEditText, "etPhone");
            appCompatEditText.addTextChangedListener(new a(jVar, this));
            AppCompatButton appCompatButton = jVar.f77718d;
            Intrinsics.g(appCompatButton, "btnEmail");
            q.c(appCompatButton, (float) com.blankj.utilcode.util.i.e(8.0f));
            jVar.f77718d.setOnClickListener(new v(this));
            jVar.f77717c.setOnClickListener(new w(jVar));
            w wVar = w.f72508a;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            AppCompatTextView appCompatTextView = jVar.f77723i;
            Intrinsics.g(appCompatTextView, "tvPrivacy");
            wVar.a(requireContext, appCompatTextView);
        }
        initLaunch();
        initViewModel();
    }

    /* renamed from: r0 */
    public j getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        j c11 = j.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* compiled from: source */
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ j f72363a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ LoginPhoneFragment f72364b;

        public a(j jVar, LoginPhoneFragment loginPhoneFragment) {
            this.f72363a = jVar;
            this.f72364b = loginPhoneFragment;
        }

        public void afterTextChanged(Editable editable) {
            CharSequence charSequence;
            j jVar;
            AppCompatTextView appCompatTextView;
            AppCompatTextView appCompatTextView2;
            if (editable == null || editable.length() == 0) {
                this.f72363a.f77717c.setVisibility(8);
            } else {
                this.f72363a.f77717c.setVisibility(0);
            }
            try {
                j jVar2 = (j) this.f72364b.getMViewBinding();
                if (jVar2 == null || (appCompatTextView2 = jVar2.f77724j) == null) {
                    charSequence = null;
                } else {
                    charSequence = appCompatTextView2.getText();
                }
                if (Intrinsics.c(charSequence, this.f72364b.getString(R$string.login_phone_err)) && (jVar = (j) this.f72364b.getMViewBinding()) != null && (appCompatTextView = jVar.f77724j) != null) {
                    c.g(appCompatTextView);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
