package com.transsion.usercenter.profile.see;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$string;
import com.transsnet.loginapi.ILoginApi;
import com.transsnet.loginapi.bean.UserInfo;
import fw.b1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0007R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001d\u0010+\u001a\u0004\u0018\u00010&8BX\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/transsion/usercenter/profile/see/ProfileSeeActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lfw/b1;", "<init>", "()V", "", "H0", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "I0", "()Lfw/b1;", "i0", "o0", "p0", "n0", "retryLoadData", "s0", "onBackPressed", "", "isTranslucent", "()Z", "isChangeStatusBar", "isStatusDark", "", "count", "K0", "(I)V", "getPageName", "i", "Ljava/lang/String;", "mUserId", "j", "I", "mWant2SeeCount", "Lcom/transsnet/loginapi/ILoginApi;", "k", "Lkotlin/Lazy;", "G0", "()Lcom/transsnet/loginapi/ILoginApi;", "mLoginApi", "Lcom/transsion/usercenter/profile/see/ProfileSeeListFragment;", "l", "Lcom/transsion/usercenter/profile/see/ProfileSeeListFragment;", "target", "m", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ProfileSeeActivity extends BaseNewActivity<b1> {

    /* renamed from: m  reason: collision with root package name */
    public static final a f69368m = new a((DefaultConstructorMarker) null);

    /* renamed from: i  reason: collision with root package name */
    public String f69369i;

    /* renamed from: j  reason: collision with root package name */
    private int f69370j;

    /* renamed from: k  reason: collision with root package name */
    private final Lazy f69371k = LazyKt.b(new a());

    /* renamed from: l  reason: collision with root package name */
    private ProfileSeeListFragment f69372l;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final ILoginApi G0() {
        return (ILoginApi) this.f69371k.getValue();
    }

    private final String H0() {
        String str;
        UserInfo i11;
        String str2 = this.f69369i;
        if (!(str2 == null || str2.length() == 0)) {
            String str3 = this.f69369i;
            ILoginApi G0 = G0();
            if (G0 == null || (i11 = G0.i()) == null) {
                str = null;
            } else {
                str = i11.getUserId();
            }
            if (!Intrinsics.c(str3, str)) {
                String string = getString(R$string.profile_list);
                Intrinsics.e(string);
                return string;
            }
        }
        String string2 = getString(R$string.profile_your_list);
        Intrinsics.e(string2);
        return string2;
    }

    /* access modifiers changed from: private */
    public static final ILoginApi J0() {
        return (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
    }

    /* renamed from: I0 */
    public b1 getViewBinding() {
        b1 c11 = b1.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void K0(int i11) {
        if (this.f69370j < 0) {
            i11 = 0;
        }
        this.f69370j = i11;
    }

    public String getPageName() {
        return "movie_audio_archies";
    }

    public String i0() {
        return H0();
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("want2SeeCount", this.f69370j);
        setResult(-1, intent);
        super.onBackPressed();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TheRouter.l(this);
        super.onCreate(bundle);
    }

    public void retryLoadData() {
        z0();
        if (m.f34545a.e()) {
            x0();
            if (this.f69372l == null) {
                s0();
                return;
            }
            return;
        }
        B0();
    }

    public void s0() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        ProfileSeeListFragment a11 = ProfileSeeListFragment.f69373f.a(1, this.f69369i, H0());
        p11.s(R$id.flContent, a11);
        this.f69372l = a11;
        p11.j();
    }

    public void n0() {
    }

    public void o0() {
    }

    public void p0() {
    }
}
