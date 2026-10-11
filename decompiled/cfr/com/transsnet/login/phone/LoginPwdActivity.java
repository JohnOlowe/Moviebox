/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import ak.x;
import android.app.Activity;
import android.app.PendingIntent;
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
import androidx.activity.result.IntentSenderRequest$a;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import bz.a;
import ck.h;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.i;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.Credentials;
import com.google.android.gms.auth.api.credentials.CredentialsClient;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.auth.api.credentials.HintRequest$Builder;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.baseui.util.q;
import com.transsion.memberapi.IPremiumApi;
import com.transsnet.login.R$string;
import com.transsnet.login.country.LoginSelectCountryActivity;
import com.transsnet.login.phone.LoginPhoneCodeActivity;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.LoginPwdActivity$a;
import com.transsnet.login.phone.LoginPwdActivity$b;
import com.transsnet.login.phone.b0;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.phone.c0;
import com.transsnet.login.phone.d0;
import com.transsnet.login.phone.e0;
import com.transsnet.login.phone.f0;
import com.transsnet.login.phone.g0;
import com.transsnet.login.phone.h0;
import com.transsnet.login.phone.i0;
import com.transsnet.login.phone.j0;
import com.transsnet.login.phone.k0;
import com.transsnet.login.phone.l0;
import com.transsnet.login.phone.m0;
import com.transsnet.login.phone.n0;
import com.transsnet.login.phone.o0;
import com.transsnet.login.phone.p0;
import com.transsnet.login.phone.q0;
import com.transsnet.login.phone.r0;
import com.transsnet.login.phone.s0;
import com.transsnet.login.phone.t0;
import com.transsnet.login.phone.u0;
import com.transsnet.login.phone.v0;
import com.transsnet.login.phone.w0;
import com.transsnet.login.phone.widget.LoginPwdEditText;
import com.transsnet.login.w;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.Country;
import com.transsnet.loginapi.bean.UserInfo;
import f.j;
import f.k;
import hj.b;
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
import lh.a$a;
import nh.m;
import uh.b$a;
import zy.g;

