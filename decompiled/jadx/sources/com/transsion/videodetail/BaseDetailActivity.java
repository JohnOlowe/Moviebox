package com.transsion.videodetail;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.therouter.TheRouter;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.memberapi.IMemberApi;
import g4.a;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\bJ\u000f\u0010\u0017\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0018\u0010\u0005J\u0019\u0010\u001b\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001f\u0010\u0005R\u0018\u0010\"\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010'\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b*\u0010!R\u0018\u0010-\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b,\u0010!R\u0016\u00100\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00104\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u00106\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b5\u0010&R\u0016\u00108\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b7\u0010&R$\u0010@\u001a\u0004\u0018\u0001098\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/transsion/videodetail/BaseDetailActivity;", "Lg4/a;", "T", "Lcom/transsion/baseui/activity/BaseNewActivity;", "<init>", "()V", "", "isTranslucent", "()Z", "isStatusDark", "isChangeStatusBar", "", "statusColor", "()I", "isMusicFloatingAttach", "", "i0", "()Ljava/lang/String;", "r0", "q0", "", "o0", "isMonitorNetworkState", "retryLoadData", "setView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "p0", "n0", "s0", "i", "Ljava/lang/String;", "id", "j", "ops", "k", "Z", "autoDownload", "l", "autoPlay", "m", "autoPlayResourceId", "n", "moduleName", "o", "I", "preloadId", "p", "curSeason", "q", "targetEp", "r", "isMusicLikedFragment", "s", "isMusicFloatViewClick", "Landroidx/fragment/app/Fragment;", "t", "Landroidx/fragment/app/Fragment;", "G0", "()Landroidx/fragment/app/Fragment;", "H0", "(Landroidx/fragment/app/Fragment;)V", "mFragment", "VideoDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public abstract class BaseDetailActivity<T extends a> extends BaseNewActivity<T> {

    /* renamed from: i  reason: collision with root package name */
    public String f69655i;

    /* renamed from: j  reason: collision with root package name */
    public String f69656j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f69657k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f69658l;

    /* renamed from: m  reason: collision with root package name */
    public String f69659m;

    /* renamed from: n  reason: collision with root package name */
    public String f69660n;

    /* renamed from: o  reason: collision with root package name */
    public int f69661o;

    /* renamed from: p  reason: collision with root package name */
    public int f69662p;

    /* renamed from: q  reason: collision with root package name */
    public int f69663q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f69664r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f69665s;

    /* renamed from: t  reason: collision with root package name */
    private Fragment f69666t;

    /* access modifiers changed from: private */
    public static final void I0() {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.x(0.0f);
        }
    }

    /* access modifiers changed from: protected */
    public final Fragment G0() {
        return this.f69666t;
    }

    /* access modifiers changed from: protected */
    public final void H0(Fragment fragment) {
        this.f69666t = fragment;
    }

    public String i0() {
        return "";
    }

    public boolean isChangeStatusBar() {
        return true;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public boolean isMusicFloatingAttach() {
        return false;
    }

    public boolean isStatusDark() {
        return false;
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

    public boolean q0() {
        return true;
    }

    public boolean r0() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void setView() {
        super.setView();
        getMViewBinding().getRoot().post(new a());
    }

    public int statusColor() {
        return R$color.black;
    }

    public void n0() {
    }

    public void p0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
