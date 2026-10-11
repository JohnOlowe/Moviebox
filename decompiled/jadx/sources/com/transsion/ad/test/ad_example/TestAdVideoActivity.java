package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.ad.test.TestBaseActivity;
import ji.b0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oi.b;

@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdVideoActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "a", "Lcom/transsion/ad/bidding/video/BiddingVideoManager;", "videoManager", "Lji/b0;", "b", "Lji/b0;", "binding", "com/transsion/ad/test/ad_example/TestAdVideoActivity$a", "c", "Lcom/transsion/ad/test/ad_example/TestAdVideoActivity$a;", "videoListener", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdVideoActivity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public BiddingVideoManager f51680a;

    /* renamed from: b  reason: collision with root package name */
    private b0 f51681b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final a f51682c = new a(this);

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TestAdVideoActivity f51683d;

        a(TestAdVideoActivity testAdVideoActivity) {
            this.f51683d = testAdVideoActivity;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            String str;
            super.i(tAdErrorCode);
            TestAdVideoActivity testAdVideoActivity = this.f51683d;
            if (tAdErrorCode != null) {
                str = tAdErrorCode.getErrorMessage();
            } else {
                str = null;
            }
            b.a.c(testAdVideoActivity, 6, "onBiddingError() --> p0 = " + str, (String) null, false, 12, (Object) null);
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.j(biddingIntermediateMaterialBean);
            BiddingVideoManager U = this.f51683d.f51680a;
            if (U == null) {
                Intrinsics.z("videoManager");
                U = null;
            }
            AbsAdBidding.R0(U, this.f51683d, biddingIntermediateMaterialBean, false, 4, (Object) null);
        }

        public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.p(biddingIntermediateMaterialBean);
            b.a.c(this.f51683d, 6, "onBiddingWrapperAdShowError() --> 展示失败", (String) null, false, 12, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void V(TestAdVideoActivity testAdVideoActivity, View view) {
        t1 unused = k.d(v.a(testAdVideoActivity), (CoroutineContext) null, (CoroutineStart) null, new TestAdVideoActivity$onCreate$1$1(testAdVideoActivity, (Continuation<? super TestAdVideoActivity$onCreate$1$1>) null), 3, (Object) null);
    }

    public String getLogTag() {
        return "ad_v";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b0 c11 = b0.c(getLayoutInflater());
        this.f51681b = c11;
        b0 b0Var = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        this.f51680a = new BiddingVideoManager();
        b0 b0Var2 = this.f51681b;
        if (b0Var2 == null) {
            Intrinsics.z("binding");
        } else {
            b0Var = b0Var2;
        }
        b0Var.f62055b.setOnClickListener(new e0(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        BiddingVideoManager biddingVideoManager = this.f51680a;
        if (biddingVideoManager == null) {
            Intrinsics.z("videoManager");
            biddingVideoManager = null;
        }
        biddingVideoManager.V();
    }
}