public final class LoginPwdActivity
extends BaseActivity {
    private LoginPhoneViewModel a;
    private Country b;
    private boolean c;
    private h d;
    private LoginSmsCodeRequest e;
    private String f;
    private final Lazy g;
    private final Lazy h;
    private ArrayList i;
    private String j;
    private androidx.activity.result.b k;
    private androidx.activity.result.b l;
    private androidx.activity.result.b m;
    private final Runnable n;
    private boolean o;

    public LoginPwdActivity() {
        Object object = new LoginSmsCodeRequest();
        this.e = object;
        object = new w0();
        this.g = object = LazyKt.b((Function0)object);
        object = new c0();
        this.h = object = LazyKt.b((Function0)object);
        object = new ArrayList();
        this.i = object;
        this.n = object = new d0(this);
    }

    public static final /* synthetic */ void A0(LoginPwdActivity loginPwdActivity) {
        loginPwdActivity.E0();
    }

    public static final /* synthetic */ void B0(LoginPwdActivity loginPwdActivity) {
        loginPwdActivity.H0();
    }

    private final boolean C0() {
        boolean bl;
        Country country = this.b;
        if (country != null) {
            bl = true;
        } else {
            bl = false;
            country = null;
        }
        return bl;
    }

    private final void D0() {
        block11: {
            boolean bl = true;
            Object object = new HintRequest$Builder();
            object = ((HintRequest$Builder)object).setPhoneNumberIdentifierSupported(bl);
            object = ((HintRequest$Builder)object).build();
            Object object2 = "build(...)";
            Intrinsics.g(object, (String)object2);
            object2 = Credentials.getClient(this);
            object = ((CredentialsClient)object2).getHintPickerIntent((HintRequest)object);
            object2 = "getHintPickerIntent(...)";
            Intrinsics.g(object, (String)object2);
            object2 = new IntentSenderRequest$a((PendingIntent)object);
            object = ((IntentSenderRequest$a)object2).a();
            object2 = this.k;
            if (object2 == null) break block11;
            try {
                ((androidx.activity.result.b)object2).a(object);
            }
            catch (Exception exception) {
                this.c = bl;
                AppCompatEditText appCompatEditText = ((g)this.getMViewBinding()).g;
                KeyboardUtils.i(appCompatEditText);
            }
        }
    }

    private final void E0() {
        boolean bl = this.C0();
        bl = bl && (bl = this.F0()) && (bl = this.G0());
        this.o = bl;
    }

    private final boolean F0() {
        int n8;
        Editable editable = ((g)this.getMViewBinding()).g.getText();
        boolean bl = false;
        if (editable != null) {
            n8 = editable.length();
        } else {
            n8 = 0;
            editable = null;
        }
        if (n8 > 0) {
            bl = true;
        }
        return bl;
    }

    private final boolean G0() {
        return ((g)this.getMViewBinding()).h.isCanClickNext();
    }

    private final void H0() {
        ((g)this.getMViewBinding()).n.setVisibility(8);
    }

    private final void I0() {
        h h9 = this.d;
        if (h9 != null) {
            h9.dismiss();
        }
    }

    private final void J0() {
        this.showLoading();
        Object object = String.valueOf(((g)this.getMViewBinding()).g.getText());
        this.e.setPhone((String)object);
        object = this.e;
        Object object2 = this.b;
        object2 = object2 != null ? ((Country)object2).getCode() : null;
        ((LoginSmsCodeRequest)object).setCc((String)object2);
        object = this.i;
        object2 = this.e.getCc();
        String string2 = this.e.getPhone();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(string2);
        object2 = stringBuilder.toString();
        boolean bl = ((ArrayList)object).contains(object2);
        if (bl) {
            object = this.a;
            if (object != null) {
                object2 = this.e;
                int n8 = 2;
                ((LoginPhoneViewModel)object).E((LoginSmsCodeRequest)object2, n8);
            }
        } else {
            object = this.a;
            if (object != null) {
                object2 = this.e;
                ((LoginPhoneViewModel)object).q((LoginSmsCodeRequest)object2);
            }
        }
    }

    private final IPremiumApi K0() {
        return (IPremiumApi)this.g.getValue();
    }

    private final ILoginApi L0() {
        return (ILoginApi)this.h.getValue();
    }

    private static final IPremiumApi N0() {
        Object[] objectArray = new Object[]{};
        return (IPremiumApi)TheRouter.d(IPremiumApi.class, objectArray);
    }

    private final void O0() {
        Object object = new j();
        androidx.activity.result.a a9 = new l0(this);
        this.l = object = this.registerForActivityResult((f.a)object, a9);
        object = new k();
        a9 = new n0(this);
        this.k = object = this.registerForActivityResult((f.a)object, a9);
        object = new j();
        a9 = new o0(this);
        this.m = object = this.registerForActivityResult((f.a)object, a9);
    }

    private static final void P0(LoginPwdActivity loginPwdActivity, ActivityResult object) {
        String string2 = "it";
        Intrinsics.h(object, string2);
        int n8 = ((ActivityResult)object).getResultCode();
        int n9 = -1;
        if (n8 == n9 && (object = ((ActivityResult)object).getData()) != null && (n8 = (object = ((Intent)object).getSerializableExtra(string2 = "countryCode")) instanceof Country) != 0) {
            object = (Country)object;
            loginPwdActivity.m1((Country)object);
        }
    }

    private static final void Q0(LoginPwdActivity loginPwdActivity, ActivityResult object) {
        Object object2 = "it";
        Intrinsics.h(object, (String)object2);
        int n8 = ((ActivityResult)object).getResultCode();
        int n9 = -1;
        if (n8 == n9 && (object = ((ActivityResult)object).getData()) != null && (object = (object = (Credential)((Intent)object).getParcelableExtra((String)(object2 = "com.google.android.gms.credentials.Credential"))) != null ? ((Credential)object).getId() : null) != null && (object2 = loginPwdActivity.a) != null) {
            ((LoginPhoneViewModel)object2).r((String)object);
        }
        loginPwdActivity.c = true;
    }

    private static final void R0(LoginPwdActivity loginPwdActivity, ActivityResult activityResult) {
        String string2 = "it";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            loginPwdActivity.setResult(n9);
            loginPwdActivity.finish();
        }
    }

    private static final void S0(g object, View object2) {
        int n8;
        object2 = ((g)object).e;
        boolean bl = ((View)object2).isSelected() ^ true;
        ((View)object2).setSelected(bl);
        object2 = ((g)object).h;
        Object object3 = ((g)object).e;
        bl = ((View)object3).isSelected();
        object3 = bl ? HideReturnsTransformationMethod.getInstance() : new a();
        ((TextView)object2).setTransformationMethod((TransformationMethod)object3);
        object = ((g)object).h;
        object2 = ((AppCompatEditText)object).getText();
        if (object2 != null) {
            n8 = object2.length();
        } else {
            n8 = 0;
            object2 = null;
        }
        ((EditText)object).setSelection(n8);
    }

    private static final void T0(LoginPwdActivity object, View view) {
        boolean n8 = super.C0();
        if (!n8) {
            object = uh.b.a;
            int n9 = R$string.login_select_country_code_tips;
            ((b$a)object).d(n9);
        } else {
            boolean bl = super.F0();
            if (!bl) {
                object = uh.b.a;
                int n10 = R$string.login_phone_err;
                ((b$a)object).d(n10);
            } else {
                super.J0();
            }
        }
    }

    private static final void U0(LoginPwdActivity loginPwdActivity, View object) {
        object = new Intent();
        ((Intent)object).putExtra("KEY_LOGIN_TYPE", "EMAIL");
        loginPwdActivity.setResult(10086, (Intent)object);
        loginPwdActivity.finish();
    }

    private static final void V0(LoginPwdActivity object, View object2) {
        object2 = nh.m.a;
        boolean n8 = ((m)object2).e();
        if (n8) {
            boolean bl = super.C0();
            if (!bl) {
                int n9 = R$string.login_select_country_code_tips;
                object2 = ((Context)object).getString(n9);
                super.l1((String)object2);
            } else {
                boolean bl2 = super.F0();
                if (!bl2) {
                    int n10 = R$string.login_phone_err;
                    object2 = ((Context)object).getString(n10);
                    super.l1((String)object2);
                } else {
                    boolean bl3 = super.G0();
                    if (!bl3) {
                        int n11 = R$string.login_account_err;
                        object2 = ((Context)object).getString(n11);
                        super.l1((String)object2);
                    } else {
                        super.showLoading();
                        object2 = ((LoginPwdActivity)object).e;
                        Object object3 = ((g)((BaseCommonActivity)object).getMViewBinding()).g.getText();
                        if (object3 == null || (object3 = object3.toString()) == null) {
                            object3 = "";
                        }
                        ((LoginSmsCodeRequest)object2).setPhone((String)object3);
                        object2 = ((LoginPwdActivity)object).e;
                        object3 = ((LoginPwdActivity)object).b;
                        object3 = object3 != null ? ((Country)object3).getCode() : null;
                        ((LoginSmsCodeRequest)object2).setCc((String)object3);
                        object2 = ((LoginPwdActivity)object).e;
                        object3 = lh.a.a;
                        String string2 = String.valueOf(((g)((BaseCommonActivity)object).getMViewBinding()).h.getText());
                        object3 = ((a$a)object3).d(string2);
                        ((LoginSmsCodeRequest)object2).setPassword((String)object3);
                        object2 = ((LoginPwdActivity)object).a;
                        if (object2 != null) {
                            object = ((LoginPwdActivity)object).e;
                            ((LoginPhoneViewModel)object2).J((LoginSmsCodeRequest)object);
                        }
                    }
                }
            }
        } else {
            object = uh.b.a;
            int n12 = R$string.login_net_err;
            ((b$a)object).d(n12);
        }
    }

    private static final void W0(LoginPwdActivity loginPwdActivity, View view) {
        loginPwdActivity.onBackPressed();
    }

    private static final void X0(LoginPwdActivity loginPwdActivity, View view) {
        KeyboardUtils.d(loginPwdActivity);
    }

    private static final void Y0(LoginPwdActivity loginPwdActivity, View object) {
        ((g)loginPwdActivity.getMViewBinding()).g.clearFocus();
        object = loginPwdActivity.l;
        if (object != null) {
            Class<LoginSelectCountryActivity> clazz = LoginSelectCountryActivity.class;
            Intent intent = new Intent(loginPwdActivity, clazz);
            ((androidx.activity.result.b)object).a(intent);
        }
    }

    private static final Unit Z0(LoginPwdActivity loginPwdActivity, boolean bl, String string2) {
        loginPwdActivity.l1(string2);
        loginPwdActivity.E0();
        return Unit.a;
    }

    private static final void a1(g g9, LoginPwdActivity loginPwdActivity, View view) {
        g9.g.setText(null);
        loginPwdActivity.e.setPhone(null);
    }

    private final void b1() {
        Object object = new androidx.lifecycle.v0(this);
        Object object2 = LoginPhoneViewModel.class;
        this.a = object = (LoginPhoneViewModel)((androidx.lifecycle.v0)object).a((Class)object2);
        if (object != null) {
            object2 = ((LoginPhoneViewModel)object).y();
            Object object3 = new e0(this);
            LoginPwdActivity$b loginPwdActivity$b = new LoginPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).C();
            object3 = new f0(this);
            loginPwdActivity$b = new LoginPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).B();
            object3 = new g0(this);
            loginPwdActivity$b = new LoginPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).A();
            object3 = new h0(this);
            loginPwdActivity$b = new LoginPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).G();
            object3 = new i0(this);
            loginPwdActivity$b = new LoginPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).u();
            object3 = new j0(this);
            loginPwdActivity$b = new LoginPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginPwdActivity$b);
            object = ((LoginPhoneViewModel)object).t();
            object2 = new k0(this);
            object3 = new LoginPwdActivity$b((Function1)object2);
            ((LiveData)object).j(this, (androidx.lifecycle.c0)object3);
        }
    }

    private static final Unit c1(LoginPwdActivity loginPwdActivity, Country country) {
        loginPwdActivity.m1(country);
        return Unit.a;
    }

    private static final Unit d1(LoginPwdActivity loginPwdActivity, String string2) {
        loginPwdActivity.n1(string2);
        return Unit.a;
    }

    public static /* synthetic */ void e0(LoginPwdActivity loginPwdActivity, View view) {
        LoginPwdActivity.V0(loginPwdActivity, view);
    }

    private static final Unit e1(LoginPwdActivity object, UserInfo serializable) {
        int n8;
        ((LoginPwdActivity)object).I0();
        if (serializable != null) {
            KeyboardUtils.d((Activity)object);
            int n9 = -1;
            ((Activity)object).setResult(n9);
            ((BaseCommonActivity)object).finish();
        }
        serializable = new HashMap();
        String string2 = "true";
        serializable.put("is_login", string2);
        Object object2 = ((LoginPwdActivity)object).j;
        if (object2 != null) {
            string2 = "source";
            serializable.put(string2, object2);
        }
        if ((object2 = ((LoginPwdActivity)object).f) != null && (n8 = object2.length()) != 0 && (object2 = super.K0()) != null) {
            string2 = ((LoginPwdActivity)object).f;
            Intrinsics.e(string2);
            object2.p(string2);
        }
        object2 = hj.i.a;
        object = ((LoginPwdActivity)object).getPageName();
        ((hj.i)object2).p((String)object, (Map)((Object)serializable));
        return Unit.a;
    }

    public static /* synthetic */ IPremiumApi f0() {
        return LoginPwdActivity.N0();
    }

    private static final Unit f1(LoginPwdActivity object, String object2) {
        if (object2 != null) {
            ((LoginPwdActivity)object).l1((String)object2);
        }
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        object2 = String.valueOf(object2);
        String string2 = "error_code";
        hashMap.put(string2, object2);
        object2 = ((LoginPwdActivity)object).j;
        if (object2 != null) {
            string2 = "source";
            hashMap.put(string2, object2);
        }
        object2 = hj.i.a;
        object = ((LoginPwdActivity)object).getPageName();
        ((hj.i)object2).p((String)object, hashMap);
        return Unit.a;
    }

    public static /* synthetic */ void g0(g g9, LoginPwdActivity loginPwdActivity, View view) {
        LoginPwdActivity.a1(g9, loginPwdActivity, view);
    }

    private static final Unit g1(LoginPwdActivity object, LoginSmsCodeRequest object2) {
        ((LoginPwdActivity)object).I0();
        if (object2 != null) {
            object2 = new Intent((Context)object, LoginPhoneCodeActivity.class);
            Object object3 = ((LoginPwdActivity)object).e;
            ((Intent)object2).putExtra("requestData", (Serializable)object3);
            Object object4 = new LoginCheckPhoneExistResult();
            boolean bl = true;
            ((LoginCheckPhoneExistResult)object4).setReset(bl);
            ((Intent)object2).putExtra("checkPhoneData", (Serializable)object4);
            object4 = "source";
            object3 = ((LoginPwdActivity)object).j;
            ((Intent)object2).putExtra((String)object4, (String)object3);
            object = ((LoginPwdActivity)object).m;
            if (object != null) {
                ((androidx.activity.result.b)object).a(object2);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ void h0(LoginPwdActivity loginPwdActivity) {
        LoginPwdActivity.k1(loginPwdActivity);
    }

    private static final Unit h1(LoginPwdActivity object, LoginCheckPhoneExistResult object2) {
        if (object2 == null) {
            ((LoginPwdActivity)object).I0();
        } else {
            boolean bl = ((LoginCheckPhoneExistResult)object2).getExists();
            if (bl) {
                object2 = ((LoginPwdActivity)object).i;
                String string2 = ((LoginPwdActivity)object).e.getCc();
                String string3 = ((LoginPwdActivity)object).e.getPhone();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(string3);
                string2 = stringBuilder.toString();
                ((ArrayList)object2).add(string2);
                object2 = ((LoginPwdActivity)object).a;
                if (object2 != null) {
                    object = ((LoginPwdActivity)object).e;
                    int n8 = 2;
                    ((LoginPhoneViewModel)object2).E((LoginSmsCodeRequest)object, n8);
                }
            } else {
                ((LoginPwdActivity)object).I0();
                object2 = uh.b.a;
                int n9 = R$string.login_phone_not_exist;
                object = ((Context)object).getString(n9);
                ((b$a)object2).e((CharSequence)object);
            }
        }
        return Unit.a;
    }

    public static /* synthetic */ void i0(LoginPwdActivity loginPwdActivity, View view) {
        LoginPwdActivity.T0(loginPwdActivity, view);
    }

    private static final Unit i1(LoginPwdActivity loginPwdActivity, String string2) {
        loginPwdActivity.l1(string2);
        return Unit.a;
    }

    private final void initData() {
        int n8;
        Object object;
        Object object2;
        Object object3 = this.getIntent();
        if (object3 != null && (object3 = ((Intent)object3).getStringExtra((String)(object2 = "source"))) != null) {
            object = this.getLogViewConfig();
            if (object != null && (object = ((b)object).g()) != null) {
                object2 = (String)((HashMap)object).put(object2, object3);
            }
        } else {
            n8 = 0;
            object3 = null;
        }
        this.j = object3;
        object3 = this.b;
        if (object3 == null) {
            object3 = this.a;
            if (object3 != null) {
                ((LoginPhoneViewModel)object3).w();
            }
            n8 = R$string.login_select_country_code_tips;
            object3 = this.getString(n8);
            this.l1((String)object3);
        } else {
            this.m1((Country)object3);
        }
        object3 = this.e.getPhone();
        if (object3 == null) {
            this.D0();
        } else {
            boolean bl;
            this.c = bl = true;
        }
        ((g)this.getMViewBinding()).g.setText((CharSequence)object3);
        object2 = ((g)this.getMViewBinding()).g;
        if (object3 != null) {
            n8 = ((String)object3).length();
        } else {
            n8 = 0;
            object3 = null;
        }
        ((EditText)object2).setSelection(n8);
        object3 = this.i;
        object2 = this.e.getCc();
        object = this.e.getPhone();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append((String)object);
        object2 = stringBuilder.toString();
        ((ArrayList)object3).add(object2);
    }

    public static /* synthetic */ void j0(LoginPwdActivity loginPwdActivity, View view) {
        LoginPwdActivity.U0(loginPwdActivity, view);
    }

    private static final ILoginApi j1() {
        Object[] objectArray = new Object[]{};
        return (ILoginApi)TheRouter.d(ILoginApi.class, objectArray);
    }

    public static /* synthetic */ Unit k0(LoginPwdActivity loginPwdActivity, Country country) {
        return LoginPwdActivity.c1(loginPwdActivity, country);
    }

    private static final void k1(LoginPwdActivity callback) {
        int n8;
        String string2 = ((LoginPwdActivity)callback).e.getPhone();
        callback = string2 != null && (n8 = string2.length()) != 0 ? ((g)((BaseCommonActivity)callback).getMViewBinding()).h : ((g)((BaseCommonActivity)callback).getMViewBinding()).g;
        ((View)callback).clearFocus();
        ((View)callback).requestFocus();
        KeyboardUtils.i((View)callback);
    }

    public static /* synthetic */ void l0(LoginPwdActivity loginPwdActivity, View view) {
        LoginPwdActivity.Y0(loginPwdActivity, view);
    }

    private final void l1(String object) {
        if (object == null) {
            this.H0();
        } else {
            ((g)this.getMViewBinding()).n.setText((CharSequence)object);
            object = ((g)this.getMViewBinding()).n;
            ((View)object).setVisibility(0);
        }
    }

    public static /* synthetic */ Unit m0(LoginPwdActivity loginPwdActivity, String string2) {
        return LoginPwdActivity.f1(loginPwdActivity, string2);
    }

    private final void m1(Country object) {
        if (object != null) {
            boolean bl;
            this.b = object;
            Object object2 = ((Country)object).getCountry_s();
            object = ((Country)object).getCode();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(" + ");
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            object2 = ((g)this.getMViewBinding()).l;
            ((TextView)object2).setText((CharSequence)object);
            object = ((g)this.getMViewBinding()).n.getText();
            if (object != null) {
                object = object.toString();
            } else {
                bl = false;
                object = null;
            }
            int n8 = R$string.login_select_country_code_tips;
            object2 = this.getString(n8);
            bl = Intrinsics.c(object, object2);
            if (bl) {
                this.H0();
            }
        }
        this.E0();
    }

    public static /* synthetic */ void n0(g g9, View view) {
        LoginPwdActivity.S0(g9, view);
    }

    private final void n1(String string2) {
        ((g)this.getMViewBinding()).g.setText(string2);
    }

    public static /* synthetic */ void o0(LoginPwdActivity loginPwdActivity, ActivityResult activityResult) {
        LoginPwdActivity.R0(loginPwdActivity, activityResult);
    }

    public static /* synthetic */ Unit p0(LoginPwdActivity loginPwdActivity, UserInfo userInfo) {
        return LoginPwdActivity.e1(loginPwdActivity, userInfo);
    }

    public static /* synthetic */ void q0(LoginPwdActivity loginPwdActivity, ActivityResult activityResult) {
        LoginPwdActivity.Q0(loginPwdActivity, activityResult);
    }

    public static /* synthetic */ Unit r0(LoginPwdActivity loginPwdActivity, boolean bl, String string2) {
        return LoginPwdActivity.Z0(loginPwdActivity, bl, string2);
    }

    public static /* synthetic */ void s0(LoginPwdActivity loginPwdActivity, View view) {
        LoginPwdActivity.W0(loginPwdActivity, view);
    }

    private final void showLoading() {
        h h9 = this.d;
        if (h9 == null) {
            this.d = h9 = new h(this);
        }
        if ((h9 = this.d) != null) {
            h9.show();
        }
    }

    public static /* synthetic */ void t0(LoginPwdActivity loginPwdActivity, ActivityResult activityResult) {
        LoginPwdActivity.P0(loginPwdActivity, activityResult);
    }

    public static /* synthetic */ void u0(LoginPwdActivity loginPwdActivity, View view) {
        LoginPwdActivity.X0(loginPwdActivity, view);
    }

    public static /* synthetic */ Unit v0(LoginPwdActivity loginPwdActivity, LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        return LoginPwdActivity.h1(loginPwdActivity, loginCheckPhoneExistResult);
    }

    public static /* synthetic */ Unit w0(LoginPwdActivity loginPwdActivity, String string2) {
        return LoginPwdActivity.d1(loginPwdActivity, string2);
    }

    public static /* synthetic */ Unit x0(LoginPwdActivity loginPwdActivity, String string2) {
        return LoginPwdActivity.i1(loginPwdActivity, string2);
    }

    public static /* synthetic */ Unit y0(LoginPwdActivity loginPwdActivity, LoginSmsCodeRequest loginSmsCodeRequest) {
        return LoginPwdActivity.g1(loginPwdActivity, loginSmsCodeRequest);
    }

    public static /* synthetic */ ILoginApi z0() {
        return LoginPwdActivity.j1();
    }

    public g M0() {
        g g9 = zy.g.c(this.getLayoutInflater());
        Intrinsics.g(g9, "inflate(...)");
        return g9;
    }

    public String getPageName() {
        return "password_login";
    }

    public void initView(Bundle object) {
        object = this.getIntent();
        Object object2 = "requestData";
        if ((object = ((Intent)object).getSerializableExtra((String)object2)) == null) {
            object = this.e;
        }
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsnet.login.phone.bean.LoginSmsCodeRequest");
        this.e = object = (LoginSmsCodeRequest)object;
        ((LoginSmsCodeRequest)object).setAuthType(0);
        this.b = object = (Country)this.getIntent().getSerializableExtra("country");
        object = (g)this.getMViewBinding();
        ((View)((g)object).f).setSelected(true);
        object2 = ((g)object).f;
        Object object3 = new b0(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((g)object).b;
        object3 = new m0(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((g)object).b();
        object3 = new p0(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((g)object).l;
        object3 = new q0(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((g)object).g;
        Intrinsics.g(object2, "etPhone");
        object3 = new LoginPwdActivity$a(this, (g)object);
        ((TextView)object2).addTextChangedListener((TextWatcher)object3);
        object2 = ((g)object).h;
        object3 = new r0(this);
        ((LoginPwdEditText)object2).setEnableStatusChangeListener((Function2)object3);
        object2 = ((g)object).c;
        object3 = new s0((g)object, this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((g)object).e;
        object3 = new t0((g)object);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((g)object).k;
        object3 = new u0(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((g)object).d;
        Intrinsics.g(object2, "btnEmail");
        float f9 = com.blankj.utilcode.util.i.e(8.0f);
        q.c((View)object2, f9);
        object = ((g)object).d;
        object2 = new v0(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = w.a;
        object2 = ((g)this.getMViewBinding()).m;
        Intrinsics.g(object2, "tvPrivacy");
        ((w)object).a(this, (AppCompatTextView)object2);
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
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
        object = this.L0();
        object = object != null && (object = object.i()) != null ? ((UserInfo)object).getUserId() : null;
        this.f = object;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LoginPwdActivity: oldUid -> ");
        stringBuilder.append((String)object);
        this.O0();
        this.b1();
        this.initData();
    }

    protected void onDestroy() {
        super.onDestroy();
        androidx.activity.result.b b9 = this.k;
        if (b9 != null) {
            b9.c();
        }
        if ((b9 = this.l) != null) {
            b9.c();
        }
        if ((b9 = this.m) != null) {
            b9.c();
        }
        this.I0();
    }

    public void onPause() {
        super.onPause();
        AppCompatEditText appCompatEditText = ((g)this.getMViewBinding()).g;
        Runnable runnable2 = this.n;
        appCompatEditText.removeCallbacks(runnable2);
    }

    public void onResume() {
        super.onResume();
        boolean bl = this.c;
        if (bl) {
            AppCompatEditText appCompatEditText = ((g)this.getMViewBinding()).g;
            Runnable runnable2 = this.n;
            long l8 = 500L;
            appCompatEditText.postDelayed(runnable2, l8);
        }
    }
}

