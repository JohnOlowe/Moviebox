/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy.ui;

import android.app.Activity;
import android.content.Context;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.u;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.payment.lib.d;
import com.transsion.payment.lib.strategy.ui.PayWebActivity;
import com.transsion.payment.lib.strategy.ui.PayWebActivity$a;
import com.transsion.payment.lib.strategy.ui.PayWebFragment$a;
import com.transsion.payment.lib.strategy.ui.PayWebFragment$b;
import com.transsion.payment.lib.strategy.ui.PayWebFragment$c;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import gm.n;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nh.m;
import nh.n$a;
import sn.a;
import sn.b;
import sn.c;
import th.h;
import uy.e;

public final class PayWebFragment
extends BaseFragment
implements nh.n {
    public static final PayWebFragment$a l;
    private static final String m;
    private String a = "";
    private ViewGroup b;
    private WebView c;
    private String d;
    private boolean e;
    private boolean f;
    private final HashMap g;
    private boolean h;
    private boolean i;
    private WebChromeClient j;
    private WebViewClient k;

    static {
        PayWebFragment$a payWebFragment$a;
        l = payWebFragment$a = new PayWebFragment$a(null);
        m = "https://api.paynicorn.com/sp-gateway/redirect/mock";
    }

    public PayWebFragment() {
        Object object = new HashMap();
        this.g = object;
        this.j = object = new PayWebFragment$b(this);
        this.k = object = new PayWebFragment$c(this);
    }

    public static /* synthetic */ void a0(PayWebFragment payWebFragment, View view) {
        PayWebFragment.u0(payWebFragment, view);
    }

    public static /* synthetic */ void b0(PayWebFragment payWebFragment, View view) {
        PayWebFragment.t0(payWebFragment, view);
    }

    public static /* synthetic */ void c0(PayWebFragment payWebFragment, View view) {
        PayWebFragment.s0(payWebFragment, view);
    }

    public static final /* synthetic */ boolean d0(PayWebFragment payWebFragment, String string2, String string3) {
        return payWebFragment.p0(string2, string3);
    }

    public static final /* synthetic */ String e0(PayWebFragment payWebFragment) {
        return payWebFragment.getClassTag();
    }

    public static final /* synthetic */ WebView f0(PayWebFragment payWebFragment) {
        return payWebFragment.c;
    }

    public static final /* synthetic */ String g0(PayWebFragment payWebFragment) {
        return payWebFragment.a;
    }

    private final String getClassTag() {
        String string2 = PayWebFragment.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public static final /* synthetic */ HashMap h0(PayWebFragment payWebFragment) {
        return payWebFragment.g;
    }

    public static final /* synthetic */ ViewGroup i0(PayWebFragment payWebFragment) {
        return payWebFragment.b;
    }

    private final void initViewModel() {
        Object object;
        Object object2 = this.getArguments();
        if (object2 == null || (object2 = object2.getString((String)(object = PayWebActivity.d.a()))) == null) {
            object2 = "";
        }
        this.d = object2;
        object = "\\/";
        if ((object2 = u.a((String)object2, (String)object)) != null) {
            int n8 = ((String[])object2).length;
            int n9 = 1;
            if (n8 == 0) {
                n8 = n9;
            } else {
                n8 = 0;
                object = null;
            }
            if (n8 == 0) {
                n8 = ((String[])object2).length - n9;
                this.a = object2 = object2[n8];
                if (object2 != null && (object = (rn.b)this.getMViewBinding()) != null && (object = ((rn.b)object).i) != null) {
                    ((TextView)object).setText((CharSequence)object2);
                }
            }
        }
    }

    public static final /* synthetic */ boolean j0(PayWebFragment payWebFragment) {
        return payWebFragment.e;
    }

    public static final /* synthetic */ void k0(PayWebFragment payWebFragment, String string2) {
        payWebFragment.x0(string2);
    }

    public static final /* synthetic */ void l0(PayWebFragment payWebFragment, boolean bl) {
        payWebFragment.e = bl;
    }

    public static final /* synthetic */ void m0(PayWebFragment payWebFragment, WebView webView) {
        payWebFragment.c = webView;
    }

    public static final /* synthetic */ void n0(PayWebFragment payWebFragment, boolean bl) {
        payWebFragment.i = bl;
    }

    public static final /* synthetic */ void o0(PayWebFragment payWebFragment, String string2) {
        payWebFragment.a = string2;
    }

    private final boolean p0(String object, String object2) {
        boolean bl = this.h;
        boolean bl2 = true;
        if (bl) {
            return bl2;
        }
        Object object3 = m;
        String string2 = null;
        int n8 = 2;
        StringBuilder stringBuilder = null;
        bl = StringsKt.c0((CharSequence)object, (CharSequence)object3, false, n8, null);
        String string3 = " --> url = ";
        String string4 = " --> mWebViewClient --> checkUrl() --> from = ";
        if (bl) {
            this.h = bl2;
            object3 = com.transsion.payment.lib.d.a;
            String string5 = this.getClassTag();
            stringBuilder = new StringBuilder();
            stringBuilder.append(string5);
            stringBuilder.append(string4);
            stringBuilder.append((String)object2);
            stringBuilder.append(string3);
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            ((d)object3).b((String)object);
            object = new e(0);
            object2 = (FlowEventBus)AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
            object3 = e.class.getName();
            string2 = "getName(...)";
            Intrinsics.g(object3, string2);
            long l8 = 0L;
            ((FlowEventBus)object2).postEvent((String)object3, object, l8);
            object = this.getActivity();
            if (object != null) {
                ((Activity)object).finish();
            }
        } else {
            object3 = "https://cashier-serverweb.paynicorn.com/api/cancelPay";
            bl = StringsKt.c0((CharSequence)object, (CharSequence)object3, false, n8, null);
            if (bl) {
                this.h = bl2;
                object3 = com.transsion.payment.lib.d.a;
                string2 = this.getClassTag();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string2);
                stringBuilder2.append(string4);
                stringBuilder2.append((String)object2);
                stringBuilder2.append(string3);
                stringBuilder2.append((String)object);
                object = stringBuilder2.toString();
                ((d)object3).b((String)object);
                this.f = bl2;
                object = this.getActivity();
                if (object != null) {
                    ((Activity)object).finish();
                }
            } else {
                bl2 = false;
            }
        }
        return bl2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void q0(WebView object) {
        Object object2;
        block8: {
            Throwable throwable2;
            block7: {
                if (object == null) return;
                object2 = n.a;
                boolean bl = ((n)object2).f((WebView)object);
                if (bl) {
                    return;
                }
                try {
                    object2 = Result.Companion;
                    object2 = ((View)object).getParent();
                }
                catch (Throwable throwable2) {
                    break block7;
                }
                boolean bl2 = object2 instanceof ViewGroup;
                if (bl2) {
                    object2 = (ViewGroup)object2;
                } else {
                    bl = false;
                    object2 = null;
                }
                if (object2 != null) {
                    ((ViewGroup)object2).removeView((View)object);
                }
                ((WebView)object).stopLoading();
                ((ViewGroup)object).removeAllViews();
                ((WebView)object).destroy();
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block8;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object == null) return;
        object2 = com.transsion.payment.lib.d.a;
        String string2 = this.getClassTag();
        object = ((Throwable)object).getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = " --> destroy WebView failed: ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        ((d)object2).b((String)object);
    }

    private static final void s0(PayWebFragment object, View view) {
        boolean bl = ((PayWebFragment)object).i;
        if (!bl && (object = ((PayWebFragment)object).c) != null) {
            ((WebView)object).reload();
        }
    }

    private static final void t0(PayWebFragment y02, View view) {
        if ((y02 = ((Fragment)y02).getActivity()) != null) {
            ((ComponentActivity)y02).onBackPressed();
        }
    }

    private static final void u0(PayWebFragment y02, View view) {
        if ((y02 = ((Fragment)y02).getActivity()) != null) {
            ((Activity)((Object)y02)).finish();
        }
    }

    private final void v0(View object) {
        boolean bl;
        object = ((View)object).getContext();
        Object object2 = new WebView((Context)object);
        Object object3 = (rn.b)this.getMViewBinding();
        int bl2 = -1;
        StringBuilder stringBuilder = null;
        if (object3 != null && (object3 = ((rn.b)object3).b) != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bl2, bl2);
            ((ViewGroup)object3).addView((View)object2, 0, layoutParams);
        }
        int n8 = 2;
        ((WebView)object2).setLayerType(n8, null);
        object3 = ((WebView)object2).getSettings();
        boolean bl3 = true;
        ((WebSettings)object3).setJavaScriptEnabled(bl3);
        ((WebSettings)object3).setSupportZoom(bl3);
        ((WebSettings)object3).setBuiltInZoomControls(false);
        ((WebSettings)object3).setSavePassword(false);
        m m8 = nh.m.a;
        Intrinsics.e(object);
        int n9 = m8.j((Context)object);
        if (n9 == 0) {
            bl = bl3;
        }
        ((WebSettings)object3).setCacheMode(bl ? 1 : 0);
        ((WebSettings)object3).setMixedContentMode(0);
        ((WebSettings)object3).setTextZoom(100);
        ((WebSettings)object3).setDatabaseEnabled(bl3);
        ((WebSettings)object3).setLoadsImagesAutomatically(bl3);
        ((WebSettings)object3).setSupportMultipleWindows(false);
        ((WebSettings)object3).setBlockNetworkImage(false);
        ((WebSettings)object3).setAllowFileAccess(bl3);
        ((WebSettings)object3).setAllowFileAccessFromFileURLs(false);
        ((WebSettings)object3).setAllowUniversalAccessFromFileURLs(false);
        ((WebSettings)object3).setJavaScriptCanOpenWindowsAutomatically(bl3);
        object = WebSettings.LayoutAlgorithm.SINGLE_COLUMN;
        ((WebSettings)object3).setLayoutAlgorithm((WebSettings.LayoutAlgorithm)((Object)object));
        ((WebSettings)object3).setLoadWithOverviewMode(false);
        ((WebSettings)object3).setUseWideViewPort(false);
        ((WebSettings)object3).setDomStorageEnabled(bl3);
        ((WebSettings)object3).setNeedInitialFocus(bl3);
        ((WebSettings)object3).setDefaultTextEncodingName("utf-8");
        ((WebSettings)object3).setDefaultFontSize(16);
        n9 = 12;
        ((WebSettings)object3).setMinimumFontSize(n9);
        ((WebSettings)object3).setGeolocationEnabled(bl3);
        object = this.j;
        ((WebView)object2).setWebChromeClient((WebChromeClient)object);
        object = this.k;
        ((WebView)object2).setWebViewClient((WebViewClient)object);
        ((WebView)object2).setOverScrollMode(n8);
        this.c = object2;
        object = this.d;
        if (object != null) {
            String string2;
            object2 = this.g;
            long l8 = System.currentTimeMillis();
            object3 = l8;
            object2.put(object, object3);
            object2 = this.getLogViewConfig();
            if (object2 != null && (object2 = ((hj.b)object2).g()) != null) {
                object3 = "url";
                string2 = this.d;
                object2.put(object3, string2);
            }
            if ((object2 = this.getLogViewConfig()) != null && (object2 = ((hj.b)object2).g()) != null) {
                object3 = "loading";
                string2 = "1";
                object2.put(object3, string2);
            }
            if ((object2 = (rn.b)this.getMViewBinding()) != null && (object2 = ((rn.b)object2).f) != null) {
                ((View)object2).setVisibility(0);
            }
            object2 = com.transsion.payment.lib.d.a;
            object3 = this.getClassTag();
            string2 = this.d;
            stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            stringBuilder.append(" --> initWeb() --> WebView\u521d\u59cb\u5316\u5b8c\u6210 --> mCustomWebView?.loadUrl(it) \u5f00\u59cb\u52a0\u8f7d\u6536\u94f6\u53f0 -- url = ");
            stringBuilder.append(string2);
            object3 = stringBuilder.toString();
            ((d)object2).a((String)object3);
            object2 = this.c;
            if (object2 != null) {
                ((WebView)object2).loadUrl((String)object);
            }
        }
    }

    private final void x0(String object) {
        String string2;
        Object object2 = this.g.get(object);
        String string3 = null;
        if (object2 != null) {
            long l8 = System.currentTimeMillis();
            object2 = this.g;
            long l9 = (object = (Long)object2.get(object)) != null ? (Long)object : l8;
            l9 = l8 - l9;
            object = com.transsion.payment.lib.d.a;
            object2 = this.getClassTag();
            String string4 = this.d;
            CharSequence charSequence = new StringBuilder();
            charSequence.append((String)object2);
            charSequence.append(" --> pageFinish() --> mUrl = ");
            charSequence.append(string4);
            charSequence.append(" -- used time = ");
            charSequence.append(l9);
            object2 = charSequence.toString();
            ((d)object).a((String)object2);
            object = this.getLogViewConfig();
            object2 = "load_h5_time";
            if (object != null && (object = ((hj.b)object).g()) != null) {
                string4 = String.valueOf(l9);
                object.put(object2, string4);
            }
            object = this.g;
            string4 = "on_create";
            if ((object = ((HashMap)object).get(string4)) != null) {
                object = this.g.get(string4);
                Intrinsics.e(object);
                long l10 = ((Number)object).longValue();
                l8 -= l10;
                object = this.getLogViewConfig();
                if (object != null && (object = ((hj.b)object).g()) != null) {
                    charSequence = "load_time";
                    string2 = String.valueOf(l8);
                    object.put(charSequence, string2);
                }
                object = this.g;
                object.put(string4, null);
            }
            if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
                string2 = String.valueOf(l9);
                object.put(object2, string2);
            }
        }
        if ((object = this.getLogViewConfig()) != null && (object = ((hj.b)object).g()) != null) {
            object2 = PayWebActivity.d;
            string2 = ((PayWebActivity$a)object2).b();
            Bundle bundle = this.getArguments();
            if (bundle != null) {
                object2 = ((PayWebActivity$a)object2).b();
                string3 = bundle.getString((String)object2);
            }
            object.put(string2, string3);
        }
        if ((object = this.getLogViewConfig()) != null) {
            boolean bl = true;
            ((hj.b)object).k(bl);
        }
    }

    public void initView(View view, Bundle object) {
        Object object2;
        Intrinsics.h(view, "view");
        object = (rn.b)this.getMViewBinding();
        if (object != null) {
            object = ((rn.b)object).h;
            object2 = "toolBar";
            Intrinsics.g(object, (String)object2);
            jg.c.k((View)object);
        }
        object = this.g;
        long l8 = System.currentTimeMillis();
        object2 = l8;
        String string2 = "on_create";
        object.put(string2, object2);
        object = (rn.b)this.getMViewBinding();
        if (object != null && (object = ((rn.b)object).e) != null) {
            object2 = new a(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (rn.b)this.getMViewBinding()) != null && (object = ((rn.b)object).c) != null) {
            object2 = new b(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = (rn.b)this.getMViewBinding()) != null && (object = ((rn.b)object).d) != null) {
            object2 = new c(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        object = (object = (rn.b)this.getMViewBinding()) != null && (object = ((rn.b)object).j) != null ? ((h)object).b : null;
        this.b = object;
        this.initViewModel();
        this.v0(view);
        nh.m.a.l(this);
    }

    public void lazyLoadData() {
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("snifferh5page", false, 2, null);
        return b9;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network object, NetworkCapabilities networkCapabilities) {
        boolean bl;
        String string2 = "network";
        Intrinsics.h(object, string2);
        object = "networkCapabilities";
        Intrinsics.h(networkCapabilities, (String)object);
        boolean bl2 = this.i;
        if (!bl2 && ((object = this.getLogViewConfig()) == null || (bl2 = ((hj.b)object).i()) != (bl = true)) && (bl2 = this.e) && (object = this.c) != null) {
            ((WebView)object).reload();
        }
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = com.transsion.payment.lib.d.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate() --> \u805a\u5408\u652f\u4ed8\u6536\u94f6\u53f0\u5bb9\u5668\u521d\u59cb\u5316");
        string2 = stringBuilder.toString();
        ((d)object).a(string2);
    }

    public void onDestroy() {
        super.onDestroy();
        Object object = nh.m.a;
        ((m)object).m(this);
        boolean bl = this.f;
        String string2 = "getName(...)";
        Object object2 = e.class;
        Object object3 = FlowEventBus.class;
        long l8 = 0L;
        if (bl) {
            int n8 = -1;
            object = new e(n8);
            AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
            object3 = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel((Class)object3);
            object2 = ((Class)object2).getName();
            Intrinsics.g(object2, string2);
            ((FlowEventBus)object3).postEvent((String)object2, object, l8);
        } else {
            boolean bl2 = false;
            object = new e(0);
            AppScopeVMlProvider appScopeVMlProvider = AppScopeVMlProvider.INSTANCE;
            object3 = (FlowEventBus)appScopeVMlProvider.getApplicationScopeViewModel((Class)object3);
            object2 = ((Class)object2).getName();
            Intrinsics.g(object2, string2);
            ((FlowEventBus)object3).postEvent((String)object2, object, l8);
        }
    }

    public void onDestroyView() {
        WebView webView = this.c;
        this.q0(webView);
        this.c = null;
        super.onDestroyView();
    }

    public void onDisconnected() {
    }

    public rn.b r0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rn.b.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public final boolean w0() {
        boolean bl;
        boolean bl2;
        WebView webView = this.c;
        if (webView != null && (bl2 = webView.canGoBack()) == (bl = true)) {
            webView = this.c;
            if (webView != null) {
                webView.goBack();
            }
        } else {
            bl = false;
        }
        return bl;
    }
}

