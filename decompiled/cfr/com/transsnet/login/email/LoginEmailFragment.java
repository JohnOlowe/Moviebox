/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.a;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.u;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsnet.login.LoginActivity;
import com.transsnet.login.R$string;
import com.transsnet.login.constant.LoginType;
import com.transsnet.login.email.LoginEmailFragment$a;
import com.transsnet.login.email.LoginEmailFragment$b;
import com.transsnet.login.email.LoginEmailFragment$special$$inlined$viewModels$default$1;
import com.transsnet.login.email.LoginEmailFragment$special$$inlined$viewModels$default$2;
import com.transsnet.login.email.LoginEmailFragment$special$$inlined$viewModels$default$3;
import com.transsnet.login.email.LoginEmailPwdActivity;
import com.transsnet.login.email.b;
import com.transsnet.login.email.c;
import com.transsnet.login.email.c0;
import com.transsnet.login.email.d;
import com.transsnet.login.email.e;
import com.transsnet.login.email.f;
import com.transsnet.login.email.g;
import com.transsnet.login.email.h;
import com.transsnet.login.email.i;
import com.transsnet.login.phone.LoginPhoneCodeActivity;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.w;
import com.transsnet.login.widget.LoginProgressBar;
import f.j;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import zy.l;

public final class LoginEmailFragment
extends BaseFragment {
    private final Lazy a;
    private androidx.activity.result.b b;
    private ck.h c;
    private LoginSmsCodeRequest d;
    private String e;
    private final Runnable f;

    public LoginEmailFragment() {
        Object object = new LoginEmailFragment$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(c0.class);
        LoginEmailFragment$special$$inlined$viewModels$default$2 loginEmailFragment$special$$inlined$viewModels$default$2 = new LoginEmailFragment$special$$inlined$viewModels$default$2((Function0)object);
        LoginEmailFragment$special$$inlined$viewModels$default$3 loginEmailFragment$special$$inlined$viewModels$default$3 = new LoginEmailFragment$special$$inlined$viewModels$default$3((Function0)object, this);
        this.a = object = FragmentViewModelLazyKt.a(this, kClass, loginEmailFragment$special$$inlined$viewModels$default$2, loginEmailFragment$special$$inlined$viewModels$default$3);
        this.d = object = new LoginSmsCodeRequest();
        this.f = object = new e(this);
    }

    public static /* synthetic */ void a0(LoginEmailFragment loginEmailFragment) {
        LoginEmailFragment.r0(loginEmailFragment);
    }

    public static /* synthetic */ void b0(zy.b b9, LoginEmailFragment loginEmailFragment, View view) {
        LoginEmailFragment.p0(b9, loginEmailFragment, view);
    }

    public static /* synthetic */ void c0(zy.b b9, View view) {
        LoginEmailFragment.n0(b9, view);
    }

    public static /* synthetic */ Unit d0(LoginEmailFragment loginEmailFragment, String string2) {
        return LoginEmailFragment.m0(loginEmailFragment, string2);
    }

    public static /* synthetic */ void e0(LoginEmailFragment loginEmailFragment, View view) {
        LoginEmailFragment.o0(loginEmailFragment, view);
    }

    public static /* synthetic */ void f0(LoginEmailFragment loginEmailFragment, View view) {
        LoginEmailFragment.q0(loginEmailFragment, view);
    }

    public static /* synthetic */ Unit g0(LoginEmailFragment loginEmailFragment, LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        return LoginEmailFragment.l0(loginEmailFragment, loginCheckPhoneExistResult);
    }

    public static /* synthetic */ void h0(LoginEmailFragment loginEmailFragment, ActivityResult activityResult) {
        LoginEmailFragment.s0(loginEmailFragment, activityResult);
    }

    private final void i0() {
        ck.h h9 = this.c;
        if (h9 != null) {
            h9.dismiss();
        }
    }

    private final c0 j0() {
        return (c0)this.a.getValue();
    }

    private static final Unit l0(LoginEmailFragment object, LoginCheckPhoneExistResult object2) {
        int n8;
        if (object2 == null) {
            ((LoginEmailFragment)object).i0();
            return Unit.a;
        }
        Object object3 = ((LoginEmailFragment)object).d.getMail();
        if (object3 != null && (n8 = object3.length()) != 0) {
            n8 = ((LoginCheckPhoneExistResult)object2).getExists() ? 1 : 0;
            if (n8 != 0 && (n8 = (int)(((LoginCheckPhoneExistResult)object2).getHasPassword() ? 1 : 0)) != 0) {
                ((LoginEmailFragment)object).i0();
                Object object4 = ((Fragment)object).requireContext();
                object3 = new Intent((Context)object4, LoginEmailPwdActivity.class);
                LoginSmsCodeRequest loginSmsCodeRequest = ((LoginEmailFragment)object).d;
                ((Intent)object3).putExtra("requestData", loginSmsCodeRequest);
                ((Intent)object3).putExtra("checkPhoneData", (Serializable)object2);
                object2 = "source";
                object4 = ((LoginEmailFragment)object).e;
                ((Intent)object3).putExtra((String)object2, (String)object4);
                object = ((LoginEmailFragment)object).b;
                if (object != null) {
                    ((androidx.activity.result.b)object).a(object3);
                }
                object = com.tn.lib.widget.toast.core.h.a;
                int n9 = R$string.login_existed;
                ((com.tn.lib.widget.toast.core.h)object).k(n9);
                return Unit.a;
            }
            c0.i(((LoginEmailFragment)object).j0(), (String)object3, 0, 2, null);
            return Unit.a;
        }
        return Unit.a;
    }

    private static final Unit m0(LoginEmailFragment loginEmailFragment, String object) {
        if (object != null) {
            Object object2 = loginEmailFragment.requireContext();
            object = new Intent((Context)object2, LoginPhoneCodeActivity.class);
            object2 = loginEmailFragment.d;
            int n8 = 1;
            ((LoginSmsCodeRequest)object2).setType(n8);
            Object object3 = loginEmailFragment.e;
            ((Intent)object).putExtra("source", (String)object3);
            object3 = loginEmailFragment.d;
            ((Intent)object).putExtra("requestData", (Serializable)object3);
            object2 = (Serializable)loginEmailFragment.j0().g().f();
            object3 = "checkPhoneData";
            ((Intent)object).putExtra((String)object3, (Serializable)object2);
            object2 = loginEmailFragment.b;
            if (object2 != null) {
                ((androidx.activity.result.b)object2).a(object);
            }
        }
        loginEmailFragment.i0();
        return Unit.a;
    }

    private static final void n0(zy.b b9, View view) {
        b9.e.setText("");
    }

    private static final void o0(LoginEmailFragment y02, View view) {
        if ((y02 = ((Fragment)y02).getActivity()) != null) {
            ((ComponentActivity)y02).onBackPressed();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static final void p0(zy.b object, LoginEmailFragment object2, View object3) {
        int n8;
        Object object4 = oh.g.a;
        object3 = ((View)object3).getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(object3, string2);
        boolean bl = ((oh.g)object4).a((Context)object3);
        if (!bl) {
            object = com.tn.lib.widget.toast.core.h.a;
            int n9 = com.tn.lib.widget.R$string.no_network_tips;
            ((com.tn.lib.widget.toast.core.h)object).k(n9);
            return;
        }
        object3 = ((zy.b)object).e.getText();
        if (object3 != null) {
            object3 = object3.toString();
        } else {
            bl = false;
            object3 = null;
        }
        object4 = "tvTips";
        if (object3 != null && (n8 = object3.length()) != 0 && (n8 = (int)(u.b((CharSequence)object3) ? 1 : 0)) != 0) {
            object = ((zy.b)object).i;
            Intrinsics.g(object, (String)object4);
            jg.c.g((View)object);
            super.showLoading();
            object = ((LoginEmailFragment)object2).d;
            object3 = ((Object)StringsKt.n1((CharSequence)object3)).toString();
            object2 = super.j0();
            ((c0)object2).f((String)object3);
            ((LoginSmsCodeRequest)object).setMail((String)object3);
            return;
        }
        object = ((zy.b)object).i;
        Intrinsics.g(object, (String)object4);
        jg.c.k((View)object);
    }

    private static final void q0(LoginEmailFragment y02, View object) {
        boolean bl = (y02 = ((Fragment)y02).getActivity()) instanceof LoginActivity;
        if ((y02 = bl ? (LoginActivity)y02 : null) != null) {
            object = LoginType.PHONE;
            ((LoginActivity)y02).e0((LoginType)((Object)object));
        }
    }

    private static final void r0(LoginEmailFragment object) {
        if ((object = (zy.b)((BaseFragment)object).getMViewBinding()) != null && (object = ((zy.b)object).e) != null) {
            ((View)object).clearFocus();
            ((View)object).requestFocus();
            KeyboardUtils.i((View)object);
        }
    }

    private static final void s0(LoginEmailFragment y02, ActivityResult activityResult) {
        String string2 = "it";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 == n9 && (y02 = ((Fragment)y02).getActivity()) != null) {
            ((Activity)((Object)y02)).setResult(n9);
            ((Activity)((Object)y02)).finish();
        }
    }

    private final void showLoading() {
        ck.h h9 = this.c;
        if (h9 == null) {
            Context context = this.requireContext();
            String string2 = "requireContext(...)";
            Intrinsics.g(context, string2);
            this.c = h9 = new ck.h(context);
        }
        if ((h9 = this.c) != null) {
            h9.show();
        }
    }

    public void initData(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.initData((View)object, (Bundle)object2);
        object = this.j0().g();
        object2 = new b(this);
        LoginEmailFragment$b loginEmailFragment$b = new LoginEmailFragment$b((Function1)object2);
        ((LiveData)object).j(this, loginEmailFragment$b);
        object = this.j0().j();
        object2 = new c(this);
        loginEmailFragment$b = new LoginEmailFragment$b((Function1)object2);
        ((LiveData)object).j(this, loginEmailFragment$b);
    }

    public void initView(View object, Bundle object2) {
        object2 = "view";
        Intrinsics.h(object, (String)object2);
        object = (zy.b)this.getMViewBinding();
        if (object != null) {
            ((View)((zy.b)object).c).setSelected(true);
            object2 = ((zy.b)object).e;
            Intrinsics.g(object2, "etEmail");
            Object object3 = new LoginEmailFragment$a((zy.b)object);
            ((TextView)object2).addTextChangedListener((TextWatcher)object3);
            object2 = ((zy.b)object).b;
            object3 = new f((zy.b)object);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = ((zy.b)object).g.b;
            object3 = new g(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = ((zy.b)object).g.c;
            int n8 = 300;
            ((LoginProgressBar)object2).setProgress(0, n8);
            object2 = ((zy.b)object).c;
            object3 = new h((zy.b)object, this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = w.a;
            object3 = this.requireContext();
            Intrinsics.g(object3, "requireContext(...)");
            AppCompatTextView appCompatTextView = ((zy.b)object).h;
            String string2 = "tvPrivacy";
            Intrinsics.g(appCompatTextView, string2);
            ((w)object2).a((Context)object3, appCompatTextView);
            object2 = vy.b.a;
            boolean bl = ((vy.b)object2).b();
            if (bl) {
                object2 = ((zy.b)object).f;
                object3 = "llPhoneLoginEntry";
                Intrinsics.g(object2, (String)object3);
                jg.c.k((View)object2);
                object = ((zy.b)object).d;
                object2 = new i(this);
                ((View)object).setOnClickListener((View.OnClickListener)object2);
            }
        }
    }

    public zy.b k0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = zy.b.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void lazyLoadData() {
    }

    public void onCreate(Bundle object) {
        Object object2;
        super.onCreate((Bundle)object);
        object = this.getArguments();
        if (object != null && (object = ((BaseBundle)object).getString((String)(object2 = "source"))) != null) {
            Object object3 = this.getLogViewConfig();
            if (object3 != null && (object3 = ((hj.b)object3).g()) != null) {
                object2 = (String)((HashMap)object3).put(object2, object);
            }
        } else {
            object = null;
        }
        this.e = object;
        object = new j();
        object2 = new d(this);
        this.b = object = this.registerForActivityResult((f.a)object, (a)object2);
        this.d.setAuthType(1);
    }

    public void onDestroy() {
        super.onDestroy();
        androidx.activity.result.b b9 = this.b;
        if (b9 != null) {
            b9.c();
        }
        this.i0();
    }

    public void onResume() {
        int n8;
        super.onResume();
        Object object = (zy.b)this.getMViewBinding();
        if (object != null && (object = ((zy.b)object).e) != null) {
            Runnable runnable2 = this.f;
            long l8 = 500L;
            ((View)object).postDelayed(runnable2, l8);
        }
        if ((object = (zy.b)this.getMViewBinding()) != null && (object = ((zy.b)object).g) != null && (object = ((l)object).c) != null && (n8 = ((ProgressBar)object).getProgress()) <= 0) {
            ((LoginProgressBar)object).startProgressIncrease();
        }
    }
}

