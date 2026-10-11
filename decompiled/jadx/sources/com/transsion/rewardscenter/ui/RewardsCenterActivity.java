package com.transsion.rewardscenter.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.u;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.rewardscenter.R$id;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import vp.b;

@Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\b\u0005*\u0001\u001d\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0004R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/transsion/rewardscenter/ui/RewardsCenterActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lvp/b;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "F0", "()Lvp/b;", "", "i0", "()Ljava/lang/String;", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "o0", "p0", "n0", "s0", "retryLoadData", "i", "Ljava/lang/String;", "source", "j", "sceneId", "com/transsion/rewardscenter/ui/RewardsCenterActivity$a", "k", "Lcom/transsion/rewardscenter/ui/RewardsCenterActivity$a;", "onBackPress", "RewardsCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class RewardsCenterActivity extends BaseNewActivity<b> {

    /* renamed from: i  reason: collision with root package name */
    private String f60080i;

    /* renamed from: j  reason: collision with root package name */
    private String f60081j;

    /* renamed from: k  reason: collision with root package name */
    private final a f60082k = new a(this);

    /* compiled from: source */
    public static final class a extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ RewardsCenterActivity f60083a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(RewardsCenterActivity rewardsCenterActivity) {
            super(true);
            this.f60083a = rewardsCenterActivity;
        }

        public void handleOnBackPressed() {
            this.f60083a.finish();
        }
    }

    /* renamed from: F0 */
    public b getViewBinding() {
        b c11 = b.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public String i0() {
        return "";
    }

    public void o0() {
        String stringExtra = getIntent().getStringExtra(EventConstants.KEY_SOURCE);
        String str = null;
        if (stringExtra == null) {
            Uri data = getIntent().getData();
            if (data != null) {
                stringExtra = data.getQueryParameter(EventConstants.KEY_SOURCE);
            } else {
                stringExtra = null;
            }
        }
        this.f60080i = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("scene_id");
        if (stringExtra2 == null) {
            Uri data2 = getIntent().getData();
            if (data2 != null) {
                str = data2.getQueryParameter("sceneId");
            }
        } else {
            str = stringExtra2;
        }
        this.f60081j = str;
        Uri data3 = getIntent().getData();
        boolean z10 = false;
        if (data3 != null && Intrinsics.c(data3.getHost(), "member") && Intrinsics.c(data3.getPath(), "/adtask")) {
            z10 = true;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        w p11 = supportFragmentManager.p();
        Intrinsics.g(p11, "beginTransaction()");
        RewardsCenterFragment rewardsCenterFragment = new RewardsCenterFragment();
        Bundle bundle = new Bundle();
        bundle.putString(EventConstants.KEY_SOURCE, this.f60080i);
        bundle.putString("scene_id", this.f60081j);
        bundle.putBoolean("is_from_ad_task", z10);
        rewardsCenterFragment.setArguments(bundle);
        p11.t(R$id.fl_content, rewardsCenterFragment, "RewardsCenter");
        p11.j();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a.C0299a aVar = lg.a.f27369a;
        String str = this.f60080i;
        String str2 = this.f60081j;
        a.C0299a.f(aVar, "RewardsCenter", "RewardsCenterActivity --> onCreate() --> source: " + str + ", sceneId: " + str2, false, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        RewardsCenterFragment rewardsCenterFragment;
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        Fragment k02 = getSupportFragmentManager().k0("RewardsCenter");
        if (k02 instanceof RewardsCenterFragment) {
            rewardsCenterFragment = (RewardsCenterFragment) k02;
        } else {
            rewardsCenterFragment = null;
        }
        if (rewardsCenterFragment != null) {
            rewardsCenterFragment.A1();
        }
    }

    public void p0() {
        getOnBackPressedDispatcher().i(this, this.f60082k);
    }

    public void n0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
