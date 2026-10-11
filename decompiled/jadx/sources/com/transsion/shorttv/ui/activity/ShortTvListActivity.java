package com.transsion.shorttv.ui.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.os.d;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.v;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdManager;
import com.transsion.shorttv.base.activity.BaseActivity;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ms.l;
import qs.j;
import vr.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0014\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004R\u0016\u0010\u001e\u001a\u00020\u001b8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b$\u00103R\"\u00108\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b5\u0010$\u001a\u0004\b6\u0010\u000e\"\u0004\b7\u0010\t¨\u0006;"}, d2 = {"Lcom/transsion/shorttv/ui/activity/ShortTvListActivity;", "Lcom/transsion/shorttv/base/activity/BaseActivity;", "Lms/l;", "<init>", "()V", "", "forceReplace", "", "d0", "(Z)V", "c0", "a0", "()Lms/l;", "isStatusDark", "()Z", "isMonitorNetworkState", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "onResume", "onPause", "", "g", "I", "ep", "", "h", "J", "ms", "i", "Z", "isHistoryFirst", "", "j", "Ljava/lang/String;", "subjectId", "k", "ops", "Lcom/transsion/shorttv/ui/fragment/ShortTvDetailListFragment;", "l", "Lcom/transsion/shorttv/ui/fragment/ShortTvDetailListFragment;", "fragment", "Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "m", "Lkotlin/Lazy;", "()Lcom/transsion/shorttv/viewmodel/ShortTvViewModel;", "shortTvViewModel", "n", "b0", "setActivityPaused", "isActivityPaused", "o", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvListActivity extends BaseActivity<l> {

    /* renamed from: o  reason: collision with root package name */
    public static final a f65305o = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    public int f65306g = -1;

    /* renamed from: h  reason: collision with root package name */
    public long f65307h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f65308i;

    /* renamed from: j  reason: collision with root package name */
    public String f65309j;

    /* renamed from: k  reason: collision with root package name */
    public String f65310k;

    /* renamed from: l  reason: collision with root package name */
    private ShortTvDetailListFragment f65311l;

    /* renamed from: m  reason: collision with root package name */
    private final Lazy f65312m = new ViewModelLazy(Reflection.b(ShortTvViewModel.class), new ShortTvListActivity$special$$inlined$viewModels$default$2(this), new ShortTvListActivity$special$$inlined$viewModels$default$1(this), new ShortTvListActivity$special$$inlined$viewModels$default$3((Function0) null, this));

    /* renamed from: n  reason: collision with root package name */
    private boolean f65313n;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void b(a aVar, Context context, String str, Integer num, long j11, boolean z10, String str2, int i11, Object obj) {
            Integer num2;
            long j12;
            boolean z11;
            String str3;
            if ((i11 & 4) != 0) {
                num2 = null;
            } else {
                num2 = num;
            }
            if ((i11 & 8) != 0) {
                j12 = 0;
            } else {
                j12 = j11;
            }
            if ((i11 & 16) != 0) {
                z11 = false;
            } else {
                z11 = z10;
            }
            if ((i11 & 32) != 0) {
                str3 = null;
            } else {
                str3 = str2;
            }
            aVar.a(context, str, num2, j12, z11, str3);
        }

        public final void a(Context context, String str, Integer num, long j11, boolean z10, String str2) {
            Intrinsics.h(context, "context");
            Intrinsics.h(str, "subjectId");
            Intent intent = new Intent(context, ShortTvListActivity.class);
            Bundle a11 = d.a();
            a11.putString("id", str);
            a11.putString("ops", str2);
            if (num != null) {
                a11.putInt("ep", num.intValue());
                a11.putLong("ms", j11);
                a11.putBoolean("historyFist", z10);
            }
            intent.putExtras(a11);
            context.startActivity(intent);
        }

        private a() {
        }
    }

    private final ShortTvViewModel Z() {
        return (ShortTvViewModel) this.f65312m.getValue();
    }

    private final void c0() {
        BiddingVideoManager.Companion companion = BiddingVideoManager.f51407w;
        BiddingVideoManager.Companion.b(companion, "ShortTvPlayerUnlockPlayScene", (Map) null, 2, (Object) null);
        BiddingVideoManager.Companion.b(companion, "ShortTvPlayerUnlockDownloadScene", (Map) null, 2, (Object) null);
        t1 unused = k.d(v.a(this), y0.b(), (CoroutineStart) null, new ShortTvListActivity$preloadAd$1("ShortTvPlayerOverlayScene", (Continuation<? super ShortTvListActivity$preloadAd$1>) null), 2, (Object) null);
    }

    private final void d0(boolean z10) {
        ShortTvDetailListFragment shortTvDetailListFragment;
        Fragment k02 = getSupportFragmentManager().k0("ShortTvDetailListFragment");
        Bundle bundle = null;
        if (k02 instanceof ShortTvDetailListFragment) {
            shortTvDetailListFragment = (ShortTvDetailListFragment) k02;
        } else {
            shortTvDetailListFragment = null;
        }
        this.f65311l = shortTvDetailListFragment;
        if (z10 || shortTvDetailListFragment == null) {
            ShortTvDetailListFragment shortTvDetailListFragment2 = new ShortTvDetailListFragment();
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                bundle = new Bundle(extras);
            }
            shortTvDetailListFragment2.setArguments(bundle);
            this.f65311l = shortTvDetailListFragment2;
            w p11 = getSupportFragmentManager().p();
            int i11 = R$id.flContent;
            ShortTvDetailListFragment shortTvDetailListFragment3 = this.f65311l;
            Intrinsics.e(shortTvDetailListFragment3);
            p11.t(i11, shortTvDetailListFragment3, "ShortTvDetailListFragment");
            p11.l();
        }
    }

    static /* synthetic */ void e0(ShortTvListActivity shortTvListActivity, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        shortTvListActivity.d0(z10);
    }

    /* renamed from: a0 */
    public l getViewBinding() {
        l c11 = l.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final boolean b0() {
        return this.f65313n;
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
        b.f77391a.i(1, this);
        ShortTvPlayerOverlayAdManager.f64923a.d(v.a(this));
        c0();
        TheRouter.l(this);
        e0(this, false, 1, (Object) null);
        j T = T();
        if (T != null) {
            T.d();
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        ShortTvPlayerOverlayAdManager.f64923a.b();
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(Intent intent) {
        ShortTvDetailListFragment shortTvDetailListFragment;
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
        int intExtra = intent.getIntExtra("ep", -1);
        boolean c11 = Intrinsics.c(this.f65309j, intent.getStringExtra("id"));
        setIntent(intent);
        TheRouter.l(this);
        if (!c11) {
            ShortTvDetailListFragment shortTvDetailListFragment2 = this.f65311l;
            if (shortTvDetailListFragment2 != null) {
                shortTvDetailListFragment2.i1();
            }
            Z().Y0();
            d0(true);
        } else if (intExtra >= 0 && (shortTvDetailListFragment = this.f65311l) != null) {
            shortTvDetailListFragment.k1(intExtra);
        }
    }

    public void onPause() {
        ShortTvDetailListFragment shortTvDetailListFragment;
        super.onPause();
        this.f65313n = true;
        ShortTvDetailListFragment shortTvDetailListFragment2 = this.f65311l;
        if (shortTvDetailListFragment2 != null) {
            shortTvDetailListFragment2.g1();
        }
        if (isFinishing() && (shortTvDetailListFragment = this.f65311l) != null) {
            shortTvDetailListFragment.i1();
        }
    }

    public void onResume() {
        super.onResume();
        this.f65313n = false;
        ShortTvDetailListFragment shortTvDetailListFragment = this.f65311l;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.h1();
        }
    }
}
