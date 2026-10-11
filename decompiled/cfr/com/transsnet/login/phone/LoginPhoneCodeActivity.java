/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import ak.x;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.tencent.mmkv.MMKV;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsnet.login.R$color;
import com.transsnet.login.R$string;
import com.transsnet.login.phone.LoginPhoneCodeActivity$a;
import com.transsnet.login.phone.LoginPhoneCodeActivity$b;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.LoginSetPwdActivity;
import com.transsnet.login.phone.a;
import com.transsnet.login.phone.b;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.phone.c;
import com.transsnet.login.phone.d;
import com.transsnet.login.phone.e;
import com.transsnet.login.phone.f;
import com.transsnet.login.phone.g;
import com.transsnet.login.phone.h;
import com.transsnet.login.phone.i;
import com.transsnet.login.phone.j;
import com.transsnet.login.phone.k;
import com.transsnet.login.widget.LoginProgressBar;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import uh.b$a;

public final class LoginPhoneCodeActivity
extends BaseActivity {
    private LoginSmsCodeRequest a;
    private LoginCheckPhoneExistResult b;
    private LoginPhoneViewModel c;
    private ck.h d;
    private androidx.activity.result.b e;
    private String f;
    private long g = 60;
    private final Handler h;
    private final Runnable i;
    private boolean j;
    private final Runnable k;

    public LoginPhoneCodeActivity() {
        Looper looper = Looper.getMainLooper();
        Object object = new Handler(looper);
        this.h = object;
        this.i = object = new g(this);
        this.k = object = new h(this);
    }

    private static final void A0(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        ((zy.f)loginPhoneCodeActivity.getMViewBinding()).d.requestFocus();
    }

    private static final void B0(LoginPhoneCodeActivity loginPhoneCodeActivity, View view) {
        KeyboardUtils.d(loginPhoneCodeActivity);
    }

    private final void C0() {
        Object object = new v0(this);
        object = (LoginPhoneViewModel)((v0)object).a(LoginPhoneViewModel.class);
        LiveData liveData = ((LoginPhoneViewModel)object).v();
        Function1 function1 = new i(this);
        LoginPhoneCodeActivity$b loginPhoneCodeActivity$b = new LoginPhoneCodeActivity$b(function1);
        liveData.j(this, loginPhoneCodeActivity$b);
        liveData = ((LoginPhoneViewModel)object).G();
        function1 = new j(this);
        loginPhoneCodeActivity$b = new LoginPhoneCodeActivity$b(function1);
        liveData.j(this, loginPhoneCodeActivity$b);
        liveData = ((LoginPhoneViewModel)object).A();
        function1 = new k(this);
        loginPhoneCodeActivity$b = new LoginPhoneCodeActivity$b(function1);
        liveData.j(this, loginPhoneCodeActivity$b);
        this.c = object;
    }

    private static final Unit D0(LoginPhoneCodeActivity object, LoginSmsCodeRequest hashMap) {
        ((LoginPhoneCodeActivity)object).s0();
        if (hashMap != null) {
            long l8;
            ((LoginPhoneCodeActivity)object).g = l8 = ((LoginPhoneCodeActivity)object).t0();
            hashMap = ((LoginPhoneCodeActivity)object).h;
            Object object2 = ((LoginPhoneCodeActivity)object).i;
            ((Handler)((Object)hashMap)).post((Runnable)object2);
            hashMap = new HashMap<String, String>();
            String string2 = "true";
            hashMap.put("is_login", string2);
            object2 = ((LoginPhoneCodeActivity)object).f;
            if (object2 != null) {
                string2 = "source";
                hashMap.put(string2, (String)object2);
            }
            object2 = hj.i.a;
            object = ((LoginPhoneCodeActivity)object).getPageName();
            ((hj.i)object2).p((String)object, hashMap);
        }
        return Unit.a;
    }

    private static final Unit E0(LoginPhoneCodeActivity object, String object2) {
        ((LoginPhoneCodeActivity)object).J0((String)object2);
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        object2 = String.valueOf(object2);
        String string2 = "error_code";
        hashMap.put(string2, object2);
        object2 = ((LoginPhoneCodeActivity)object).f;
        if (object2 != null) {
            string2 = "source";
            hashMap.put(string2, object2);
        }
        object2 = hj.i.a;
        object = ((LoginPhoneCodeActivity)object).getPageName();
        ((hj.i)object2).p((String)object, hashMap);
        return Unit.a;
    }

    private static final Unit F0(LoginPhoneCodeActivity object, Boolean object2) {
        ((LoginPhoneCodeActivity)object).s0();
        boolean bl = (Boolean)object2;
        if (bl) {
            object2 = new Intent((Context)object, LoginSetPwdActivity.class);
            Object object3 = ((LoginPhoneCodeActivity)object).a;
            ((Intent)object2).putExtra("requestData", (Serializable)object3);
            object3 = ((LoginPhoneCodeActivity)object).b;
            ((Intent)object2).putExtra("checkPhoneData", (Serializable)object3);
            String string2 = "source";
            object3 = ((LoginPhoneCodeActivity)object).f;
            ((Intent)object2).putExtra(string2, (String)object3);
            object = ((LoginPhoneCodeActivity)object).e;
            if (object != null) {
                ((androidx.activity.result.b)object).a(object2);
            }
        }
        return Unit.a;
    }

    private static final void G0(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        long l8;
        String string2 = null;
        loginPhoneCodeActivity.g = l8 = loginPhoneCodeActivity.g - 1L;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            ((View)((zy.f)loginPhoneCodeActivity.getMViewBinding()).c).setEnabled(false);
            AppCompatTextView appCompatTextView = ((zy.f)loginPhoneCodeActivity.getMViewBinding()).c;
            int n8 = R$string.login_seconds;
            l9 = loginPhoneCodeActivity.g;
            Long l12 = l9;
            int n9 = 1;
            Object[] objectArray = new Object[n9];
            objectArray[0] = l12;
            string2 = loginPhoneCodeActivity.getString(n8, objectArray);
            appCompatTextView.setText(string2);
            loginPhoneCodeActivity.r0();
        } else {
            loginPhoneCodeActivity.I0();
        }
    }

    private static final void H0(LoginPhoneCodeActivity callback) {
        callback = ((zy.f)((BaseCommonActivity)callback).getMViewBinding()).d;
        ((View)callback).clearFocus();
        ((View)callback).requestFocus();
        KeyboardUtils.i((View)callback);
    }

    private final void I0() {
        AppCompatTextView appCompatTextView = ((zy.f)this.getMViewBinding()).c;
        int n8 = R$string.login_phone_code_resend;
        appCompatTextView.setText(n8);
        ((View)((zy.f)this.getMViewBinding()).c).setEnabled(true);
    }

    private final void J0(String object) {
        int n8;
        Object object2 = "tvTips";
        if (object != null && (n8 = object.length()) != 0) {
            AppCompatTextView appCompatTextView = ((zy.f)this.getMViewBinding()).h;
            Intrinsics.g(appCompatTextView, (String)object2);
            jg.c.k(appCompatTextView);
            object2 = ((zy.f)this.getMViewBinding()).h;
            ((TextView)object2).setText((CharSequence)object);
        } else {
            object = ((zy.f)this.getMViewBinding()).h;
            Intrinsics.g(object, (String)object2);
            jg.c.g((View)object);
        }
    }

    public static /* synthetic */ void e0(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        LoginPhoneCodeActivity.G0(loginPhoneCodeActivity);
    }

    public static /* synthetic */ void f0(LoginPhoneCodeActivity loginPhoneCodeActivity, View view) {
        LoginPhoneCodeActivity.B0(loginPhoneCodeActivity, view);
    }

    public static /* synthetic */ void g0(LoginPhoneCodeActivity loginPhoneCodeActivity, View view) {
        LoginPhoneCodeActivity.x0(loginPhoneCodeActivity, view);
    }

    public static /* synthetic */ void h0(LoginPhoneCodeActivity loginPhoneCodeActivity, View view) {
        LoginPhoneCodeActivity.z0(loginPhoneCodeActivity, view);
    }

    public static /* synthetic */ void i0(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        LoginPhoneCodeActivity.A0(loginPhoneCodeActivity);
    }

    private final void initView() {
        int n8;
        int n9;
        Object object = null;
        Object object2 = this.b;
        Object object3 = "progress";
        Object object4 = "tvProgress";
        int n10 = 1;
        if (object2 != null && (n9 = ((LoginCheckPhoneExistResult)object2).getExists()) == 0 && ((object2 = this.b) == null || (n9 = ((LoginCheckPhoneExistResult)object2).getReset()) != n10)) {
            object2 = ((zy.f)this.getMViewBinding()).f.d;
            Intrinsics.g(object2, (String)object4);
            jg.c.k((View)object2);
            object2 = ((zy.f)this.getMViewBinding()).f.c;
            Intrinsics.g(object2, (String)object3);
            jg.c.k((View)object2);
            ((zy.f)this.getMViewBinding()).f.c.setProgress(2);
            object2 = ((zy.f)this.getMViewBinding()).f.d;
            object3 = "2/3";
            ((TextView)object2).setText((CharSequence)object3);
            object2 = ((zy.f)this.getMViewBinding()).f.c;
            int n11 = 300;
            n8 = 600;
            ((LoginProgressBar)object2).setProgress(n11, n8);
        } else {
            object2 = ((zy.f)this.getMViewBinding()).f.d;
            Intrinsics.g(object2, (String)object4);
            jg.c.g((View)object2);
            object2 = ((zy.f)this.getMViewBinding()).f.c;
            Intrinsics.g(object2, (String)object3);
            jg.c.g((View)object2);
            object2 = this.b;
            if (object2 != null && (n9 = ((LoginCheckPhoneExistResult)object2).getReset()) == n10) {
                object2 = ((zy.f)this.getMViewBinding()).f.e;
                int n12 = R$string.login_pwd_find;
                ((TextView)object2).setText(n12);
            }
        }
        ((View)((zy.f)this.getMViewBinding()).b).setSelected(n10 != 0);
        object2 = ((zy.f)this.getMViewBinding()).f.b;
        object3 = new a(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((zy.f)this.getMViewBinding()).b;
        object3 = new c(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((zy.f)this.getMViewBinding()).c;
        object3 = new d(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((zy.f)this.getMViewBinding()).d;
        Intrinsics.g(object2, "etCode");
        object3 = new LoginPhoneCodeActivity$a(this);
        ((TextView)object2).addTextChangedListener((TextWatcher)object3);
        object2 = ((zy.f)this.getMViewBinding()).d;
        object3 = new e(this);
        ((View)object2).post((Runnable)object3);
        object2 = ((zy.f)this.getMViewBinding()).b();
        object3 = new f(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = this.a;
        object3 = "";
        if (object2 != null && (n9 = ((LoginSmsCodeRequest)object2).getAuthType()) == 0) {
            object2 = this.a;
            if (object2 == null || (object2 = ((LoginSmsCodeRequest)object2).getCc()) == null) {
                object2 = object3;
            }
            if ((object4 = this.a) != null && (object4 = ((LoginSmsCodeRequest)object4).getPhone()) != null) {
                object3 = object4;
            }
            object4 = new StringBuilder();
            String string2 = "+";
            ((StringBuilder)object4).append(string2);
            ((StringBuilder)object4).append((String)object2);
            object2 = " ";
            ((StringBuilder)object4).append((String)object2);
            ((StringBuilder)object4).append((String)object3);
            object3 = ((StringBuilder)object4).toString();
        } else {
            object2 = this.a;
            if (object2 != null && (object2 = ((LoginSmsCodeRequest)object2).getMail()) != null) {
                object3 = object2;
            }
        }
        object2 = this.b;
        if (object2 != null && (n9 = (int)(((LoginCheckPhoneExistResult)object2).getReset() ? 1 : 0)) == n10) {
            object2 = ((zy.f)this.getMViewBinding()).g;
            n8 = R$string.login_verify_code_tips;
            Object[] objectArray = new Object[n10];
            objectArray[0] = object3;
            object = this.getString(n8, objectArray);
            ((TextView)object2).setText((CharSequence)object);
        } else {
            object2 = this.a;
            if (object2 != null && (n9 = ((LoginSmsCodeRequest)object2).getAuthType()) == 0) {
                object2 = ((zy.f)this.getMViewBinding()).g;
                n8 = R$string.login_phone_code_tips;
                Object[] objectArray = new Object[n10];
                objectArray[0] = object3;
                object = this.getString(n8, objectArray);
                ((TextView)object2).setText((CharSequence)object);
            } else {
                object2 = ((zy.f)this.getMViewBinding()).g;
                n8 = R$string.login_email_code_tips;
                Object[] objectArray = new Object[n10];
                objectArray[0] = object3;
                object = this.getString(n8, objectArray);
                ((TextView)object2).setText((CharSequence)object);
            }
        }
        object = ((zy.f)this.getMViewBinding()).g;
        n9 = R$color.base_color_999999;
        n9 = androidx.core.content.b.getColor(this, n9);
        ((TextView)object).setTextColor(n9);
        object = this.h;
        object2 = this.i;
        ((Handler)object).post((Runnable)object2);
    }

    public static /* synthetic */ Unit j0(LoginPhoneCodeActivity loginPhoneCodeActivity, String string2) {
        return LoginPhoneCodeActivity.E0(loginPhoneCodeActivity, string2);
    }

    public static /* synthetic */ Unit k0(LoginPhoneCodeActivity loginPhoneCodeActivity, Boolean bl) {
        return LoginPhoneCodeActivity.F0(loginPhoneCodeActivity, bl);
    }

    public static /* synthetic */ void l0(LoginPhoneCodeActivity loginPhoneCodeActivity, ActivityResult activityResult) {
        LoginPhoneCodeActivity.w0(loginPhoneCodeActivity, activityResult);
    }

    public static /* synthetic */ void m0(LoginPhoneCodeActivity loginPhoneCodeActivity, View view) {
        LoginPhoneCodeActivity.y0(loginPhoneCodeActivity, view);
    }

    public static /* synthetic */ Unit n0(LoginPhoneCodeActivity loginPhoneCodeActivity, LoginSmsCodeRequest loginSmsCodeRequest) {
        return LoginPhoneCodeActivity.D0(loginPhoneCodeActivity, loginSmsCodeRequest);
    }

    public static /* synthetic */ void o0(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        LoginPhoneCodeActivity.H0(loginPhoneCodeActivity);
    }

    public static final /* synthetic */ void p0(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        loginPhoneCodeActivity.q0();
    }

    private final void q0() {
        int n8;
        int n9;
        Editable editable = ((zy.f)this.getMViewBinding()).d.getText();
        boolean bl = false;
        if (editable != null && (n9 = editable.length()) == (n8 = 6)) {
            bl = true;
        }
        this.j = bl;
        if (bl) {
            n9 = 0;
            editable = null;
            this.J0(null);
        }
    }

    private final void r0() {
        Handler handler = this.h;
        Runnable runnable2 = this.i;
        handler.postDelayed(runnable2, 1000L);
    }

    private final void s0() {
        ck.h h9 = this.d;
        if (h9 != null) {
            h9.dismiss();
        }
    }

    private final void showLoading() {
        ck.h h9 = this.d;
        if (h9 == null) {
            this.d = h9 = new ck.h(this);
        }
        if ((h9 = this.d) != null) {
            h9.show();
        }
    }

    private final long t0() {
        Object object = this.a;
        if (object == null || (object = ((LoginSmsCodeRequest)object).account()) == null) {
            object = "";
        }
        long l8 = SystemClock.elapsedRealtime();
        MMKV mMKV = vy.f.a.b();
        long l9 = SystemClock.elapsedRealtime();
        long l10 = mMKV.getLong((String)object, l9);
        l8 -= l10;
        l10 = 1000;
        return (long)60 - (l8 /= l10);
    }

    private final void v0() {
        Object object = new f.j();
        b b9 = new b(this);
        this.e = object = this.registerForActivityResult((f.a)object, b9);
    }

    private static final void w0(LoginPhoneCodeActivity loginPhoneCodeActivity, ActivityResult activityResult) {
        String string2 = "it";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            loginPhoneCodeActivity.setResult(n9);
            loginPhoneCodeActivity.finish();
        }
    }

    private static final void x0(LoginPhoneCodeActivity loginPhoneCodeActivity, View view) {
        loginPhoneCodeActivity.onBackPressed();
    }

    private static final void y0(LoginPhoneCodeActivity object, View object2) {
        int n8 = ((LoginPhoneCodeActivity)object).j;
        if (n8 != 0 && (object2 = ((LoginPhoneCodeActivity)object).a) != null) {
            object2 = m.a;
            n8 = ((m)object2).e() ? 1 : 0;
            if (n8 != 0) {
                ((LoginPhoneCodeActivity)object).showLoading();
                object2 = ((LoginPhoneCodeActivity)object).a;
                if (object2 != null) {
                    String string2 = String.valueOf(((zy.f)((BaseCommonActivity)object).getMViewBinding()).d.getText());
                    ((LoginSmsCodeRequest)object2).setVerificationCode(string2);
                }
                if ((object2 = ((LoginPhoneCodeActivity)object).c) != null) {
                    object = ((LoginPhoneCodeActivity)object).a;
                    ((LoginPhoneViewModel)object2).M((LoginSmsCodeRequest)object);
                }
            } else {
                object = uh.b.a;
                n8 = R$string.login_net_err;
                ((b$a)object).d(n8);
            }
            return;
        }
        n8 = R$string.login_verifcation_err;
        object2 = ((Context)object).getString(n8);
        ((LoginPhoneCodeActivity)object).J0((String)object2);
    }

    private static final void z0(LoginPhoneCodeActivity object, View object2) {
        long l8 = ((LoginPhoneCodeActivity)object).g;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            return;
        }
        object2 = m.a;
        l11 = (long)((m)object2).e();
        if (l11 != false) {
            Object object3;
            Object object4;
            ((LoginPhoneCodeActivity)object).showLoading();
            object2 = ((LoginPhoneCodeActivity)object).a;
            if (object2 != null) {
                object4 = String.valueOf(((zy.f)((BaseCommonActivity)object).getMViewBinding()).d.getText());
                ((LoginSmsCodeRequest)object2).setVerificationCode((String)object4);
            }
            if ((object2 = ((LoginPhoneCodeActivity)object).c) != null) {
                int n8;
                object4 = ((LoginPhoneCodeActivity)object).a;
                object3 = ((LoginPhoneCodeActivity)object).b;
                int n9 = 1;
                if (object3 != null && (n8 = ((LoginCheckPhoneExistResult)object3).getExists()) == n9 || (object3 = ((LoginPhoneCodeActivity)object).b) != null && (n8 = ((LoginCheckPhoneExistResult)object3).getReset()) == n9) {
                    n9 = 2;
                }
                ((LoginPhoneViewModel)object2).E((LoginSmsCodeRequest)object4, n9);
            }
            object2 = new Object();
            object3 = "true";
            object2.put("is_login", object3);
            object4 = ((LoginPhoneCodeActivity)object).f;
            if (object4 == null) {
                object4 = "";
            }
            object3 = "source";
            object2.put(object3, object4);
            object4 = hj.i.a;
            object = ((LoginPhoneCodeActivity)object).getPageName();
            ((hj.i)object4).p((String)object, (Map)object2);
        } else {
            object = uh.b.a;
            l11 = R$string.login_net_err;
            ((b$a)object).d((int)l11);
        }
    }

    public String getPageName() {
        return "code_enter";
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        String string2 = this.getPageName();
        hj.b b9 = new hj.b(string2, false, 2, null);
        return b9;
    }

    protected void onCreate(Bundle object) {
        long l8;
        String string2;
        super.onCreate((Bundle)object);
        object = this.getIntent();
        if (object != null && (object = ((Intent)object).getStringExtra(string2 = "source")) != null) {
            Object object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
                string2 = (String)((HashMap)object2).put(string2, object);
            }
        } else {
            object = null;
        }
        this.f = object;
        this.a = object = (LoginSmsCodeRequest)this.getIntent().getSerializableExtra("requestData");
        this.b = object = (LoginCheckPhoneExistResult)this.getIntent().getSerializableExtra("checkPhoneData");
        this.g = l8 = this.t0();
        this.initView();
        this.C0();
        this.v0();
    }

    protected void onDestroy() {
        super.onDestroy();
        this.s0();
    }

    public void onPause() {
        super.onPause();
        AppCompatEditText appCompatEditText = ((zy.f)this.getMViewBinding()).d;
        Runnable runnable2 = this.k;
        appCompatEditText.removeCallbacks(runnable2);
    }

    public void onResume() {
        int n8;
        super.onResume();
        View view = ((zy.f)this.getMViewBinding()).d;
        Runnable runnable2 = this.k;
        long l8 = 500L;
        view.postDelayed(runnable2, l8);
        view = ((zy.f)this.getMViewBinding()).f.c;
        Intrinsics.e(view);
        int n9 = jg.c.i(view);
        if (n9 != 0 && (n9 = ((ProgressBar)view).getProgress()) <= (n8 = ((LoginProgressBar)view).getStartProgress())) {
            ((LoginProgressBar)view).startProgressIncrease();
        }
    }

    public zy.f u0() {
        zy.f f9 = zy.f.c(this.getLayoutInflater());
        Intrinsics.g(f9, "inflate(...)");
        return f9;
    }
}

