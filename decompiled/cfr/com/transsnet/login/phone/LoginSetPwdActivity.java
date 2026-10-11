/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import ak.x;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import com.blankj.utilcode.util.KeyboardUtils;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.fissionapi.IFissionProvider;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import com.transsnet.flow.event.sync.event.HomeEvent;
import com.transsnet.login.R$string;
import com.transsnet.login.b;
import com.transsnet.login.b$a;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.LoginSetPwdActivity$a;
import com.transsnet.login.phone.LoginSetPwdActivity$b;
import com.transsnet.login.phone.a1;
import com.transsnet.login.phone.b1;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.phone.c1;
import com.transsnet.login.phone.d1;
import com.transsnet.login.phone.e1;
import com.transsnet.login.phone.f1;
import com.transsnet.login.phone.g1;
import com.transsnet.login.phone.h1;
import com.transsnet.login.phone.widget.LoginPwdEditText;
import com.transsnet.login.phone.x0;
import com.transsnet.login.phone.y0;
import com.transsnet.login.phone.z0;
import com.transsnet.login.widget.LoginProgressBar;
import com.transsnet.loginapi.bean.UserInfo;
import hj.i;
import java.util.HashMap;
import java.util.Map;
import jg.c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lh.a;
import lh.a$a;
import nh.m;
import zy.h;
import zy.k;

