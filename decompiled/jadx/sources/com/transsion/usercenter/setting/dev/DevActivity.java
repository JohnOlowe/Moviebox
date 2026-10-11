package com.transsion.usercenter.setting.dev;

import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.usercenter.R$id;
import fw.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uh.b;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004R\u0014\u0010\u0018\u001a\u00020\t8\u0002XD¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/usercenter/setting/dev/DevActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lfw/a;", "<init>", "()V", "", "G0", "F0", "()Lfw/a;", "", "q0", "()Z", "", "i0", "()Ljava/lang/String;", "isTranslucent", "o0", "n0", "p0", "s0", "t0", "retryLoadData", "i", "Z", "isTestShowEmptyView", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public class DevActivity extends BaseNewActivity<a> {

    /* renamed from: i  reason: collision with root package name */
    private final boolean f69491i;

    private final void G0() {
        if (this.f69491i) {
            y0();
            return;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        p11.s(R$id.flComments, new DevFragment());
        p11.i();
    }

    /* renamed from: F0 */
    public a getViewBinding() {
        a c11 = a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String i0() {
        if (this.f69491i) {
            return "无数据的时候展示的标题";
        }
        return "无网络的时候展示的标题";
    }

    public boolean isTranslucent() {
        return true;
    }

    public void o0() {
        FrameLayout f02 = f0();
        if (f02 != null) {
            f02.getFitsSystemWindows();
        }
    }

    public boolean q0() {
        return false;
    }

    public void retryLoadData() {
        b.f35468a.e("联网重试");
        s0();
    }

    public void s0() {
        if (q0()) {
            G0();
        }
    }

    public void t0() {
        if (!q0()) {
            G0();
        }
    }

    public void n0() {
    }

    public void p0() {
    }
}
