/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.splash;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.hisavana.mediation.ad.TSplashView;
import com.transsion.ad.bidding.base.v;
import com.transsion.ad.bidding.splash.a;
import com.transsion.ad.bidding.splash.a$a;
import ji.i;

public final class BiddingHisavanaSplashActivity
extends AppCompatActivity {
    private i a;
    private a b;
    private boolean c;
    private boolean d;

    public final void R() {
        this.finish();
    }

    public final void T() {
        boolean bl = this.d;
        if (bl) {
            this.finish();
        } else {
            this.c = bl = true;
        }
    }

    public void finish() {
        v.a.c();
        super.finish();
    }

    protected void onCreate(Bundle object) {
        a a9;
        super.onCreate((Bundle)object);
        this.a = object = i.c(this.getLayoutInflater());
        TSplashView tSplashView = null;
        object = object != null ? ((i)object).b() : null;
        this.setContentView((View)object);
        object = ImmersionBar.with(this);
        ((ImmersionBar)object).transparentBar();
        Object object2 = BarHide.FLAG_SHOW_BAR;
        ((ImmersionBar)object).hideBar((BarHide)((Object)object2));
        ((ImmersionBar)object).init();
        object = this.getIntent().getStringExtra("key_scene_id");
        object2 = com.transsion.ad.bidding.splash.a.n;
        this.b = a9 = ((a$a)object2).a((String)object);
        if (a9 != null) {
            object = this.a;
            if (object != null) {
                tSplashView = ((i)object).b;
            }
            int n8 = 4;
            com.transsion.ad.bidding.splash.a.A(a9, this, tSplashView, null, n8, null);
        }
    }

    protected void onDestroy() {
        a a9 = this.b;
        if (a9 != null) {
            int n8 = 103;
            a9.onClosed(n8);
        }
        super.onDestroy();
    }

    protected void onResume() {
        super.onResume();
        this.d = true;
        boolean bl = this.c;
        if (bl) {
            this.finish();
        }
    }

    protected void onStop() {
        super.onStop();
        this.d = false;
    }
}

