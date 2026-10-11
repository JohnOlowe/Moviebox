package com.transsnet.login.phone;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.cloud.tmc.integration.event.EventConstants;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.fissionapi.IFissionProvider;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.HomeEvent;
import com.transsnet.login.R$string;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.phone.widget.LoginPwdEditText;
import com.transsnet.login.widget.LoginProgressBar;
import com.transsnet.loginapi.bean.UserInfo;
import hj.i;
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
import kotlin.text.StringsKt;
import nh.m;
import zy.h;
import zy.k;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\fJ\u000f\u0010\u001b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001b\u0010\fJ\u000f\u0010\u001c\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006>"}, d2 = {"Lcom/transsnet/login/phone/LoginSetPwdActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lzy/h;", "<init>", "()V", "", "B0", "showLoading", "t0", "q0", "", "r0", "()Z", "", "msg", "H0", "(Ljava/lang/String;)V", "s0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "u0", "()Lzy/h;", "initView", "onDestroy", "isTranslucent", "isStatusDark", "getPageName", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onResume", "onPause", "Lcom/transsnet/login/phone/LoginPhoneViewModel;", "a", "Lcom/transsnet/login/phone/LoginPhoneViewModel;", "mLoginPhoneViewModel", "Lck/h;", "b", "Lck/h;", "mBaseLoadingDialog", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "c", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "requestBody", "Lcom/transsnet/login/phone/bean/LoginCheckPhoneExistResult;", "d", "Lcom/transsnet/login/phone/bean/LoginCheckPhoneExistResult;", "checkPhoneExistResult", "Lzy/k;", "e", "Lzy/k;", "mLoginLayoutInvitationCodeBinding", "f", "Ljava/lang/String;", "source", "Ljava/lang/Runnable;", "g", "Ljava/lang/Runnable;", "mRunnable", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LoginSetPwdActivity extends BaseActivity<h> {

    /* renamed from: a  reason: collision with root package name */
    private LoginPhoneViewModel f72420a;

    /* renamed from: b  reason: collision with root package name */
    private ck.h f72421b;

    /* renamed from: c  reason: collision with root package name */
    private LoginSmsCodeRequest f72422c = new LoginSmsCodeRequest();

    /* renamed from: d  reason: collision with root package name */
    private LoginCheckPhoneExistResult f72423d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public k f72424e;

    /* renamed from: f  reason: collision with root package name */
    private String f72425f;

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f72426g = new y0(this);

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72428a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72428a = function1;
        }

        public final Function a() {
            return this.f72428a;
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
            this.f72428a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(h hVar, View view) {
        TransformationMethod transformationMethod;
        int i11;
        AppCompatImageView appCompatImageView = hVar.f77703b;
        appCompatImageView.setSelected(!appCompatImageView.isSelected());
        LoginPwdEditText loginPwdEditText = hVar.f77705d;
        if (hVar.f77703b.isSelected()) {
            transformationMethod = HideReturnsTransformationMethod.getInstance();
        } else {
            transformationMethod = new bz.a();
        }
        loginPwdEditText.setTransformationMethod(transformationMethod);
        LoginPwdEditText loginPwdEditText2 = hVar.f77705d;
        Editable text = loginPwdEditText2.getText();
        if (text != null) {
            i11 = text.length();
        } else {
            i11 = 0;
        }
        loginPwdEditText2.setSelection(i11);
    }

    private final void B0() {
        LoginPhoneViewModel loginPhoneViewModel = (LoginPhoneViewModel) new v0((y0) this).a(LoginPhoneViewModel.class);
        this.f72420a = loginPhoneViewModel;
        if (loginPhoneViewModel != null) {
            loginPhoneViewModel.u().j(this, new b(new x0(this)));
            loginPhoneViewModel.A().j(this, new b(new z0(this)));
            loginPhoneViewModel.D().j(this, new b(new a1(this)));
            loginPhoneViewModel.B().j(this, new b(new b1(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit C0(LoginSetPwdActivity loginSetPwdActivity, LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        LoginPhoneViewModel loginPhoneViewModel = loginSetPwdActivity.f72420a;
        if (loginPhoneViewModel != null) {
            LoginPhoneViewModel.F(loginPhoneViewModel, loginSetPwdActivity.f72422c, 0, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit D0(LoginSetPwdActivity loginSetPwdActivity, String str) {
        loginSetPwdActivity.t0();
        loginSetPwdActivity.H0(str);
        HashMap hashMap = new HashMap();
        hashMap.put("error_code", String.valueOf(str));
        String str2 = loginSetPwdActivity.f72425f;
        if (str2 != null) {
            hashMap.put(EventConstants.KEY_SOURCE, str2);
        }
        i.f61672a.p(loginSetPwdActivity.getPageName(), hashMap);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit E0(LoginSetPwdActivity loginSetPwdActivity, UserInfo userInfo) {
        loginSetPwdActivity.t0();
        if (userInfo != null) {
            LoginCheckPhoneExistResult loginCheckPhoneExistResult = loginSetPwdActivity.f72423d;
            if (loginCheckPhoneExistResult == null || !loginCheckPhoneExistResult.getReset()) {
                com.transsnet.login.b.f72231a.b(R$string.login_success);
                i.f61672a.m(userInfo.getUserType(), userInfo.getUserId());
                HomeEvent homeEvent = new HomeEvent(2);
                String name = HomeEvent.class.getName();
                Intrinsics.g(name, "getName(...)");
                ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).postEvent(name, homeEvent, 0);
            } else {
                com.transsnet.login.b.f72231a.b(R$string.login_pwd_set_success);
                HashMap hashMap = new HashMap();
                hashMap.put("is_success", "true");
                String str = loginSetPwdActivity.f72425f;
                if (str != null) {
                    hashMap.put(EventConstants.KEY_SOURCE, str);
                }
                i.f61672a.p(loginSetPwdActivity.getPageName(), hashMap);
            }
            loginSetPwdActivity.setResult(-1);
            loginSetPwdActivity.finish();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit F0(LoginSetPwdActivity loginSetPwdActivity, UserInfo userInfo) {
        loginSetPwdActivity.t0();
        if (userInfo != null) {
            loginSetPwdActivity.setResult(-1);
            loginSetPwdActivity.finish();
            com.transsnet.login.b.f72231a.b(R$string.login_sign_up_success);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void G0(LoginSetPwdActivity loginSetPwdActivity) {
        LoginPwdEditText loginPwdEditText = ((h) loginSetPwdActivity.getMViewBinding()).f77705d;
        loginPwdEditText.clearFocus();
        loginPwdEditText.requestFocus();
        KeyboardUtils.i(loginPwdEditText);
    }

    private final void H0(String str) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        if (str == null || str.length() == 0) {
            s0();
        } else if (StringsKt.c0(str, "invitation", false, 2, (Object) null)) {
            k kVar = this.f72424e;
            if (!(kVar == null || (appCompatTextView2 = kVar.f77730f) == null)) {
                appCompatTextView2.setText(str);
            }
            k kVar2 = this.f72424e;
            if (kVar2 != null && (appCompatTextView = kVar2.f77730f) != null) {
                c.k(appCompatTextView);
            }
        } else {
            ((h) getMViewBinding()).f77707f.setText(str);
            AppCompatTextView appCompatTextView3 = ((h) getMViewBinding()).f77707f;
            Intrinsics.g(appCompatTextView3, "tvTips");
            c.k(appCompatTextView3);
        }
    }

    private final boolean r0() {
        if (((h) getMViewBinding()).f77705d.length() >= 6) {
            return true;
        }
        return false;
    }

    private final void s0() {
        ((h) getMViewBinding()).f77707f.setText("");
        AppCompatTextView appCompatTextView = ((h) getMViewBinding()).f77707f;
        Intrinsics.g(appCompatTextView, "tvTips");
        c.g(appCompatTextView);
    }

    private final void showLoading() {
        if (this.f72421b == null) {
            this.f72421b = new ck.h(this);
        }
        ck.h hVar = this.f72421b;
        if (hVar != null) {
            hVar.show();
        }
    }

    private final void t0() {
        ck.h hVar = this.f72421b;
        if (hVar != null) {
            hVar.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(IFissionProvider iFissionProvider, LoginSetPwdActivity loginSetPwdActivity, View view) {
        if (iFissionProvider != null) {
            iFissionProvider.e(loginSetPwdActivity);
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(LoginSetPwdActivity loginSetPwdActivity, View view) {
        String str;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatEditText appCompatEditText;
        Editable text;
        String obj;
        LoginCheckPhoneExistResult loginCheckPhoneExistResult;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.login_net_err);
        } else if (loginSetPwdActivity.r0()) {
            loginSetPwdActivity.showLoading();
            loginSetPwdActivity.f72422c.setPassword(lh.a.f34404a.d(String.valueOf(((h) loginSetPwdActivity.getMViewBinding()).f77705d.getText())));
            LoginCheckPhoneExistResult loginCheckPhoneExistResult2 = loginSetPwdActivity.f72423d;
            if (loginCheckPhoneExistResult2 == null || !loginCheckPhoneExistResult2.getReset()) {
                LoginCheckPhoneExistResult loginCheckPhoneExistResult3 = loginSetPwdActivity.f72423d;
                if (loginCheckPhoneExistResult3 == null || !loginCheckPhoneExistResult3.getExists() || (loginCheckPhoneExistResult = loginSetPwdActivity.f72423d) == null || loginCheckPhoneExistResult.getHasPassword()) {
                    k kVar = loginSetPwdActivity.f72424e;
                    if (kVar == null || (appCompatEditText = kVar.f77726b) == null || (text = appCompatEditText.getText()) == null || (obj = text.toString()) == null || (str = StringsKt.n1(obj).toString()) == null) {
                        str = "";
                    }
                    if (str.length() <= 0 || str.length() == 8) {
                        k kVar2 = loginSetPwdActivity.f72424e;
                        if (!(kVar2 == null || (appCompatTextView = kVar2.f77730f) == null)) {
                            c.g(appCompatTextView);
                        }
                        loginSetPwdActivity.f72422c.setInviteCode(str);
                        if (loginSetPwdActivity.f72422c.getAuthType() == 1) {
                            LoginPhoneViewModel loginPhoneViewModel = loginSetPwdActivity.f72420a;
                            if (loginPhoneViewModel != null) {
                                loginPhoneViewModel.s(loginSetPwdActivity.f72422c);
                                return;
                            }
                            return;
                        }
                        LoginPhoneViewModel loginPhoneViewModel2 = loginSetPwdActivity.f72420a;
                        if (loginPhoneViewModel2 != null) {
                            loginPhoneViewModel2.K(loginSetPwdActivity.f72422c);
                            return;
                        }
                        return;
                    }
                    k kVar3 = loginSetPwdActivity.f72424e;
                    if (!(kVar3 == null || (appCompatTextView3 = kVar3.f77730f) == null)) {
                        appCompatTextView3.setText(R$string.login_invitation_code_err);
                    }
                    k kVar4 = loginSetPwdActivity.f72424e;
                    if (!(kVar4 == null || (appCompatTextView2 = kVar4.f77730f) == null)) {
                        c.k(appCompatTextView2);
                    }
                    loginSetPwdActivity.t0();
                    return;
                }
                LoginPhoneViewModel loginPhoneViewModel3 = loginSetPwdActivity.f72420a;
                if (loginPhoneViewModel3 != null) {
                    loginPhoneViewModel3.L(loginSetPwdActivity.f72422c, false);
                    return;
                }
                return;
            }
            LoginPhoneViewModel loginPhoneViewModel4 = loginSetPwdActivity.f72420a;
            if (loginPhoneViewModel4 != null) {
                loginPhoneViewModel4.L(loginSetPwdActivity.f72422c, true);
            }
        } else {
            loginSetPwdActivity.H0(loginSetPwdActivity.getString(R$string.login_pwd_err));
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(LoginSetPwdActivity loginSetPwdActivity, View view) {
        loginSetPwdActivity.onBackPressed();
    }

    /* access modifiers changed from: private */
    public static final void y0(LoginSetPwdActivity loginSetPwdActivity, View view) {
        KeyboardUtils.d(loginSetPwdActivity);
    }

    /* access modifiers changed from: private */
    public static final Unit z0(LoginSetPwdActivity loginSetPwdActivity, boolean z10, String str) {
        loginSetPwdActivity.H0(str);
        loginSetPwdActivity.q0();
        return Unit.f74408a;
    }

    public String getPageName() {
        return "set_password";
    }

    public void initView(Bundle bundle) {
        String str;
        HashMap g11;
        boolean z10;
        HashMap g12;
        Intent intent = getIntent();
        String str2 = null;
        if (intent == null || (str = intent.getStringExtra(EventConstants.KEY_SOURCE)) == null) {
            str = null;
        } else {
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g12 = logViewConfig.g()) == null)) {
                String str3 = (String) g12.put(EventConstants.KEY_SOURCE, str);
            }
        }
        this.f72425f = str;
        Object serializableExtra = getIntent().getSerializableExtra("requestData");
        if (serializableExtra == null) {
            serializableExtra = this.f72422c;
        }
        Intrinsics.f(serializableExtra, "null cannot be cast to non-null type com.transsnet.login.phone.bean.LoginSmsCodeRequest");
        this.f72422c = (LoginSmsCodeRequest) serializableExtra;
        this.f72423d = (LoginCheckPhoneExistResult) getIntent().getSerializableExtra("checkPhoneData");
        h hVar = (h) getMViewBinding();
        hVar.f77704c.setSelected(true);
        hVar.f77704c.setOnClickListener(new c1(this));
        hVar.f77706e.f77732b.setOnClickListener(new d1(this));
        hVar.getRoot().setOnClickListener(new e1(this));
        hVar.f77705d.setEnableStatusChangeListener(new f1(this));
        hVar.f77703b.setOnClickListener(new g1(hVar));
        LoginCheckPhoneExistResult loginCheckPhoneExistResult = this.f72423d;
        if (loginCheckPhoneExistResult == null || !loginCheckPhoneExistResult.getReset()) {
            ((h) getMViewBinding()).f77706e.f77733c.setProgress(3);
            LoginProgressBar loginProgressBar = ((h) getMViewBinding()).f77706e.f77733c;
            Intrinsics.g(loginProgressBar, NotificationCompat.CATEGORY_PROGRESS);
            c.k(loginProgressBar);
            AppCompatTextView appCompatTextView = ((h) getMViewBinding()).f77706e.f77734d;
            Intrinsics.g(appCompatTextView, "tvProgress");
            c.k(appCompatTextView);
            ((h) getMViewBinding()).f77706e.f77734d.setText("3/3");
            ((h) getMViewBinding()).f77706e.f77733c.setProgress(600, DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
            ((h) getMViewBinding()).f77704c.setText(R$string.login_sign_up_now);
            ((h) getMViewBinding()).f77708g.setText(R$string.login_pwd_set_now);
            int i11 = 0;
            IFissionProvider iFissionProvider = (IFissionProvider) TheRouter.d(IFissionProvider.class, new Object[0]);
            if (iFissionProvider != null) {
                str2 = iFissionProvider.d();
            }
            if (Intrinsics.c(str2, "true")) {
                k a11 = k.a(((h) getMViewBinding()).f77709h.inflate());
                String h11 = iFissionProvider.h();
                hj.b logViewConfig2 = getLogViewConfig();
                if (!(logViewConfig2 == null || (g11 = logViewConfig2.g()) == null)) {
                    if (h11 == null || h11.length() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    String str4 = (String) g11.put("hasInviteCode", String.valueOf(true ^ z10));
                }
                a11.f77726b.setText(h11);
                AppCompatEditText appCompatEditText = a11.f77726b;
                Editable text = appCompatEditText.getText();
                if (text != null) {
                    i11 = text.length();
                }
                appCompatEditText.setSelection(i11);
                a11.f77727c.setOnClickListener(new h1(iFissionProvider, this));
                AppCompatEditText appCompatEditText2 = a11.f77726b;
                Intrinsics.g(appCompatEditText2, "etCode");
                appCompatEditText2.addTextChangedListener(new a(this));
                this.f72424e = a11;
                return;
            }
            return;
        }
        ((h) getMViewBinding()).f77705d.setHint(R$string.login_pwd_set_hint);
        ((h) getMViewBinding()).f77708g.setText(R$string.login_pwd_set_new);
        LoginProgressBar loginProgressBar2 = ((h) getMViewBinding()).f77706e.f77733c;
        Intrinsics.g(loginProgressBar2, NotificationCompat.CATEGORY_PROGRESS);
        c.g(loginProgressBar2);
        AppCompatTextView appCompatTextView2 = ((h) getMViewBinding()).f77706e.f77734d;
        Intrinsics.g(appCompatTextView2, "tvProgress");
        c.g(appCompatTextView2);
        ((h) getMViewBinding()).f77706e.f77735e.setText(R$string.login_pwd_find);
        ((h) getMViewBinding()).f77704c.setText(R$string.login_pwd_done);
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
        super.onCreate(bundle);
        B0();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        t0();
    }

    public void onPause() {
        super.onPause();
        ((h) getMViewBinding()).f77705d.removeCallbacks(this.f72426g);
    }

    public void onResume() {
        super.onResume();
        ((h) getMViewBinding()).f77705d.postDelayed(this.f72426g, 500);
        LoginProgressBar loginProgressBar = ((h) getMViewBinding()).f77706e.f77733c;
        Intrinsics.e(loginProgressBar);
        if (c.i(loginProgressBar) && loginProgressBar.getProgress() <= loginProgressBar.getStartProgress()) {
            loginProgressBar.startProgressIncrease();
        }
    }

    /* renamed from: u0 */
    public h getViewBinding() {
        h c11 = h.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    private final void q0() {
    }

    /* compiled from: source */
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginSetPwdActivity f72427a;

        public a(LoginSetPwdActivity loginSetPwdActivity) {
            this.f72427a = loginSetPwdActivity;
        }

        public void afterTextChanged(Editable editable) {
            String str;
            k p02;
            AppCompatTextView appCompatTextView;
            AppCompatEditText appCompatEditText;
            Editable text;
            String obj;
            k p03 = this.f72427a.f72424e;
            if (p03 == null || (appCompatEditText = p03.f77726b) == null || (text = appCompatEditText.getText()) == null || (obj = text.toString()) == null || (str = StringsKt.n1(obj).toString()) == null) {
                str = "";
            }
            if ((str.length() == 0 || str.length() == 8) && (p02 = this.f72427a.f72424e) != null && (appCompatTextView = p02.f77730f) != null) {
                c.g(appCompatTextView);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
