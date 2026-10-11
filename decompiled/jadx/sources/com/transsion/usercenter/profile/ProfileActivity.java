package com.transsion.usercenter.profile;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.R$id;
import com.transsnet.loginapi.bean.UserInfo;
import fw.a1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u000fR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/transsion/usercenter/profile/ProfileActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lfw/a1;", "<init>", "()V", "", "F0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "G0", "()Lfw/a1;", "", "i0", "()Ljava/lang/String;", "o0", "p0", "n0", "s0", "retryLoadData", "", "isTranslucent", "()Z", "r0", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "getPageName", "Lcom/transsnet/loginapi/bean/UserInfo;", "i", "Lcom/transsnet/loginapi/bean/UserInfo;", "userInfo", "j", "Ljava/lang/String;", "userId", "Landroidx/fragment/app/Fragment;", "k", "Landroidx/fragment/app/Fragment;", "mFragment", "l", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileActivity extends BaseNewActivity<a1> {

    /* renamed from: l  reason: collision with root package name */
    public static final a f69190l = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public UserInfo f69191i;

    /* renamed from: j  reason: collision with root package name */
    public String f69192j;

    /* renamed from: k  reason: collision with root package name */
    private Fragment f69193k;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void F0() {
        ProfileFragment profileFragment;
        Fragment k02 = getSupportFragmentManager().k0("profile_fragment_tag");
        if (k02 instanceof ProfileFragment) {
            profileFragment = (ProfileFragment) k02;
        } else {
            profileFragment = ProfileFragment.f2123u.a(this.f69192j, this.f69191i);
        }
        this.f69193k = profileFragment;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        Fragment fragment = this.f69193k;
        if (fragment != null) {
            p11.t(R$id.f68800fl, fragment, "profile_fragment_tag");
        }
        p11.j();
    }

    /* renamed from: G0 */
    public a1 getViewBinding() {
        a1 c11 = a1.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String getPageName() {
        return "profiledetail";
    }

    public String i0() {
        return "";
    }

    public boolean isTranslucent() {
        return true;
    }

    public void o0() {
        v0();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        TheRouter.l(this);
        F0();
    }

    public boolean r0() {
        return false;
    }

    public void retryLoadData() {
        z0();
        if (m.f34545a.e()) {
            x0();
            s0();
            return;
        }
        B0();
    }

    public void s0() {
        F0();
    }

    public void n0() {
    }

    public void p0() {
    }
}
