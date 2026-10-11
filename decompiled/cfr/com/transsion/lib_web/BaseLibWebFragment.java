/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.a0;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.lib_web.BaseLibWebFragment$a;
import com.transsion.lib_web.BaseLibWebFragment$b;
import com.transsion.lib_web.BaseLibWebFragment$c;
import com.transsion.lib_web.BaseLibWebFragment$d;
import com.transsion.lib_web.BaseLibWebFragment$e;
import com.transsion.lib_web.BaseLibWebFragment$f;
import com.transsion.lib_web.BaseLibWebFragment$g;
import com.transsion.lib_web.LoadUrlData;
import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import com.transsion.lib_web.cache.a;
import com.transsion.lib_web.domain.LoadInfoStats;
import com.transsion.lib_web.domain.LoadStatus;
import com.transsion.lib_web.download_render.FileDownloadTaskManager;
import com.transsion.lib_web.download_render.utils.RenderSource;
import com.transsion.lib_web.zip.loader.c;
import com.transsion.lib_web.zip.loader.d;
import gm.e;
import gm.f;
import gm.i;
import im.b;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nh.m;
import nh.n;
import nh.n$a;

public abstract class BaseLibWebFragment
extends Fragment
implements n {
    private static final BaseLibWebFragment$a q;
    private FrameLayout a;
    public hm.a b;
    private d c;
    private String d = "";
    private LoadStatus e;
    private final LoadUrlData f;
    private f g;
    private View h;
    private int i;
    private WebChromeClient.CustomViewCallback j;
    private int k;
    private BridgeWebView l;
    private boolean m;
    private long n;
    private final LoadInfoStats o;
    private boolean p;

    static {
        BaseLibWebFragment$a baseLibWebFragment$a;
        q = baseLibWebFragment$a = new BaseLibWebFragment$a(null);
    }

    public BaseLibWebFragment() {
        Object object;
        this.e = object = LoadStatus.INIT;
        RenderSource renderSource = RenderSource.INNER;
        super(null, renderSource, 1, null);
        this.f = object;
        this.k = -1;
        super();
        this.o = object;
    }

    private final void A0() {
        Context context = this.getContext();
        if (context != null) {
            Object object = this.f;
            Object object2 = new b(context, (LoadUrlData)object);
            Object object3 = this.f;
            object = new im.d(context, (LoadUrlData)object3);
            Object object4 = this.f;
            object3 = new im.a(context, (LoadUrlData)object4);
            Object object5 = this.f;
            object4 = new im.c(context, (LoadUrlData)object5);
            int n8 = 4;
            object5 = new c[n8];
            object5[0] = object2;
            object5[1] = object;
            object5[2] = object3;
            int n9 = 3;
            object5[n9] = object4;
            object2 = CollectionsKt.q(object5);
            object = this.i0();
            object2.addAll(object);
            object = gm.i.a;
            int n10 = object2.size();
            object4 = new StringBuilder();
            object5 = "<initWebViewFileCacheLoader> loaders.size:";
            ((StringBuilder)object4).append((String)object5);
            ((StringBuilder)object4).append(n10);
            object3 = ((StringBuilder)object4).toString();
            object4 = "DR_";
            ((i)object).a((String)object4, (String)object3);
            this.c = object = new d(context, (List)object2);
        }
    }

    private final void B0(WebView webView) {
        if (webView != null) {
            String string2 = "\n              (function() {\n                window.addEventListener('load',\n                function() {\n                    try {\n                        const intervalId = setInterval(function() {\n                            var timing = window.performance.timing;\n                            if (timing.loadEventEnd <= 0) {\n                                console.log(timing.loadEventEnd);\n                                return;\n                            }\n            \n                            var stats = {\n                                // \u57fa\u672c\u52a0\u8f7d\u65f6\u95f4\n                                dnsLookup: timing.domainLookupEnd - timing.domainLookupStart,\n                                tcpConnect: timing.connectEnd - timing.connectStart,\n                                requestTime: timing.responseStart - timing.requestStart,\n                                responseTime: timing.responseEnd - timing.responseStart,\n            \n                                // DOM\u76f8\u5173\u65f6\u95f4\n                                domLoading: timing.domLoading - timing.navigationStart,\n                                domInteractive: timing.domInteractive - timing.navigationStart,\n                                domComplete: timing.domComplete - timing.navigationStart,\n            \n                                // \u6574\u4f53\u52a0\u8f7d\u65f6\u95f4\n                                loadEventTime: timing.loadEventEnd - timing.loadEventStart,\n                                totalLoadTime: timing.loadEventEnd - timing.navigationStart,\n            \n                                // \u52a0\u8f7d\u72b6\u6001\n                                readyState: document.readyState,\n                                success: document.readyState === 'complete'\n                            };\n                            clearInterval(intervalId)\n                            console.log(timing.loadEventEnd)\n                            console.warn(JSON.stringify(stats))\n                            // \u5982\u679c\u6709Android\u63a5\u53e3\u53ef\u7528\uff0c\u5219\u901a\u8fc7\u63a5\u53e3\u62a5\u544a\n                            if (window.MBPreDownloadAndroidInterface) {\n                                window.MBPreDownloadAndroidInterface.reportLoadStats(JSON.stringify(stats));\n                            } else {\n                                console.warn(window.MBPreDownloadAndroidInterface);\n                                console.warn(stats);\n                            }\n            \n                        },\n                        1000);\n                    } catch(e) {\n                        if (window.MBPreDownloadAndroidInterface) {\n                            window.MBPreDownloadAndroidInterface.reportLoadError(e.message);\n                        } else {\n                            console.error('Error collecting load stats:', e);\n                        }\n                    }\n                })\n            \n            })()\n            ";
            webView.evaluateJavascript(string2, null);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final boolean D0(String object) {
        Object object2;
        block6: {
            Throwable throwable2;
            block5: {
                boolean bl;
                block4: {
                    try {
                        boolean bl2;
                        boolean bl3;
                        object2 = Result.Companion;
                        bl = false;
                        object2 = null;
                        if (object == null) return false;
                        int n8 = object.length();
                        if (n8 == 0) {
                            return false;
                        }
                        object = Uri.parse((String)object);
                        String string2 = "parse(this)";
                        Intrinsics.g(object, string2);
                        string2 = "is_lazy_load";
                        object = ((Uri)object).getQueryParameter(string2);
                        if (object == null || (bl3 = StringsKt.H((String)object, string2 = "true", bl2 = true)) != bl2) break block4;
                        bl = bl2;
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                object = bl;
                object = Result.constructor-impl(object);
                break block6;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            return (Boolean)object;
        }
        object = Boolean.FALSE;
        return (Boolean)object;
    }

    private final void E0() {
        boolean bl = this.p;
        if (bl) {
            gm.i.a.e("loadUrl() --> \u5df2\u7ecf\u52a0\u8f7d\u8fc7\u4e86\uff0c\u4e0d\u518d\u91cd\u590d\u52a0\u8f7d");
            return;
        }
        this.p = bl = true;
        Object object = gm.i.a;
        String string2 = this.n0();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "loadUrl() --> \u52a0\u8f7d\u9875\u9762 --> url = ";
        stringBuilder.append(string3);
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        ((i)object).e(string2);
        object = this.o0();
        if (object != null) {
            string2 = this.n0();
            ((WebView)object).loadUrl(string2);
        }
    }

    private final boolean F0() {
        Bundle bundle = this.getArguments();
        boolean bl = false;
        if (bundle != null) {
            String string2 = "load_url_only";
            bl = bundle.getBoolean(string2, false);
        }
        return bl;
    }

    private final void T0(BridgeWebView bridgeWebView) {
        if (bridgeWebView != null) {
            gm.a a9 = new gm.a(this);
            bridgeWebView.setDownloadListener(a9);
        }
    }

    private static final void U0(BaseLibWebFragment object, String string2, String string3, String string4, String string5, long l8) {
        boolean bl = ((BaseLibWebFragment)object).F0();
        if (bl) {
            return;
        }
        Intrinsics.e(string2);
        CharSequence charSequence = ".apk";
        int n8 = 2;
        bl = StringsKt.G(string2, (String)charSequence, false, n8, null);
        if (!(bl || (bl = StringsKt.G(string2, (String)(charSequence = ".APK"), false, n8, null)) || (bl = TextUtils.equals(string5, charSequence = "application/vnd.android.package-archive")))) {
            FragmentActivity fragmentActivity = ((Fragment)object).requireActivity();
            Intrinsics.g(fragmentActivity, "requireActivity(...)");
            String string6 = ((BaseLibWebFragment)object).d;
            string3 = ((BaseLibWebFragment)object).n0();
            if (string3 == null) {
                string3 = "";
            }
            ((BaseLibWebFragment)object).c0(fragmentActivity, "web_load", string2, string6, l8, string3);
            return;
        }
        object = gm.i.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("\u62e6\u622aAPK\u4e0b\u8f7d --> mimetype = ");
        ((StringBuilder)charSequence).append(string5);
        ((StringBuilder)charSequence).append(" --> url = ");
        ((StringBuilder)charSequence).append(string2);
        ((StringBuilder)charSequence).append(" --> contentLength = ");
        ((StringBuilder)charSequence).append(l8);
        ((StringBuilder)charSequence).append(" --> contentDisposition = ");
        ((StringBuilder)charSequence).append(string4);
        ((StringBuilder)charSequence).append(" --> userAgent = ");
        ((StringBuilder)charSequence).append(string3);
        string2 = ((StringBuilder)charSequence).toString();
        ((i)object).e(string2);
    }

    public static /* synthetic */ void V(BaseLibWebFragment baseLibWebFragment, View view) {
        BaseLibWebFragment.t0(baseLibWebFragment, view);
    }

    public static /* synthetic */ void W(BaseLibWebFragment baseLibWebFragment, View view) {
        BaseLibWebFragment.s0(baseLibWebFragment, view);
    }

    public static /* synthetic */ void X(BaseLibWebFragment baseLibWebFragment, View view) {
        BaseLibWebFragment.u0(baseLibWebFragment, view);
    }

    public static /* synthetic */ void Y(BaseLibWebFragment baseLibWebFragment, String string2, String string3, String string4, String string5, long l8) {
        BaseLibWebFragment.U0(baseLibWebFragment, string2, string3, string4, string5, l8);
    }

    public static final /* synthetic */ f Z(BaseLibWebFragment baseLibWebFragment) {
        return baseLibWebFragment.g;
    }

    public static final /* synthetic */ void a0(BaseLibWebFragment baseLibWebFragment, boolean bl) {
        baseLibWebFragment.m = bl;
    }

    private final void b0(BridgeWebView object) {
        object = this.requireActivity().getOnBackPressedDispatcher();
        BaseLibWebFragment$c baseLibWebFragment$c = new BaseLibWebFragment$c(this);
        ((OnBackPressedDispatcher)object).i(this, baseLibWebFragment$c);
    }

    private final void e0(BridgeWebView bridgeWebView) {
        Object object = this.getArguments();
        boolean bl = false;
        if (object != null) {
            String string2 = "nested_scroll_intercept";
            bl = ((BaseBundle)object).getBoolean(string2, false);
        }
        if (bl && bridgeWebView != null) {
            object = new BaseLibWebFragment$d(bridgeWebView);
            bridgeWebView.setOnTouchListener((View.OnTouchListener)object);
        }
    }

    private final void f0(String string2) {
        LoadStatus loadStatus;
        this.e = loadStatus = LoadStatus.SUCCESS;
        long l8 = System.currentTimeMillis();
        long l9 = this.n;
        this.Z0(string2, l8 -= l9);
    }

    private final BridgeWebView g0() {
        Object object;
        boolean bl = this.C0();
        if (bl) {
            object = TWebViewAdCacheManager.a;
            String string2 = this.n0();
            Context context = this.getContext();
            object = ((TWebViewAdCacheManager)object).f(string2, context);
        } else {
            object = com.transsion.lib_web.cache.a.a;
            String string3 = this.n0();
            Context context = this.getContext();
            object = ((a)object).c(string3, context);
        }
        return object;
    }

    private final void initListener() {
        AppCompatImageView appCompatImageView = this.h0().b;
        View.OnClickListener onClickListener = new gm.b(this);
        appCompatImageView.setOnClickListener(onClickListener);
        appCompatImageView = this.h0().c;
        onClickListener = new gm.c(this);
        appCompatImageView.setOnClickListener(onClickListener);
        appCompatImageView = this.h0().d;
        onClickListener = new gm.d(this);
        appCompatImageView.setOnClickListener(onClickListener);
    }

    private final void p0(String string2, int n8) {
        Object object;
        this.e = object = LoadStatus.FAILED;
        object = this.n0();
        this.Y0((String)object, n8, string2);
    }

    private final void q0(boolean bl) {
        this.h0();
        if (bl) {
            LinearLayoutCompat linearLayoutCompat = this.h0().e;
            int n8 = 8;
            linearLayoutCompat.setVisibility(n8);
        } else {
            LinearLayoutCompat linearLayoutCompat = this.h0().e;
            boolean bl2 = false;
            linearLayoutCompat.setVisibility(0);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void r0() {
        boolean bl;
        void var5_7;
        String string2;
        float f9;
        int n8;
        Object object;
        Object object2;
        boolean bl2;
        Object object3;
        Object object4 = this.getArguments();
        if (object4 != null) {
            object3 = "tool_status_bar_hidden";
            bl2 = ((BaseBundle)object4).getBoolean((String)object3, false);
        } else {
            bl2 = false;
            object4 = null;
        }
        object3 = this.getArguments();
        if (object3 != null) {
            object2 = "tool_bar_hidden";
            boolean n9 = ((BaseBundle)object3).getBoolean((String)object2, false);
        } else {
            boolean bl3 = false;
            object3 = null;
        }
        object2 = this.getArguments();
        if (object2 != null) {
            object = "bottom_margin";
            n8 = ((BaseBundle)object2).getInt((String)object, 0);
        } else {
            n8 = 0;
            object2 = null;
            f9 = 0.0f;
        }
        object = this.h0();
        Object object5 = ((hm.a)object).b();
        boolean bl4 = bl2 ^ true;
        ((View)object5).setFitsSystemWindows(bl4);
        if (n8 > 0) {
            object5 = ((hm.a)object).i.getLayoutParams();
            string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
            Intrinsics.f(object5, string2);
            object5 = (ConstraintLayout$b)object5;
            ((ViewGroup.MarginLayoutParams)object5).bottomMargin = n8;
            object = ((hm.a)object).i;
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object5);
        }
        object = this.o0();
        this.e0((BridgeWebView)object);
        object = gm.e.a;
        object5 = this.n0();
        boolean bl5 = ((e)object).a((String)object5);
        if (var5_7 == false && !bl5) {
            bl = false;
            object5 = null;
        } else {
            bl = true;
        }
        this.q0(bl);
        object5 = gm.i.a;
        string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = " --> initLayout() --> statusBarHide = ";
        stringBuilder.append(string2);
        stringBuilder.append(bl2);
        stringBuilder.append(" --> isFieldToolBarHidden = ");
        stringBuilder.append((boolean)var5_7);
        stringBuilder.append(" -- bottomMargin = ");
        stringBuilder.append(n8);
        stringBuilder.append(" --> hideNavigationBar = ");
        stringBuilder.append(bl5);
        object4 = stringBuilder.toString();
        ((i)object5).c((String)object4);
        object4 = this.getArguments();
        if (object4 != null) {
            object3 = "need_header";
            bl2 = ((BaseBundle)object4).getBoolean((String)object3, false);
        } else {
            bl2 = false;
            object4 = null;
        }
        if (bl2) {
            void var5_10;
            object4 = this.h0().g;
            object3 = ((View)object4).getLayoutParams();
            f9 = 80.0f;
            ((ViewGroup.LayoutParams)object3).height = n8 = a0.a(f9);
            object3 = this.getArguments();
            if (object3 != null) {
                object2 = "header_GB";
                int n9 = ((BaseBundle)object3).getInt((String)object2);
            } else {
                boolean bl6 = false;
                object3 = null;
            }
            if (var5_10 != false) {
                ((View)object4).setBackgroundResource((int)var5_10);
            }
            ((View)object4).setVisibility(0);
        }
    }

    private static final void s0(BaseLibWebFragment object, View view) {
        if ((object = ((Fragment)object).getActivity()) != null && (object = ((ComponentActivity)object).getOnBackPressedDispatcher()) != null) {
            ((OnBackPressedDispatcher)object).l();
        }
    }

    private static final void t0(BaseLibWebFragment y02, View view) {
        if ((y02 = ((Fragment)y02).getActivity()) != null) {
            ((Activity)((Object)y02)).finish();
        }
    }

    private static final void u0(BaseLibWebFragment object, View object2) {
        object2 = ((BaseLibWebFragment)object).o;
        boolean bl = true;
        ((LoadInfoStats)object2).setReload(bl);
        object = ((BaseLibWebFragment)object).o0();
        if (object != null) {
            ((WebView)object).reload();
        }
    }

    private final void v0(BridgeWebView bridgeWebView) {
        if (bridgeWebView != null) {
            BaseLibWebFragment$e baseLibWebFragment$e = new BaseLibWebFragment$e(this);
            bridgeWebView.setWebChromeClient(baseLibWebFragment$e);
        }
    }

    private final void w0(BridgeWebView bridgeWebView) {
        if (bridgeWebView != null) {
            BaseLibWebFragment$b baseLibWebFragment$b = new BaseLibWebFragment$b(this);
            String string2 = "MBPreDownloadAndroidInterface";
            bridgeWebView.addJavascriptInterface(baseLibWebFragment$b, string2);
        }
    }

    private final void x0(boolean bl) {
        Object object;
        Object object2 = this.o0();
        this.w0((BridgeWebView)object2);
        object2 = this.o0();
        this.v0((BridgeWebView)object2);
        object2 = this.o0();
        this.z0((BridgeWebView)object2);
        object2 = this.o0();
        this.T0((BridgeWebView)object2);
        object2 = this.l;
        if (object2 != null) {
            this.d0((BridgeWebView)object2);
        }
        if (!bl) {
            object = this.o0();
            this.b0((BridgeWebView)object);
        }
        this.A0();
        object = this.o0();
        if (object != null) {
            object2 = new BaseLibWebFragment$f((BridgeWebView)object, this);
            String string2 = "MbOkSpinJsBridge";
            ((WebView)object).addJavascriptInterface(object2, string2);
        }
        object = FileDownloadTaskManager.a.h();
        object2 = this.n0();
        object.a((String)object2);
        object = this.f;
        object2 = this.n0();
        ((LoadUrlData)object).setOriginUrl((String)object2);
        object = this.n0();
        bl = this.D0((String)object);
        if (bl) {
            object = gm.i.a;
            object2 = "initWebView() --> \u61d2\u52a0\u8f7d\uff0c\u4e0d\u6267\u884c\u52a0\u8f7d\u6570\u636e\u64cd\u4f5c";
            ((i)object).e((String)object2);
        } else {
            this.E0();
        }
    }

    static /* synthetic */ void y0(BaseLibWebFragment object, boolean bl, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 1) != 0) {
                bl = false;
            }
            super.x0(bl);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initWebView");
        throw object;
    }

    private final void z0(BridgeWebView bridgeWebView) {
        if (bridgeWebView != null) {
            BaseLibWebFragment$g baseLibWebFragment$g = new BaseLibWebFragment$g(this, bridgeWebView);
            bridgeWebView.setWebViewClient(baseLibWebFragment$g);
        }
    }

    public boolean C0() {
        boolean bl;
        Bundle bundle = this.getArguments();
        if (bundle != null) {
            String string2 = "isAd";
            bl = bundle.getBoolean(string2);
        } else {
            bl = false;
            bundle = null;
        }
        return bl;
    }

    public void G0() {
        boolean bl;
        Object object = this.getActivity();
        if (object != null && !(bl = ((Activity)object).isDestroyed()) && !(bl = ((Activity)object).isFinishing())) {
            View view = ((Activity)object).getWindow().getDecorView();
            Intrinsics.f(view, "null cannot be cast to non-null type android.widget.FrameLayout");
            view = (FrameLayout)view;
            Object object2 = this.a;
            ((ViewGroup)view).removeView((View)object2);
            bl = false;
            view = null;
            this.a = null;
            this.h = null;
            object2 = ImmersionBar.with((Activity)object);
            BarHide barHide = BarHide.FLAG_SHOW_BAR;
            object2 = ((ImmersionBar)object2).hideBar(barHide);
            ((ImmersionBar)object2).init();
            int n8 = this.k;
            ((Activity)object).setRequestedOrientation(n8);
            object = this.j;
            Intrinsics.e(object);
            object.onCustomViewHidden();
            this.j = null;
        }
    }

    public void H0(WebView view, int n8) {
        Object object = "view";
        Intrinsics.h(view, (String)object);
        view = this.h0().f;
        int n9 = 100;
        if (n8 == n9) {
            n8 = 8;
        } else {
            object = this.h0().f;
            ((ProgressBar)object).setProgress(n8);
            n8 = 0;
        }
        view.setVisibility(n8);
    }

    public void I0(WebView webView, String string2) {
        Intrinsics.h(webView, "view");
        Intrinsics.h(string2, "title");
        this.h0().h.setText(string2);
    }

    public void J0(View object, WebChromeClient.CustomViewCallback object2) {
        int n8;
        KeyEvent.Callback callback = this.h;
        if (callback != null) {
            if (object2 != null) {
                object2.onCustomViewHidden();
            }
            return;
        }
        callback = this.getActivity();
        if (callback != null && (n8 = ((Activity)callback).isDestroyed()) == 0 && (n8 = ((Activity)callback).isFinishing()) == 0) {
            int n9;
            this.h = object;
            this.i = n9 = ((Activity)callback).getWindow().getDecorView().getSystemUiVisibility();
            this.k = n9 = ((Activity)callback).getRequestedOrientation();
            this.j = object2;
            object = ((Activity)callback).getWindow().getDecorView();
            boolean bl = object instanceof FrameLayout;
            if (bl) {
                object = (FrameLayout)object;
            } else {
                n9 = 0;
                object = null;
            }
            object2 = new FrameLayout((Context)((Object)callback));
            n8 = -16777216;
            ((View)object2).setBackgroundColor(n8);
            Object object3 = this.h;
            int n10 = -1;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n10, n10);
            ((ViewGroup)object2).addView((View)object3, layoutParams);
            this.a = object2;
            if (object != null) {
                object3 = new FrameLayout.LayoutParams(n10, n10);
                ((ViewGroup)object).addView((View)object2, (ViewGroup.LayoutParams)object3);
            }
            object = ImmersionBar.with((Activity)callback);
            object2 = BarHide.FLAG_HIDE_BAR;
            object = ((ImmersionBar)object).hideBar((BarHide)((Object)object2));
            ((ImmersionBar)object).init();
            n9 = 6;
            ((Activity)callback).setRequestedOrientation(n9);
        }
    }

    public void K0(WebView object, String string2) {
        Intrinsics.h(object, "view");
        Intrinsics.h(string2, "url");
        object = gm.i.a;
        Object object2 = new StringBuilder();
        String string3 = "onWebViewClientPageFinished ";
        object2.append(string3);
        object2.append(string2);
        object2 = object2.toString();
        ((i)object).c((String)object2);
        object = this.e;
        object2 = LoadStatus.LOADING;
        if (object == object2) {
            this.f0(string2);
        }
    }

    public void L0(WebView webView, String object, Bitmap object2) {
        long l8;
        Intrinsics.h(webView, "view");
        Intrinsics.h(object, "url");
        object2 = gm.i.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onWebViewClientPageStarted ");
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        ((i)object2).c((String)object);
        object = LoadStatus.LOADING;
        this.e = object;
        this.n = l8 = System.currentTimeMillis();
        this.B0(webView);
    }

    public void M0(WebView object, int n8, String string2, String string3) {
        object = this.e;
        Object object2 = LoadStatus.LOADING;
        if (object == object2) {
            object = new StringBuilder();
            object2 = "WebResourceError: ";
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append(string2);
            object = ((StringBuilder)object).toString();
            n8 = -1;
            this.p0((String)object, n8);
        }
    }

    public void N0(WebView object, WebResourceRequest object2, WebResourceError webResourceError) {
        Intrinsics.h(object2, "request");
        Intrinsics.h(webResourceError, "error");
        object = this.e;
        object2 = LoadStatus.LOADING;
        if (object == object2) {
            object = ((Object)webResourceError.getDescription()).toString();
            int n8 = webResourceError.getErrorCode();
            this.p0((String)object, n8);
        }
    }

    public void O0(WebView object, WebResourceRequest object2, WebResourceResponse webResourceResponse) {
        int n8;
        Intrinsics.h(object, "view");
        Intrinsics.h(object2, "request");
        Intrinsics.h(webResourceResponse, "errorResponse");
        object = this.e;
        LoadStatus loadStatus = LoadStatus.LOADING;
        if (object == loadStatus && (n8 = object2.isForMainFrame()) != 0) {
            n8 = webResourceResponse.getStatusCode();
            object2 = webResourceResponse.getReasonPhrase();
            this.p0((String)object2, n8);
        }
    }

    public void P0(RenderProcessGoneDetail renderProcessGoneDetail) {
    }

    protected final boolean Q0() {
        View view;
        boolean bl = this.m;
        boolean bl2 = true;
        if (!bl) {
            BridgeWebView bridgeWebView = this.l;
            if (bridgeWebView == null) {
                return false;
            }
            bridgeWebView.reload();
            return bl2;
        }
        bl = this.isAdded();
        if (bl && (view = this.getView()) != null) {
            LoadStatus loadStatus;
            view = this.g0();
            if (view == null) {
                return false;
            }
            this.m = false;
            this.e = loadStatus = LoadStatus.INIT;
            this.p = false;
            this.l = view;
            this.h0().i.addView(view);
            this.e0((BridgeWebView)view);
            this.x0(bl2);
            return bl2;
        }
        return false;
    }

    public final void R0(hm.a a9) {
        Intrinsics.h(a9, "<set-?>");
        this.b = a9;
    }

    public final void S0(LoadStatus loadStatus) {
        Intrinsics.h((Object)loadStatus, "<set-?>");
        this.e = loadStatus;
    }

    public final void V0(BridgeWebView bridgeWebView) {
        this.l = bridgeWebView;
    }

    public final void W0(f f9) {
        Intrinsics.h(f9, "listener");
        this.g = f9;
    }

    public final void X0(String string2) {
        this.d = string2;
    }

    public void Y0(String object, int n8, String string2) {
        i i8 = gm.i.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("trackError --> errorCode = ");
        stringBuilder.append(n8);
        stringBuilder.append(" --> url = ");
        stringBuilder.append((String)object);
        stringBuilder.append(" --> errorMsg = ");
        stringBuilder.append(string2);
        object = stringBuilder.toString();
        i8.e((String)object);
        object = this.o;
        Integer n9 = n8;
        ((LoadInfoStats)object).setError_code(n9);
        this.o.setError_msg(string2);
    }

    public void Z0(String object, long l8) {
        i i8 = gm.i.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("trackEvent --> loadTime = ");
        stringBuilder.append(l8);
        String string2 = " --> url = ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        object = stringBuilder.toString();
        i8.e((String)object);
        object = this.o;
        Object object2 = l8;
        ((LoadInfoStats)object).setLoad_time((Long)object2);
        object = this.e;
        object2 = LoadStatus.SUCCESS;
        if (object == object2) {
            object = this.o;
            boolean bl = true;
            ((LoadInfoStats)object).setLoadSuccess(bl);
        }
    }

    public void c0(FragmentActivity fragmentActivity, String string2, String string3, String string4, long l8, String string5) {
        Intrinsics.h(fragmentActivity, "requireActivity");
        Intrinsics.h(string2, "tag");
        Intrinsics.h(string5, "originalUrl");
    }

    public abstract void d0(BridgeWebView var1);

    public final String getClassTag() {
        String string2 = this.getClass().getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final hm.a h0() {
        hm.a a9 = this.b;
        if (a9 != null) {
            return a9;
        }
        Intrinsics.z("binding");
        return null;
    }

    public List i0() {
        return CollectionsKt.l();
    }

    public final LoadInfoStats j0() {
        return this.o;
    }

    public final LoadUrlData k0() {
        return this.f;
    }

    public final BridgeWebView l0() {
        return this.l;
    }

    public final d m0() {
        return this.c;
    }

    public String n0() {
        String string2;
        Object object = this.getArguments();
        if (object == null || (object = ((BaseBundle)object).getString(string2 = "url")) == null) {
            object = "";
        }
        return object;
    }

    public final BridgeWebView o0() {
        boolean bl = this.m;
        if (bl) {
            return null;
        }
        BridgeWebView bridgeWebView = this.l;
        if (bridgeWebView == null) {
            this.l = bridgeWebView = this.g0();
        }
        return this.l;
    }

    public void onConnected() {
        n$a.a(this);
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
    }

    public void onCreate(Bundle object) {
        String string2;
        super.onCreate((Bundle)object);
        boolean bl = this.C0();
        if (bl && (bl = ((TWebViewAdCacheManager)(object = TWebViewAdCacheManager.a)).i(string2 = this.n0()))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        this.p = bl;
        this.l = object = this.o0();
    }

    public View onCreateView(LayoutInflater object, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(object, "inflater");
        object = hm.a.c((LayoutInflater)object);
        this.R0((hm.a)object);
        return this.h0().b();
    }

    public void onDestroy() {
        super.onDestroy();
        com.transsion.lib_web.download_render.utils.a.a.n();
        FileDownloadTaskManager.a.h().b();
        nh.m.a.m(this);
        this.g = null;
        i i8 = gm.i.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onDestroy()");
        string2 = stringBuilder.toString();
        i8.d(string2);
    }

    public void onDestroyView() {
        Object object;
        super.onDestroyView();
        BridgeWebView bridgeWebView = this.l;
        if (bridgeWebView != null) {
            object = "MBPreDownloadAndroidInterface";
            bridgeWebView.removeJavascriptInterface((String)object);
        }
        if ((bridgeWebView = this.l) != null) {
            object = "MbOkSpinJsBridge";
            bridgeWebView.removeJavascriptInterface((String)object);
        }
        if ((bridgeWebView = this.l) != null) {
            boolean bl = this.C0();
            if (bl) {
                object = TWebViewAdCacheManager.a;
                String string2 = this.n0();
                ((TWebViewAdCacheManager)object).l(bridgeWebView, string2);
            } else {
                object = com.transsion.lib_web.cache.a.a;
                ((a)object).b(bridgeWebView);
            }
        }
        this.l = null;
    }

    public void onDisconnected() {
    }

    public void onHiddenChanged(boolean bl) {
        super.onHiddenChanged(bl);
        if (!bl) {
            this.E0();
        }
    }

    public void onResume() {
        super.onResume();
        this.E0();
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object = this.l;
        if (object == null) {
            object = gm.i.a;
            object2 = "onViewCreated() --> mWebView \u4e3a null\uff0c\u8bbe\u5907\u4e0d\u652f\u6301 WebView\uff0c\u5173\u95ed\u9875\u9762";
            ((i)object).d((String)object2);
            object = this.getActivity();
            if (object != null) {
                ((Activity)object).finish();
            }
            return;
        }
        object = this.h0().i;
        object2 = this.l;
        ((ViewGroup)object).addView((View)object2);
        this.r0();
        this.initListener();
        BaseLibWebFragment.y0(this, false, 1, null);
        nh.m.a.l(this);
    }
}

