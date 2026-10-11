/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.w;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager$Companion;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.bidding.video.BiddingVideoManager$Companion;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv_pugc.base.activity.BaseActivity;
import com.transsion.shorttv_pugc.ui.activity.ShortTvListActivity$a;
import com.transsion.shorttv_pugc.ui.fragment.ShortTvDetailListFragment;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import zs.b;

public final class ShortTvListActivity
extends BaseActivity {
    public static final ShortTvListActivity$a p;
    public int f = -1;
    public long g;
    public boolean h;
    public boolean i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;
    private ShortTvDetailListFragment o;

    static {
        ShortTvListActivity$a shortTvListActivity$a;
        p = shortTvListActivity$a = new ShortTvListActivity$a(null);
    }

    private final void W() {
        BiddingInterstitialManager$Companion biddingInterstitialManager$Companion = BiddingInterstitialManager.w;
        int n8 = 2;
        BiddingInterstitialManager$Companion.b(biddingInterstitialManager$Companion, "ShortTvInterstitialScene", null, n8, null);
        BiddingVideoManager$Companion.b(BiddingVideoManager.w, "ShortTvVideoScene", null, n8, null);
    }

    private final void X() {
        Object object = this.getSupportFragmentManager();
        String string2 = "ShortTvDetailListFragment";
        int n8 = (object = ((FragmentManager)object).k0(string2)) instanceof ShortTvDetailListFragment;
        object = n8 != 0 ? (ShortTvDetailListFragment)object : null;
        this.o = object;
        if (object == null) {
            object = new ShortTvDetailListFragment();
            Bundle bundle = this.getIntent().getExtras();
            ((Fragment)object).setArguments(bundle);
            this.o = object;
            object = this.getSupportFragmentManager().p();
            n8 = R$id.flContent;
            ShortTvDetailListFragment shortTvDetailListFragment = this.o;
            Intrinsics.e(shortTvDetailListFragment);
            ((w)object).t(n8, shortTvDetailListFragment, string2);
            ((w)object).l();
        }
    }

    public l V() {
        l l8 = ms.l.c(this.getLayoutInflater());
        Intrinsics.g(l8, "inflate(...)");
        return l8;
    }

    public boolean isMonitorNetworkState() {
        return false;
    }

    public boolean isStatusDark() {
        return false;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = zs.b.a;
        int n8 = 1;
        ((b)object).f(n8, this);
        this.W();
        TheRouter.l(this);
        this.X();
        object = this.T();
        if (object != null) {
            object.d();
        }
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.h(intent, "intent");
        super.onNewIntent(intent);
    }

    protected void onPause() {
        ShortTvDetailListFragment shortTvDetailListFragment;
        super.onPause();
        boolean bl = this.isFinishing();
        if (bl && (shortTvDetailListFragment = this.o) != null) {
            shortTvDetailListFragment.L0();
        }
    }
}

