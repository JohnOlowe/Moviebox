/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager$Companion;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdH5Activity$a;
import com.transsion.ad.test.ad_example.TestAdH5Activity$checkStatus$1;
import com.transsion.ad.test.ad_example.TestAdH5Activity$onCreate$1$1;
import com.transsion.ad.test.ad_example.n;
import com.transsion.ad.test.ad_example.o;
import com.transsion.ad.test.ad_example.p;
import com.transsion.ad.test.ad_example.q;
import com.transsion.ad.test.ad_example.r;
import ji.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class TestAdH5Activity
extends TestBaseActivity {
    private BiddingInterstitialManager a;
    private l b;
    private final TestAdH5Activity$a c;
    private Handler d;

    public TestAdH5Activity() {
        TestAdH5Activity$a testAdH5Activity$a;
        this.c = testAdH5Activity$a = new TestAdH5Activity$a(this);
    }

    public static /* synthetic */ boolean R(TestAdH5Activity testAdH5Activity, Message message) {
        return TestAdH5Activity.d0(testAdH5Activity, message);
    }

    public static /* synthetic */ void T(View view) {
        TestAdH5Activity.e0(view);
    }

    public static /* synthetic */ void U(TestAdH5Activity testAdH5Activity, View view) {
        TestAdH5Activity.g0(testAdH5Activity, view);
    }

    public static /* synthetic */ void V(TestAdH5Activity testAdH5Activity, View view) {
        TestAdH5Activity.c0(testAdH5Activity, view);
    }

    public static /* synthetic */ void W(TestAdH5Activity testAdH5Activity, View view) {
        TestAdH5Activity.f0(testAdH5Activity, view);
    }

    public static final /* synthetic */ l X(TestAdH5Activity testAdH5Activity) {
        return testAdH5Activity.b;
    }

    public static final /* synthetic */ BiddingInterstitialManager Y(TestAdH5Activity testAdH5Activity) {
        return testAdH5Activity.a;
    }

    public static final /* synthetic */ TestAdH5Activity$a Z(TestAdH5Activity testAdH5Activity) {
        return testAdH5Activity.c;
    }

    private static final void c0(TestAdH5Activity testAdH5Activity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(testAdH5Activity);
        TestAdH5Activity$onCreate$1$1 testAdH5Activity$onCreate$1$1 = new TestAdH5Activity$onCreate$1$1(testAdH5Activity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdH5Activity$onCreate$1$1, 3, null);
    }

    private static final boolean d0(TestAdH5Activity object, Message message) {
        String string2 = "it";
        Intrinsics.h(message, string2);
        ((TestAdH5Activity)object).a0();
        object = ((TestAdH5Activity)object).d;
        if (object != null) {
            message = null;
            long l8 = 1000L;
            ((Handler)object).sendEmptyMessageDelayed(0, l8);
        }
        return true;
    }

    private static final void e0(View view) {
    }

    private static final void f0(TestAdH5Activity object, View object2) {
        boolean bl;
        object2 = ((TestAdH5Activity)object).b;
        Object object3 = null;
        String string2 = "binding";
        if (object2 == null) {
            Intrinsics.z(string2);
            object2 = null;
        }
        object2 = ((l)object2).i;
        String string3 = "webview";
        Intrinsics.g(object2, string3);
        ((TestAdH5Activity)object).b0((WebView)object2);
        object2 = ((TestAdH5Activity)object).b;
        if (object2 == null) {
            Intrinsics.z(string2);
            object2 = null;
        }
        if (bl = TextUtils.isEmpty((CharSequence)(object2 = ((l)object2).h.getText().toString()))) {
            object2 = "https://www.baidu.com";
        }
        if ((object = ((TestAdH5Activity)object).b) == null) {
            Intrinsics.z(string2);
        } else {
            object3 = object;
        }
        ((l)object3).i.loadUrl((String)object2);
    }

    private static final void g0(TestAdH5Activity object, View object2) {
        boolean bl;
        object2 = ((TestAdH5Activity)object).b;
        Object object3 = null;
        String string2 = "binding";
        if (object2 == null) {
            Intrinsics.z(string2);
            object2 = null;
        }
        object2 = ((l)object2).f;
        String string3 = "sysWebview";
        Intrinsics.g(object2, string3);
        ((TestAdH5Activity)object).b0((WebView)object2);
        object2 = ((TestAdH5Activity)object).b;
        if (object2 == null) {
            Intrinsics.z(string2);
            object2 = null;
        }
        if (bl = TextUtils.isEmpty((CharSequence)(object2 = ((l)object2).h.getText().toString()))) {
            object2 = "https://www.baidu.com";
        }
        if ((object = ((TestAdH5Activity)object).b) == null) {
            Intrinsics.z(string2);
        } else {
            object3 = object;
        }
        ((l)object3).f.loadUrl((String)object2);
    }

    public final void a0() {
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        TestAdH5Activity$checkStatus$1 testAdH5Activity$checkStatus$1 = new TestAdH5Activity$checkStatus$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, testAdH5Activity$checkStatus$1, 3, null);
    }

    public final void b0(WebView object) {
        Intrinsics.h(object, "webview");
        object = ((WebView)object).getSettings();
        boolean bl = true;
        ((WebSettings)object).setJavaScriptEnabled(bl);
        ((WebSettings)object).setDomStorageEnabled(bl);
        ((WebSettings)object).setLoadsImagesAutomatically(bl);
        ((WebSettings)object).setBlockNetworkImage(false);
        ((WebSettings)object).setMixedContentMode(0);
        ((WebSettings)object).setCacheMode(-1);
        ((WebSettings)object).setMediaPlaybackRequiresUserGesture(false);
        ((WebSettings)object).setUseWideViewPort(bl);
        ((WebSettings)object).setLoadWithOverviewMode(bl);
    }

    public String getLogTag() {
        return "ad_s";
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        this.b = object = l.c(this.getLayoutInflater());
        Object object2 = "binding";
        Object object3 = null;
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((l)object).b();
        this.setContentView((View)object);
        this.a = object = new BiddingInterstitialManager();
        object = this.b;
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((l)object).d;
        Object object4 = new n(this);
        ((View)object).setOnClickListener((View.OnClickListener)object4);
        object4 = new o(this);
        this.d = object = new Handler((Handler.Callback)object4);
        object = BiddingInterstitialManager.w;
        object4 = "MBInterstitialTestId";
        int n8 = 2;
        BiddingInterstitialManager$Companion.b((BiddingInterstitialManager$Companion)object, (String)object4, null, n8, null);
        object = this.d;
        if (object != null) {
            object4 = null;
            long l8 = 1000L;
            ((Handler)object).sendEmptyMessageDelayed(0, l8);
        }
        if ((object = this.b) == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((l)object).c;
        object4 = new p();
        ((View)object).setOnClickListener((View.OnClickListener)object4);
        object = this.b;
        if (object == null) {
            Intrinsics.z((String)object2);
            object = null;
        }
        object = ((l)object).b;
        object4 = new q(this);
        ((View)object).setOnClickListener((View.OnClickListener)object4);
        object = this.b;
        if (object == null) {
            Intrinsics.z((String)object2);
        } else {
            object3 = object;
        }
        object = ((l)object3).e;
        object2 = new r(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    protected void onDestroy() {
        super.onDestroy();
        l l8 = this.b;
        l l9 = null;
        String string2 = "binding";
        if (l8 == null) {
            Intrinsics.z(string2);
            l8 = null;
        }
        l8.i.destroy();
        l8 = this.b;
        if (l8 == null) {
            Intrinsics.z(string2);
        } else {
            l9 = l8;
        }
        l9.f.destroy();
    }
}

