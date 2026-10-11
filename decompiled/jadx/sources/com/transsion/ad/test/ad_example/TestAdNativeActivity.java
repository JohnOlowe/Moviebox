package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.test.TestBaseActivity;
import ji.s;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdNativeActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "", "onDestroy", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "a", "Lcom/transsion/ad/bidding/nativead/BiddingNativeManager;", "nativeManager", "Lji/s;", "b", "Lji/s;", "binding", "com/transsion/ad/test/ad_example/TestAdNativeActivity$nativeListener$1", "c", "Lcom/transsion/ad/test/ad_example/TestAdNativeActivity$nativeListener$1;", "nativeListener", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TestAdNativeActivity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public BiddingNativeManager f51658a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public s f51659b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final TestAdNativeActivity$nativeListener$1 f51660c = new TestAdNativeActivity$nativeListener$1(this);

    /* access modifiers changed from: private */
    public static final void W(TestAdNativeActivity testAdNativeActivity, View view) {
        t1 unused = k.d(v.a(testAdNativeActivity), (CoroutineContext) null, (CoroutineStart) null, new TestAdNativeActivity$onCreate$1$1(testAdNativeActivity, (Continuation<? super TestAdNativeActivity$onCreate$1$1>) null), 3, (Object) null);
    }

    public String getLogTag() {
        return "ad_n";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        s c11 = s.c(getLayoutInflater());
        this.f51659b = c11;
        s sVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        this.f51658a = new BiddingNativeManager();
        s sVar2 = this.f51659b;
        if (sVar2 == null) {
            Intrinsics.z("binding");
        } else {
            sVar = sVar2;
        }
        sVar.f62198b.setOnClickListener(new x(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        BiddingNativeManager biddingNativeManager = this.f51658a;
        if (biddingNativeManager == null) {
            Intrinsics.z("nativeManager");
            biddingNativeManager = null;
        }
        biddingNativeManager.V();
    }
}
