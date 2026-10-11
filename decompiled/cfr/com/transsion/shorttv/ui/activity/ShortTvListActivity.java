/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.v;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.bidding.video.BiddingVideoManager$Companion;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdManager;
import com.transsion.shorttv.base.activity.BaseActivity;
import com.transsion.shorttv.ui.activity.ShortTvListActivity$a;
import com.transsion.shorttv.ui.activity.ShortTvListActivity$preloadAd$1;
import com.transsion.shorttv.ui.activity.ShortTvListActivity$special$$inlined$viewModels$default$1;
import com.transsion.shorttv.ui.activity.ShortTvListActivity$special$$inlined$viewModels$default$2;
import com.transsion.shorttv.ui.activity.ShortTvListActivity$special$$inlined$viewModels$default$3;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.y0;
import ms.l;
import vr.b;

public final class ShortTvListActivity
extends BaseActivity {
    public static final ShortTvListActivity$a o;
    public int g = -1;
    public long h;
    public boolean i;
    public String j;
    public String k;
    private ShortTvDetailListFragment l;
    private final Lazy m;
    private boolean n;

    static {
        ShortTvListActivity$a shortTvListActivity$a;
        o = shortTvListActivity$a = new ShortTvListActivity$a(null);
    }

    public ShortTvListActivity() {
        ShortTvListActivity$special$$inlined$viewModels$default$1 shortTvListActivity$special$$inlined$viewModels$default$1 = new ShortTvListActivity$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(ShortTvViewModel.class);
        ShortTvListActivity$special$$inlined$viewModels$default$2 shortTvListActivity$special$$inlined$viewModels$default$2 = new ShortTvListActivity$special$$inlined$viewModels$default$2(this);
        ShortTvListActivity$special$$inlined$viewModels$default$3 shortTvListActivity$special$$inlined$viewModels$default$3 = new ShortTvListActivity$special$$inlined$viewModels$default$3(null, this);
        ViewModelLazy viewModelLazy = new ViewModelLazy(kClass, shortTvListActivity$special$$inlined$viewModels$default$2, shortTvListActivity$special$$inlined$viewModels$default$1, shortTvListActivity$special$$inlined$viewModels$default$3);
        this.m = viewModelLazy;
    }

    private final ShortTvViewModel Z() {
        return (ShortTvViewModel)this.m.getValue();
    }

    private final void c0() {
        BiddingVideoManager$Companion biddingVideoManager$Companion = BiddingVideoManager.w;
        int n8 = 2;
        BiddingVideoManager$Companion.b(biddingVideoManager$Companion, "ShortTvPlayerUnlockPlayScene", null, n8, null);
        BiddingVideoManager$Companion.b(biddingVideoManager$Companion, "ShortTvPlayerUnlockDownloadScene", null, n8, null);
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        i0 i02 = y0.b();
        ShortTvListActivity$preloadAd$1 shortTvListActivity$preloadAd$1 = new ShortTvListActivity$preloadAd$1("ShortTvPlayerOverlayScene", null);
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, i02, null, shortTvListActivity$preloadAd$1, 2, null);
    }

    private final void d0(boolean bl) {
        int n8;
        Object object = this.getSupportFragmentManager();
        String string2 = "ShortTvDetailListFragment";
        object = ((FragmentManager)object).k0(string2);
        boolean bl2 = object instanceof ShortTvDetailListFragment;
        Bundle bundle = null;
        if (bl2) {
            object = (ShortTvDetailListFragment)object;
        } else {
            n8 = 0;
            object = null;
        }
        this.l = object;
        if (bl || object == null) {
            Object object2 = new ShortTvDetailListFragment();
            object = this.getIntent().getExtras();
            if (object != null) {
                bundle = new Bundle((Bundle)object);
            }
            ((Fragment)object2).setArguments(bundle);
            this.l = object2;
            object2 = this.getSupportFragmentManager().p();
            n8 = R$id.flContent;
            ShortTvDetailListFragment shortTvDetailListFragment = this.l;
            Intrinsics.e(shortTvDetailListFragment);
            ((w)object2).t(n8, shortTvDetailListFragment, string2);
            ((w)object2).l();
        }
    }

    static /* synthetic */ void e0(ShortTvListActivity shortTvListActivity, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        shortTvListActivity.d0(bl);
    }

    public l a0() {
        l l8 = ms.l.c(this.getLayoutInflater());
        Intrinsics.g(l8, "inflate(...)");
        return l8;
    }

    public final boolean b0() {
        return this.n;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public boolean isStatusDark() {
        return false;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = vr.b.a;
        int n8 = 1;
        ((b)object).i(n8, this);
        object = ShortTvPlayerOverlayAdManager.a;
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        ((ShortTvPlayerOverlayAdManager)object).d(lifecycleCoroutineScope);
        this.c0();
        TheRouter.l(this);
        lifecycleCoroutineScope = null;
        ShortTvListActivity.e0(this, false, n8, null);
        object = this.T();
        if (object != null) {
            object.d();
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        ShortTvPlayerOverlayAdManager.a.b();
    }

    protected void onNewIntent(Intent object) {
        Intrinsics.h(object, "intent");
        super.onNewIntent((Intent)object);
        String string2 = "ep";
        int n8 = ((Intent)object).getIntExtra(string2, -1);
        String string3 = ((Intent)object).getStringExtra("id");
        String string4 = this.j;
        boolean bl = Intrinsics.c(string4, string3);
        this.setIntent((Intent)object);
        TheRouter.l(this);
        if (bl) {
            if (n8 >= 0 && (object = this.l) != null) {
                ((ShortTvDetailListFragment)object).k1(n8);
            }
        } else {
            object = this.l;
            if (object != null) {
                ((ShortTvDetailListFragment)object).i1();
            }
            object = this.Z();
            ((ShortTvViewModel)object).Y0();
            boolean bl2 = true;
            this.d0(bl2);
        }
    }

    public void onPause() {
        boolean bl;
        super.onPause();
        this.n = bl = true;
        ShortTvDetailListFragment shortTvDetailListFragment = this.l;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.g1();
        }
        if ((bl = this.isFinishing()) && (shortTvDetailListFragment = this.l) != null) {
            shortTvDetailListFragment.i1();
        }
    }

    public void onResume() {
        super.onResume();
        this.n = false;
        ShortTvDetailListFragment shortTvDetailListFragment = this.l;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.h1();
        }
    }
}

