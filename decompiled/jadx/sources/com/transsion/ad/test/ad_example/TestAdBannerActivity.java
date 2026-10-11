package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.banner.a;
import com.transsion.ad.test.TestBaseActivity;
import ji.k;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdBannerActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lji/k;", "a", "Lji/k;", "binding", "Lcom/transsion/ad/bidding/banner/a;", "b", "Lcom/transsion/ad/bidding/banner/a;", "bannerManager", "com/transsion/ad/test/ad_example/TestAdBannerActivity$bannerListener$1", "c", "Lcom/transsion/ad/test/ad_example/TestAdBannerActivity$bannerListener$1;", "bannerListener", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdBannerActivity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public k f51634a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public a f51635b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final TestAdBannerActivity$bannerListener$1 f51636c = new TestAdBannerActivity$bannerListener$1(this);

    /* access modifiers changed from: private */
    public static final void X(TestAdBannerActivity testAdBannerActivity, View view) {
        t1 unused = k.d(v.a(testAdBannerActivity), (CoroutineContext) null, (CoroutineStart) null, new TestAdBannerActivity$onCreate$1$1(testAdBannerActivity, (Continuation<? super TestAdBannerActivity$onCreate$1$1>) null), 3, (Object) null);
    }

    public String getLogTag() {
        return "ad_b";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        k c11 = k.c(getLayoutInflater());
        this.f51634a = c11;
        k kVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        k kVar2 = this.f51634a;
        if (kVar2 == null) {
            Intrinsics.z("binding");
        } else {
            kVar = kVar2;
        }
        kVar.f62157b.setOnClickListener(new m(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        a aVar = this.f51635b;
        if (aVar != null) {
            aVar.V();
        }
    }
}
