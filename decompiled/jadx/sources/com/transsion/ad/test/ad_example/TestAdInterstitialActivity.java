package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.test.TestBaseActivity;
import ji.n;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdInterstitialActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lji/n;", "a", "Lji/n;", "binding", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "b", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "interstitialManager", "com/transsion/ad/test/ad_example/TestAdInterstitialActivity$a", "c", "Lcom/transsion/ad/test/ad_example/TestAdInterstitialActivity$a;", "interstitialListener", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdInterstitialActivity extends TestBaseActivity {

    /* renamed from: a  reason: collision with root package name */
    private n f51653a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public BiddingInterstitialManager f51654b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final a f51655c = new a(this);

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TestAdInterstitialActivity f51656d;

        a(TestAdInterstitialActivity testAdInterstitialActivity) {
            this.f51656d = testAdInterstitialActivity;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            super.i(tAdErrorCode);
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            BiddingInterstitialManager U = this.f51656d.f51654b;
            if (U == null) {
                Intrinsics.z("interstitialManager");
                U = null;
            }
            AbsAdBidding.R0(U, this.f51656d, biddingIntermediateMaterialBean, false, 4, (Object) null);
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
        }
    }

    /* access modifiers changed from: private */
    public static final void V(TestAdInterstitialActivity testAdInterstitialActivity, View view) {
        t1 unused = k.d(v.a(testAdInterstitialActivity), (CoroutineContext) null, (CoroutineStart) null, new TestAdInterstitialActivity$onCreate$1$1(testAdInterstitialActivity, (Continuation<? super TestAdInterstitialActivity$onCreate$1$1>) null), 3, (Object) null);
    }

    public String getLogTag() {
        return "ad_int";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n c11 = n.c(getLayoutInflater());
        this.f51653a = c11;
        n nVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        this.f51654b = new BiddingInterstitialManager();
        n nVar2 = this.f51653a;
        if (nVar2 == null) {
            Intrinsics.z("binding");
        } else {
            nVar = nVar2;
        }
        nVar.f62171b.setOnClickListener(new w(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        BiddingInterstitialManager biddingInterstitialManager = this.f51654b;
        if (biddingInterstitialManager == null) {
            Intrinsics.z("interstitialManager");
            biddingInterstitialManager = null;
        }
        biddingInterstitialManager.V();
    }
}
