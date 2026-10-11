package com.transsion.ad.bidding.splash;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.hisavana.mediation.ad.TSplashView;
import com.transsion.ad.bidding.base.v;
import ji.i;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/transsion/ad/bidding/splash/BiddingHisavanaSplashActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onStop", "onDestroy", "R", "T", "finish", "Lji/i;", "a", "Lji/i;", "binding", "Lcom/transsion/ad/bidding/splash/a;", "b", "Lcom/transsion/ad/bidding/splash/a;", "splashProvider", "", "c", "Z", "isTimeReached", "d", "isForeground", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomSplashScreen"})
/* compiled from: source */
public final class BiddingHisavanaSplashActivity extends AppCompatActivity {

    /* renamed from: a  reason: collision with root package name */
    private i f51386a;

    /* renamed from: b  reason: collision with root package name */
    private a f51387b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f51388c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f51389d;

    public final void R() {
        finish();
    }

    public final void T() {
        if (this.f51389d) {
            finish();
        } else {
            this.f51388c = true;
        }
    }

    public void finish() {
        v.f51251a.c();
        super.finish();
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        ConstraintLayout constraintLayout;
        super.onCreate(bundle);
        i c11 = i.c(getLayoutInflater());
        this.f51386a = c11;
        TSplashView tSplashView = null;
        if (c11 != null) {
            constraintLayout = c11.getRoot();
        } else {
            constraintLayout = null;
        }
        setContentView((View) constraintLayout);
        ImmersionBar with = ImmersionBar.with((Activity) this);
        with.transparentBar();
        with.hideBar(BarHide.FLAG_SHOW_BAR);
        with.init();
        a a11 = a.f51390n.a(getIntent().getStringExtra("key_scene_id"));
        this.f51387b = a11;
        if (a11 != null) {
            i iVar = this.f51386a;
            if (iVar != null) {
                tSplashView = iVar.f62142b;
            }
            a.A(a11, this, tSplashView, (View) null, 4, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        a aVar = this.f51387b;
        if (aVar != null) {
            aVar.onClosed(103);
        }
        super.onDestroy();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.f51389d = true;
        if (this.f51388c) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        this.f51389d = false;
    }
}