public final class LoginSetPwdActivity
extends BaseActivity {
    private LoginPhoneViewModel a;
    private ck.h b;
    private LoginSmsCodeRequest c;
    private LoginCheckPhoneExistResult d;
    private k e;
    private String f;
    private final Runnable g;

    public LoginSetPwdActivity() {
        Object object = new LoginSmsCodeRequest();
        this.c = object;
        this.g = object = new y0(this);
    }

    private static final void A0(h object, View object2) {
        int n8;
        object2 = ((h)object).b;
        boolean bl = ((View)object2).isSelected() ^ true;
        ((View)object2).setSelected(bl);
        object2 = ((h)object).d;
        Object object3 = ((h)object).b;
        bl = ((View)object3).isSelected();
        object3 = bl ? HideReturnsTransformationMethod.getInstance() : new bz.a();
        ((TextView)object2).setTransformationMethod((TransformationMethod)object3);
        object = ((h)object).d;
        object2 = ((AppCompatEditText)object).getText();
        if (object2 != null) {
            n8 = object2.length();
        } else {
            n8 = 0;
            object2 = null;
        }
        ((EditText)object).setSelection(n8);
    }

    private final void B0() {
        Object object = new v0(this);
        Object object2 = LoginPhoneViewModel.class;
        this.a = object = (LoginPhoneViewModel)((v0)object).a((Class)object2);
        if (object != null) {
            object2 = ((LoginPhoneViewModel)object).u();
            Object object3 = new x0(this);
            LoginSetPwdActivity$b loginSetPwdActivity$b = new LoginSetPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginSetPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).A();
            object3 = new z0(this);
            loginSetPwdActivity$b = new LoginSetPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginSetPwdActivity$b);
            object2 = ((LoginPhoneViewModel)object).D();
            object3 = new a1(this);
            loginSetPwdActivity$b = new LoginSetPwdActivity$b((Function1)object3);
            ((LiveData)object2).j(this, loginSetPwdActivity$b);
            object = ((LoginPhoneViewModel)object).B();
            object2 = new b1(this);
            object3 = new LoginSetPwdActivity$b((Function1)object2);
            ((LiveData)object).j(this, (c0)object3);
        }
    }

    private static final Unit C0(LoginSetPwdActivity object, LoginCheckPhoneExistResult object2) {
        object2 = ((LoginSetPwdActivity)object).a;
        if (object2 != null) {
            object = ((LoginSetPwdActivity)object).c;
            int n8 = 2;
            LoginPhoneViewModel.F((LoginPhoneViewModel)object2, (LoginSmsCodeRequest)object, 0, n8, null);
        }
        return Unit.a;
    }

    private static final Unit D0(LoginSetPwdActivity object, String object2) {
        ((LoginSetPwdActivity)object).t0();
        ((LoginSetPwdActivity)object).H0((String)object2);
        HashMap<String, Object> hashMap = new HashMap<String, Object>();
        object2 = String.valueOf(object2);
        String string2 = "error_code";
        hashMap.put(string2, object2);
        object2 = ((LoginSetPwdActivity)object).f;
        if (object2 != null) {
            string2 = "source";
            hashMap.put(string2, object2);
        }
        object2 = i.a;
        object = ((LoginSetPwdActivity)object).getPageName();
        ((i)object2).p((String)object, hashMap);
        return Unit.a;
    }

    private static final Unit E0(LoginSetPwdActivity loginSetPwdActivity, UserInfo serializable) {
        loginSetPwdActivity.t0();
        if (serializable != null) {
            int n8;
            int n9;
            Object object = loginSetPwdActivity.d;
            if (object != null && (n9 = ((LoginCheckPhoneExistResult)object).getReset()) == (n8 = 1)) {
                serializable = com.transsnet.login.b.a;
                n9 = R$string.login_pwd_set_success;
                ((b$a)((Object)serializable)).b(n9);
                serializable = new HashMap();
                String string2 = "true";
                serializable.put("is_success", string2);
                object = loginSetPwdActivity.f;
                if (object != null) {
                    string2 = "source";
                    serializable.put(string2, object);
                }
                object = i.a;
                string2 = loginSetPwdActivity.getPageName();
                ((i)object).p(string2, (Map)((Object)serializable));
            } else {
                object = com.transsnet.login.b.a;
                n8 = R$string.login_success;
                ((b$a)object).b(n8);
                object = i.a;
                n8 = ((UserInfo)serializable).getUserType();
                serializable = ((UserInfo)serializable).getUserId();
                ((i)object).m(n8, (String)((Object)serializable));
                n9 = 2;
                serializable = new HomeEvent(n9);
                object = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
                String string3 = HomeEvent.class.getName();
                String string4 = "getName(...)";
                Intrinsics.g(string3, string4);
                long l8 = 0L;
                ((FlowEventBus)object).postEvent(string3, serializable, l8);
            }
            int n10 = -1;
            loginSetPwdActivity.setResult(n10);
            loginSetPwdActivity.finish();
        }
        return Unit.a;
    }

    private static final Unit F0(LoginSetPwdActivity object, UserInfo userInfo) {
        ((LoginSetPwdActivity)object).t0();
        if (userInfo != null) {
            ((Activity)object).setResult(-1);
            ((BaseCommonActivity)object).finish();
            object = com.transsnet.login.b.a;
            int n8 = R$string.login_sign_up_success;
            ((b$a)object).b(n8);
        }
        return Unit.a;
    }

    private static final void G0(LoginSetPwdActivity callback) {
        callback = ((h)((BaseCommonActivity)callback).getMViewBinding()).d;
        ((View)callback).clearFocus();
        ((View)callback).requestFocus();
        KeyboardUtils.i((View)callback);
    }

    private final void H0(String object) {
        int n8;
        if (object != null && (n8 = object.length()) != 0) {
            String string2 = "invitation";
            n8 = StringsKt.c0((CharSequence)object, string2, false, 2, null) ? 1 : 0;
            if (n8 != 0) {
                Object object2 = this.e;
                if (object2 != null && (object2 = ((k)object2).f) != null) {
                    ((TextView)object2).setText((CharSequence)object);
                }
                if ((object = this.e) != null && (object = ((k)object).f) != null) {
                    jg.c.k((View)object);
                }
            } else {
                ((h)this.getMViewBinding()).f.setText((CharSequence)object);
                object = ((h)this.getMViewBinding()).f;
                String string3 = "tvTips";
                Intrinsics.g(object, string3);
                jg.c.k((View)object);
            }
        } else {
            this.s0();
        }
    }

    public static /* synthetic */ void e0(IFissionProvider iFissionProvider, LoginSetPwdActivity loginSetPwdActivity, View view) {
        LoginSetPwdActivity.v0(iFissionProvider, loginSetPwdActivity, view);
    }

    public static /* synthetic */ void f0(h h9, View view) {
        LoginSetPwdActivity.A0(h9, view);
    }

    public static /* synthetic */ Unit g0(LoginSetPwdActivity loginSetPwdActivity, LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        return LoginSetPwdActivity.C0(loginSetPwdActivity, loginCheckPhoneExistResult);
    }

    public static /* synthetic */ void h0(LoginSetPwdActivity loginSetPwdActivity, View view) {
        LoginSetPwdActivity.y0(loginSetPwdActivity, view);
    }

    public static /* synthetic */ Unit i0(LoginSetPwdActivity loginSetPwdActivity, UserInfo userInfo) {
        return LoginSetPwdActivity.F0(loginSetPwdActivity, userInfo);
    }

    public static /* synthetic */ Unit j0(LoginSetPwdActivity loginSetPwdActivity, boolean bl, String string2) {
        return LoginSetPwdActivity.z0(loginSetPwdActivity, bl, string2);
    }

    public static /* synthetic */ Unit k0(LoginSetPwdActivity loginSetPwdActivity, UserInfo userInfo) {
        return LoginSetPwdActivity.E0(loginSetPwdActivity, userInfo);
    }

    public static /* synthetic */ Unit l0(LoginSetPwdActivity loginSetPwdActivity, String string2) {
        return LoginSetPwdActivity.D0(loginSetPwdActivity, string2);
    }

    public static /* synthetic */ void m0(LoginSetPwdActivity loginSetPwdActivity, View view) {
        LoginSetPwdActivity.w0(loginSetPwdActivity, view);
    }

    public static /* synthetic */ void n0(LoginSetPwdActivity loginSetPwdActivity) {
        LoginSetPwdActivity.G0(loginSetPwdActivity);
    }

    public static /* synthetic */ void o0(LoginSetPwdActivity loginSetPwdActivity, View view) {
        LoginSetPwdActivity.x0(loginSetPwdActivity, view);
    }

    public static final /* synthetic */ k p0(LoginSetPwdActivity loginSetPwdActivity) {
        return loginSetPwdActivity.e;
    }

    private final void q0() {
    }

    private final boolean r0() {
        int n8;
        LoginPwdEditText loginPwdEditText = ((h)this.getMViewBinding()).d;
        int n9 = loginPwdEditText.length();
        if (n9 >= (n8 = 6)) {
            n9 = 1;
        } else {
            n9 = 0;
            loginPwdEditText = null;
        }
        return n9 != 0;
    }

    private final void s0() {
        ((h)this.getMViewBinding()).f.setText("");
        AppCompatTextView appCompatTextView = ((h)this.getMViewBinding()).f;
        Intrinsics.g(appCompatTextView, "tvTips");
        jg.c.g(appCompatTextView);
    }

    private final void showLoading() {
        ck.h h9 = this.b;
        if (h9 == null) {
            this.b = h9 = new ck.h(this);
        }
        if ((h9 = this.b) != null) {
            h9.show();
        }
    }

    private final void t0() {
        ck.h h9 = this.b;
        if (h9 != null) {
            h9.dismiss();
        }
    }

    private static final void v0(IFissionProvider iFissionProvider, LoginSetPwdActivity loginSetPwdActivity, View view) {
        if (iFissionProvider != null) {
            iFissionProvider.e(loginSetPwdActivity);
        }
    }

    private static final void w0(LoginSetPwdActivity object, View object2) {
        object2 = m.a;
        boolean n8 = ((m)object2).e();
        if (n8) {
            boolean bl = super.r0();
            if (bl) {
                int n9;
                super.showLoading();
                object2 = ((LoginSetPwdActivity)object).c;
                Object object3 = lh.a.a;
                Object object4 = String.valueOf(((h)((BaseCommonActivity)object).getMViewBinding()).d.getText());
                object3 = ((a$a)object3).d((String)object4);
                ((LoginSmsCodeRequest)object2).setPassword((String)object3);
                object2 = ((LoginSetPwdActivity)object).d;
                int n10 = 1;
                if (object2 != null && (n9 = ((LoginCheckPhoneExistResult)object2).getReset()) == n10) {
                    object2 = ((LoginSetPwdActivity)object).a;
                    if (object2 != null) {
                        object = ((LoginSetPwdActivity)object).c;
                        ((LoginPhoneViewModel)object2).L((LoginSmsCodeRequest)object, n10 != 0);
                    }
                } else {
                    boolean bl2;
                    int n11;
                    object2 = ((LoginSetPwdActivity)object).d;
                    if (object2 != null && (n11 = ((LoginCheckPhoneExistResult)object2).getExists()) == n10 && (object2 = ((LoginSetPwdActivity)object).d) != null && !(bl2 = ((LoginCheckPhoneExistResult)object2).getHasPassword())) {
                        object2 = ((LoginSetPwdActivity)object).a;
                        if (object2 != null) {
                            object = ((LoginSetPwdActivity)object).c;
                            n10 = 0;
                            object3 = null;
                            ((LoginPhoneViewModel)object2).L((LoginSmsCodeRequest)object, false);
                        }
                    } else {
                        int n12;
                        int n13;
                        object2 = ((LoginSetPwdActivity)object).e;
                        if (object2 == null || (object2 = ((k)object2).b) == null || (object2 = ((AppCompatEditText)object2).getText()) == null || (object2 = object2.toString()) == null || (object2 = ((Object)StringsKt.n1((CharSequence)object2)).toString()) == null) {
                            object2 = "";
                        }
                        if ((n13 = object2.length()) > 0 && (n13 = ((String)object2).length()) != (n12 = 8)) {
                            object2 = ((LoginSetPwdActivity)object).e;
                            if (object2 != null && (object2 = ((k)object2).f) != null) {
                                n10 = R$string.login_invitation_code_err;
                                ((TextView)object2).setText(n10);
                            }
                            if ((object2 = ((LoginSetPwdActivity)object).e) != null && (object2 = ((k)object2).f) != null) {
                                jg.c.k((View)object2);
                            }
                            super.t0();
                            return;
                        }
                        object4 = ((LoginSetPwdActivity)object).e;
                        if (object4 != null && (object4 = ((k)object4).f) != null) {
                            jg.c.g((View)object4);
                        }
                        object4 = ((LoginSetPwdActivity)object).c;
                        ((LoginSmsCodeRequest)object4).setInviteCode((String)object2);
                        object2 = ((LoginSetPwdActivity)object).c;
                        int n14 = ((LoginSmsCodeRequest)object2).getAuthType();
                        if (n14 == n10) {
                            object2 = ((LoginSetPwdActivity)object).a;
                            if (object2 != null) {
                                object = ((LoginSetPwdActivity)object).c;
                                ((LoginPhoneViewModel)object2).s((LoginSmsCodeRequest)object);
                            }
                        } else {
                            object2 = ((LoginSetPwdActivity)object).a;
                            if (object2 != null) {
                                object = ((LoginSetPwdActivity)object).c;
                                ((LoginPhoneViewModel)object2).K((LoginSmsCodeRequest)object);
                            }
                        }
                    }
                }
            } else {
                int n15 = R$string.login_pwd_err;
                object2 = ((Context)object).getString(n15);
                super.H0((String)object2);
            }
        } else {
            object = uh.b.a;
            int n16 = R$string.login_net_err;
            ((uh.b$a)object).d(n16);
        }
    }

    private static final void x0(LoginSetPwdActivity loginSetPwdActivity, View view) {
        loginSetPwdActivity.onBackPressed();
    }

    private static final void y0(LoginSetPwdActivity loginSetPwdActivity, View view) {
        KeyboardUtils.d(loginSetPwdActivity);
    }

    private static final Unit z0(LoginSetPwdActivity loginSetPwdActivity, boolean bl, String string2) {
        loginSetPwdActivity.H0(string2);
        loginSetPwdActivity.q0();
        return Unit.a;
    }

    public String getPageName() {
        return "set_password";
    }

    public void initView(Bundle object) {
        boolean bl;
        Object object2;
        Object object3;
        object = this.getIntent();
        int n8 = 0;
        Object object4 = null;
        if (object != null && (object = ((Intent)object).getStringExtra((String)(object3 = "source"))) != null) {
            object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
                object3 = (String)((HashMap)object2).put(object3, object);
            }
        } else {
            bl = false;
            object = null;
        }
        this.f = object;
        object = this.getIntent();
        object3 = "requestData";
        if ((object = ((Intent)object).getSerializableExtra((String)object3)) == null) {
            object = this.c;
        }
        Intrinsics.f(object, "null cannot be cast to non-null type com.transsnet.login.phone.bean.LoginSmsCodeRequest");
        this.c = object = (LoginSmsCodeRequest)object;
        this.d = object = (LoginCheckPhoneExistResult)this.getIntent().getSerializableExtra("checkPhoneData");
        object = (h)this.getMViewBinding();
        object3 = ((h)object).c;
        boolean bl2 = true;
        ((View)object3).setSelected(bl2);
        object3 = ((h)object).c;
        Object object5 = new c1(this);
        ((View)object3).setOnClickListener((View.OnClickListener)object5);
        object3 = ((h)object).e.b;
        object5 = new d1(this);
        ((View)object3).setOnClickListener((View.OnClickListener)object5);
        object3 = ((h)object).b();
        object5 = new e1(this);
        ((View)object3).setOnClickListener((View.OnClickListener)object5);
        object3 = ((h)object).d;
        object5 = new f1(this);
        ((LoginPwdEditText)object3).setEnableStatusChangeListener((Function2)object5);
        object3 = ((h)object).b;
        object5 = new g1((h)object);
        ((View)object3).setOnClickListener((View.OnClickListener)object5);
        object = this.d;
        object3 = "tvProgress";
        object5 = "progress";
        if (object != null && (bl = ((LoginCheckPhoneExistResult)object).getReset()) == bl2) {
            object = ((h)this.getMViewBinding()).d;
            n8 = R$string.login_pwd_set_hint;
            ((TextView)object).setHint(n8);
            object = ((h)this.getMViewBinding()).g;
            n8 = R$string.login_pwd_set_new;
            ((TextView)object).setText(n8);
            object = ((h)this.getMViewBinding()).e.c;
            Intrinsics.g(object, (String)object5);
            jg.c.g((View)object);
            object = ((h)this.getMViewBinding()).e.d;
            Intrinsics.g(object, (String)object3);
            jg.c.g((View)object);
            object = ((h)this.getMViewBinding()).e.e;
            n8 = R$string.login_pwd_find;
            ((TextView)object).setText(n8);
            object = ((h)this.getMViewBinding()).c;
            n8 = R$string.login_pwd_done;
            ((TextView)object).setText(n8);
        } else {
            object = ((h)this.getMViewBinding()).e.c;
            int n9 = 3;
            ((ProgressBar)object).setProgress(n9);
            object = ((h)this.getMViewBinding()).e.c;
            Intrinsics.g(object, (String)object5);
            jg.c.k((View)object);
            object = ((h)this.getMViewBinding()).e.d;
            Intrinsics.g(object, (String)object3);
            jg.c.k((View)object);
            ((h)this.getMViewBinding()).e.d.setText("3/3");
            object = ((h)this.getMViewBinding()).e.c;
            int n10 = 900;
            ((LoginProgressBar)object).setProgress(600, n10);
            object = ((h)this.getMViewBinding()).c;
            int n11 = R$string.login_sign_up_now;
            ((TextView)object).setText(n11);
            object = ((h)this.getMViewBinding()).g;
            n11 = R$string.login_pwd_set_now;
            ((TextView)object).setText(n11);
            n11 = 0;
            object3 = null;
            object5 = new Object[]{};
            object = (IFissionProvider)TheRouter.d(IFissionProvider.class, (Object[])object5);
            if (object != null) {
                object4 = object.d();
            }
            if ((n8 = (int)(Intrinsics.c(object4, object5 = "true") ? 1 : 0)) != 0) {
                object4 = k.a(((h)this.getMViewBinding()).h.inflate());
                object5 = object.h();
                Object object6 = this.getLogViewConfig();
                if (object6 != null && (object6 = ((hj.b)object6).g()) != null) {
                    String string2;
                    boolean bl3;
                    if (object5 != null && (bl3 = object5.length())) {
                        bl3 = false;
                        string2 = null;
                    } else {
                        bl3 = bl2;
                    }
                    object2 = String.valueOf(bl2 ^= bl3);
                    string2 = "hasInviteCode";
                    object2 = (String)((HashMap)object6).put(string2, object2);
                }
                ((k)object4).b.setText((CharSequence)object5);
                object2 = ((k)object4).b;
                object5 = ((AppCompatEditText)object2).getText();
                if (object5 != null) {
                    n11 = object5.length();
                }
                ((EditText)object2).setSelection(n11);
                object3 = ((k)object4).c;
                object2 = new h1((IFissionProvider)object, this);
                ((View)object3).setOnClickListener((View.OnClickListener)object2);
                object = ((k)object4).b;
                Intrinsics.g(object, "etCode");
                object3 = new LoginSetPwdActivity$a(this);
                ((TextView)object).addTextChangedListener((TextWatcher)object3);
                this.e = object4;
            }
        }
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

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.B0();
    }

    protected void onDestroy() {
        super.onDestroy();
        this.t0();
    }

    public void onPause() {
        super.onPause();
        LoginPwdEditText loginPwdEditText = ((h)this.getMViewBinding()).d;
        Runnable runnable2 = this.g;
        loginPwdEditText.removeCallbacks(runnable2);
    }

    public void onResume() {
        int n8;
        super.onResume();
        View view = ((h)this.getMViewBinding()).d;
        Runnable runnable2 = this.g;
        long l8 = 500L;
        view.postDelayed(runnable2, l8);
        view = ((h)this.getMViewBinding()).e.c;
        Intrinsics.e(view);
        int n9 = jg.c.i(view);
        if (n9 != 0 && (n9 = ((ProgressBar)view).getProgress()) <= (n8 = ((LoginProgressBar)view).getStartProgress())) {
            ((LoginProgressBar)view).startProgressIncrease();
        }
    }

    public h u0() {
        h h9 = h.c(this.getLayoutInflater());
        Intrinsics.g(h9, "inflate(...)");
        return h9;
    }
}

