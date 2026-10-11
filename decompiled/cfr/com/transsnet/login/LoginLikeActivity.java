/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions$Builder;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.tasks.Task;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.baseui.util.q;
import com.transsnet.login.LoginActivity;
import com.transsnet.login.LoginLikeActivity$a;
import com.transsnet.login.LoginLikeActivity$b;
import com.transsnet.login.LoginViewModel;
import com.transsnet.login.R$mipmap;
import com.transsnet.login.R$string;
import com.transsnet.login.c;
import com.transsnet.login.d;
import com.transsnet.login.e;
import com.transsnet.login.email.LoginEmailPwdActivity;
import com.transsnet.login.f;
import com.transsnet.login.g;
import com.transsnet.login.h;
import com.transsnet.login.i;
import com.transsnet.login.j;
import com.transsnet.login.k;
import com.transsnet.login.l;
import com.transsnet.login.phone.LoginPwdActivity;
import com.transsnet.login.w;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import f.a;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import vy.b;

public final class LoginLikeActivity
extends BaseActivity {
    public static final LoginLikeActivity$a j;
    private androidx.activity.result.b a;
    private String b;
    private String c;
    private LoginViewModel d;
    private final Lazy e;
    private String f;
    private final Lazy g;
    private final Lazy h;
    private ck.h i;

    static {
        LoginLikeActivity$a loginLikeActivity$a;
        j = loginLikeActivity$a = new LoginLikeActivity$a(null);
    }

    public LoginLikeActivity() {
        Object object = new c();
        this.e = object = LazyKt.b((Function0)object);
        object = new d(this);
        this.g = object = LazyKt.b((Function0)object);
        object = new e(this);
        this.h = object = LazyKt.b((Function0)object);
    }

    private static final void A0(LoginLikeActivity object, View object2) {
        object2 = vy.d.a.b().getString("login_last_login_type", null);
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        boolean bl = Intrinsics.c(object2, "PHONE");
        String string2 = "module_name";
        String string3 = "source";
        if (bl) {
            object2 = ((LoginLikeActivity)object).a;
            if (object2 != null) {
                Intent intent = new Intent((Context)object, LoginPwdActivity.class);
                String string4 = ((LoginLikeActivity)object).b;
                intent.putExtra(string3, string4);
                ((androidx.activity.result.b)object2).a(intent);
            }
            object2 = "sign up with phone number";
            hashMap.put(string2, object2);
        } else {
            object2 = ((LoginLikeActivity)object).a;
            if (object2 != null) {
                Intent intent = new Intent((Context)object, LoginEmailPwdActivity.class);
                String string5 = ((LoginLikeActivity)object).b;
                intent.putExtra(string3, string5);
                ((androidx.activity.result.b)object2).a(intent);
            }
            object2 = "sign_up_email";
            hashMap.put(string2, object2);
        }
        object = ((LoginLikeActivity)object).b;
        if (object != null) {
            hashMap.put(string3, object);
        }
        hj.i.a.p("sign_up_dialog", hashMap);
    }

    private static final void B0(LoginLikeActivity loginLikeActivity, View view) {
        loginLikeActivity.onBackPressed();
    }

    private static final void C0(LoginLikeActivity loginLikeActivity, View view) {
        loginLikeActivity.onBackPressed();
    }

    private static final void D0(LoginLikeActivity object, View object2) {
        long l8;
        object2 = com.transsion.baseui.util.c.a;
        Object object3 = ((zy.e)((BaseCommonActivity)object).getMViewBinding()).b;
        int n8 = ((View)object3).getId();
        boolean bl = ((com.transsion.baseui.util.c)object2).a(n8, l8 = 2000L);
        if (bl) {
            return;
        }
        object2 = ((LoginLikeActivity)object).a;
        if (object2 != null) {
            object3 = new Intent((Context)object, LoginActivity.class);
            String string2 = "source";
            object = ((LoginLikeActivity)object).b;
            ((Intent)object3).putExtra(string2, (String)object);
            ((androidx.activity.result.b)object2).a(object3);
        }
    }

    private final void E0() {
        Object object = new v0(this);
        object = (LoginViewModel)((v0)object).a(LoginViewModel.class);
        LiveData liveData = ((LoginViewModel)object).j();
        k k8 = new k(this);
        LoginLikeActivity$b loginLikeActivity$b = new LoginLikeActivity$b(k8);
        liveData.j(this, loginLikeActivity$b);
        this.d = object;
    }

    private static final Unit F0(LoginLikeActivity loginLikeActivity, UserInfo userInfo) {
        loginLikeActivity.p0();
        if (userInfo != null) {
            loginLikeActivity.finish();
        }
        return Unit.a;
    }

    private final boolean G0() {
        boolean bl = false;
        boolean bl2 = true;
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        try {
            int n8 = googleApiAvailability.isGooglePlayServicesAvailable(this);
            if (n8 == 0) {
                bl = bl2;
            }
        }
        catch (Throwable throwable) {
            a$a a$a = lg.a.a;
            String string2 = throwable.getMessage();
            CharSequence charSequence = new StringBuilder();
            String string3 = "isGooglePlayServicesAvailable error: ";
            charSequence.append(string3);
            charSequence.append(string2);
            string2 = charSequence.toString();
            charSequence = "LoginLikeActivity";
            a$a.h((String)charSequence, string2, throwable, bl2);
        }
        return bl;
    }

    private static final GoogleSignInClient H0(LoginLikeActivity object) {
        GoogleSignInOptions googleSignInOptions = ((LoginLikeActivity)object).q0();
        object = GoogleSignIn.getClient((Activity)object, googleSignInOptions);
        Intrinsics.g(object, "getClient(...)");
        return object;
    }

    private static final ILoginApi I0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private final void J0() {
        boolean bl = this.G0();
        if (!bl) {
            ((zy.e)this.getMViewBinding()).c.setVisibility(8);
            lg.a.a.c("LoginLikeActivity", "Google login hidden: Play services not available", true);
            return;
        }
        ((zy.e)this.getMViewBinding()).c.setVisibility(0);
        FrameLayout frameLayout = ((zy.e)this.getMViewBinding()).c;
        l l8 = new l(this);
        frameLayout.setOnClickListener(l8);
    }

    private static final void K0(LoginLikeActivity loginLikeActivity, View view) {
        loginLikeActivity.o0();
    }

    public static /* synthetic */ void e0(LoginLikeActivity loginLikeActivity, View view) {
        LoginLikeActivity.D0(loginLikeActivity, view);
    }

    public static /* synthetic */ Unit f0(LoginLikeActivity loginLikeActivity, UserInfo userInfo) {
        return LoginLikeActivity.F0(loginLikeActivity, userInfo);
    }

    public static /* synthetic */ GoogleSignInClient g0(LoginLikeActivity loginLikeActivity) {
        return LoginLikeActivity.H0(loginLikeActivity);
    }

    public static /* synthetic */ void h0(LoginLikeActivity loginLikeActivity, ActivityResult activityResult) {
        LoginLikeActivity.z0(loginLikeActivity, activityResult);
    }

    public static /* synthetic */ GoogleSignInOptions i0(LoginLikeActivity loginLikeActivity) {
        return LoginLikeActivity.w0(loginLikeActivity);
    }

    private final void initView() {
        Object object;
        int n8;
        Object object2 = this.c;
        if (object2 != null && (n8 = object2.length()) != 0) {
            object2 = ((zy.e)this.getMViewBinding()).i;
            object = this.c;
            ((TextView)object2).setText((CharSequence)object);
        }
        object2 = ((zy.e)this.getMViewBinding()).j;
        object = new f(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object);
        object2 = ((zy.e)this.getMViewBinding()).d;
        object = new g(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object);
        object2 = vy.b.a;
        n8 = ((b)object2).b() ? 1 : 0;
        if (n8 != 0) {
            object2 = ((zy.e)this.getMViewBinding()).f;
            int n9 = R$string.login_continue_with_phone_or_email;
            object = this.getString(n9);
            ((TextView)object2).setText((CharSequence)object);
            object2 = ((zy.e)this.getMViewBinding()).f;
            n9 = R$mipmap.login_phone_email_icon;
            ((AppCompatTextView)object2).setCompoundDrawablesRelativeWithIntrinsicBounds(n9, 0, 0, 0);
        }
        object2 = ((zy.e)this.getMViewBinding()).b;
        object = new h(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object);
        object2 = ((zy.e)this.getMViewBinding()).g;
        Intrinsics.g(object2, "tvLogIn");
        float f9 = com.blankj.utilcode.util.i.e(8.0f);
        q.c((View)object2, f9);
        object2 = ((zy.e)this.getMViewBinding()).g;
        object = new i(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object);
        object2 = w.a;
        object = ((zy.e)this.getMViewBinding()).h;
        Intrinsics.g(object, "tvPrivacy");
        ((w)object2).a(this, (AppCompatTextView)object);
        this.J0();
    }

    public static /* synthetic */ void j0(LoginLikeActivity loginLikeActivity, View view) {
        LoginLikeActivity.B0(loginLikeActivity, view);
    }

    public static /* synthetic */ void k0(LoginLikeActivity loginLikeActivity, View view) {
        LoginLikeActivity.K0(loginLikeActivity, view);
    }

    public static /* synthetic */ void l0(LoginLikeActivity loginLikeActivity, View view) {
        LoginLikeActivity.C0(loginLikeActivity, view);
    }

    public static /* synthetic */ ILoginApi m0() {
        return LoginLikeActivity.I0();
    }

    public static /* synthetic */ void n0(LoginLikeActivity loginLikeActivity, View view) {
        LoginLikeActivity.A0(loginLikeActivity, view);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void o0() {
        boolean bl = this.G0();
        if (!bl) {
            return;
        }
        Object object = new HashMap();
        String string2 = "google";
        object.put("module_name", string2);
        Scope[] scopeArray = this.b;
        if (scopeArray != null) {
            string2 = "source";
            object.put(string2, scopeArray);
        }
        scopeArray = hj.i.a;
        string2 = "sign_up_dialog";
        scopeArray.p(string2, (Map)object);
        object = GoogleSignIn.getLastSignedInAccount(this);
        if (object != null) {
            scopeArray = this.q0().getScopeArray();
            int n8 = scopeArray.length;
            boolean bl2 = GoogleSignIn.hasPermissions((GoogleSignInAccount)object, scopeArray = Arrays.copyOf(scopeArray, n8));
            if (bl2 && !(bl2 = ((GoogleSignInAccount)object).isExpired())) {
                this.v0((GoogleSignInAccount)object);
                return;
            }
        }
        this.u0();
    }

    private final void p0() {
        ck.h h9 = this.i;
        if (h9 != null) {
            h9.dismiss();
        }
    }

    private final GoogleSignInOptions q0() {
        return (GoogleSignInOptions)this.g.getValue();
    }

    private final GoogleSignInClient r0() {
        return (GoogleSignInClient)this.h.getValue();
    }

    private final ILoginApi s0() {
        return (ILoginApi)this.e.getValue();
    }

    private final void showLoading() {
        ck.h h9 = this.i;
        if (h9 == null) {
            this.i = h9 = new ck.h(this);
        }
        if ((h9 = this.i) != null) {
            h9.show();
        }
    }

    private final void u0() {
        Intent intent = this.r0().getSignInIntent();
        Intrinsics.g(intent, "getSignInIntent(...)");
        this.startActivityForResult(intent, 10010);
    }

    private final void v0(GoogleSignInAccount object) {
        if (object != null && (object = ((GoogleSignInAccount)object).getIdToken()) != null) {
            this.showLoading();
            LoginViewModel loginViewModel = this.d;
            if (loginViewModel != null) {
                String string2 = this.f;
                loginViewModel.k((String)object, string2);
            }
        }
    }

    private static final GoogleSignInOptions w0(LoginLikeActivity object) {
        GoogleSignInOptions googleSignInOptions = GoogleSignInOptions.DEFAULT_SIGN_IN;
        GoogleSignInOptions$Builder googleSignInOptions$Builder = new GoogleSignInOptions$Builder(googleSignInOptions);
        int n8 = R$string.google_client_token;
        object = ((Context)object).getString(n8);
        object = googleSignInOptions$Builder.requestIdToken((String)object).requestEmail().requestProfile().build();
        Intrinsics.g(object, "build(...)");
        return object;
    }

    private final void x0(Task object) {
        Object object2 = ApiException.class;
        object = ((Task)object).getResult((Class)object2);
        object = (GoogleSignInAccount)object;
        try {
            this.v0((GoogleSignInAccount)object);
        }
        catch (ApiException apiException) {
            object2 = lg.a.a;
            int n8 = apiException.getStatusCode();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("signInResult failed code=");
            stringBuilder.append(n8);
            String string2 = stringBuilder.toString();
            boolean bl = true;
            String string3 = "LoginLikeActivity";
            ((a$a)object2).x(string3, string2, bl);
        }
    }

    private final void y0() {
        Object object = new f.j();
        j j8 = new j(this);
        this.a = object = this.registerForActivityResult((a)object, j8);
    }

    private static final void z0(LoginLikeActivity object, ActivityResult object2) {
        String string2 = "it";
        Intrinsics.h(object2, string2);
        int n8 = ((ActivityResult)object2).getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            ((Activity)object).setResult(n9);
            ((BaseCommonActivity)object).finish();
        } else {
            n8 = ((ActivityResult)object2).getResultCode();
            if (n8 == (n9 = 10086)) {
                boolean bl;
                if ((object2 = ((ActivityResult)object2).getData()) != null) {
                    string2 = "KEY_LOGIN_TYPE";
                    object2 = ((Intent)object2).getStringExtra(string2);
                } else {
                    bl = false;
                    object2 = null;
                }
                bl = Intrinsics.c(object2, "PHONE");
                string2 = "source";
                if (bl) {
                    object2 = ((LoginLikeActivity)object).a;
                    if (object2 != null) {
                        Class<LoginPwdActivity> clazz = LoginPwdActivity.class;
                        Intent intent = new Intent((Context)object, clazz);
                        object = ((LoginLikeActivity)object).b;
                        intent.putExtra(string2, (String)object);
                        ((androidx.activity.result.b)object2).a(intent);
                    }
                } else {
                    object2 = ((LoginLikeActivity)object).a;
                    if (object2 != null) {
                        Class<LoginEmailPwdActivity> clazz = LoginEmailPwdActivity.class;
                        Intent intent = new Intent((Context)object, clazz);
                        object = ((LoginLikeActivity)object).b;
                        intent.putExtra(string2, (String)object);
                        ((androidx.activity.result.b)object2).a(intent);
                    }
                }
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
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    protected void onActivityResult(int n8, int n9, Intent intent) {
        super.onActivityResult(n8, n9, intent);
        n9 = 10010;
        if (n8 == n9) {
            n8 = this.G0() ? 1 : 0;
            if (n8 == 0) {
                return;
            }
            Task task2 = GoogleSignIn.getSignedInAccountFromIntent(intent);
            String string2 = "getSignedInAccountFromIntent(...)";
            Intrinsics.g(task2, string2);
            this.x0(task2);
        }
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.getIntent();
        String string2 = "source";
        object = ((Intent)object).getStringExtra(string2);
        String string3 = null;
        if (object != null) {
            Object object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
                string2 = (String)((HashMap)object2).put(string2, object);
            }
        } else {
            object = null;
        }
        this.b = object;
        object = this.getIntent();
        string2 = "title_name";
        this.c = object = ((Intent)object).getStringExtra(string2);
        object = this.s0();
        if (object != null && (object = object.i()) != null) {
            string3 = ((UserInfo)object).getUserId();
        }
        this.f = string3;
        object = new StringBuilder();
        ((StringBuilder)object).append("LoginLikeActivity: oldUid -> ");
        ((StringBuilder)object).append(string3);
        this.E0();
        this.initView();
        this.y0();
    }

    public zy.e t0() {
        zy.e e9 = zy.e.c(this.getLayoutInflater());
        Intrinsics.g(e9, "inflate(...)");
        return e9;
    }
}

