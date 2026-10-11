package com.transsnet.login.email;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import ck.h;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.u;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.miniutils.constant.PermissionConstants;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.util.q;
import com.transsion.memberapi.IPremiumApi;
import com.transsnet.login.R$string;
import com.transsnet.login.phone.LoginPhoneCodeActivity;
import com.transsnet.login.phone.LoginPhoneViewModel;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.phone.widget.LoginPwdEditText;
import com.transsnet.login.w;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import f.j;
import hj.i;
import java.util.ArrayList;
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
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;
import zy.c;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0019\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0019\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0005H\u0014¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0010H\u0016¢\u0006\u0004\b!\u0010\u0012J\u000f\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\"\u0010\u0012J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R&\u00108\u001a\u0012\u0012\u0004\u0012\u00020\n04j\b\u0012\u0004\u0012\u00020\n`58\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010A\u001a\u0004\u0018\u00010<8BX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001d\u0010F\u001a\u0004\u0018\u00010B8BX\u0002¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bG\u0010:R\u001e\u0010M\u001a\n\u0012\u0004\u0012\u00020J\u0018\u00010I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006R"}, d2 = {"Lcom/transsnet/login/email/LoginEmailPwdActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lzy/c;", "<init>", "()V", "", "initData", "C0", "R0", "H0", "", "phoneNum", "b1", "(Ljava/lang/String;)V", "showLoading", "B0", "", "y0", "()Z", "z0", "msg", "a1", "A0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "F0", "()Lzy/c;", "initView", "onResume", "onPause", "onDestroy", "isTranslucent", "isStatusDark", "getPageName", "()Ljava/lang/String;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/transsnet/login/phone/LoginPhoneViewModel;", "a", "Lcom/transsnet/login/phone/LoginPhoneViewModel;", "mLoginPhoneViewModel", "Lck/h;", "b", "Lck/h;", "mBaseLoadingDialog", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "c", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "requestBody", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "existEmailNumList", "e", "Ljava/lang/String;", "oldUid", "Lcom/transsion/memberapi/IPremiumApi;", "f", "Lkotlin/Lazy;", "D0", "()Lcom/transsion/memberapi/IPremiumApi;", "iMemberApi", "Lcom/transsnet/loginapi/ILoginApi;", "g", "E0", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "h", "source", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "i", "Landroidx/activity/result/b;", "loginLaunch", "Ljava/lang/Runnable;", "j", "Ljava/lang/Runnable;", "mRunnable", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LoginEmailPwdActivity extends BaseActivity<c> {

    /* renamed from: a  reason: collision with root package name */
    private LoginPhoneViewModel f72264a;

    /* renamed from: b  reason: collision with root package name */
    private h f72265b;

    /* renamed from: c  reason: collision with root package name */
    private LoginSmsCodeRequest f72266c = new LoginSmsCodeRequest();

    /* renamed from: d  reason: collision with root package name */
    private ArrayList f72267d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private String f72268e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f72269f = LazyKt.b(new j());

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f72270g = LazyKt.b(new s());

    /* renamed from: h  reason: collision with root package name */
    private String f72271h;

    /* renamed from: i  reason: collision with root package name */
    private androidx.activity.result.b f72272i;

    /* renamed from: j  reason: collision with root package name */
    private final Runnable f72273j = new t(this);

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72276a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72276a = function1;
        }

        public final Function a() {
            return this.f72276a;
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
            this.f72276a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final void A0() {
        ((c) getMViewBinding()).f77664l.setVisibility(8);
    }

    private final void B0() {
        h hVar = this.f72265b;
        if (hVar != null) {
            hVar.dismiss();
        }
    }

    private final void C0() {
        showLoading();
        String valueOf = String.valueOf(((c) getMViewBinding()).f77659g.getText());
        this.f72266c.setMail(valueOf);
        if (this.f72267d.contains(valueOf)) {
            LoginPhoneViewModel loginPhoneViewModel = this.f72264a;
            if (loginPhoneViewModel != null) {
                loginPhoneViewModel.E(this.f72266c, 2);
                return;
            }
            return;
        }
        LoginPhoneViewModel loginPhoneViewModel2 = this.f72264a;
        if (loginPhoneViewModel2 != null) {
            loginPhoneViewModel2.q(this.f72266c);
        }
    }

    private final IPremiumApi D0() {
        return (IPremiumApi) this.f72269f.getValue();
    }

    private final ILoginApi E0() {
        return (ILoginApi) this.f72270g.getValue();
    }

    /* access modifiers changed from: private */
    public static final IPremiumApi G0() {
        return (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
    }

    private final void H0() {
        this.f72272i = registerForActivityResult(new j(), new l(this));
    }

    /* access modifiers changed from: private */
    public static final void I0(LoginEmailPwdActivity loginEmailPwdActivity, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            loginEmailPwdActivity.setResult(-1);
            loginEmailPwdActivity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void J0(c cVar, View view) {
        TransformationMethod transformationMethod;
        int i11;
        AppCompatImageView appCompatImageView = cVar.f77656d;
        appCompatImageView.setSelected(!appCompatImageView.isSelected());
        LoginPwdEditText loginPwdEditText = cVar.f77660h;
        if (cVar.f77656d.isSelected()) {
            transformationMethod = HideReturnsTransformationMethod.getInstance();
        } else {
            transformationMethod = new bz.a();
        }
        loginPwdEditText.setTransformationMethod(transformationMethod);
        LoginPwdEditText loginPwdEditText2 = cVar.f77660h;
        Editable text = loginPwdEditText2.getText();
        if (text != null) {
            i11 = text.length();
        } else {
            i11 = 0;
        }
        loginPwdEditText2.setSelection(i11);
    }

    /* access modifiers changed from: private */
    public static final void K0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        if (loginEmailPwdActivity.y0()) {
            loginEmailPwdActivity.C0();
        } else {
            uh.b.f35468a.d(R$string.login_email_err);
        }
    }

    /* access modifiers changed from: private */
    public static final void L0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        Intent intent = new Intent();
        intent.putExtra("KEY_LOGIN_TYPE", PermissionConstants.PHONE);
        Unit unit = Unit.f74408a;
        loginEmailPwdActivity.setResult(10086, intent);
        loginEmailPwdActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void M0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        String str;
        String obj;
        if (!m.f34545a.e()) {
            uh.b.f35468a.d(R$string.login_net_err);
        } else if (!loginEmailPwdActivity.y0()) {
            loginEmailPwdActivity.a1(loginEmailPwdActivity.getString(R$string.login_email_err));
        } else if (!loginEmailPwdActivity.z0()) {
            loginEmailPwdActivity.a1(loginEmailPwdActivity.getString(R$string.login_account_err));
        } else {
            loginEmailPwdActivity.showLoading();
            Editable text = ((c) loginEmailPwdActivity.getMViewBinding()).f77660h.getText();
            String str2 = "";
            if (text == null || (str = text.toString()) == null) {
                str = str2;
            }
            LoginSmsCodeRequest loginSmsCodeRequest = loginEmailPwdActivity.f72266c;
            Editable text2 = ((c) loginEmailPwdActivity.getMViewBinding()).f77659g.getText();
            if (!(text2 == null || (obj = text2.toString()) == null)) {
                str2 = obj;
            }
            loginSmsCodeRequest.setMail(str2);
            loginEmailPwdActivity.f72266c.setPassword(lh.a.f34404a.d(str));
            LoginPhoneViewModel loginPhoneViewModel = loginEmailPwdActivity.f72264a;
            if (loginPhoneViewModel != null) {
                loginPhoneViewModel.J(loginEmailPwdActivity.f72266c);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void N0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        loginEmailPwdActivity.onBackPressed();
    }

    /* access modifiers changed from: private */
    public static final void O0(LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        KeyboardUtils.d(loginEmailPwdActivity);
    }

    /* access modifiers changed from: private */
    public static final Unit P0(LoginEmailPwdActivity loginEmailPwdActivity, boolean z10, String str) {
        loginEmailPwdActivity.a1(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void Q0(c cVar, LoginEmailPwdActivity loginEmailPwdActivity, View view) {
        cVar.f77659g.setText((CharSequence) null);
        loginEmailPwdActivity.f72266c.setPhone((String) null);
    }

    private final void R0() {
        LoginPhoneViewModel loginPhoneViewModel = (LoginPhoneViewModel) new v0((y0) this).a(LoginPhoneViewModel.class);
        this.f72264a = loginPhoneViewModel;
        if (loginPhoneViewModel != null) {
            loginPhoneViewModel.C().j(this, new b(new m(this)));
            loginPhoneViewModel.B().j(this, new b(new n(this)));
            loginPhoneViewModel.A().j(this, new b(new o(this)));
            loginPhoneViewModel.G().j(this, new b(new p(this)));
            loginPhoneViewModel.u().j(this, new b(new q(this)));
            loginPhoneViewModel.t().j(this, new b(new r(this)));
        }
    }

    /* access modifiers changed from: private */
    public static final Unit S0(LoginEmailPwdActivity loginEmailPwdActivity, String str) {
        loginEmailPwdActivity.b1(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit T0(LoginEmailPwdActivity loginEmailPwdActivity, UserInfo userInfo) {
        IPremiumApi D0;
        loginEmailPwdActivity.B0();
        if (userInfo != null) {
            KeyboardUtils.d(loginEmailPwdActivity);
            loginEmailPwdActivity.setResult(-1);
            loginEmailPwdActivity.finish();
        }
        String str = loginEmailPwdActivity.f72268e;
        if (!(str == null || str.length() == 0 || (D0 = loginEmailPwdActivity.D0()) == null)) {
            String str2 = loginEmailPwdActivity.f72268e;
            Intrinsics.e(str2);
            D0.p(str2);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("is_login", "true");
        String str3 = loginEmailPwdActivity.f72271h;
        if (str3 != null) {
            hashMap.put(EventConstants.KEY_SOURCE, str3);
        }
        i.f61672a.p(loginEmailPwdActivity.getPageName(), hashMap);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit U0(LoginEmailPwdActivity loginEmailPwdActivity, String str) {
        if (str != null) {
            loginEmailPwdActivity.a1(str);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("error_code", String.valueOf(str));
        String str2 = loginEmailPwdActivity.f72271h;
        if (str2 != null) {
            hashMap.put(EventConstants.KEY_SOURCE, str2);
        }
        i.f61672a.p(loginEmailPwdActivity.getPageName(), hashMap);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit V0(LoginEmailPwdActivity loginEmailPwdActivity, LoginSmsCodeRequest loginSmsCodeRequest) {
        loginEmailPwdActivity.B0();
        if (loginSmsCodeRequest != null) {
            Intent intent = new Intent(loginEmailPwdActivity, LoginPhoneCodeActivity.class);
            intent.putExtra("requestData", loginEmailPwdActivity.f72266c);
            LoginCheckPhoneExistResult loginCheckPhoneExistResult = new LoginCheckPhoneExistResult();
            loginCheckPhoneExistResult.setReset(true);
            intent.putExtra("checkPhoneData", loginCheckPhoneExistResult);
            intent.putExtra(EventConstants.KEY_SOURCE, loginEmailPwdActivity.f72271h);
            androidx.activity.result.b bVar = loginEmailPwdActivity.f72272i;
            if (bVar != null) {
                bVar.a(intent);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit W0(LoginEmailPwdActivity loginEmailPwdActivity, LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        if (loginCheckPhoneExistResult == null) {
            loginEmailPwdActivity.B0();
        } else if (loginCheckPhoneExistResult.getExists()) {
            ArrayList arrayList = loginEmailPwdActivity.f72267d;
            String cc2 = loginEmailPwdActivity.f72266c.getCc();
            String phone = loginEmailPwdActivity.f72266c.getPhone();
            arrayList.add(cc2 + phone);
            LoginPhoneViewModel loginPhoneViewModel = loginEmailPwdActivity.f72264a;
            if (loginPhoneViewModel != null) {
                loginPhoneViewModel.E(loginEmailPwdActivity.f72266c, 2);
            }
        } else {
            loginEmailPwdActivity.B0();
            uh.b.f35468a.d(R$string.login_email_not_exist);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit X0(LoginEmailPwdActivity loginEmailPwdActivity, String str) {
        loginEmailPwdActivity.a1(str);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi Y0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final void Z0(LoginEmailPwdActivity loginEmailPwdActivity) {
        View view;
        String mail = loginEmailPwdActivity.f72266c.getMail();
        if (mail == null || mail.length() == 0) {
            view = ((c) loginEmailPwdActivity.getMViewBinding()).f77659g;
        } else {
            view = ((c) loginEmailPwdActivity.getMViewBinding()).f77660h;
        }
        view.clearFocus();
        view.requestFocus();
        KeyboardUtils.i(view);
    }

    private final void a1(String str) {
        if (str == null) {
            A0();
            return;
        }
        ((c) getMViewBinding()).f77664l.setText(str);
        ((c) getMViewBinding()).f77664l.setVisibility(0);
    }

    private final void b1(String str) {
        ((c) getMViewBinding()).f77659g.setText(str);
    }

    private final void initData() {
        String mail = this.f72266c.getMail();
        if (mail != null) {
            ((c) getMViewBinding()).f77659g.setText(mail);
            ((c) getMViewBinding()).f77659g.setSelection(mail.length());
            this.f72267d.add(mail);
        }
    }

    private final void showLoading() {
        if (this.f72265b == null) {
            this.f72265b = new h(this);
        }
        h hVar = this.f72265b;
        if (hVar != null) {
            hVar.show();
        }
    }

    /* access modifiers changed from: private */
    public final boolean y0() {
        Editable text = ((c) getMViewBinding()).f77659g.getText();
        if (text == null || !u.b(text)) {
            return false;
        }
        return true;
    }

    private final boolean z0() {
        if (((c) getMViewBinding()).f77660h.length() >= 6) {
            return true;
        }
        return false;
    }

    /* renamed from: F0 */
    public c getViewBinding() {
        c c11 = c.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "email_password_login";
    }

    public void initView(Bundle bundle) {
        String str;
        HashMap g11;
        Intent intent = getIntent();
        if (intent == null || (str = intent.getStringExtra(EventConstants.KEY_SOURCE)) == null) {
            str = null;
        } else {
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                String str2 = (String) g11.put(EventConstants.KEY_SOURCE, str);
            }
        }
        this.f72271h = str;
        Object serializableExtra = getIntent().getSerializableExtra("requestData");
        if (serializableExtra == null) {
            serializableExtra = this.f72266c;
        }
        LoginSmsCodeRequest loginSmsCodeRequest = (LoginSmsCodeRequest) serializableExtra;
        if (loginSmsCodeRequest != null) {
            this.f72266c = loginSmsCodeRequest;
        }
        this.f72266c.setAuthType(1);
        c cVar = (c) getMViewBinding();
        cVar.f77657e.setSelected(true);
        cVar.f77657e.setOnClickListener(new u(this));
        cVar.f77654b.setOnClickListener(new v(this));
        cVar.getRoot().setOnClickListener(new w(this));
        String mail = this.f72266c.getMail();
        if (mail == null) {
            mail = "";
        }
        cVar.f77659g.setText(mail);
        cVar.f77659g.setSelection(mail.length());
        AppCompatEditText appCompatEditText = cVar.f77659g;
        Intrinsics.g(appCompatEditText, "etMail");
        appCompatEditText.addTextChangedListener(new a(this, cVar));
        cVar.f77660h.setEnableStatusChangeListener(new x(this));
        cVar.f77655c.setOnClickListener(new y(cVar, this));
        cVar.f77656d.setOnClickListener(new z(cVar));
        cVar.f77662j.setOnClickListener(new a0(this));
        AppCompatTextView appCompatTextView = cVar.f77658f;
        Intrinsics.g(appCompatTextView, "btnPhoneLogin");
        q.c(appCompatTextView, (float) com.blankj.utilcode.util.i.e(8.0f));
        cVar.f77658f.setOnClickListener(new k(this));
        w wVar = w.f72508a;
        AppCompatTextView appCompatTextView2 = ((c) getMViewBinding()).f77663k;
        Intrinsics.g(appCompatTextView2, "tvPrivacy");
        wVar.a(this, appCompatTextView2);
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
        UserInfo i11;
        super.onCreate(bundle);
        ILoginApi E0 = E0();
        if (E0 == null || (i11 = E0.i()) == null) {
            str = null;
        } else {
            str = i11.getUserId();
        }
        this.f72268e = str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LoginEmailPwdActivity: oldUid -> ");
        sb2.append(str);
        H0();
        R0();
        initData();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        androidx.activity.result.b bVar = this.f72272i;
        if (bVar != null) {
            bVar.c();
        }
        B0();
    }

    public void onPause() {
        super.onPause();
        ((c) getMViewBinding()).f77659g.removeCallbacks(this.f72273j);
    }

    public void onResume() {
        super.onResume();
        ((c) getMViewBinding()).f77659g.postDelayed(this.f72273j, 500);
    }

    /* compiled from: source */
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LoginEmailPwdActivity f72274a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ c f72275b;

        public a(LoginEmailPwdActivity loginEmailPwdActivity, c cVar) {
            this.f72274a = loginEmailPwdActivity;
            this.f72275b = cVar;
        }

        public void afterTextChanged(Editable editable) {
            int i11;
            if (this.f72274a.y0()) {
                this.f72274a.A0();
            }
            AppCompatImageButton appCompatImageButton = this.f72275b.f77655c;
            if (editable == null || editable.length() == 0) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            appCompatImageButton.setVisibility(i11);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
