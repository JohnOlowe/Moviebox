/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import ck.h;
import com.blankj.utilcode.util.KeyboardUtils;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.memberapi.IPremiumApi;
import com.transsnet.login.R$string;
import com.transsnet.login.email.LoginEmailPwdActivity$a;
import com.transsnet.login.email.LoginEmailPwdActivity$b;
import com.transsnet.login.email.a0;
import com.transsnet.login.email.j;
import com.transsnet.login.email.k;
import com.transsnet.login.email.l;
import com.transsnet.login.email.m;
import com.transsnet.login.email.n;
import com.transsnet.login.email.o;
import com.transsnet.login.email.p;
import com.transsnet.login.email.q;
import com.transsnet.login.email.r;
import com.transsnet.login.email.s;
import com.transsnet.login.email.t;
import com.transsnet.login.email.u;
import com.transsnet.login.email.v;
import com.transsnet.login.email.x;
import com.transsnet.login.email.y;
import com.transsnet.login.email.z;
import com.transsnet.login.phone.LoginPhoneCodeActivity;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.phone.widget.LoginPwdEditText;
import com.transsnet.login.w;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import hj.b;
import hj.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lh.a;
import lh.a$a;
import uh.b$a;
import zy.c;

public final class LoginEmailPwdActivity
extends BaseActivity {
    private LoginPhoneViewModel a;
    private h b;
    private LoginSmsCodeRequest c;
    private ArrayList d;
    private String e;
    private final Lazy f;
    private final Lazy g;
    private String h;
    private androidx.activity.result.b i;
    private final Runnable j;

    public LoginEmailPwdActivity() {
        Object object = new LoginSmsCodeRequest();
        this.c = object;
        this.d = object;
        object = new j();
        this.f = object = LazyKt.b((Function0)object);
        object = new s();
        this.g = object = LazyKt.b((Function0)object);
        this.j = object = new t(this);
    }

    private final void A0() {
        ((c)this.getMViewBinding()).l.setVisibility(8);
    }

    private final void B0() {
        h h9 = this.b;
        if (h9 != null) {
            h9.dismiss();
        }
    }

    private final void C0() {
        this.showLoading();
        Object object = String.valueOf(((c)this.getMViewBinding()).g.getText());
        this.c.setMail((String)object);
        Serializable serializable = this.d;
        boolean bl = serializable.contains(object);
        if (bl) {
            object = this.a;
            if (object != null) {
                serializable = this.c;
                int n8 = 2;
                ((LoginPhoneViewModel)object).E((LoginSmsCodeRequest)serializable, n8);
            }
        } else {
            object = this.a;
            if (object != null) {
                serializable = this.c;
                ((LoginPhoneViewModel)object).q((LoginSmsCodeRequest)serializable);
            }
        }
    }

    private final IPremiumApi D0() {
        return (IPremiumApi)this.f.getValue();
    }

    private final ILoginApi E0() {
        return (ILoginApi)this.g.getValue();
    }

    private static final IPremiumApi G0() {
        Object[] objectArray = new Object[]{};
        return (IPremiumApi)TheRouter.d(IPremiumApi.class, objectArray);
    }

    private final void H0() {
        Object object = new f.j();
        l l8 = new l(this);
        this.i = object = this.registerForActivityResult((f.a)object, l8);
    }

    private static final void I0(LoginEmailPwdActivity loginEmailPwdActivity, ActivityResult activityResult) {
        String string2 = "it";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            loginEmailPwdActivity.setResult(n9);
            loginEmailPwdActivity.finish();
        }
    }

    private static final void J0(c object, View object2) {
        int n8;
        object2 = ((c)object).d;
        boolean bl = ((View)object2).isSelected() ^ true;
        ((View)object2).setSelected(bl);
        object2 = ((c)object).h;
        Object object3 = ((c)object).d;
        bl = ((View)object3).isSelected();
        object3 = bl ? HideReturnsTransformationMethod.getInstance() : new bz.a();
        ((TextView)object2).setTransformationMethod((TransformationMethod)object3);
        object = ((c)object).h;
        object2 = ((AppCompatEditText)object).getText();
        if (object2 != null) {
            n8 = object2.length();
        } else {
            n8 = 0;
            object2 = null;
        }
        ((EditText)object).setSelection(n8);
    }

    private static final void K0(LoginEmailPwdActivity object, View view) {
        boolean n8 = super.y0();
        if (n8) {
            super.C0();
        } else {
            object = uh.b.a;
            int n9 = R$string.login_email_err;
            ((b$a)object).d(n9);
        }
    }

    private static final void L0(LoginEmailPwdActivity loginEmailPwdActivity, View object) {
        object = new Intent();
        ((Intent)object).putExtra("KEY_LOGIN_TYPE", "PHONE");
        loginEmailPwdActivity.setResult(10086, (Intent)object);
        loginEmailPwdActivity.finish();
    }

    private static final void M0(LoginEmailPwdActivity object, View object2) {
        object2 = nh.m.a;
        boolean n8 = ((nh.m)object2).e();
        if (n8) {
            boolean bl = super.y0();
            if (!bl) {
                int n9 = R$string.login_email_err;
                object2 = ((Context)object).getString(n9);
                super.a1((String)object2);
                return;
            }
            boolean bl2 = super.z0();
            if (!bl2) {
                int n10 = R$string.login_account_err;
                object2 = ((Context)object).getString(n10);
                super.a1((String)object2);
                return;
            }
            super.showLoading();
            object2 = ((c)((BaseCommonActivity)object).getMViewBinding()).h.getText();
            Object object3 = "";
            if (object2 == null || (object2 = object2.toString()) == null) {
                object2 = object3;
            }
            Object object4 = ((LoginEmailPwdActivity)object).c;
            CharSequence charSequence = ((c)((BaseCommonActivity)object).getMViewBinding()).g.getText();
            if (charSequence != null && (charSequence = charSequence.toString()) != null) {
                object3 = charSequence;
            }
            ((LoginSmsCodeRequest)object4).setMail((String)object3);
            object3 = ((LoginEmailPwdActivity)object).c;
            object4 = lh.a.a;
            object2 = ((a$a)object4).d((String)object2);
            ((LoginSmsCodeRequest)object3).setPassword((String)object2);
            object2 = ((LoginEmailPwdActivity)object).a;
            if (object2 != null) {
                object = ((LoginEmailPwdActivity)object).c;
                ((LoginPhoneViewModel)object2).J((LoginSmsCodeRequest)object);
            }
        } else {
            object = uh.b.a;
            int n11 = R$string.login_net_err;
            ((b$a)object).d(n11);
        }
    }

    private static final void N0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        loginEmailPwdActivity.onBackPressed();
    }

    private static final void O0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        KeyboardUtils.d(loginEmailPwdActivity);
    }

    private static final Unit P0(LoginEmailPwdActivity loginEmailPwdActivity, boolean bl, String string2) {
        loginEmailPwdActivity.a1(string2);
        return Unit.a;
    }

    private static final void Q0(c c9, LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        c9.g.setText(null);
        loginEmailPwdActivity.c.setPhone(null);
    }

    private final void R0() {
        Object object = new v0(this);
        Object object2 = LoginPhoneViewModel.class;
        this.a = object = (LoginPhoneViewModel)((v0)object).a((Class)object2);
        if (object != null) {
            object2 = ((LoginPhoneViewModel)object).C();
            Object object3 = new m(this);
            LoginEmailPwdActivity$b loginEmailPwdActivity$b = new LoginEmailPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginEmailPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).B();
            object3 = new n(this);
            loginEmailPwdActivity$b = new LoginEmailPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginEmailPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).A();
            object3 = new o(this);
            loginEmailPwdActivity$b = new LoginEmailPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginEmailPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).G();
            object3 = new p(this);
            loginEmailPwdActivity$b = new LoginEmailPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginEmailPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).u();
            object3 = new q(this);
            loginEmailPwdActivity$b = new LoginEmailPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginEmailPwdActivity$b);
            object = ((LoginPhoneViewModel)object).t();
            object2 = new r(this);
            object3 = new LoginEmailPwdActivity$b((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
    }

    private static final Unit S0(LoginEmailPwdActivity loginEmailPwdActivity, String string2) {
        loginEmailPwdActivity.b1(string2);
        return Unit.a;
    }

    private static final Unit T0(LoginEmailPwdActivity object, UserInfo object2) {
        Object object3;
        int n8;
        ((LoginEmailPwdActivity)object).B0();
        if (object2 != null) {
            KeyboardUtils.d((Activity)object);
            n8 = -1;
            ((Activity)object).setResult(n8);
            ((BaseCommonActivity)object).finish();
        }
        if ((object2 = ((LoginEmailPwdActivity)object).e) != null && (n8 = object2.length()) != 0 && (object2 = ((LoginEmailPwdActivity)object).D0()) != null) {
            object3 = ((LoginEmailPwdActivity)object).e;
            Intrinsics.e(object3);
            object2.p((String)object3);
        }
        object2 = new HashMap();
        String string2 = "true";
        object2.put("is_login", string2);
        object3 = ((LoginEmailPwdActivity)object).h;
        if (object3 != null) {
            string2 = "source";
            object2.put(string2, object3);
        }
        object3 = hj.i.a;
        object = ((LoginEmailPwdActivity)object).getPageName();
        ((i)object3).p((String)object, (Map)object2);
        return Unit.a;
    }

    private static final Unit U0(LoginEmailPwdActivity object, String object2) {
        if (object2 != null) {
            ((LoginEmailPwdActivity)object).a1((String)object2);
        }
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        object2 = String.valueOf(object2);
        String string2 = "error_code";
        hashMap.put(string2, object2);
        object2 = ((LoginEmailPwdActivity)object).h;
        if (object2 != null) {
            string2 = "source";
            hashMap.put(string2, object2);
        }
        object2 = hj.i.a;
        object = ((LoginEmailPwdActivity)object).getPageName();
        ((i)object2).p((String)object, hashMap);
        return Unit.a;
    }

    private static final Unit V0(LoginEmailPwdActivity object, LoginSmsCodeRequest object2) {
        ((LoginEmailPwdActivity)object).B0();
        if (object2 != null) {
            object2 = new Intent((Context)object, LoginPhoneCodeActivity.class);
            Object object3 = ((LoginEmailPwdActivity)object).c;
            ((Intent)object2).putExtra("requestData", (Serializable)object3);
            Object object4 = new LoginCheckPhoneExistResult();
            boolean bl = true;
            ((LoginCheckPhoneExistResult)object4).setReset(bl);
            ((Intent)object2).putExtra("checkPhoneData", (Serializable)object4);
            object4 = "source";
            object3 = ((LoginEmailPwdActivity)object).h;
            ((Intent)object2).putExtra((String)object4, (String)object3);
            object = ((LoginEmailPwdActivity)object).i;
            if (object != null) {
                ((androidx.activity.result.b)object).a(object2);
            }
        }
        return Unit.a;
    }

    private static final Unit W0(LoginEmailPwdActivity object, LoginCheckPhoneExistResult object2) {
        if (object2 == null) {
            super.B0();
        } else {
            boolean n8 = ((LoginCheckPhoneExistResult)object2).getExists();
            if (n8) {
                object2 = ((LoginEmailPwdActivity)object).d;
                String string2 = ((LoginEmailPwdActivity)object).c.getCc();
                String string3 = ((LoginEmailPwdActivity)object).c.getPhone();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(string3);
                string2 = stringBuilder.toString();
                ((ArrayList)object2).add(string2);
                object2 = ((LoginEmailPwdActivity)object).a;
                if (object2 != null) {
                    object = ((LoginEmailPwdActivity)object).c;
                    int n9 = 2;
                    ((LoginPhoneViewModel)object2).E((LoginSmsCodeRequest)object, n9);
                }
            } else {
                super.B0();
                object = uh.b.a;
                int n10 = R$string.login_email_not_exist;
                ((b$a)object).d(n10);
            }
        }
        return Unit.a;
    }

    private static final Unit X0(LoginEmailPwdActivity loginEmailPwdActivity, String string2) {
        loginEmailPwdActivity.a1(string2);
        return Unit.a;
    }

    private static final ILoginApi Y0() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    private static final void Z0(LoginEmailPwdActivity callback) {
        int n8;
        String string2 = ((LoginEmailPwdActivity)callback).c.getMail();
        callback = string2 != null && (n8 = string2.length()) != 0 ? ((c)((BaseCommonActivity)callback).getMViewBinding()).h : ((c)((BaseCommonActivity)callback).getMViewBinding()).g;
        ((View)callback).clearFocus();
        ((View)callback).requestFocus();
        KeyboardUtils.i((View)callback);
    }

    private final void a1(String object) {
        if (object == null) {
            this.A0();
        } else {
            ((c)this.getMViewBinding()).l.setText((CharSequence)object);
            object = ((c)this.getMViewBinding()).l;
            ((View)object).setVisibility(0);
        }
    }

    private final void b1(String string2) {
        ((c)this.getMViewBinding()).g.setText(string2);
    }

    public static /* synthetic */ void e0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        LoginEmailPwdActivity.O0(loginEmailPwdActivity, view);
    }

    public static /* synthetic */ void f0(LoginEmailPwdActivity loginEmailPwdActivity, ActivityResult activityResult) {
        LoginEmailPwdActivity.I0(loginEmailPwdActivity, activityResult);
    }

    public static /* synthetic */ Unit g0(LoginEmailPwdActivity loginEmailPwdActivity, LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        return LoginEmailPwdActivity.W0(loginEmailPwdActivity, loginCheckPhoneExistResult);
    }

    public static /* synthetic */ void h0(LoginEmailPwdActivity loginEmailPwdActivity) {
        LoginEmailPwdActivity.Z0(loginEmailPwdActivity);
    }

    public static /* synthetic */ void i0(c c9, View view) {
        LoginEmailPwdActivity.J0(c9, view);
    }

    private final void initData() {
        String string2 = this.c.getMail();
        if (string2 != null) {
            ((c)this.getMViewBinding()).g.setText(string2);
            Object object = ((c)this.getMViewBinding()).g;
            int n8 = string2.length();
            ((EditText)object).setSelection(n8);
            object = this.d;
            ((ArrayList)object).add(string2);
        }
    }

    public static /* synthetic */ void j0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        LoginEmailPwdActivity.M0(loginEmailPwdActivity, view);
    }

    public static /* synthetic */ void k0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        LoginEmailPwdActivity.N0(loginEmailPwdActivity, view);
    }

    public static /* synthetic */ Unit l0(LoginEmailPwdActivity loginEmailPwdActivity, boolean bl, String string2) {
        return LoginEmailPwdActivity.P0(loginEmailPwdActivity, bl, string2);
    }

    public static /* synthetic */ IPremiumApi m0() {
        return LoginEmailPwdActivity.G0();
    }

    public static /* synthetic */ void n0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        LoginEmailPwdActivity.K0(loginEmailPwdActivity, view);
    }

    public static /* synthetic */ void o0(c c9, LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        LoginEmailPwdActivity.Q0(c9, loginEmailPwdActivity, view);
    }

    public static /* synthetic */ void p0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        LoginEmailPwdActivity.L0(loginEmailPwdActivity, view);
    }

    public static /* synthetic */ Unit q0(LoginEmailPwdActivity loginEmailPwdActivity, LoginSmsCodeRequest loginSmsCodeRequest) {
        return LoginEmailPwdActivity.V0(loginEmailPwdActivity, loginSmsCodeRequest);
    }

    public static /* synthetic */ Unit r0(LoginEmailPwdActivity loginEmailPwdActivity, UserInfo userInfo) {
        return LoginEmailPwdActivity.T0(loginEmailPwdActivity, userInfo);
    }

    public static /* synthetic */ Unit s0(LoginEmailPwdActivity loginEmailPwdActivity, String string2) {
        return LoginEmailPwdActivity.X0(loginEmailPwdActivity, string2);
    }

    private final void showLoading() {
        h h9 = this.b;
        if (h9 == null) {
            this.b = h9 = new h(this);
        }
        if ((h9 = this.b) != null) {
            h9.show();
        }
    }

    public static /* synthetic */ ILoginApi t0() {
        return LoginEmailPwdActivity.Y0();
    }

    public static /* synthetic */ Unit u0(LoginEmailPwdActivity loginEmailPwdActivity, String string2) {
        return LoginEmailPwdActivity.U0(loginEmailPwdActivity, string2);
    }

    public static /* synthetic */ Unit v0(LoginEmailPwdActivity loginEmailPwdActivity, String string2) {
        return LoginEmailPwdActivity.S0(loginEmailPwdActivity, string2);
    }

    public static final /* synthetic */ boolean w0(LoginEmailPwdActivity loginEmailPwdActivity) {
        return loginEmailPwdActivity.y0();
    }

    public static final /* synthetic */ void x0(LoginEmailPwdActivity loginEmailPwdActivity) {
        loginEmailPwdActivity.A0();
    }

    private final boolean y0() {
        boolean bl;
        Editable editable = ((c)this.getMViewBinding()).g.getText();
        if (editable != null && (bl = com.blankj.utilcode.util.u.b(editable))) {
            bl = true;
        } else {
            bl = false;
            editable = null;
        }
        return bl;
    }

    private final boolean z0() {
        int n8;
        LoginPwdEditText loginPwdEditText = ((c)this.getMViewBinding()).h;
        int n9 = loginPwdEditText.length();
        if (n9 >= (n8 = 6)) {
            n9 = 1;
        } else {
            n9 = 0;
            loginPwdEditText = null;
        }
        return n9 != 0;
    }

    public c F0() {
        c c9 = zy.c.c(this.getLayoutInflater());
        Intrinsics.g(c9, "inflate(...)");
        return c9;
    }

    public String getPageName() {
        return "email_password_login";
    }

    public void initView(Bundle object) {
        Object object2;
        Object object3;
        object = this.getIntent();
        if (object != null && (object = ((Intent)object).getStringExtra((String)(object3 = "source"))) != null) {
            object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((b)object2).g()) != null) {
                object3 = (String)((HashMap)object2).put(object3, object);
            }
        } else {
            object = null;
        }
        this.h = object;
        object = this.getIntent();
        object3 = "requestData";
        if ((object = ((Intent)object).getSerializableExtra((String)object3)) == null) {
            object = this.c;
        }
        if ((object = (LoginSmsCodeRequest)object) != null) {
            this.c = object;
        }
        object = this.c;
        int n8 = 1;
        ((LoginSmsCodeRequest)object).setAuthType(n8);
        object = (c)this.getMViewBinding();
        ((View)((c)object).e).setSelected(n8 != 0);
        object3 = ((c)object).e;
        object2 = new u(this);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
        object3 = ((c)object).b;
        object2 = new v(this);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
        object3 = ((c)object).b();
        object2 = new com.transsnet.login.email.w(this);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
        object3 = this.c.getMail();
        if (object3 == null) {
            object3 = "";
        }
        ((c)object).g.setText((CharSequence)object3);
        object2 = ((c)object).g;
        n8 = ((String)object3).length();
        ((EditText)object2).setSelection(n8);
        object3 = ((c)object).g;
        Intrinsics.g(object3, "etMail");
        object2 = new LoginEmailPwdActivity$a(this, (c)object);
        ((TextView)object3).addTextChangedListener((TextWatcher)object2);
        object3 = ((c)object).h;
        object2 = new x(this);
        ((LoginPwdEditText)object3).setEnableStatusChangeListener((Function2)object2);
        object3 = ((c)object).c;
        object2 = new y((c)object, this);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
        object3 = ((c)object).d;
        object2 = new z((c)object);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
        object3 = ((c)object).j;
        object2 = new a0(this);
        ((View)object3).setOnClickListener((View.OnClickListener)object2);
        object3 = ((c)object).f;
        Intrinsics.g(object3, "btnPhoneLogin");
        float f9 = com.blankj.utilcode.util.i.e(8.0f);
        com.transsion.baseui.util.q.c((View)object3, f9);
        object = ((c)object).f;
        object3 = new k(this);
        ((View)object).setOnClickListener((View.OnClickListener)object3);
        object = w.a;
        object3 = ((c)this.getMViewBinding()).k;
        Intrinsics.g(object3, "tvPrivacy");
        ((w)object).a(this, (AppCompatTextView)object3);
    }

    public boolean isStatusDark() {
        return ak.x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public b newLogViewConfig() {
        String string2 = this.getPageName();
        b b9 = new b(string2, false, 2, null);
        return b9;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = this.E0();
        object = object != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null;
        this.e = object;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LoginEmailPwdActivity: oldUid -> ");
        stringBuilder.append((String)object);
        this.H0();
        this.R0();
        this.initData();
    }

    protected void onDestroy() {
        super.onDestroy();
        androidx.activity.result.b b9 = this.i;
        if (b9 != null) {
            b9.c();
        }
        this.B0();
    }

    public void onPause() {
        super.onPause();
        AppCompatEditText appCompatEditText = ((c)this.getMViewBinding()).g;
        Runnable runnable2 = this.j;
        appCompatEditText.removeCallbacks(runnable2);
    }

    public void onResume() {
        super.onResume();
        AppCompatEditText appCompatEditText = ((c)this.getMViewBinding()).g;
        Runnable runnable2 = this.j;
        appCompatEditText.postDelayed(runnable2, 500L);
    }
}

