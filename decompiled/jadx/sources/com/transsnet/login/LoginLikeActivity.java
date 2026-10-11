package com.transsnet.login;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import ck.h;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.miniutils.constant.PermissionConstants;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.tasks.Task;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.util.c;
import com.transsion.baseui.util.q;
import com.transsnet.login.email.LoginEmailPwdActivity;
import com.transsnet.login.phone.LoginPwdActivity;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import f.j;
import hj.i;
import java.util.Arrays;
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
import lg.a;
import vy.d;
import zy.e;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 R2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u001d\u0010\u0011\u001a\u00020\u00052\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0019\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\nJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\nJ\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\nJ\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J)\u0010-\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\b-\u0010.R\u001e\u00102\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010/8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00107\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00104R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010A\u001a\u0004\u0018\u00010<8BX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u00104R\u001b\u0010H\u001a\u00020D8BX\u0002¢\u0006\f\n\u0004\bE\u0010>\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0002¢\u0006\f\n\u0004\bJ\u0010>\u001a\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/transsnet/login/LoginLikeActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lzy/e;", "<init>", "()V", "", "y0", "initView", "", "G0", "()Z", "J0", "o0", "u0", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;", "completedTask", "x0", "(Lcom/google/android/gms/tasks/Task;)V", "account", "v0", "(Lcom/google/android/gms/auth/api/signin/GoogleSignInAccount;)V", "E0", "showLoading", "p0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "t0", "()Lzy/e;", "isTranslucent", "isStatusDark", "isChangeStatusBar", "", "getPageName", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroidx/activity/result/b;", "a", "Landroidx/activity/result/b;", "loginLaunch", "b", "Ljava/lang/String;", "source", "c", "titleName", "Lcom/transsnet/login/LoginViewModel;", "d", "Lcom/transsnet/login/LoginViewModel;", "loginViewModel", "Lcom/transsnet/loginapi/ILoginApi;", "e", "Lkotlin/Lazy;", "s0", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "f", "oldUid", "Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;", "g", "q0", "()Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;", "gso", "Lcom/google/android/gms/auth/api/signin/GoogleSignInClient;", "h", "r0", "()Lcom/google/android/gms/auth/api/signin/GoogleSignInClient;", "mGoogleSignInClient", "Lck/h;", "i", "Lck/h;", "mBaseLoadingDialog", "j", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LoginLikeActivity extends BaseActivity<e> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f72209j = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private androidx.activity.result.b f72210a;

    /* renamed from: b  reason: collision with root package name */
    private String f72211b;

    /* renamed from: c  reason: collision with root package name */
    private String f72212c;

    /* renamed from: d  reason: collision with root package name */
    private LoginViewModel f72213d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f72214e = LazyKt.b(new c());

    /* renamed from: f  reason: collision with root package name */
    private String f72215f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f72216g = LazyKt.b(new d(this));

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f72217h = LazyKt.b(new e(this));

    /* renamed from: i  reason: collision with root package name */
    private h f72218i;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72219a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72219a = function1;
        }

        public final Function a() {
            return this.f72219a;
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
            this.f72219a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(LoginLikeActivity loginLikeActivity, View view) {
        String string = d.f2513a.b().getString("login_last_login_type", (String) null);
        HashMap hashMap = new HashMap();
        if (Intrinsics.c(string, PermissionConstants.PHONE)) {
            androidx.activity.result.b bVar = loginLikeActivity.f72210a;
            if (bVar != null) {
                Intent intent = new Intent(loginLikeActivity, LoginPwdActivity.class);
                intent.putExtra(EventConstants.KEY_SOURCE, loginLikeActivity.f72211b);
                bVar.a(intent);
            }
            hashMap.put("module_name", "sign up with phone number");
        } else {
            androidx.activity.result.b bVar2 = loginLikeActivity.f72210a;
            if (bVar2 != null) {
                Intent intent2 = new Intent(loginLikeActivity, LoginEmailPwdActivity.class);
                intent2.putExtra(EventConstants.KEY_SOURCE, loginLikeActivity.f72211b);
                bVar2.a(intent2);
            }
            hashMap.put("module_name", "sign_up_email");
        }
        String str = loginLikeActivity.f72211b;
        if (str != null) {
            hashMap.put(EventConstants.KEY_SOURCE, str);
        }
        i.f61672a.p("sign_up_dialog", hashMap);
    }

    /* access modifiers changed from: private */
    public static final void B0(LoginLikeActivity loginLikeActivity, View view) {
        loginLikeActivity.onBackPressed();
    }

    /* access modifiers changed from: private */
    public static final void C0(LoginLikeActivity loginLikeActivity, View view) {
        loginLikeActivity.onBackPressed();
    }

    /* access modifiers changed from: private */
    public static final void D0(LoginLikeActivity loginLikeActivity, View view) {
        androidx.activity.result.b bVar;
        if (!c.f52699a.a(((e) loginLikeActivity.getMViewBinding()).f77670b.getId(), 2000) && (bVar = loginLikeActivity.f72210a) != null) {
            Intent intent = new Intent(loginLikeActivity, LoginActivity.class);
            intent.putExtra(EventConstants.KEY_SOURCE, loginLikeActivity.f72211b);
            bVar.a(intent);
        }
    }

    private final void E0() {
        LoginViewModel loginViewModel = (LoginViewModel) new v0((y0) this).a(LoginViewModel.class);
        loginViewModel.j().j(this, new b(new k(this)));
        this.f72213d = loginViewModel;
    }

    /* access modifiers changed from: private */
    public static final Unit F0(LoginLikeActivity loginLikeActivity, UserInfo userInfo) {
        loginLikeActivity.p0();
        if (userInfo != null) {
            loginLikeActivity.finish();
        }
        return Unit.f74408a;
    }

    private final boolean G0() {
        try {
            if (GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(this) == 0) {
                return true;
            }
            return false;
        } catch (Throwable th2) {
            a.C0299a aVar = lg.a.f27369a;
            String message = th2.getMessage();
            aVar.h("LoginLikeActivity", "isGooglePlayServicesAvailable error: " + message, th2, true);
            return false;
        }
    }

    /* access modifiers changed from: private */
    public static final GoogleSignInClient H0(LoginLikeActivity loginLikeActivity) {
        GoogleSignInClient client = GoogleSignIn.getClient((Activity) loginLikeActivity, loginLikeActivity.q0());
        Intrinsics.g(client, "getClient(...)");
        return client;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi I0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    private final void J0() {
        if (!G0()) {
            ((e) getMViewBinding()).f77671c.setVisibility(8);
            lg.a.f27369a.c("LoginLikeActivity", "Google login hidden: Play services not available", true);
            return;
        }
        ((e) getMViewBinding()).f77671c.setVisibility(0);
        ((e) getMViewBinding()).f77671c.setOnClickListener(new l(this));
    }

    /* access modifiers changed from: private */
    public static final void K0(LoginLikeActivity loginLikeActivity, View view) {
        loginLikeActivity.o0();
    }

    private final void initView() {
        String str = this.f72212c;
        if (!(str == null || str.length() == 0)) {
            ((e) getMViewBinding()).f77677i.setText(this.f72212c);
        }
        ((e) getMViewBinding()).f77678j.setOnClickListener(new f(this));
        ((e) getMViewBinding()).f77672d.setOnClickListener(new g(this));
        if (vy.b.f77429a.b()) {
            ((e) getMViewBinding()).f77674f.setText(getString(R$string.login_continue_with_phone_or_email));
            ((e) getMViewBinding()).f77674f.setCompoundDrawablesRelativeWithIntrinsicBounds(R$mipmap.login_phone_email_icon, 0, 0, 0);
        }
        ((e) getMViewBinding()).f77670b.setOnClickListener(new h(this));
        AppCompatTextView appCompatTextView = ((e) getMViewBinding()).f77675g;
        Intrinsics.g(appCompatTextView, "tvLogIn");
        q.c(appCompatTextView, (float) com.blankj.utilcode.util.i.e(8.0f));
        ((e) getMViewBinding()).f77675g.setOnClickListener(new i(this));
        w wVar = w.f72508a;
        AppCompatTextView appCompatTextView2 = ((e) getMViewBinding()).f77676h;
        Intrinsics.g(appCompatTextView2, "tvPrivacy");
        wVar.a(this, appCompatTextView2);
        J0();
    }

    private final void o0() {
        if (G0()) {
            HashMap hashMap = new HashMap();
            hashMap.put("module_name", "google");
            String str = this.f72211b;
            if (str != null) {
                hashMap.put(EventConstants.KEY_SOURCE, str);
            }
            i.f61672a.p("sign_up_dialog", hashMap);
            GoogleSignInAccount lastSignedInAccount = GoogleSignIn.getLastSignedInAccount(this);
            if (lastSignedInAccount != null) {
                Scope[] scopeArray = q0().getScopeArray();
                if (GoogleSignIn.hasPermissions(lastSignedInAccount, (Scope[]) Arrays.copyOf(scopeArray, scopeArray.length)) && !lastSignedInAccount.isExpired()) {
                    v0(lastSignedInAccount);
                    return;
                }
            }
            u0();
        }
    }

    private final void p0() {
        h hVar = this.f72218i;
        if (hVar != null) {
            hVar.dismiss();
        }
    }

    private final GoogleSignInOptions q0() {
        return (GoogleSignInOptions) this.f72216g.getValue();
    }

    private final GoogleSignInClient r0() {
        return (GoogleSignInClient) this.f72217h.getValue();
    }

    private final ILoginApi s0() {
        return (ILoginApi) this.f72214e.getValue();
    }

    private final void showLoading() {
        if (this.f72218i == null) {
            this.f72218i = new h(this);
        }
        h hVar = this.f72218i;
        if (hVar != null) {
            hVar.show();
        }
    }

    private final void u0() {
        Intent signInIntent = r0().getSignInIntent();
        Intrinsics.g(signInIntent, "getSignInIntent(...)");
        startActivityForResult(signInIntent, 10010);
    }

    private final void v0(GoogleSignInAccount googleSignInAccount) {
        String idToken;
        if (googleSignInAccount != null && (idToken = googleSignInAccount.getIdToken()) != null) {
            showLoading();
            LoginViewModel loginViewModel = this.f72213d;
            if (loginViewModel != null) {
                loginViewModel.k(idToken, this.f72215f);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final GoogleSignInOptions w0(LoginLikeActivity loginLikeActivity) {
        GoogleSignInOptions build = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(loginLikeActivity.getString(R$string.google_client_token)).requestEmail().requestProfile().build();
        Intrinsics.g(build, "build(...)");
        return build;
    }

    private final void x0(Task task) {
        try {
            v0((GoogleSignInAccount) task.getResult(ApiException.class));
        } catch (ApiException e11) {
            a.C0299a aVar = lg.a.f27369a;
            int statusCode = e11.getStatusCode();
            aVar.x("LoginLikeActivity", "signInResult failed code=" + statusCode, true);
        }
    }

    private final void y0() {
        this.f72210a = registerForActivityResult(new j(), new j(this));
    }

    /* access modifiers changed from: private */
    public static final void z0(LoginLikeActivity loginLikeActivity, ActivityResult activityResult) {
        String str;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            loginLikeActivity.setResult(-1);
            loginLikeActivity.finish();
        } else if (activityResult.getResultCode() == 10086) {
            Intent data = activityResult.getData();
            if (data != null) {
                str = data.getStringExtra("KEY_LOGIN_TYPE");
            } else {
                str = null;
            }
            if (Intrinsics.c(str, PermissionConstants.PHONE)) {
                androidx.activity.result.b bVar = loginLikeActivity.f72210a;
                if (bVar != null) {
                    Intent intent = new Intent(loginLikeActivity, LoginPwdActivity.class);
                    intent.putExtra(EventConstants.KEY_SOURCE, loginLikeActivity.f72211b);
                    bVar.a(intent);
                    return;
                }
                return;
            }
            androidx.activity.result.b bVar2 = loginLikeActivity.f72210a;
            if (bVar2 != null) {
                Intent intent2 = new Intent(loginLikeActivity, LoginEmailPwdActivity.class);
                intent2.putExtra(EventConstants.KEY_SOURCE, loginLikeActivity.f72211b);
                bVar2.a(intent2);
            }
        }
    }

    public String getPageName() {
        return "sign_up_dialog";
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
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 10010 && G0()) {
            Task<GoogleSignInAccount> signedInAccountFromIntent = GoogleSignIn.getSignedInAccountFromIntent(intent);
            Intrinsics.g(signedInAccountFromIntent, "getSignedInAccountFromIntent(...)");
            x0(signedInAccountFromIntent);
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        UserInfo i11;
        HashMap g11;
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra(EventConstants.KEY_SOURCE);
        String str = null;
        if (stringExtra != null) {
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                String str2 = (String) g11.put(EventConstants.KEY_SOURCE, stringExtra);
            }
        } else {
            stringExtra = null;
        }
        this.f72211b = stringExtra;
        this.f72212c = getIntent().getStringExtra("title_name");
        ILoginApi s02 = s0();
        if (!(s02 == null || (i11 = s02.i()) == null)) {
            str = i11.getUserId();
        }
        this.f72215f = str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LoginLikeActivity: oldUid -> ");
        sb2.append(str);
        E0();
        initView();
        y0();
    }

    /* renamed from: t0 */
    public e getViewBinding() {
        e c11 = e.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
