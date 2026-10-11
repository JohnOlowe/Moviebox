package com.transsnet.login;

import ak.x;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.cloud.tmc.integration.event.EventConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.baseui.activity.BaseActivity;
import com.transsnet.login.constant.LoginType;
import com.transsnet.login.email.LoginEmailFragment;
import com.transsnet.login.phone.LoginPhoneFragment;
import hj.b;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import zy.a;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsnet/login/LoginActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lzy/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "f0", "()Lzy/a;", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "Lcom/transsnet/login/constant/LoginType;", "type", "e0", "(Lcom/transsnet/login/constant/LoginType;)V", "", "a", "Ljava/lang/String;", "source", "Login_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LoginActivity extends BaseActivity<a> {

    /* renamed from: a  reason: collision with root package name */
    private String f72208a;

    public final void e0(LoginType loginType) {
        Fragment fragment;
        Intrinsics.h(loginType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        if (loginType == LoginType.EMAIL) {
            fragment = new LoginEmailFragment();
        } else {
            fragment = new LoginPhoneFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putString(EventConstants.KEY_SOURCE, this.f72208a);
        fragment.setArguments(bundle);
        w p11 = getSupportFragmentManager().p();
        p11.s(R$id.fl_content, fragment);
        p11.j();
    }

    /* renamed from: f0 */
    public a getViewBinding() {
        a c11 = a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isChangeStatusBar() {
        return false;
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        HashMap g11;
        super.onCreate(bundle);
        LoginType loginType = LoginType.EMAIL;
        String stringExtra = getIntent().getStringExtra(EventConstants.KEY_SOURCE);
        if (stringExtra != null) {
            b logViewConfig = getLogViewConfig();
            if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
                String str = (String) g11.put(EventConstants.KEY_SOURCE, stringExtra);
            }
        } else {
            stringExtra = null;
        }
        this.f72208a = stringExtra;
        e0(loginType);
    }
}
