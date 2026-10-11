package com.transsion.shorttv_pugc.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv_pugc.base.activity.BaseActivity;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ms.l;
import st.g;
import zs.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0016\u0010\u0004R\u0016\u0010\u001a\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u0018\u0010-\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b,\u0010&R\u0018\u0010/\u001a\u0004\u0018\u00010$8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b.\u0010&R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/activity/ShortTvListActivity;", "Lcom/transsion/shorttv_pugc/base/activity/BaseActivity;", "Lms/l;", "<init>", "()V", "", "X", "W", "V", "()Lms/l;", "", "isStatusDark", "()Z", "isMonitorNetworkState", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onPause", "", "f", "I", "ep", "", "g", "J", "ms", "h", "Z", "isHistoryFirst", "i", "ugcWithoutHistory", "", "j", "Ljava/lang/String;", "ugcVideoId", "k", "subjectId", "l", "collectId", "m", "ops", "n", "fromOptId", "Lcom/transsion/shorttv_pugc/ui/fragment/ShortTvDetailListFragment;", "o", "Lcom/transsion/shorttv_pugc/ui/fragment/ShortTvDetailListFragment;", "fragment", "p", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvListActivity extends BaseActivity<l> {

    /* renamed from: p  reason: collision with root package name */
    public static final a f66199p = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    public int f66200f = -1;

    /* renamed from: g  reason: collision with root package name */
    public long f66201g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f66202h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f66203i;

    /* renamed from: j  reason: collision with root package name */
    public String f66204j;

    /* renamed from: k  reason: collision with root package name */
    public String f66205k;

    /* renamed from: l  reason: collision with root package name */
    public String f66206l;

    /* renamed from: m  reason: collision with root package name */
    public String f66207m;

    /* renamed from: n  reason: collision with root package name */
    public String f66208n;

    /* renamed from: o  reason: collision with root package name */
    private ShortTvDetailListFragment f66209o;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(a aVar, Context context, String str, Integer num, long j11, boolean z10, int i11, Object obj) {
            if ((i11 & 4) != 0) {
                num = null;
            }
            Integer num2 = num;
            if ((i11 & 8) != 0) {
                j11 = 0;
            }
            long j12 = j11;
            if ((i11 & 16) != 0) {
                z10 = false;
            }
            aVar.a(context, str, num2, j12, z10);
        }

        public final void a(Context context, String str, Integer num, long j11, boolean z10) {
            Intrinsics.h(context, "context");
            Intrinsics.h(str, "subjectId");
        }

        private a() {
        }
    }

    private final void W() {
        BiddingInterstitialManager.Companion.b(BiddingInterstitialManager.f51323w, "ShortTvInterstitialScene", (Map) null, 2, (Object) null);
        BiddingVideoManager.Companion.b(BiddingVideoManager.f51407w, "ShortTvVideoScene", (Map) null, 2, (Object) null);
    }

    private final void X() {
        ShortTvDetailListFragment shortTvDetailListFragment;
        Fragment k02 = getSupportFragmentManager().k0("ShortTvDetailListFragment");
        if (k02 instanceof ShortTvDetailListFragment) {
            shortTvDetailListFragment = (ShortTvDetailListFragment) k02;
        } else {
            shortTvDetailListFragment = null;
        }
        this.f66209o = shortTvDetailListFragment;
        if (shortTvDetailListFragment == null) {
            ShortTvDetailListFragment shortTvDetailListFragment2 = new ShortTvDetailListFragment();
            shortTvDetailListFragment2.setArguments(getIntent().getExtras());
            this.f66209o = shortTvDetailListFragment2;
            w p11 = getSupportFragmentManager().p();
            int i11 = R$id.flContent;
            ShortTvDetailListFragment shortTvDetailListFragment3 = this.f66209o;
            Intrinsics.e(shortTvDetailListFragment3);
            p11.t(i11, shortTvDetailListFragment3, "ShortTvDetailListFragment");
            p11.l();
        }
    }

    /* renamed from: V */
    public l getViewBinding() {
        l c11 = l.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public boolean isStatusDark() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b.f77582a.f(1, this);
        W();
        TheRouter.l(this);
        X();
        g T = T();
        if (T != null) {
            T.d();
        }
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        ShortTvDetailListFragment shortTvDetailListFragment;
        super.onPause();
        if (isFinishing() && (shortTvDetailListFragment = this.f66209o) != null) {
            shortTvDetailListFragment.L0();
        }
    }
}
