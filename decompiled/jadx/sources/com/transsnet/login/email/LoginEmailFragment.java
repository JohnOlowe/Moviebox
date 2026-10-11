package com.transsnet.login.email;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.c0;
import ck.h;
import com.blankj.utilcode.util.KeyboardUtils;
import com.blankj.utilcode.util.u;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsnet.login.LoginActivity;
import com.transsnet.login.R$string;
import com.transsnet.login.constant.LoginType;
import com.transsnet.login.phone.LoginPhoneCodeActivity;
import com.transsnet.login.phone.bean.LoginCheckPhoneExistResult;
import com.transsnet.login.phone.bean.LoginSmsCodeRequest;
import com.transsnet.login.w;
import com.transsnet.login.widget.LoginProgressBar;
import f.j;
import java.io.Serializable;
import java.util.HashMap;
import jg.c;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import oh.g;
import zy.l;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/transsnet/login/email/LoginEmailFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lzy/b;", "<init>", "()V", "", "showLoading", "i0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "k0", "(Landroid/view/LayoutInflater;)Lzy/b;", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "initData", "lazyLoadData", "onResume", "onDestroy", "Lcom/transsnet/login/email/c0;", "a", "Lkotlin/Lazy;", "j0", "()Lcom/transsnet/login/email/c0;", "mLoginEmailViewModel", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "b", "Landroidx/activity/result/b;", "mLoginLaunch", "Lck/h;", "c", "Lck/h;", "mBaseLoadingDialog", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "d", "Lcom/transsnet/login/phone/bean/LoginSmsCodeRequest;", "mRequestBody", "", "e", "Ljava/lang/String;", "source", "Ljava/lang/Runnable;", "f", "Ljava/lang/Runnable;", "mRunnable", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class LoginEmailFragment extends BaseFragment<zy.b> {

    /* renamed from: a  reason: collision with root package name */
    private final Lazy f72256a;

    /* renamed from: b  reason: collision with root package name */
    private androidx.activity.result.b f72257b;

    /* renamed from: c  reason: collision with root package name */
    private h f72258c;

    /* renamed from: d  reason: collision with root package name */
    private LoginSmsCodeRequest f72259d = new LoginSmsCodeRequest();

    /* renamed from: e  reason: collision with root package name */
    private String f72260e;

    /* renamed from: f  reason: collision with root package name */
    private final Runnable f72261f = new e(this);

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f72263a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f72263a = function1;
        }

        public final Function a() {
            return this.f72263a;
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
            this.f72263a.invoke(obj);
        }
    }

    public LoginEmailFragment() {
        LoginEmailFragment$special$$inlined$viewModels$default$1 loginEmailFragment$special$$inlined$viewModels$default$1 = new LoginEmailFragment$special$$inlined$viewModels$default$1(this);
        this.f72256a = FragmentViewModelLazyKt.a(this, Reflection.b(c0.class), new LoginEmailFragment$special$$inlined$viewModels$default$2(loginEmailFragment$special$$inlined$viewModels$default$1), new LoginEmailFragment$special$$inlined$viewModels$default$3(loginEmailFragment$special$$inlined$viewModels$default$1, this));
    }

    private final void i0() {
        h hVar = this.f72258c;
        if (hVar != null) {
            hVar.dismiss();
        }
    }

    private final c0 j0() {
        return (c0) this.f72256a.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit l0(LoginEmailFragment loginEmailFragment, LoginCheckPhoneExistResult loginCheckPhoneExistResult) {
        if (loginCheckPhoneExistResult == null) {
            loginEmailFragment.i0();
            return Unit.f74408a;
        }
        String mail = loginEmailFragment.f72259d.getMail();
        if (mail == null || mail.length() == 0) {
            return Unit.f74408a;
        }
        if (!loginCheckPhoneExistResult.getExists() || !loginCheckPhoneExistResult.getHasPassword()) {
            c0.i(loginEmailFragment.j0(), mail, 0, 2, (Object) null);
            return Unit.f74408a;
        }
        loginEmailFragment.i0();
        Intent intent = new Intent(loginEmailFragment.requireContext(), LoginEmailPwdActivity.class);
        intent.putExtra("requestData", loginEmailFragment.f72259d);
        intent.putExtra("checkPhoneData", loginCheckPhoneExistResult);
        intent.putExtra(EventConstants.KEY_SOURCE, loginEmailFragment.f72260e);
        androidx.activity.result.b bVar = loginEmailFragment.f72257b;
        if (bVar != null) {
            bVar.a(intent);
        }
        com.tn.lib.widget.toast.core.h.f33286a.k(R$string.login_existed);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit m0(LoginEmailFragment loginEmailFragment, String str) {
        if (str != null) {
            Intent intent = new Intent(loginEmailFragment.requireContext(), LoginPhoneCodeActivity.class);
            loginEmailFragment.f72259d.setType(1);
            intent.putExtra(EventConstants.KEY_SOURCE, loginEmailFragment.f72260e);
            intent.putExtra("requestData", loginEmailFragment.f72259d);
            intent.putExtra("checkPhoneData", (Serializable) loginEmailFragment.j0().g().f());
            androidx.activity.result.b bVar = loginEmailFragment.f72257b;
            if (bVar != null) {
                bVar.a(intent);
            }
        }
        loginEmailFragment.i0();
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void n0(zy.b bVar, View view) {
        bVar.f77648e.setText("");
    }

    /* access modifiers changed from: private */
    public static final void o0(LoginEmailFragment loginEmailFragment, View view) {
        FragmentActivity activity = loginEmailFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    /* access modifiers changed from: private */
    public static final void p0(zy.b bVar, LoginEmailFragment loginEmailFragment, View view) {
        String str;
        g gVar = g.f34728a;
        Context context = view.getContext();
        Intrinsics.g(context, "getContext(...)");
        if (gVar.a(context)) {
            Editable text = bVar.f77648e.getText();
            if (text != null) {
                str = text.toString();
            } else {
                str = null;
            }
            if (str == null || str.length() == 0 || !u.b(str)) {
                AppCompatTextView appCompatTextView = bVar.f77652i;
                Intrinsics.g(appCompatTextView, "tvTips");
                c.k(appCompatTextView);
                return;
            }
            AppCompatTextView appCompatTextView2 = bVar.f77652i;
            Intrinsics.g(appCompatTextView2, "tvTips");
            c.g(appCompatTextView2);
            loginEmailFragment.showLoading();
            LoginSmsCodeRequest loginSmsCodeRequest = loginEmailFragment.f72259d;
            String obj = StringsKt.n1(str).toString();
            loginEmailFragment.j0().f(obj);
            loginSmsCodeRequest.setMail(obj);
            return;
        }
        com.tn.lib.widget.toast.core.h.f33286a.k(com.tn.lib.widget.R$string.no_network_tips);
    }

    /* access modifiers changed from: private */
    public static final void q0(LoginEmailFragment loginEmailFragment, View view) {
        LoginActivity loginActivity;
        FragmentActivity activity = loginEmailFragment.getActivity();
        if (activity instanceof LoginActivity) {
            loginActivity = (LoginActivity) activity;
        } else {
            loginActivity = null;
        }
        if (loginActivity != null) {
            loginActivity.e0(LoginType.PHONE);
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(LoginEmailFragment loginEmailFragment) {
        AppCompatEditText appCompatEditText;
        zy.b bVar = (zy.b) loginEmailFragment.getMViewBinding();
        if (bVar != null && (appCompatEditText = bVar.f77648e) != null) {
            appCompatEditText.clearFocus();
            appCompatEditText.requestFocus();
            KeyboardUtils.i(appCompatEditText);
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(LoginEmailFragment loginEmailFragment, ActivityResult activityResult) {
        FragmentActivity activity;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1 && (activity = loginEmailFragment.getActivity()) != null) {
            activity.setResult(-1);
            activity.finish();
        }
    }

    private final void showLoading() {
        if (this.f72258c == null) {
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            this.f72258c = new h(requireContext);
        }
        h hVar = this.f72258c;
        if (hVar != null) {
            hVar.show();
        }
    }

    public void initData(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.initData(view, bundle);
        j0().g().j(this, new b(new b(this)));
        j0().j().j(this, new b(new c(this)));
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        zy.b bVar = (zy.b) getMViewBinding();
        if (bVar != null) {
            bVar.f77646c.setSelected(true);
            AppCompatEditText appCompatEditText = bVar.f77648e;
            Intrinsics.g(appCompatEditText, "etEmail");
            appCompatEditText.addTextChangedListener(new a(bVar));
            bVar.f77645b.setOnClickListener(new f(bVar));
            bVar.f77650g.f77732b.setOnClickListener(new g(this));
            bVar.f77650g.f77733c.setProgress(0, 300);
            bVar.f77646c.setOnClickListener(new h(bVar, this));
            w wVar = w.f72508a;
            Context requireContext = requireContext();
            Intrinsics.g(requireContext, "requireContext(...)");
            AppCompatTextView appCompatTextView = bVar.f77651h;
            Intrinsics.g(appCompatTextView, "tvPrivacy");
            wVar.a(requireContext, appCompatTextView);
            if (vy.b.f77429a.b()) {
                LinearLayout linearLayout = bVar.f77649f;
                Intrinsics.g(linearLayout, "llPhoneLoginEntry");
                c.k(linearLayout);
                bVar.f77647d.setOnClickListener(new i(this));
            }
        }
    }

    /* renamed from: k0 */
    public zy.b getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        zy.b c11 = zy.b.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void onCreate(Bundle bundle) {
        String str;
        HashMap g11;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString(EventConstants.KEY_SOURCE)) == null) {
            str = null;
        } else {
            hj.b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                String str2 = (String) g11.put(EventConstants.KEY_SOURCE, str);
            }
        }
        this.f72260e = str;
        this.f72257b = registerForActivityResult(new j(), new d(this));
        this.f72259d.setAuthType(1);
    }

    public void onDestroy() {
        super.onDestroy();
        androidx.activity.result.b bVar = this.f72257b;
        if (bVar != null) {
            bVar.c();
        }
        i0();
    }

    public void onResume() {
        l lVar;
        LoginProgressBar loginProgressBar;
        AppCompatEditText appCompatEditText;
        super.onResume();
        zy.b bVar = (zy.b) getMViewBinding();
        if (!(bVar == null || (appCompatEditText = bVar.f77648e) == null)) {
            appCompatEditText.postDelayed(this.f72261f, 500);
        }
        zy.b bVar2 = (zy.b) getMViewBinding();
        if (bVar2 != null && (lVar = bVar2.f77650g) != null && (loginProgressBar = lVar.f77733c) != null && loginProgressBar.getProgress() <= 0) {
            loginProgressBar.startProgressIncrease();
        }
    }

    public void lazyLoadData() {
    }

    /* compiled from: source */
    public static final class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ zy.b f72262a;

        public a(zy.b bVar) {
            this.f72262a = bVar;
        }

        public void afterTextChanged(Editable editable) {
            String str;
            if (editable == null || (str = editable.toString()) == null) {
                str = "";
            }
            if (u.b(str)) {
                AppCompatTextView appCompatTextView = this.f72262a.f77652i;
                Intrinsics.g(appCompatTextView, "tvTips");
                c.g(appCompatTextView);
            }
            if (editable == null || editable.length() == 0) {
                AppCompatImageButton appCompatImageButton = this.f72262a.f77645b;
                Intrinsics.g(appCompatImageButton, "btnClear");
                c.g(appCompatImageButton);
                return;
            }
            AppCompatImageButton appCompatImageButton2 = this.f72262a.f77645b;
            Intrinsics.g(appCompatImageButton2, "btnClear");
            c.k(appCompatImageButton2);
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
