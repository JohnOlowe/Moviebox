/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_example;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.transsion.ad.bidding.splash.b;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_example.TestAdH5V1Activity$a;
import com.transsion.ad.test.ad_example.TestAdH5V1Activity$onCreate$1$1;
import com.transsion.ad.test.ad_example.TestAdH5V1Activity$onCreate$2$1;
import com.transsion.ad.test.ad_example.s;
import com.transsion.ad.test.ad_example.t;
import com.transsion.ad.test.ad_example.u;
import com.transsion.ad.test.ad_example.v;
import ji.l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class TestAdH5V1Activity
extends TestBaseActivity {
    private b a;
    private l b;
    private final TestAdH5V1Activity$a c;

    public TestAdH5V1Activity() {
        TestAdH5V1Activity$a testAdH5V1Activity$a;
        this.c = testAdH5V1Activity$a = new TestAdH5V1Activity$a(this);
    }

    public static /* synthetic */ void R(TestAdH5V1Activity testAdH5V1Activity, View view) {
        TestAdH5V1Activity.b0(testAdH5V1Activity, view);
    }

    public static /* synthetic */ void T(TestAdH5V1Activity testAdH5V1Activity, View view) {
        TestAdH5V1Activity.c0(testAdH5V1Activity, view);
    }

    public static /* synthetic */ void U(TestAdH5V1Activity testAdH5V1Activity, View view) {
        TestAdH5V1Activity.a0(testAdH5V1Activity, view);
    }

    public static /* synthetic */ void V(TestAdH5V1Activity testAdH5V1Activity, View view) {
        TestAdH5V1Activity.Z(testAdH5V1Activity, view);
    }

    public static final /* synthetic */ TestAdH5V1Activity$a W(TestAdH5V1Activity testAdH5V1Activity) {
        return testAdH5V1Activity.c;
    }

    public static final /* synthetic */ b X(TestAdH5V1Activity testAdH5V1Activity) {
        return testAdH5V1Activity.a;
    }

    private static final void Z(TestAdH5V1Activity testAdH5V1Activity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(testAdH5V1Activity);
        TestAdH5V1Activity$onCreate$1$1 testAdH5V1Activity$onCreate$1$1 = new TestAdH5V1Activity$onCreate$1$1(testAdH5V1Activity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdH5V1Activity$onCreate$1$1, 3, null);
    }

    private static final void a0(TestAdH5V1Activity testAdH5V1Activity, View view) {
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(testAdH5V1Activity);
        TestAdH5V1Activity$onCreate$2$1 testAdH5V1Activity$onCreate$2$1 = new TestAdH5V1Activity$onCreate$2$1(testAdH5V1Activity, null);
        i.d(lifecycleCoroutineScope, null, null, testAdH5V1Activity$onCreate$2$1, 3, null);
    }

    private static final void b0(TestAdH5V1Activity object, View object2) {
        boolean bl;
        object2 = ((TestAdH5V1Activity)object).b;
        Object object3 = null;
        String string2 = "binding";
        if (object2 == null) {
            Intrinsics.z(string2);
            object2 = null;
        }
        object2 = ((l)object2).i;
        String string3 = "webview";
        Intrinsics.g(object2, string3);
        ((TestAdH5V1Activity)object).Y((WebView)object2);
        object2 = ((TestAdH5V1Activity)object).b;
        if (object2 == null) {
            Intrinsics.z(string2);
            object2 = null;
        }
        if (bl = TextUtils.isEmpty((CharSequence)(object2 = ((l)object2).h.getText().toString()))) {
            object2 = "https://www.baidu.com";
        }
        if ((object = ((TestAdH5V1Activity)object).b) == null) {
            Intrinsics.z(string2);
        } else {
            object3 = object;
        }
        ((l)object3).i.loadUrl((String)object2);
    }

    private static final void c0(TestAdH5V1Activity object, View object2) {
        boolean bl;
        object2 = ((TestAdH5V1Activity)object).b;
        Object object3 = null;
        String string2 = "binding";
        if (object2 == null) {
            Intrinsics.z(string2);
            object2 = null;
        }
        object2 = ((l)object2).f;
        String string3 = "sysWebview";
        Intrinsics.g(object2, string3);
        ((TestAdH5V1Activity)object).Y((WebView)object2);
        object2 = ((TestAdH5V1Activity)object).b;
        if (object2 == null) {
            Intrinsics.z(string2);
            object2 = null;
        }
        if (bl = TextUtils.isEmpty((CharSequence)(object2 = ((l)object2).h.getText().toString()))) {
            object2 = "https://www.baidu.com";
        }
        if ((object = ((TestAdH5V1Activity)object).b) == null) {
            Intrinsics.z(string2);
        } else {
            object3 = object;
        }
        ((l)object3).f.loadUrl((String)object2);
    }

    public final void Y(WebView object) {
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
        Object object2 = null;
        String string2 = "binding";
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((l)object).b();
        this.setContentView((View)object);
        this.a = object = new b();
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((l)object).d;
        View.OnClickListener onClickListener = new s(this);
        ((View)object).setOnClickListener(onClickListener);
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((l)object).c;
        onClickListener = new t(this);
        ((View)object).setOnClickListener(onClickListener);
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
            object = null;
        }
        object = ((l)object).b;
        onClickListener = new u(this);
        ((View)object).setOnClickListener(onClickListener);
        object = this.b;
        if (object == null) {
            Intrinsics.z(string2);
        } else {
            object2 = object;
        }
        object = ((l)object2).e;
        object2 = new v(this);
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

