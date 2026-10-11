package com.transsnet.login.phone;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import ck.h;
import com.blankj.utilcode.util.KeyboardUtils;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.baseui.activity.BaseActivity;
import com.transsnet.login.R$color;
import com.transsnet.login.R$string;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.widget.LoginProgressBar;
import f.j;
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
import nh.m;
import zy.f;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0005H\u0014¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u001e\u0010<\u001a\n\u0012\u0004\u0012\u000209\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\"\u0010P\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010\u001d\"\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020G8\u0002X\u0004¢\u0006\u0006\n\u0004\bQ\u0010I¨\u0006S"}, d2 = {"Lcom/transsnet/login/phone/LoginPhoneCodeActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lzy/f;", "<init>", "()V", "", "initView", "C0", "", "msg", "J0", "(Ljava/lang/String;)V", "v0", "", "t0", "()J", "r0", "I0", "q0", "showLoading", "s0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "u0", "()Lzy/f;", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "onDestroy", "getPageName", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "onResume", "onPause", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "a", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "requestData", "Lcom/transsnet/login/phone/bean/LoginCheckPhoneExistResult;", "b", "Lcom/transsnet/login/phone/bean/LoginCheckPhoneExistResult;", "checkPhoneExistResult", "Lcom/transsnet/login/phone/LoginPhoneViewModel;", "c", "Lcom/transsnet/login/phone/LoginPhoneViewModel;", "mLoginPhoneViewModel", "Lck/h;", "d", "Lck/h;", "mBaseLoadingDialog", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "e", "Landroidx/activity/result/b;", "loginLaunch", "f", "Ljava/lang/String;", "source", "g", "J", "mCountDownTime", "Landroid/os/Handler;", "h", "Landroid/os/Handler;", "mHandler", "Ljava/lang/Runnable;", "i", "Ljava/lang/Runnable;", "mCountDownRunnable", "j", "Z", "getEnable", "setEnable", "(Z)V", "enable", "k", "mRunnable", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LoginPhoneCodeActivity extends BaseActivity<f> {

    /* renamed from: a  reason: collision with root package name */
    private LoginSmsCodeRequest f72340a;

    /* renamed from: b  reason: collision with root package name */
    private LoginCheckPhoneExistResult f72341b;

    /* renamed from: c  reason: collision with root package name */
    private LoginPhoneViewModel f72342c;

    /* renamed from: d  reason: collision with root package name */
    private h f72343d;

    /* renamed from: e  reason: collision with root package name */
    private androidx.activity.result.b f72344e;

    /* renamed from: f  reason: collision with root package name */
    private String f72345f;

    /* renamed from: g  reason: collision with root package name */
    private long f72346g = 60;

    /* renamed from: h  reason: collision with root package name */
    private final Handler f72347h = new Handler(Looper.getMainLooper());

    /* renamed from: i  reason: collision with root package name */
    private final Runnable f72348i = new g(this);

    /* renamed from: j  reason: collision with root package name */
    private boolean f72349j;

    /* renamed from: k  reason: collision with root package name */
    private final Runnable f72350k = new h(this);

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72352a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72352a = function1;
        }

        public final Function a() {
            return this.f72352a;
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
            this.f72352a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        ((f) loginPhoneCodeActivity.getMViewBinding()).f77682d.requestFocus();
    }

    /* access modifiers changed from: private */
    public static final void B0(LoginPhoneCodeActivity loginPhoneCodeActivity, View view) {
        KeyboardUtils.d(loginPhoneCodeActivity);
    }

    private final void C0() {
        LoginPhoneViewModel loginPhoneViewModel = (LoginPhoneViewModel) new v0((y0) this).a(LoginPhoneViewModel.class);
        loginPhoneViewModel.v().j(this, new b(new i(this)));
        loginPhoneViewModel.G().j(this, new b(new j(this)));
        loginPhoneViewModel.A().j(this, new b(new k(this)));
        this.f72342c = loginPhoneViewModel;
    }

    /* access modifiers changed from: private */
    public static final Unit D0(LoginPhoneCodeActivity loginPhoneCodeActivity, LoginSmsCodeRequest loginSmsCodeRequest) {
        loginPhoneCodeActivity.s0();
        if (loginSmsCodeRequest != null) {
            loginPhoneCodeActivity.f72346g = loginPhoneCodeActivity.t0();
            loginPhoneCodeActivity.f72347h.post(loginPhoneCodeActivity.f72348i);
            HashMap hashMap = new HashMap();
            hashMap.put("is_login", "true");
            String str = loginPhoneCodeActivity.f72345f;
            if (str != null) {
                hashMap.put(EventConstants.KEY_SOURCE, str);
            }
            i.f61672a.p(loginPhoneCodeActivity.getPageName(), hashMap);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit E0(LoginPhoneCodeActivity loginPhoneCodeActivity, String str) {
        loginPhoneCodeActivity.J0(str);
        HashMap hashMap = new HashMap();
        hashMap.put("error_code", String.valueOf(str));
        String str2 = loginPhoneCodeActivity.f72345f;
        if (str2 != null) {
            hashMap.put(EventConstants.KEY_SOURCE, str2);
        }
        i.f61672a.p(loginPhoneCodeActivity.getPageName(), hashMap);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit F0(LoginPhoneCodeActivity loginPhoneCodeActivity, Boolean bool) {
        loginPhoneCodeActivity.s0();
        if (bool.booleanValue()) {
            Intent intent = new Intent(loginPhoneCodeActivity, LoginSetPwdActivity.class);
            intent.putExtra("requestData", loginPhoneCodeActivity.f72340a);
            intent.putExtra("checkPhoneData", loginPhoneCodeActivity.f72341b);
            intent.putExtra(EventConstants.KEY_SOURCE, loginPhoneCodeActivity.f72345f);
            androidx.activity.result.b bVar = loginPhoneCodeActivity.f72344e;
            if (bVar != null) {
                bVar.a(intent);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void G0(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        long j11 = loginPhoneCodeActivity.f72346g - 1;
        loginPhoneCodeActivity.f72346g = j11;
        if (j11 > 0) {
            ((f) loginPhoneCodeActivity.getMViewBinding()).f77681c.setEnabled(false);
            ((f) loginPhoneCodeActivity.getMViewBinding()).f77681c.setText(loginPhoneCodeActivity.getString(R$string.login_seconds, new Object[]{Long.valueOf(loginPhoneCodeActivity.f72346g)}));
            loginPhoneCodeActivity.r0();
            return;
        }
        loginPhoneCodeActivity.I0();
    }

    /* access modifiers changed from: private */
    public static final void H0(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        AppCompatEditText appCompatEditText = ((f) loginPhoneCodeActivity.getMViewBinding()).f77682d;
        appCompatEditText.clearFocus();
        appCompatEditText.requestFocus();
        KeyboardUtils.i(appCompatEditText);
    }

    private final void I0() {
        ((f) getMViewBinding()).f77681c.setText(R$string.login_phone_code_resend);
        ((f) getMViewBinding()).f77681c.setEnabled(true);
    }

    private final void J0(String str) {
        if (str == null || str.length() == 0) {
            AppCompatTextView appCompatTextView = ((f) getMViewBinding()).f77686h;
            Intrinsics.g(appCompatTextView, "tvTips");
            c.g(appCompatTextView);
            return;
        }
        AppCompatTextView appCompatTextView2 = ((f) getMViewBinding()).f77686h;
        Intrinsics.g(appCompatTextView2, "tvTips");
        c.k(appCompatTextView2);
        ((f) getMViewBinding()).f77686h.setText(str);
    }

    private final void initView() {
        String mail;
        String str;
        String phone;
        LoginCheckPhoneExistResult loginCheckPhoneExistResult;
        LoginCheckPhoneExistResult loginCheckPhoneExistResult2 = this.f72341b;
        if (loginCheckPhoneExistResult2 == null || loginCheckPhoneExistResult2.getExists() || ((loginCheckPhoneExistResult = this.f72341b) != null && loginCheckPhoneExistResult.getReset())) {
            AppCompatTextView appCompatTextView = ((f) getMViewBinding()).f77684f.f77734d;
            Intrinsics.g(appCompatTextView, "tvProgress");
            c.g(appCompatTextView);
            LoginProgressBar loginProgressBar = ((f) getMViewBinding()).f77684f.f77733c;
            Intrinsics.g(loginProgressBar, NotificationCompat.CATEGORY_PROGRESS);
            c.g(loginProgressBar);
            LoginCheckPhoneExistResult loginCheckPhoneExistResult3 = this.f72341b;
            if (loginCheckPhoneExistResult3 != null && loginCheckPhoneExistResult3.getReset()) {
                ((f) getMViewBinding()).f77684f.f77735e.setText(R$string.login_pwd_find);
            }
        } else {
            AppCompatTextView appCompatTextView2 = ((f) getMViewBinding()).f77684f.f77734d;
            Intrinsics.g(appCompatTextView2, "tvProgress");
            c.k(appCompatTextView2);
            LoginProgressBar loginProgressBar2 = ((f) getMViewBinding()).f77684f.f77733c;
            Intrinsics.g(loginProgressBar2, NotificationCompat.CATEGORY_PROGRESS);
            c.k(loginProgressBar2);
            ((f) getMViewBinding()).f77684f.f77733c.setProgress(2);
            ((f) getMViewBinding()).f77684f.f77734d.setText("2/3");
            ((f) getMViewBinding()).f77684f.f77733c.setProgress(300, 600);
        }
        ((f) getMViewBinding()).f77680b.setSelected(true);
        ((f) getMViewBinding()).f77684f.f77732b.setOnClickListener(new a(this));
        ((f) getMViewBinding()).f77680b.setOnClickListener(new c(this));
        ((f) getMViewBinding()).f77681c.setOnClickListener(new d(this));
        AppCompatEditText appCompatEditText = ((f) getMViewBinding()).f77682d;
        Intrinsics.g(appCompatEditText, "etCode");
        appCompatEditText.addTextChangedListener(new a(this));
        ((f) getMViewBinding()).f77682d.post(new e(this));
        ((f) getMViewBinding()).getRoot().setOnClickListener(new f(this));
        LoginSmsCodeRequest loginSmsCodeRequest = this.f72340a;
        String str2 = "";
        if (loginSmsCodeRequest == null || loginSmsCodeRequest.getAuthType() != 0) {
            LoginSmsCodeRequest loginSmsCodeRequest2 = this.f72340a;
            if (!(loginSmsCodeRequest2 == null || (mail = loginSmsCodeRequest2.getMail()) == null)) {
                str2 = mail;
            }
        } else {
            LoginSmsCodeRequest loginSmsCodeRequest3 = this.f72340a;
            if (loginSmsCodeRequest3 == null || (str = loginSmsCodeRequest3.getCc()) == null) {
                str = str2;
            }
            LoginSmsCodeRequest loginSmsCodeRequest4 = this.f72340a;
            if (!(loginSmsCodeRequest4 == null || (phone = loginSmsCodeRequest4.getPhone()) == null)) {
                str2 = phone;
            }
            str2 = "+" + str + " " + str2;
        }
        LoginCheckPhoneExistResult loginCheckPhoneExistResult4 = this.f72341b;
        if (loginCheckPhoneExistResult4 == null || !loginCheckPhoneExistResult4.getReset()) {
            LoginSmsCodeRequest loginSmsCodeRequest5 = this.f72340a;
            if (loginSmsCodeRequest5 == null || loginSmsCodeRequest5.getAuthType() != 0) {
                ((f) getMViewBinding()).f77685g.setText(getString(R$string.login_email_code_tips, new Object[]{str2}));
            } else {
                ((f) getMViewBinding()).f77685g.setText(getString(R$string.login_phone_code_tips, new Object[]{str2}));
            }
        } else {
            ((f) getMViewBinding()).f77685g.setText(getString(R$string.login_verify_code_tips, new Object[]{str2}));
        }
        ((f) getMViewBinding()).f77685g.setTextColor(androidx.core.content.b.getColor(this, R$color.base_color_999999));
        this.f72347h.post(this.f72348i);
    }

    /* access modifiers changed from: private */
    public final void q0() {
        Editable text = ((f) getMViewBinding()).f77682d.getText();
        boolean z10 = false;
        if (text != null && text.length() == 6) {
            z10 = true;
        }
        this.f72349j = z10;
        if (z10) {
            J0((String) null);
        }
    }

    private final void r0() {
        this.f72347h.postDelayed(this.f72348i, 1000);
    }

    private final void s0() {
        h hVar = this.f72343d;
        if (hVar != null) {
            hVar.dismiss();
        }
    }

    private final void showLoading() {
        if (this.f72343d == null) {
            this.f72343d = new h(this);
        }
        h hVar = this.f72343d;
        if (hVar != null) {
            hVar.show();
        }
    }

    private final long t0() {
        String str;
        LoginSmsCodeRequest loginSmsCodeRequest = this.f72340a;
        if (loginSmsCodeRequest == null || (str = loginSmsCodeRequest.account()) == null) {
            str = "";
        }
        return 60 - ((SystemClock.elapsedRealtime() - vy.f.f77430a.b().getLong(str, SystemClock.elapsedRealtime())) / ((long) 1000));
    }

    private final void v0() {
        this.f72344e = registerForActivityResult(new j(), new b(this));
    }

    /* access modifiers changed from: private */
    public static final void w0(LoginPhoneCodeActivity loginPhoneCodeActivity, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            loginPhoneCodeActivity.setResult(-1);
            loginPhoneCodeActivity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(LoginPhoneCodeActivity loginPhoneCodeActivity, View view) {
        loginPhoneCodeActivity.onBackPressed();
    }

    /* access modifiers changed from: private */
    public static final void y0(LoginPhoneCodeActivity loginPhoneCodeActivity, View view) {
        if (!loginPhoneCodeActivity.f72349j || loginPhoneCodeActivity.f72340a == null) {
            loginPhoneCodeActivity.J0(loginPhoneCodeActivity.getString(R$string.login_verifcation_err));
        } else if (m.f34545a.e()) {
            loginPhoneCodeActivity.showLoading();
            LoginSmsCodeRequest loginSmsCodeRequest = loginPhoneCodeActivity.f72340a;
            if (loginSmsCodeRequest != null) {
                loginSmsCodeRequest.setVerificationCode(String.valueOf(((f) loginPhoneCodeActivity.getMViewBinding()).f77682d.getText()));
            }
            LoginPhoneViewModel loginPhoneViewModel = loginPhoneCodeActivity.f72342c;
            if (loginPhoneViewModel != null) {
                loginPhoneViewModel.M(loginPhoneCodeActivity.f72340a);
            }
        } else {
            uh.b.f35468a.d(R$string.login_net_err);
        }
    }

    /* access modifiers changed from: private */
    public static final void z0(LoginPhoneCodeActivity loginPhoneCodeActivity, View view) {
        LoginCheckPhoneExistResult loginCheckPhoneExistResult;
        if (loginPhoneCodeActivity.f72346g <= 0) {
            if (m.f34545a.e()) {
                loginPhoneCodeActivity.showLoading();
                LoginSmsCodeRequest loginSmsCodeRequest = loginPhoneCodeActivity.f72340a;
                if (loginSmsCodeRequest != null) {
                    loginSmsCodeRequest.setVerificationCode(String.valueOf(((f) loginPhoneCodeActivity.getMViewBinding()).f77682d.getText()));
                }
                LoginPhoneViewModel loginPhoneViewModel = loginPhoneCodeActivity.f72342c;
                if (loginPhoneViewModel != null) {
                    LoginSmsCodeRequest loginSmsCodeRequest2 = loginPhoneCodeActivity.f72340a;
                    LoginCheckPhoneExistResult loginCheckPhoneExistResult2 = loginPhoneCodeActivity.f72341b;
                    int i11 = 1;
                    if ((loginCheckPhoneExistResult2 != null && loginCheckPhoneExistResult2.getExists()) || ((loginCheckPhoneExistResult = loginPhoneCodeActivity.f72341b) != null && loginCheckPhoneExistResult.getReset())) {
                        i11 = 2;
                    }
                    loginPhoneViewModel.E(loginSmsCodeRequest2, i11);
                }
                HashMap hashMap = new HashMap();
                hashMap.put("is_login", "true");
                String str = loginPhoneCodeActivity.f72345f;
                if (str == null) {
                    str = "";
                }
                hashMap.put(EventConstants.KEY_SOURCE, str);
                i.f61672a.p(loginPhoneCodeActivity.getPageName(), hashMap);
                return;
            }
            uh.b.f35468a.d(R$string.login_net_err);
        }
    }

    public String getPageName() {
        return "code_enter";
    }

    public boolean isChangeStatusBar() {
        return false;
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
        HashMap g11;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null || (str = intent.getStringExtra(EventConstants.KEY_SOURCE)) == null) {
            str = null;
        } else {
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                String str2 = (String) g11.put(EventConstants.KEY_SOURCE, str);
            }
        }
        this.f72345f = str;
        this.f72340a = (LoginSmsCodeRequest) getIntent().getSerializableExtra("requestData");
        this.f72341b = (LoginCheckPhoneExistResult) getIntent().getSerializableExtra("checkPhoneData");
        this.f72346g = t0();
        initView();
        C0();
        v0();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        s0();
    }

    public void onPause() {
        super.onPause();
        ((f) getMViewBinding()).f77682d.removeCallbacks(this.f72350k);
    }

    public void onResume() {
        super.onResume();
        ((f) getMViewBinding()).f77682d.postDelayed(this.f72350k, 500);
        LoginProgressBar loginProgressBar = ((f) getMViewBinding()).f77684f.f77733c;
        Intrinsics.e(loginProgressBar);
        if (c.i(loginProgressBar) && loginProgressBar.getProgress() <= loginProgressBar.getStartProgress()) {
            loginProgressBar.startProgressIncrease();
        }
    }

    /* renamed from: u0 */
    public f getViewBinding() {
        f c11 = f.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* compiled from: source */
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginPhoneCodeActivity f72351a;

        public a(LoginPhoneCodeActivity loginPhoneCodeActivity) {
            this.f72351a = loginPhoneCodeActivity;
        }

        public void afterTextChanged(Editable editable) {
            this.f72351a.q0();
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
