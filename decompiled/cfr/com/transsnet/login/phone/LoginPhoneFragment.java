/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest$a;
import androidx.activity.result.a;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import ck.h;
import com.blankj.utilcode.util.KeyboardUtils;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.Credentials;
import com.google.android.gms.auth.api.credentials.CredentialsClient;
import com.google.android.gms.auth.api.credentials.HintRequest;
import com.google.android.gms.auth.api.credentials.HintRequest$Builder;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsnet.login.LoginActivity;
import com.transsnet.login.R$string;
import com.transsnet.login.constant.LoginType;
import com.transsnet.login.country.LoginSelectCountryActivity;
import com.transsnet.login.phone.LoginPhoneCodeActivity;
import com.transsnet.login.phone.LoginPhoneFragment$a;
import com.transsnet.login.phone.LoginPhoneFragment$b;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.LoginPwdActivity;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.phone.l;
import com.transsnet.login.phone.m;
import com.transsnet.login.phone.n;
import com.transsnet.login.phone.o;
import com.transsnet.login.phone.p;
import com.transsnet.login.phone.q;
import com.transsnet.login.phone.r;
import com.transsnet.login.phone.s;
import com.transsnet.login.phone.t;
import com.transsnet.login.phone.u;
import com.transsnet.login.phone.v;
import com.transsnet.login.phone.w;
import com.transsnet.login.phone.x;
import com.transsnet.login.phone.y;
import com.transsnet.login.phone.z;
import com.transsnet.loginapi.bean.Country;
import f.j;
import f.k;
import hj.b;
import hj.i;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import uh.b$a;

