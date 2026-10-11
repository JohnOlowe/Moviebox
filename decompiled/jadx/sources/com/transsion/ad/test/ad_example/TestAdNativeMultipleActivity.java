package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import java.util.List;
import ji.r;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oi.b;

@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdNativeMultipleActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "", "getLogTag", "()Ljava/lang/String;", "Lji/r;", "a", "Lji/r;", "binding", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "b", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "nativeManager", "com/transsion/ad/test/ad_example/TestAdNativeMultipleActivity$a", "c", "Lcom/transsion/ad/test/ad_example/TestAdNativeMultipleActivity$a;", "nativeListener", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdNativeMultipleActivity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public r f51668a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public BiddingNativeManager f51669b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final a f51670c = new a(this);

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TestAdNativeMultipleActivity f51671d;

        a(TestAdNativeMultipleActivity testAdNativeMultipleActivity) {
            this.f51671d = testAdNativeMultipleActivity;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            String str;
            super.i(tAdErrorCode);
            TestAdNativeMultipleActivity testAdNativeMultipleActivity = this.f51671d;
            if (tAdErrorCode != null) {
                str = tAdErrorCode.getErrorMessage();
            } else {
                str = null;
            }
            b.a.c(testAdNativeMultipleActivity, 6, "onBiddingError() --> p0 = " + str, (String) null, false, 12, (Object) null);
        }

        public void k(List list) {
            super.k(list);
            if (list != null) {
                TestAdNativeMultipleActivity testAdNativeMultipleActivity = this.f51671d;
                int i11 = 0;
                for (Object next : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.u();
                    }
                    BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = (BiddingIntermediateMaterialBean) next;
                    BiddingNativeManager biddingNativeManager = null;
                    if (i11 == 0) {
                        r T = testAdNativeMultipleActivity.f51668a;
                        if (T == null) {
                            Intrinsics.z("binding");
                            T = null;
                        }
                        NativeWrapperAdView nativeWrapperAdView = T.f62194c;
                        BiddingNativeManager V = testAdNativeMultipleActivity.f51669b;
                        if (V == null) {
                            Intrinsics.z("nativeManager");
                        } else {
                            biddingNativeManager = V;
                        }
                        nativeWrapperAdView.bindNativeView(biddingNativeManager, new c0(testAdNativeMultipleActivity), biddingIntermediateMaterialBean);
                    } else if (i11 == 1) {
                        r T2 = testAdNativeMultipleActivity.f51668a;
                        if (T2 == null) {
                            Intrinsics.z("binding");
                            T2 = null;
                        }
                        NativeWrapperAdView nativeWrapperAdView2 = T2.f62195d;
                        BiddingNativeManager V2 = testAdNativeMultipleActivity.f51669b;
                        if (V2 == null) {
                            Intrinsics.z("nativeManager");
                        } else {
                            biddingNativeManager = V2;
                        }
                        nativeWrapperAdView2.bindNativeView(biddingNativeManager, new c0(testAdNativeMultipleActivity), biddingIntermediateMaterialBean);
                    } else if (i11 == 2) {
                        r T3 = testAdNativeMultipleActivity.f51668a;
                        if (T3 == null) {
                            Intrinsics.z("binding");
                            T3 = null;
                        }
                        NativeWrapperAdView nativeWrapperAdView3 = T3.f62196e;
                        BiddingNativeManager V3 = testAdNativeMultipleActivity.f51669b;
                        if (V3 == null) {
                            Intrinsics.z("nativeManager");
                        } else {
                            biddingNativeManager = V3;
                        }
                        nativeWrapperAdView3.bindNativeView(biddingNativeManager, new c0(testAdNativeMultipleActivity), biddingIntermediateMaterialBean);
                    }
                    i11 = i12;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void W(TestAdNativeMultipleActivity testAdNativeMultipleActivity, View view) {
        t1 unused = k.d(v.a(testAdNativeMultipleActivity), (CoroutineContext) null, (CoroutineStart) null, new TestAdNativeMultipleActivity$onCreate$1$1(testAdNativeMultipleActivity, (Continuation<? super TestAdNativeMultipleActivity$onCreate$1$1>) null), 3, (Object) null);
    }

    public String getLogTag() {
        return "ad_n";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        r c11 = r.c(getLayoutInflater());
        this.f51668a = c11;
        r rVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        this.f51669b = new BiddingNativeManager();
        r rVar2 = this.f51668a;
        if (rVar2 == null) {
            Intrinsics.z("binding");
        } else {
            rVar = rVar2;
        }
        rVar.f62193b.setOnClickListener(new a0(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        BiddingNativeManager biddingNativeManager = this.f51669b;
        if (biddingNativeManager == null) {
            Intrinsics.z("nativeManager");
            biddingNativeManager = null;
        }
        biddingNativeManager.V();
    }
}
