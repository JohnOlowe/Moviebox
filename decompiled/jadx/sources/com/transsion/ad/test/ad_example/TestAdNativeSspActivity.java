package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingSspNativeManager;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import java.util.List;
import ji.u;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oi.b;

@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdNativeSspActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lji/u;", "a", "Lji/u;", "binding", "Lcom/transsion/ad/bidding/nativead/BiddingSspNativeManager;", "b", "Lcom/transsion/ad/bidding/nativead/BiddingSspNativeManager;", "nativeManager", "com/transsion/ad/test/ad_example/TestAdNativeSspActivity$a", "c", "Lcom/transsion/ad/test/ad_example/TestAdNativeSspActivity$a;", "nativeListener", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdNativeSspActivity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public u f51672a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public BiddingSspNativeManager f51673b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final a f51674c = new a(this);

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TestAdNativeSspActivity f51675d;

        a(TestAdNativeSspActivity testAdNativeSspActivity) {
            this.f51675d = testAdNativeSspActivity;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            String str;
            super.i(tAdErrorCode);
            TestAdNativeSspActivity testAdNativeSspActivity = this.f51675d;
            if (tAdErrorCode != null) {
                str = tAdErrorCode.getErrorMessage();
            } else {
                str = null;
            }
            b.a.c(testAdNativeSspActivity, 6, "onBiddingError() --> p0 = " + str, (String) null, false, 12, (Object) null);
        }

        public void k(List list) {
            Integer num;
            BiddingSspNativeManager biddingSspNativeManager;
            BiddingSspNativeManager biddingSspNativeManager2;
            BiddingSspNativeManager biddingSspNativeManager3;
            super.k(list);
            TestAdNativeSspActivity testAdNativeSspActivity = this.f51675d;
            if (list != null) {
                num = Integer.valueOf(list.size());
            } else {
                num = null;
            }
            b.a.c(testAdNativeSspActivity, 0, "获取到广告 " + num + " 条广告数据，开始渲染广告视图...", (String) null, false, 13, (Object) null);
            if (list != null) {
                TestAdNativeSspActivity testAdNativeSspActivity2 = this.f51675d;
                int i11 = 0;
                for (Object next : list) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.u();
                    }
                    BiddingIntermediateMaterialBean biddingIntermediateMaterialBean = (BiddingIntermediateMaterialBean) next;
                    if (i11 == 0) {
                        u T = testAdNativeSspActivity2.f51672a;
                        if (T == null) {
                            Intrinsics.z("binding");
                            T = null;
                        }
                        NativeWrapperAdView nativeWrapperAdView = T.f62204c;
                        BiddingSspNativeManager V = testAdNativeSspActivity2.f51673b;
                        if (V == null) {
                            Intrinsics.z("nativeManager");
                            biddingSspNativeManager = null;
                        } else {
                            biddingSspNativeManager = V;
                        }
                        NativeWrapperAdView.bindSspNativeView$default(nativeWrapperAdView, biddingSspNativeManager, (r) null, new g0(testAdNativeSspActivity2), biddingIntermediateMaterialBean, 2, (Object) null);
                    } else if (i11 == 1) {
                        u T2 = testAdNativeSspActivity2.f51672a;
                        if (T2 == null) {
                            Intrinsics.z("binding");
                            T2 = null;
                        }
                        NativeWrapperAdView nativeWrapperAdView2 = T2.f62205d;
                        BiddingSspNativeManager V2 = testAdNativeSspActivity2.f51673b;
                        if (V2 == null) {
                            Intrinsics.z("nativeManager");
                            biddingSspNativeManager2 = null;
                        } else {
                            biddingSspNativeManager2 = V2;
                        }
                        NativeWrapperAdView.bindSspNativeView$default(nativeWrapperAdView2, biddingSspNativeManager2, (r) null, new g0(testAdNativeSspActivity2), biddingIntermediateMaterialBean, 2, (Object) null);
                    } else if (i11 == 2) {
                        u T3 = testAdNativeSspActivity2.f51672a;
                        if (T3 == null) {
                            Intrinsics.z("binding");
                            T3 = null;
                        }
                        NativeWrapperAdView nativeWrapperAdView3 = T3.f62206e;
                        BiddingSspNativeManager V3 = testAdNativeSspActivity2.f51673b;
                        if (V3 == null) {
                            Intrinsics.z("nativeManager");
                            biddingSspNativeManager3 = null;
                        } else {
                            biddingSspNativeManager3 = V3;
                        }
                        NativeWrapperAdView.bindSspNativeView$default(nativeWrapperAdView3, biddingSspNativeManager3, (r) null, new g0(testAdNativeSspActivity2), biddingIntermediateMaterialBean, 2, (Object) null);
                    }
                    i11 = i12;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void W(TestAdNativeSspActivity testAdNativeSspActivity, View view) {
        t1 unused = k.d(v.a(testAdNativeSspActivity), (CoroutineContext) null, (CoroutineStart) null, new TestAdNativeSspActivity$onCreate$1$1(testAdNativeSspActivity, (Continuation<? super TestAdNativeSspActivity$onCreate$1$1>) null), 3, (Object) null);
    }

    public String getLogTag() {
        return "ad_n";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        u c11 = u.c(getLayoutInflater());
        this.f51672a = c11;
        u uVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        this.f51673b = new BiddingSspNativeManager();
        u uVar2 = this.f51672a;
        if (uVar2 == null) {
            Intrinsics.z("binding");
        } else {
            uVar = uVar2;
        }
        uVar.f62203b.setOnClickListener(new b0(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        BiddingSspNativeManager biddingSspNativeManager = this.f51673b;
        if (biddingSspNativeManager == null) {
            Intrinsics.z("nativeManager");
            biddingSspNativeManager = null;
        }
        biddingSspNativeManager.V();
    }
}