public final class LoginPhoneFragment
extends BaseFragment {
    private LoginPhoneViewModel a;
    private Country b;
    private boolean c;
    private h d;
    private final LoginSmsCodeRequest e;
    private String f;
    private androidx.activity.result.b g;
    private androidx.activity.result.b h;
    private androidx.activity.result.b i;
    private final Runnable j;

    public LoginPhoneFragment() {
        Object object = new LoginSmsCodeRequest();
        this.e = object;
        this.j = object = new l(this);
    }

    private static final void A0(LoginPhoneFragment object) {
        if ((object = (zy.j)((BaseFragment)object).getMViewBinding()) != null && (object = ((zy.j)object).f) != null) {
            ((View)object).clearFocus();
            ((View)object).requestFocus();
            KeyboardUtils.i((View)object);
        }
    }

    private static final void B0(LoginPhoneFragment object, zy.j object2, View object3) {
        int n8;
        object3 = new HashMap();
        i i8 = hj.i.a;
        String string2 = ((LoginPhoneFragment)object).getPageName();
        i8.p(string2, (Map)object3);
        object3 = ((LoginPhoneFragment)object).b;
        if (object3 == null) {
            object2 = (zy.j)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((zy.j)object2).j) != null) {
                int n9 = R$string.login_select_country_code_tips;
                ((TextView)object2).setText(n9);
            }
            if ((object = (zy.j)((BaseFragment)object).getMViewBinding()) != null && (object = ((zy.j)object).j) != null) {
                jg.c.k((View)object);
            }
            return;
        }
        object3 = ((zy.j)object2).f.getText();
        if (object3 != null && (n8 = object3.length()) != 0) {
            object3 = nh.m.a;
            n8 = ((nh.m)object3).e() ? 1 : 0;
            if (n8 != 0) {
                super.showLoading();
                object3 = ((LoginPhoneFragment)object).e;
                object2 = String.valueOf(((zy.j)object2).f.getText());
                ((LoginSmsCodeRequest)object3).setPhone((String)object2);
                object2 = ((LoginPhoneFragment)object).e;
                object3 = ((LoginPhoneFragment)object).b;
                if (object3 != null) {
                    object3 = ((Country)object3).getCode();
                } else {
                    n8 = 0;
                    object3 = null;
                }
                ((LoginSmsCodeRequest)object2).setCc((String)object3);
                object2 = ((LoginPhoneFragment)object).a;
                if (object2 != null) {
                    object = ((LoginPhoneFragment)object).e;
                    ((LoginPhoneViewModel)object2).q((LoginSmsCodeRequest)object);
                }
                return;
            }
            object = uh.b.a;
            int n10 = R$string.login_net_err;
            ((b$a)object).d(n10);
            return;
        }
        object2 = (zy.j)((BaseFragment)object).getMViewBinding();
        if (object2 != null && (object2 = ((zy.j)object2).j) != null) {
            n8 = R$string.login_phone_err;
            ((TextView)object2).setText(n8);
        }
        if ((object = (zy.j)((BaseFragment)object).getMViewBinding()) != null && (object = ((zy.j)object).j) != null) {
            jg.c.k((View)object);
        }
    }

    private static final void C0(LoginPhoneFragment loginPhoneFragment, View view) {
        loginPhoneFragment.requireActivity().finish();
    }

    private static final void D0(LoginPhoneFragment loginPhoneFragment, View view) {
        KeyboardUtils.d(loginPhoneFragment.requireActivity());
    }

    private static final void E0(zy.j object, LoginPhoneFragment object2, View object3) {
        object3 = ((zy.j)object).f;
        ((View)object3).clearFocus();
        KeyboardUtils.e(((zy.j)object).f);
        object = ((LoginPhoneFragment)object2).h;
        if (object != null) {
            object2 = ((Fragment)object2).getContext();
            Class<LoginSelectCountryActivity> clazz = LoginSelectCountryActivity.class;
            object3 = new Intent((Context)object2, clazz);
            ((androidx.activity.result.b)object).a(object3);
        }
    }

    private static final void F0(LoginPhoneFragment y02, View object) {
        boolean bl;
        if ((y02 = ((Fragment)y02).getActivity()) != null && (bl = y02 instanceof LoginActivity)) {
            y02 = (LoginActivity)y02;
            object = LoginType.EMAIL;
            ((LoginActivity)y02).e0((LoginType)((Object)object));
        }
    }

    private static final void G0(zy.j j8, View view) {
        j8.f.setText("");
        ((View)j8.c).setVisibility(8);
    }

    private final void H0(Country object) {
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
            object2 = (zy.j)this.getMViewBinding();
            if (object2 != null && (object2 = ((zy.j)object2).h) != null) {
                ((TextView)object2).setText((CharSequence)object);
            }
            if ((object = (zy.j)this.getMViewBinding()) != null && (object = ((zy.j)object).j) != null) {
                object = ((AppCompatTextView)object).getText();
            } else {
                bl = false;
                object = null;
            }
            int n8 = R$string.login_select_country_code_tips;
            object2 = this.getString(n8);
            bl = Intrinsics.c(object, object2);
            if (bl && (object = (zy.j)this.getMViewBinding()) != null && (object = ((zy.j)object).j) != null) {
                jg.c.g((View)object);
            }
        }
    }

    private final void I0(String string2) {
        Object object = (zy.j)this.getMViewBinding();
        if (object != null && (object = ((zy.j)object).f) != null) {
            ((TextView)object).setText(string2);
        }
        if ((object = (zy.j)this.getMViewBinding()) != null && (object = ((zy.j)object).f) != null) {
            int n8;
            if (string2 != null) {
                n8 = string2.length();
            } else {
                n8 = 0;
                string2 = null;
            }
            ((EditText)object).setSelection(n8);
        }
    }

    public static /* synthetic */ void a0(LoginPhoneFragment loginPhoneFragment, View view) {
        LoginPhoneFragment.D0(loginPhoneFragment, view);
    }

    public static /* synthetic */ void b0(LoginPhoneFragment loginPhoneFragment, zy.j j8, View view) {
        LoginPhoneFragment.B0(loginPhoneFragment, j8, view);
    }

    public static /* synthetic */ Unit c0(LoginPhoneFragment loginPhoneFragment, String string2) {
        return LoginPhoneFragment.z0(loginPhoneFragment, string2);
    }

    public static /* synthetic */ void d0(LoginPhoneFragment loginPhoneFragment) {
        LoginPhoneFragment.A0(loginPhoneFragment);
    }

    public static /* synthetic */ void e0(LoginPhoneFragment loginPhoneFragment, ActivityResult activityResult) {
        LoginPhoneFragment.s0(loginPhoneFragment, activityResult);
    }

    public static /* synthetic */ Unit f0(LoginPhoneFragment loginPhoneFragment, LoginPhoneViewModel loginPhoneViewModel, LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        return LoginPhoneFragment.y0(loginPhoneFragment, loginPhoneViewModel, loginCheckPhoneExistResult);
    }

    public static /* synthetic */ void g0(zy.j j8, LoginPhoneFragment loginPhoneFragment, View view) {
        LoginPhoneFragment.E0(j8, loginPhoneFragment, view);
    }

    public static /* synthetic */ Unit h0(LoginPhoneFragment loginPhoneFragment, Country country) {
        return LoginPhoneFragment.v0(loginPhoneFragment, country);
    }

    public static /* synthetic */ Unit i0(LoginPhoneFragment loginPhoneFragment, LoginPhoneViewModel loginPhoneViewModel, LoginSmsCodeRequest loginSmsCodeRequest) {
        return LoginPhoneFragment.x0(loginPhoneFragment, loginPhoneViewModel, loginSmsCodeRequest);
    }

    private final void initLaunch() {
        Object object = new j();
        a a9 = new o(this);
        this.h = object = this.registerForActivityResult((f.a)object, a9);
        object = new k();
        a9 = new p(this);
        this.g = object = this.registerForActivityResult((f.a)object, a9);
        object = new j();
        a9 = new q(this);
        this.i = object = this.registerForActivityResult((f.a)object, a9);
    }

    private final void initViewModel() {
        Object object = new v0(this);
        Object object2 = LoginPhoneViewModel.class;
        this.a = object = (LoginPhoneViewModel)((v0)object).a((Class)object2);
        if (object != null) {
            object2 = ((LoginPhoneViewModel)object).y();
            Object object3 = this.getViewLifecycleOwner();
            Function1 function1 = new x(this);
            LoginPhoneFragment$b loginPhoneFragment$b = new LoginPhoneFragment$b(function1);
            ((LiveData)object2).j((androidx.lifecycle.u)object3, loginPhoneFragment$b);
            object2 = ((LoginPhoneViewModel)object).C();
            object3 = this.getViewLifecycleOwner();
            function1 = new y(this);
            loginPhoneFragment$b = new LoginPhoneFragment$b(function1);
            ((LiveData)object2).j((androidx.lifecycle.u)object3, loginPhoneFragment$b);
            object2 = ((LoginPhoneViewModel)object).G();
            object3 = this.getViewLifecycleOwner();
            function1 = new z(this, (LoginPhoneViewModel)object);
            loginPhoneFragment$b = new LoginPhoneFragment$b(function1);
            ((LiveData)object2).j((androidx.lifecycle.u)object3, loginPhoneFragment$b);
            object2 = ((LoginPhoneViewModel)object).u();
            object3 = this.getViewLifecycleOwner();
            function1 = new m(this, (LoginPhoneViewModel)object);
            loginPhoneFragment$b = new LoginPhoneFragment$b(function1);
            ((LiveData)object2).j((androidx.lifecycle.u)object3, loginPhoneFragment$b);
            object = ((LoginPhoneViewModel)object).t();
            object2 = new n(this);
            object3 = new LoginPhoneFragment$b((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
    }

    public static /* synthetic */ void j0(LoginPhoneFragment loginPhoneFragment, ActivityResult activityResult) {
        LoginPhoneFragment.t0(loginPhoneFragment, activityResult);
    }

    public static /* synthetic */ void k0(LoginPhoneFragment loginPhoneFragment, View view) {
        LoginPhoneFragment.C0(loginPhoneFragment, view);
    }

    public static /* synthetic */ void l0(zy.j j8, View view) {
        LoginPhoneFragment.G0(j8, view);
    }

    public static /* synthetic */ void m0(LoginPhoneFragment loginPhoneFragment, ActivityResult activityResult) {
        LoginPhoneFragment.u0(loginPhoneFragment, activityResult);
    }

    public static /* synthetic */ Unit n0(LoginPhoneFragment loginPhoneFragment, String string2) {
        return LoginPhoneFragment.w0(loginPhoneFragment, string2);
    }

    public static /* synthetic */ void o0(LoginPhoneFragment loginPhoneFragment, View view) {
        LoginPhoneFragment.F0(loginPhoneFragment, view);
    }

    private final void p0() {
        block12: {
            Object object = this.getActivity();
            if (object != null) {
                boolean bl = true;
                Object object2 = new HintRequest$Builder();
                object2 = ((HintRequest$Builder)object2).setPhoneNumberIdentifierSupported(bl);
                object2 = ((HintRequest$Builder)object2).build();
                String string2 = "build(...)";
                Intrinsics.g(object2, string2);
                object = Credentials.getClient((Activity)object);
                object = ((CredentialsClient)object).getHintPickerIntent((HintRequest)object2);
                object2 = "getHintPickerIntent(...)";
                Intrinsics.g(object, (String)object2);
                object2 = new IntentSenderRequest$a((PendingIntent)object);
                object = ((IntentSenderRequest$a)object2).a();
                object2 = this.g;
                if (object2 == null) break block12;
                try {
                    ((androidx.activity.result.b)object2).a(object);
                }
                catch (Exception exception) {
                    this.c = bl;
                    object = (zy.j)this.getMViewBinding();
                    object = object != null ? ((zy.j)object).f : null;
                    Intrinsics.e(object);
                    KeyboardUtils.i((View)object);
                }
            }
        }
    }

    private final void q0() {
        h h9 = this.d;
        if (h9 != null) {
            h9.dismiss();
        }
    }

    private static final void s0(LoginPhoneFragment loginPhoneFragment, ActivityResult object) {
        String string2 = "it";
        Intrinsics.h(object, string2);
        int n8 = ((ActivityResult)object).getResultCode();
        int n9 = -1;
        if (n8 == n9 && (object = ((ActivityResult)object).getData()) != null && (n8 = (object = ((Intent)object).getSerializableExtra(string2 = "countryCode")) instanceof Country) != 0) {
            object = (Country)object;
            loginPhoneFragment.H0((Country)object);
        }
    }

    private final void showLoading() {
        h h9 = this.d;
        if (h9 == null) {
            Context context = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(context, string2);
            this.d = h9 = new h(context);
        }
        if ((h9 = this.d) != null) {
            h9.show();
        }
    }

    private static final void t0(LoginPhoneFragment loginPhoneFragment, ActivityResult object) {
        Object object2 = "it";
        Intrinsics.h(object, (String)object2);
        int n8 = ((ActivityResult)object).getResultCode();
        int n9 = -1;
        if (n8 == n9 && (object = ((ActivityResult)object).getData()) != null && (object = (object = (Credential)((Intent)object).getParcelableExtra((String)(object2 = "com.google.android.gms.credentials.Credential"))) != null ? ((Credential)object).getId() : null) != null && (object2 = loginPhoneFragment.a) != null) {
            ((LoginPhoneViewModel)object2).r((String)object);
        }
        loginPhoneFragment.c = true;
    }

    private static final void u0(LoginPhoneFragment y02, ActivityResult activityResult) {
        String string2 = "it";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 == n9 && (y02 = ((Fragment)y02).getActivity()) != null) {
            ((Activity)((Object)y02)).setResult(n9);
            ((Activity)((Object)y02)).finish();
        }
    }

    private static final Unit v0(LoginPhoneFragment loginPhoneFragment, Country country) {
        loginPhoneFragment.H0(country);
        return Unit.a;
    }

    private static final Unit w0(LoginPhoneFragment loginPhoneFragment, String string2) {
        loginPhoneFragment.I0(string2);
        return Unit.a;
    }

    private static final Unit x0(LoginPhoneFragment object, LoginPhoneViewModel object2, LoginSmsCodeRequest object3) {
        ((LoginPhoneFragment)object).q0();
        if (object3 != null && (object2 = (LoginCheckPhoneExistResult)((LoginPhoneViewModel)object2).u().f()) != null) {
            Object object4 = ((Fragment)object).requireContext();
            Class<LoginPhoneCodeActivity> clazz = LoginPhoneCodeActivity.class;
            Intent intent = new Intent((Context)object4, clazz);
            object4 = "requestData";
            intent.putExtra((String)object4, (Serializable)object3);
            intent.putExtra("checkPhoneData", (Serializable)object2);
            object2 = "source";
            object3 = ((LoginPhoneFragment)object).f;
            intent.putExtra((String)object2, (String)object3);
            object = ((LoginPhoneFragment)object).i;
            if (object != null) {
                ((androidx.activity.result.b)object).a(intent);
            }
        }
        return Unit.a;
    }

    private static final Unit y0(LoginPhoneFragment object, LoginPhoneViewModel object2, LoginCheckPhoneExistResult object3) {
        boolean bl;
        boolean bl2;
        block8: {
            block7: {
                block6: {
                    if (object3 != null) break block6;
                    ((LoginPhoneFragment)object).q0();
                    break block7;
                }
                bl2 = ((LoginCheckPhoneExistResult)object3).getExists();
                if (!bl2 || !(bl2 = ((LoginCheckPhoneExistResult)object3).getHasPassword())) break block8;
                ((LoginPhoneFragment)object).q0();
                object3 = ((Fragment)object).requireContext();
                object2 = new Intent((Context)object3, LoginPwdActivity.class);
                Object object4 = ((LoginPhoneFragment)object).e;
                ((Intent)object2).putExtra("requestData", (Serializable)object4);
                object4 = ((LoginPhoneFragment)object).b;
                ((Intent)object2).putExtra("country", (Serializable)object4);
                object3 = "source";
                object4 = ((LoginPhoneFragment)object).f;
                ((Intent)object2).putExtra((String)object3, (String)object4);
                object = ((LoginPhoneFragment)object).i;
                if (object != null) {
                    ((androidx.activity.result.b)object).a(object2);
                }
                object = com.tn.lib.widget.toast.core.h.a;
                int n8 = R$string.login_existed;
                ((com.tn.lib.widget.toast.core.h)object).k(n8);
            }
            return Unit.a;
        }
        bl2 = ((LoginCheckPhoneExistResult)object3).getExists();
        int n9 = 2;
        if (bl2 && !(bl = ((LoginCheckPhoneExistResult)object3).getHasPassword())) {
            object = ((LoginPhoneFragment)object).e;
            ((LoginPhoneViewModel)object2).E((LoginSmsCodeRequest)object, n9);
        } else {
            object = ((LoginPhoneFragment)object).e;
            bl = false;
            object3 = null;
            bl2 = false;
            Object var4_5 = null;
            LoginPhoneViewModel.F((LoginPhoneViewModel)object2, (LoginSmsCodeRequest)object, 0, n9, null);
        }
        return Unit.a;
    }

    private static final Unit z0(LoginPhoneFragment object, String string2) {
        if (string2 != null) {
            Object object2 = (zy.j)((BaseFragment)object).getMViewBinding();
            if (object2 != null && (object2 = ((zy.j)object2).j) != null) {
                ((TextView)object2).setText(string2);
            }
            if ((object = (zy.j)((BaseFragment)object).getMViewBinding()) != null && (object = ((zy.j)object).j) != null) {
                jg.c.k((View)object);
            }
        }
        return Unit.a;
    }

    public final String getPageName() {
        return "phone_enter";
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public void lazyLoadData() {
        LoginPhoneViewModel loginPhoneViewModel = this.a;
        if (loginPhoneViewModel != null) {
            loginPhoneViewModel.w();
        }
        this.p0();
    }

    public b newLogViewConfig() {
        String string2 = this.getPageName();
        b b9 = new b(string2, false, 2, null);
        return b9;
    }

    public void onDestroy() {
        super.onDestroy();
        androidx.activity.result.b b9 = this.g;
        if (b9 != null) {
            b9.c();
        }
        if ((b9 = this.h) != null) {
            b9.c();
        }
        if ((b9 = this.i) != null) {
            b9.c();
        }
        this.q0();
    }

    public void onPause() {
        super.onPause();
        Object object = (zy.j)this.getMViewBinding();
        if (object != null && (object = ((zy.j)object).f) != null) {
            Runnable runnable2 = this.j;
            ((View)object).removeCallbacks(runnable2);
        }
    }

    public void onResume() {
        Object object;
        super.onResume();
        boolean bl = this.c;
        if (bl && (object = (zy.j)this.getMViewBinding()) != null && (object = ((zy.j)object).f) != null) {
            Runnable runnable2 = this.j;
            long l8 = 500L;
            ((View)object).postDelayed(runnable2, l8);
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString((String)(object2 = "source"))) != null) {
            object3 = this.getLogViewConfig();
            if (object3 != null && (object3 = ((b)object3).g()) != null) {
                object2 = (String)((HashMap)object3).put(object2, object);
            }
        } else {
            object = null;
        }
        this.f = object;
        object = this.e;
        object2 = null;
        ((LoginSmsCodeRequest)object).setAuthType(0);
        object = (zy.j)this.getMViewBinding();
        if (object != null) {
            ((View)((zy.j)object).e).setSelected(true);
            object2 = ((zy.j)object).e;
            object3 = new r(this, (zy.j)object);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = ((zy.j)object).b;
            object3 = new s(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = ((zy.j)object).b();
            object3 = new t(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = ((zy.j)object).h;
            object3 = new u((zy.j)object, this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = ((zy.j)object).f;
            Intrinsics.g(object2, "etPhone");
            object3 = new LoginPhoneFragment$a((zy.j)object, this);
            ((TextView)object2).addTextChangedListener((TextWatcher)object3);
            object2 = ((zy.j)object).d;
            Intrinsics.g(object2, "btnEmail");
            int n8 = com.blankj.utilcode.util.i.e(8.0f);
            float f9 = n8;
            com.transsion.baseui.util.q.c((View)object2, f9);
            object2 = ((zy.j)object).d;
            object3 = new v(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = ((zy.j)object).c;
            object3 = new w((zy.j)object);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = com.transsnet.login.w.a;
            object3 = this.requireContext();
            Intrinsics.g(object3, "requireContext(...)");
            object = ((zy.j)object).i;
            String string2 = "tvPrivacy";
            Intrinsics.g(object, string2);
            ((com.transsnet.login.w)object2).a((Context)object3, (AppCompatTextView)object);
        }
        this.initLaunch();
        this.initViewModel();
    }

    public zy.j r0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = zy.j.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }
}

