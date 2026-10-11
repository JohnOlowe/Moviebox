package com.transsion.lib_web;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.u;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.a0;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.ImmersionBar;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.lib_web.cache.TWebViewAdCacheManager;
import com.transsion.lib_web.domain.DomPerformance;
import com.transsion.lib_web.domain.LoadInfoStats;
import com.transsion.lib_web.domain.LoadStatus;
import com.transsion.lib_web.download_render.FileDownloadTaskManager;
import com.transsion.lib_web.download_render.utils.RenderSource;
import com.transsion.web.api.WebConstants;
import gm.h;
import gm.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import nh.m;
import nh.n;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 Ñ\u00012\u00020\u00012\u00020\u0002:\u0004\u0001\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\rJ\u0019\u0010\u0015\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\rJ\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u0019\u0010\u0017\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0003¢\u0006\u0004\b\u001b\u0010\rJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001c2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0004J\u0019\u0010+\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u001c¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b/\u0010\u0007J\u0015\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107J-\u0010=\u001a\u0004\u0018\u00010<2\u0006\u00109\u001a\u0002082\b\u0010;\u001a\u0004\u0018\u00010:2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b=\u0010>J!\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020<2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\bH\u0016¢\u0006\u0004\bB\u0010\u0004J\u000f\u0010C\u001a\u00020\bH\u0016¢\u0006\u0004\bC\u0010\u0004J\u001f\u0010H\u001a\u00020\b2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\bH\u0016¢\u0006\u0004\bJ\u0010\u0004J\u0017\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020\u0005H&¢\u0006\u0004\bL\u0010\rJ\u0019\u0010O\u001a\u00020\b2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u000eH\u0004¢\u0006\u0004\bQ\u0010\u001aJC\u0010Y\u001a\u00020\b2\u0006\u0010S\u001a\u00020R2\u0006\u0010T\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u001c2\b\u0010U\u001a\u0004\u0018\u00010\u001c2\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020\u001cH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u001cH\u0016¢\u0006\u0004\b[\u0010.J\u000f\u0010\\\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\\\u0010\u001aJ)\u0010_\u001a\u00020\b2\u0006\u0010?\u001a\u00020%2\u0006\u0010*\u001a\u00020\u001c2\b\u0010^\u001a\u0004\u0018\u00010]H\u0016¢\u0006\u0004\b_\u0010`J\u001f\u0010a\u001a\u00020\b2\u0006\u0010?\u001a\u00020%2\u0006\u0010*\u001a\u00020\u001cH\u0016¢\u0006\u0004\ba\u0010bJ'\u0010g\u001a\u00020\b2\u0006\u0010?\u001a\u00020%2\u0006\u0010d\u001a\u00020c2\u0006\u0010f\u001a\u00020eH\u0016¢\u0006\u0004\bg\u0010hJ5\u0010k\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010%2\u0006\u0010d\u001a\u00020!2\b\u0010i\u001a\u0004\u0018\u00010\u001c2\b\u0010j\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bk\u0010lJ)\u0010n\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010%2\u0006\u0010d\u001a\u00020c2\u0006\u0010i\u001a\u00020mH\u0016¢\u0006\u0004\bn\u0010oJ\u001f\u0010p\u001a\u00020\b2\u0006\u0010?\u001a\u00020%2\u0006\u0010U\u001a\u00020\u001cH\u0016¢\u0006\u0004\bp\u0010bJ\u001f\u0010r\u001a\u00020\b2\u0006\u0010?\u001a\u00020%2\u0006\u0010q\u001a\u00020!H\u0016¢\u0006\u0004\br\u0010sJ#\u0010v\u001a\u00020\b2\b\u0010?\u001a\u0004\u0018\u00010<2\b\u0010u\u001a\u0004\u0018\u00010tH\u0016¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020\bH\u0016¢\u0006\u0004\bx\u0010\u0004J!\u0010z\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u001c2\u0006\u0010y\u001a\u00020VH\u0016¢\u0006\u0004\bz\u0010{J+\u0010|\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b|\u0010}J\u0018\u0010\u0001\u001a\b\u0012\u0004\u0012\u000200~H\u0016¢\u0006\u0006\b\u0001\u0010\u0001J\u0011\u0010\u0001\u001a\u00020\bH\u0016¢\u0006\u0005\b\u0001\u0010\u0004J\u001a\u0010\u0001\u001a\u00020\b2\u0007\u0010\u0001\u001a\u00020\u000eH\u0016¢\u0006\u0005\b\u0001\u0010\u0011R\u001c\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b\u0001\u0010\u0001R*\u0010\u0001\u001a\u00030\u00018\u0006@\u0006X.¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R,\u0010\u0001\u001a\u0005\u0018\u00010\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R)\u0010\u0001\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\b\u0001\u0010\u0001\u001a\u0005\b\u0001\u0010.\"\u0005\b\u0001\u0010\u001fR*\u0010¥\u0001\u001a\u00030\u00018\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\b\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001\"\u0006\b£\u0001\u0010¤\u0001R\u001d\u0010«\u0001\u001a\u00030¦\u00018\u0006¢\u0006\u0010\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\u001b\u0010®\u0001\u001a\u0004\u0018\u0001008\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010­\u0001R\u001b\u0010±\u0001\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0019\u0010´\u0001\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001b\u0010·\u0001\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0019\u0010¹\u0001\u001a\u00020!8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010³\u0001R)\u0010¾\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0016\n\u0006\bº\u0001\u0010»\u0001\u001a\u0005\b¼\u0001\u0010\u0007\"\u0005\b½\u0001\u0010\rR\u0019\u0010Á\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R)\u0010È\u0001\u001a\u00020V8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R\u001d\u0010Î\u0001\u001a\u00030É\u00018\u0006¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001R\u0019\u0010Ð\u0001\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010À\u0001¨\u0006Ò\u0001"}, d2 = {"Lcom/transsion/lib_web/BaseLibWebFragment;", "Landroidx/fragment/app/Fragment;", "Lnh/n;", "<init>", "()V", "Lcom/github/lzyzsd/jsbridge/BridgeWebView;", "g0", "()Lcom/github/lzyzsd/jsbridge/BridgeWebView;", "", "initListener", "r0", "webView", "e0", "(Lcom/github/lzyzsd/jsbridge/BridgeWebView;)V", "", "isHideToolBar", "q0", "(Z)V", "isRecovery", "x0", "v0", "z0", "T0", "b0", "A0", "F0", "()Z", "w0", "", "string", "f0", "(Ljava/lang/String;)V", "errorMsg", "", "errorCode", "p0", "(Ljava/lang/String;I)V", "Landroid/webkit/WebView;", "view1", "B0", "(Landroid/webkit/WebView;)V", "E0", "url", "D0", "(Ljava/lang/String;)Z", "getClassTag", "()Ljava/lang/String;", "o0", "Lgm/f;", "listener", "W0", "(Lgm/f;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onDestroy", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "networkCapabilities", "onConnected", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onDisconnected", "bridgeWebView", "d0", "Landroid/webkit/RenderProcessGoneDetail;", "detail", "P0", "(Landroid/webkit/RenderProcessGoneDetail;)V", "Q0", "Landroidx/fragment/app/FragmentActivity;", "requireActivity", "tag", "title", "", "contentLength", "originalUrl", "c0", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "n0", "C0", "Landroid/graphics/Bitmap;", "favicon", "L0", "(Landroid/webkit/WebView;Ljava/lang/String;Landroid/graphics/Bitmap;)V", "K0", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "Landroid/webkit/WebResourceRequest;", "request", "Landroid/webkit/WebResourceResponse;", "errorResponse", "O0", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceResponse;)V", "error", "failingUrl", "M0", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "Landroid/webkit/WebResourceError;", "N0", "(Landroid/webkit/WebView;Landroid/webkit/WebResourceRequest;Landroid/webkit/WebResourceError;)V", "I0", "newProgress", "H0", "(Landroid/webkit/WebView;I)V", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "J0", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "G0", "loadTime", "Z0", "(Ljava/lang/String;J)V", "Y0", "(Ljava/lang/String;ILjava/lang/String;)V", "", "Lcom/transsion/lib_web/zip/loader/c;", "i0", "()Ljava/util/List;", "onResume", "hidden", "onHiddenChanged", "Landroid/widget/FrameLayout;", "a", "Landroid/widget/FrameLayout;", "fullscreenContainer", "Lhm/a;", "b", "Lhm/a;", "h0", "()Lhm/a;", "R0", "(Lhm/a;)V", "binding", "Lcom/transsion/lib_web/zip/loader/d;", "c", "Lcom/transsion/lib_web/zip/loader/d;", "m0", "()Lcom/transsion/lib_web/zip/loader/d;", "setMWebViewLoaderManager", "(Lcom/transsion/lib_web/zip/loader/d;)V", "mWebViewLoaderManager", "d", "Ljava/lang/String;", "getStrTitle", "X0", "strTitle", "Lcom/transsion/lib_web/domain/LoadStatus;", "e", "Lcom/transsion/lib_web/domain/LoadStatus;", "getCurrentState", "()Lcom/transsion/lib_web/domain/LoadStatus;", "S0", "(Lcom/transsion/lib_web/domain/LoadStatus;)V", "currentState", "Lcom/transsion/lib_web/LoadUrlData;", "f", "Lcom/transsion/lib_web/LoadUrlData;", "k0", "()Lcom/transsion/lib_web/LoadUrlData;", "loadUrlData", "g", "Lgm/f;", "adOpenListener", "h", "Landroid/view/View;", "webCustomView", "i", "I", "originalSystemUiVisibility", "j", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "customViewCallback", "k", "originalOrientation", "l", "Lcom/github/lzyzsd/jsbridge/BridgeWebView;", "l0", "V0", "mWebView", "m", "Z", "isRenderProcessGone", "n", "J", "getFirstLoadStartTime", "()J", "setFirstLoadStartTime", "(J)V", "firstLoadStartTime", "Lcom/transsion/lib_web/domain/LoadInfoStats;", "o", "Lcom/transsion/lib_web/domain/LoadInfoStats;", "j0", "()Lcom/transsion/lib_web/domain/LoadInfoStats;", "loadInfoStats", "p", "isAlreadyLoadUrl", "q", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public abstract class BaseLibWebFragment extends Fragment implements n {

    /* renamed from: q  reason: collision with root package name */
    private static final a f55064q = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private FrameLayout f55065a;

    /* renamed from: b  reason: collision with root package name */
    public hm.a f55066b;

    /* renamed from: c  reason: collision with root package name */
    private com.transsion.lib_web.zip.loader.d f55067c;

    /* renamed from: d  reason: collision with root package name */
    private String f55068d = "";

    /* renamed from: e  reason: collision with root package name */
    private LoadStatus f55069e = LoadStatus.INIT;

    /* renamed from: f  reason: collision with root package name */
    private final LoadUrlData f55070f = new LoadUrlData((String) null, RenderSource.INNER, 1, (DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public gm.f f55071g;

    /* renamed from: h  reason: collision with root package name */
    private View f55072h;

    /* renamed from: i  reason: collision with root package name */
    private int f55073i;

    /* renamed from: j  reason: collision with root package name */
    private WebChromeClient.CustomViewCallback f55074j;

    /* renamed from: k  reason: collision with root package name */
    private int f55075k = -1;

    /* renamed from: l  reason: collision with root package name */
    private BridgeWebView f55076l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f55077m;

    /* renamed from: n  reason: collision with root package name */
    private long f55078n;

    /* renamed from: o  reason: collision with root package name */
    private final LoadInfoStats f55079o = new LoadInfoStats();

    /* renamed from: p  reason: collision with root package name */
    private boolean f55080p;

    /* compiled from: source */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public final class b {
        public b() {
        }

        @JavascriptInterface
        public final void reportLoadError(String str) {
            Intrinsics.h(str, "errorMsg");
            i iVar = i.f61582a;
            iVar.c("reportLoadError: " + str);
            DomPerformance domPerformance = new DomPerformance();
            domPerformance.setErrorMsg(str);
            BaseLibWebFragment.this.j0().setDom_performance(domPerformance);
        }

        @JavascriptInterface
        public final void reportLoadStats(String str) {
            Intrinsics.h(str, "json");
            i iVar = i.f61582a;
            iVar.c("reportLoadStats: " + str);
            com.transsion.lib_web.download_render.utils.a.f55142a.r(BaseLibWebFragment.this.k0().getOriginUrl());
            try {
                DomPerformance domPerformance = new DomPerformance();
                JSONObject jSONObject = new JSONObject(str);
                domPerformance.setDnsLookup(Long.valueOf(jSONObject.optLong("dnsLookup")));
                domPerformance.setTcpConnect(Long.valueOf(jSONObject.optLong("tcpConnect")));
                domPerformance.setRequestTime(Long.valueOf(jSONObject.optLong("requestTime")));
                domPerformance.setResponseTime(Long.valueOf(jSONObject.optLong("responseTime")));
                domPerformance.setDomLoading(Long.valueOf(jSONObject.optLong("domLoading")));
                domPerformance.setDomInteractive(Long.valueOf(jSONObject.optLong("domInteractive")));
                domPerformance.setDomComplete(Long.valueOf(jSONObject.optLong("domComplete")));
                domPerformance.setLoadEventTime(Long.valueOf(jSONObject.optLong("loadEventTime")));
                domPerformance.setTotalLoadTime(Long.valueOf(jSONObject.optLong("totalLoadTime")));
                domPerformance.setReadyState(jSONObject.optString("readyState"));
                domPerformance.setSuccess(Boolean.valueOf(jSONObject.optBoolean(NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS)));
                BaseLibWebFragment.this.j0().setDom_performance(domPerformance);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* compiled from: source */
    public static final class c extends u {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseLibWebFragment f55082a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(BaseLibWebFragment baseLibWebFragment) {
            super(true);
            this.f55082a = baseLibWebFragment;
        }

        public void handleOnBackPressed() {
            BridgeWebView l02 = this.f55082a.l0();
            if (l02 == null || !l02.canGoBack()) {
                this.f55082a.requireActivity().finish();
                return;
            }
            BridgeWebView l03 = this.f55082a.l0();
            if (l03 != null) {
                l03.goBack();
            }
        }
    }

    /* compiled from: source */
    public static final class d implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        private float f55083a;

        /* renamed from: b  reason: collision with root package name */
        private float f55084b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f55085c;

        /* renamed from: d  reason: collision with root package name */
        private final int f55086d;

        d(BridgeWebView bridgeWebView) {
            this.f55086d = ViewConfiguration.get(bridgeWebView.getContext()).getScaledTouchSlop();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0018, code lost:
            if (r0 != 3) goto L_0x007a;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
            /*
                r5 = this;
                java.lang.String r0 = "v"
                kotlin.jvm.internal.Intrinsics.h(r6, r0)
                java.lang.String r0 = "event"
                kotlin.jvm.internal.Intrinsics.h(r7, r0)
                int r0 = r7.getAction()
                r1 = 1
                r2 = 0
                if (r0 == 0) goto L_0x0065
                if (r0 == r1) goto L_0x005b
                r3 = 2
                if (r0 == r3) goto L_0x001b
                r7 = 3
                if (r0 == r7) goto L_0x005b
                goto L_0x007a
            L_0x001b:
                float r0 = r7.getX()
                float r3 = r5.f55083a
                float r0 = r0 - r3
                float r0 = java.lang.Math.abs(r0)
                float r7 = r7.getY()
                float r3 = r5.f55084b
                float r7 = r7 - r3
                float r7 = java.lang.Math.abs(r7)
                boolean r3 = r5.f55085c
                if (r3 != 0) goto L_0x007a
                int r3 = r5.f55086d
                float r4 = (float) r3
                int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                if (r4 > 0) goto L_0x0041
                float r3 = (float) r3
                int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
                if (r3 <= 0) goto L_0x007a
            L_0x0041:
                r5.f55085c = r1
                r3 = 1067030938(0x3f99999a, float:1.2)
                float r7 = r7 * r3
                int r7 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
                if (r7 <= 0) goto L_0x0053
                android.view.ViewParent r6 = r6.getParent()
                r6.requestDisallowInterceptTouchEvent(r2)
                goto L_0x007a
            L_0x0053:
                android.view.ViewParent r6 = r6.getParent()
                r6.requestDisallowInterceptTouchEvent(r1)
                goto L_0x007a
            L_0x005b:
                android.view.ViewParent r6 = r6.getParent()
                r6.requestDisallowInterceptTouchEvent(r2)
                r5.f55085c = r2
                goto L_0x007a
            L_0x0065:
                float r0 = r7.getX()
                r5.f55083a = r0
                float r7 = r7.getY()
                r5.f55084b = r7
                android.view.ViewParent r6 = r6.getParent()
                r6.requestDisallowInterceptTouchEvent(r1)
                r5.f55085c = r2
            L_0x007a:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.lib_web.BaseLibWebFragment.d.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* compiled from: source */
    public static final class e extends WebChromeClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseLibWebFragment f55087a;

        e(BaseLibWebFragment baseLibWebFragment) {
            this.f55087a = baseLibWebFragment;
        }

        public void onHideCustomView() {
            super.onHideCustomView();
            this.f55087a.G0();
        }

        public void onProgressChanged(WebView webView, int i11) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            super.onProgressChanged(webView, i11);
            this.f55087a.H0(webView, i11);
        }

        public void onReceivedTitle(WebView webView, String str) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
            super.onReceivedTitle(webView, str);
            this.f55087a.X0(str);
            this.f55087a.I0(webView, str);
        }

        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            super.onShowCustomView(view, customViewCallback);
            this.f55087a.J0(view, customViewCallback);
        }
    }

    /* compiled from: source */
    public static final class f extends gm.g {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BaseLibWebFragment f55088b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(BridgeWebView bridgeWebView, BaseLibWebFragment baseLibWebFragment) {
            super(bridgeWebView);
            this.f55088b = baseLibWebFragment;
        }

        @JavascriptInterface
        public void close() {
            super.close();
            FragmentActivity activity = this.f55088b.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    private final void A0() {
        Context context = getContext();
        if (context != null) {
            List q11 = CollectionsKt.q(new im.b(context, this.f55070f), new im.d(context, this.f55070f), new im.a(context, this.f55070f), new im.c(context, this.f55070f));
            q11.addAll(i0());
            i iVar = i.f61582a;
            int size = q11.size();
            iVar.a("DR_", "<initWebViewFileCacheLoader> loaders.size:" + size);
            this.f55067c = new com.transsion.lib_web.zip.loader.d(context, q11);
        }
    }

    private final void B0(WebView webView) {
        if (webView != null) {
            webView.evaluateJavascript("\n              (function() {\n                window.addEventListener('load',\n                function() {\n                    try {\n                        const intervalId = setInterval(function() {\n                            var timing = window.performance.timing;\n                            if (timing.loadEventEnd <= 0) {\n                                console.log(timing.loadEventEnd);\n                                return;\n                            }\n            \n                            var stats = {\n                                // 基本加载时间\n                                dnsLookup: timing.domainLookupEnd - timing.domainLookupStart,\n                                tcpConnect: timing.connectEnd - timing.connectStart,\n                                requestTime: timing.responseStart - timing.requestStart,\n                                responseTime: timing.responseEnd - timing.responseStart,\n            \n                                // DOM相关时间\n                                domLoading: timing.domLoading - timing.navigationStart,\n                                domInteractive: timing.domInteractive - timing.navigationStart,\n                                domComplete: timing.domComplete - timing.navigationStart,\n            \n                                // 整体加载时间\n                                loadEventTime: timing.loadEventEnd - timing.loadEventStart,\n                                totalLoadTime: timing.loadEventEnd - timing.navigationStart,\n            \n                                // 加载状态\n                                readyState: document.readyState,\n                                success: document.readyState === 'complete'\n                            };\n                            clearInterval(intervalId)\n                            console.log(timing.loadEventEnd)\n                            console.warn(JSON.stringify(stats))\n                            // 如果有Android接口可用，则通过接口报告\n                            if (window.MBPreDownloadAndroidInterface) {\n                                window.MBPreDownloadAndroidInterface.reportLoadStats(JSON.stringify(stats));\n                            } else {\n                                console.warn(window.MBPreDownloadAndroidInterface);\n                                console.warn(stats);\n                            }\n            \n                        },\n                        1000);\n                    } catch(e) {\n                        if (window.MBPreDownloadAndroidInterface) {\n                            window.MBPreDownloadAndroidInterface.reportLoadError(e.message);\n                        } else {\n                            console.error('Error collecting load stats:', e);\n                        }\n                    }\n                })\n            \n            })()\n            ", (ValueCallback) null);
        }
    }

    private final boolean D0(String str) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            boolean z10 = false;
            if (str != null) {
                if (str.length() != 0) {
                    Uri parse = Uri.parse(str);
                    Intrinsics.g(parse, "parse(this)");
                    String queryParameter = parse.getQueryParameter("is_lazy_load");
                    if (queryParameter != null && StringsKt.H(queryParameter, "true", true)) {
                        z10 = true;
                    }
                    obj = Result.m1constructorimpl(Boolean.valueOf(z10));
                    if (Result.m4exceptionOrNullimpl(obj) != null) {
                        obj = Boolean.FALSE;
                    }
                    return ((Boolean) obj).booleanValue();
                }
            }
            return false;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
    }

    private final void E0() {
        if (this.f55080p) {
            i.f61582a.e("loadUrl() --> 已经加载过了，不再重复加载");
            return;
        }
        this.f55080p = true;
        i iVar = i.f61582a;
        String n02 = n0();
        iVar.e("loadUrl() --> 加载页面 --> url = " + n02);
        BridgeWebView o02 = o0();
        if (o02 != null) {
            o02.loadUrl(n0());
        }
    }

    private final boolean F0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean(WebConstants.FIELD_LOAD_URL_ONLY, false);
        }
        return false;
    }

    private final void T0(BridgeWebView bridgeWebView) {
        if (bridgeWebView != null) {
            bridgeWebView.setDownloadListener(new gm.a(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void U0(BaseLibWebFragment baseLibWebFragment, String str, String str2, String str3, String str4, long j11) {
        if (!baseLibWebFragment.F0()) {
            Intrinsics.e(str);
            if (StringsKt.G(str, ".apk", false, 2, (Object) null) || StringsKt.G(str, ".APK", false, 2, (Object) null) || TextUtils.equals(str4, "application/vnd.android.package-archive")) {
                i iVar = i.f61582a;
                iVar.e("拦截APK下载 --> mimetype = " + str4 + " --> url = " + str + " --> contentLength = " + j11 + " --> contentDisposition = " + str3 + " --> userAgent = " + str2);
                return;
            }
            FragmentActivity requireActivity = baseLibWebFragment.requireActivity();
            Intrinsics.g(requireActivity, "requireActivity(...)");
            String str5 = baseLibWebFragment.f55068d;
            String n02 = baseLibWebFragment.n0();
            if (n02 == null) {
                n02 = "";
            }
            baseLibWebFragment.c0(requireActivity, "web_load", str, str5, j11, n02);
        }
    }

    private final void b0(BridgeWebView bridgeWebView) {
        requireActivity().getOnBackPressedDispatcher().i(this, new c(this));
    }

    private final void e0(BridgeWebView bridgeWebView) {
        Bundle arguments = getArguments();
        boolean z10 = false;
        if (arguments != null) {
            z10 = arguments.getBoolean("nested_scroll_intercept", false);
        }
        if (z10 && bridgeWebView != null) {
            bridgeWebView.setOnTouchListener(new d(bridgeWebView));
        }
    }

    private final void f0(String str) {
        this.f55069e = LoadStatus.SUCCESS;
        Z0(str, System.currentTimeMillis() - this.f55078n);
    }

    private final BridgeWebView g0() {
        if (C0()) {
            return TWebViewAdCacheManager.f55093a.f(n0(), getContext());
        }
        return com.transsion.lib_web.cache.a.f55099a.c(n0(), getContext());
    }

    private final void initListener() {
        h0().f61697b.setOnClickListener(new gm.b(this));
        h0().f61698c.setOnClickListener(new gm.c(this));
        h0().f61699d.setOnClickListener(new gm.d(this));
    }

    private final void p0(String str, int i11) {
        this.f55069e = LoadStatus.FAILED;
        Y0(n0(), i11, str);
    }

    private final void q0(boolean z10) {
        h0();
        if (z10) {
            h0().f61700e.setVisibility(8);
        } else {
            h0().f61700e.setVisibility(0);
        }
    }

    private final void r0() {
        boolean z10;
        boolean z11;
        int i11;
        boolean z12;
        boolean z13;
        int i12;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z10 = arguments.getBoolean(WebConstants.FIELD_STATUS_BAR_HIDDEN, false);
        } else {
            z10 = false;
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            z11 = arguments2.getBoolean(WebConstants.FIELD_TOOL_BAR_HIDDEN, false);
        } else {
            z11 = false;
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i11 = arguments3.getInt(WebConstants.BOTTOM_MARGIN, 0);
        } else {
            i11 = 0;
        }
        hm.a h02 = h0();
        h02.getRoot().setFitsSystemWindows(!z10);
        if (i11 > 0) {
            ViewGroup.LayoutParams layoutParams = h02.f61704i.getLayoutParams();
            Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.bottomMargin = i11;
            h02.f61704i.setLayoutParams(bVar);
        }
        e0(o0());
        boolean a11 = gm.e.f61579a.a(n0());
        if (z11 || a11) {
            z12 = true;
        } else {
            z12 = false;
        }
        q0(z12);
        i.f61582a.c(getClassTag() + " --> initLayout() --> statusBarHide = " + z10 + " --> isFieldToolBarHidden = " + z11 + " -- bottomMargin = " + i11 + " --> hideNavigationBar = " + a11);
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            z13 = arguments4.getBoolean(WebConstants.NEED_HEADER, false);
        } else {
            z13 = false;
        }
        if (z13) {
            View view = h0().f61702g;
            view.getLayoutParams().height = a0.a(80.0f);
            Bundle arguments5 = getArguments();
            if (arguments5 != null) {
                i12 = arguments5.getInt(WebConstants.HEADER_BG);
            } else {
                i12 = 0;
            }
            if (i12 != 0) {
                view.setBackgroundResource(i12);
            }
            view.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(BaseLibWebFragment baseLibWebFragment, View view) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        FragmentActivity activity = baseLibWebFragment.getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.l();
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(BaseLibWebFragment baseLibWebFragment, View view) {
        FragmentActivity activity = baseLibWebFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(BaseLibWebFragment baseLibWebFragment, View view) {
        baseLibWebFragment.f55079o.setReload(true);
        BridgeWebView o02 = baseLibWebFragment.o0();
        if (o02 != null) {
            o02.reload();
        }
    }

    private final void v0(BridgeWebView bridgeWebView) {
        if (bridgeWebView != null) {
            bridgeWebView.setWebChromeClient(new e(this));
        }
    }

    private final void w0(BridgeWebView bridgeWebView) {
        if (bridgeWebView != null) {
            bridgeWebView.addJavascriptInterface(new b(), "MBPreDownloadAndroidInterface");
        }
    }

    private final void x0(boolean z10) {
        w0(o0());
        v0(o0());
        z0(o0());
        T0(o0());
        BridgeWebView bridgeWebView = this.f55076l;
        if (bridgeWebView != null) {
            d0(bridgeWebView);
        }
        if (!z10) {
            b0(o0());
        }
        A0();
        BridgeWebView o02 = o0();
        if (o02 != null) {
            o02.addJavascriptInterface(new f(o02, this), "MbOkSpinJsBridge");
        }
        FileDownloadTaskManager.f55104a.h().a(n0());
        this.f55070f.setOriginUrl(n0());
        if (D0(n0())) {
            i.f61582a.e("initWebView() --> 懒加载，不执行加载数据操作");
        } else {
            E0();
        }
    }

    static /* synthetic */ void y0(BaseLibWebFragment baseLibWebFragment, boolean z10, int i11, Object obj) {
        if (obj == null) {
            if ((i11 & 1) != 0) {
                z10 = false;
            }
            baseLibWebFragment.x0(z10);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initWebView");
    }

    private final void z0(BridgeWebView bridgeWebView) {
        if (bridgeWebView != null) {
            bridgeWebView.setWebViewClient(new g(this, bridgeWebView));
        }
    }

    public boolean C0() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("isAd");
        }
        return false;
    }

    public void G0() {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
            View decorView = activity.getWindow().getDecorView();
            Intrinsics.f(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
            ((FrameLayout) decorView).removeView(this.f55065a);
            this.f55065a = null;
            this.f55072h = null;
            ImmersionBar.with((Activity) activity).hideBar(BarHide.FLAG_SHOW_BAR).init();
            activity.setRequestedOrientation(this.f55075k);
            WebChromeClient.CustomViewCallback customViewCallback = this.f55074j;
            Intrinsics.e(customViewCallback);
            customViewCallback.onCustomViewHidden();
            this.f55074j = null;
        }
    }

    public void H0(WebView webView, int i11) {
        int i12;
        Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        ProgressBar progressBar = h0().f61701f;
        if (i11 == 100) {
            i12 = 8;
        } else {
            h0().f61701f.setProgress(i11);
            i12 = 0;
        }
        progressBar.setVisibility(i12);
    }

    public void I0(WebView webView, String str) {
        Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(str, CampaignEx.JSON_KEY_TITLE);
        h0().f61703h.setText(str);
    }

    public void J0(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        FrameLayout frameLayout;
        if (this.f55072h == null) {
            FragmentActivity activity = getActivity();
            if (activity != null && !activity.isDestroyed() && !activity.isFinishing()) {
                this.f55072h = view;
                this.f55073i = activity.getWindow().getDecorView().getSystemUiVisibility();
                this.f55075k = activity.getRequestedOrientation();
                this.f55074j = customViewCallback;
                View decorView = activity.getWindow().getDecorView();
                if (decorView instanceof FrameLayout) {
                    frameLayout = (FrameLayout) decorView;
                } else {
                    frameLayout = null;
                }
                FrameLayout frameLayout2 = new FrameLayout(activity);
                frameLayout2.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
                frameLayout2.addView(this.f55072h, new FrameLayout.LayoutParams(-1, -1));
                this.f55065a = frameLayout2;
                if (frameLayout != null) {
                    frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
                }
                ImmersionBar.with((Activity) activity).hideBar(BarHide.FLAG_HIDE_BAR).init();
                activity.setRequestedOrientation(6);
            }
        } else if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
    }

    public void K0(WebView webView, String str) {
        Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(str, "url");
        i iVar = i.f61582a;
        iVar.c("onWebViewClientPageFinished " + str);
        if (this.f55069e == LoadStatus.LOADING) {
            f0(str);
        }
    }

    public void L0(WebView webView, String str, Bitmap bitmap) {
        Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(str, "url");
        i iVar = i.f61582a;
        iVar.c("onWebViewClientPageStarted " + str);
        this.f55069e = LoadStatus.LOADING;
        this.f55078n = System.currentTimeMillis();
        B0(webView);
    }

    public void M0(WebView webView, int i11, String str, String str2) {
        if (this.f55069e == LoadStatus.LOADING) {
            p0("WebResourceError: " + str, -1);
        }
    }

    public void N0(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        Intrinsics.h(webResourceRequest, "request");
        Intrinsics.h(webResourceError, "error");
        if (this.f55069e == LoadStatus.LOADING) {
            p0(webResourceError.getDescription().toString(), webResourceError.getErrorCode());
        }
    }

    public void O0(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Intrinsics.h(webResourceRequest, "request");
        Intrinsics.h(webResourceResponse, "errorResponse");
        if (this.f55069e == LoadStatus.LOADING && webResourceRequest.isForMainFrame()) {
            p0(webResourceResponse.getReasonPhrase(), webResourceResponse.getStatusCode());
        }
    }

    /* access modifiers changed from: protected */
    public final boolean Q0() {
        BridgeWebView g02;
        if (!this.f55077m) {
            BridgeWebView bridgeWebView = this.f55076l;
            if (bridgeWebView == null) {
                return false;
            }
            bridgeWebView.reload();
            return true;
        } else if (!isAdded() || getView() == null || (g02 = g0()) == null) {
            return false;
        } else {
            this.f55077m = false;
            this.f55069e = LoadStatus.INIT;
            this.f55080p = false;
            this.f55076l = g02;
            h0().f61704i.addView(g02);
            e0(g02);
            x0(true);
            return true;
        }
    }

    public final void R0(hm.a aVar) {
        Intrinsics.h(aVar, "<set-?>");
        this.f55066b = aVar;
    }

    public final void S0(LoadStatus loadStatus) {
        Intrinsics.h(loadStatus, "<set-?>");
        this.f55069e = loadStatus;
    }

    public final void V0(BridgeWebView bridgeWebView) {
        this.f55076l = bridgeWebView;
    }

    public final void W0(gm.f fVar) {
        Intrinsics.h(fVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55071g = fVar;
    }

    public final void X0(String str) {
        this.f55068d = str;
    }

    public void Y0(String str, int i11, String str2) {
        i iVar = i.f61582a;
        iVar.e("trackError --> errorCode = " + i11 + " --> url = " + str + " --> errorMsg = " + str2);
        this.f55079o.setError_code(Integer.valueOf(i11));
        this.f55079o.setError_msg(str2);
    }

    public void Z0(String str, long j11) {
        i iVar = i.f61582a;
        iVar.e("trackEvent --> loadTime = " + j11 + " --> url = " + str);
        this.f55079o.setLoad_time(Long.valueOf(j11));
        if (this.f55069e == LoadStatus.SUCCESS) {
            this.f55079o.setLoadSuccess(true);
        }
    }

    public void c0(FragmentActivity fragmentActivity, String str, String str2, String str3, long j11, String str4) {
        Intrinsics.h(fragmentActivity, "requireActivity");
        Intrinsics.h(str, "tag");
        Intrinsics.h(str4, "originalUrl");
    }

    public abstract void d0(BridgeWebView bridgeWebView);

    public final String getClassTag() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final hm.a h0() {
        hm.a aVar = this.f55066b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.z("binding");
        return null;
    }

    public List i0() {
        return CollectionsKt.l();
    }

    public final LoadInfoStats j0() {
        return this.f55079o;
    }

    public final LoadUrlData k0() {
        return this.f55070f;
    }

    public final BridgeWebView l0() {
        return this.f55076l;
    }

    public final com.transsion.lib_web.zip.loader.d m0() {
        return this.f55067c;
    }

    public String n0() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("url")) == null) {
            return "";
        }
        return string;
    }

    public final BridgeWebView o0() {
        if (this.f55077m) {
            return null;
        }
        if (this.f55076l == null) {
            this.f55076l = g0();
        }
        return this.f55076l;
    }

    public void onConnected(Network network, NetworkCapabilities networkCapabilities) {
        Intrinsics.h(network, "network");
        Intrinsics.h(networkCapabilities, "networkCapabilities");
    }

    public void onCreate(Bundle bundle) {
        boolean z10;
        super.onCreate(bundle);
        if (!C0() || !TWebViewAdCacheManager.f55093a.i(n0())) {
            z10 = false;
        } else {
            z10 = true;
        }
        this.f55080p = z10;
        this.f55076l = o0();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        R0(hm.a.c(layoutInflater));
        return h0().getRoot();
    }

    public void onDestroy() {
        super.onDestroy();
        com.transsion.lib_web.download_render.utils.a.f55142a.n();
        FileDownloadTaskManager.f55104a.h().b();
        m.f34545a.m(this);
        this.f55071g = null;
        i iVar = i.f61582a;
        String classTag = getClassTag();
        iVar.d(classTag + " --> onDestroy()");
    }

    public void onDestroyView() {
        super.onDestroyView();
        BridgeWebView bridgeWebView = this.f55076l;
        if (bridgeWebView != null) {
            bridgeWebView.removeJavascriptInterface("MBPreDownloadAndroidInterface");
        }
        BridgeWebView bridgeWebView2 = this.f55076l;
        if (bridgeWebView2 != null) {
            bridgeWebView2.removeJavascriptInterface("MbOkSpinJsBridge");
        }
        BridgeWebView bridgeWebView3 = this.f55076l;
        if (bridgeWebView3 != null) {
            if (C0()) {
                TWebViewAdCacheManager.f55093a.l(bridgeWebView3, n0());
            } else {
                com.transsion.lib_web.cache.a.f55099a.b(bridgeWebView3);
            }
        }
        this.f55076l = null;
    }

    public void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!z10) {
            E0();
        }
    }

    public void onResume() {
        super.onResume();
        E0();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        if (this.f55076l == null) {
            i.f61582a.d("onViewCreated() --> mWebView 为 null，设备不支持 WebView，关闭页面");
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        h0().f61704i.addView(this.f55076l);
        r0();
        initListener();
        y0(this, false, 1, (Object) null);
        m.f34545a.l(this);
    }

    /* compiled from: source */
    public static final class g extends WebViewClient {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BaseLibWebFragment f55089a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BridgeWebView f55090b;

        g(BaseLibWebFragment baseLibWebFragment, BridgeWebView bridgeWebView) {
            this.f55089a = baseLibWebFragment;
            this.f55090b = bridgeWebView;
        }

        public void onPageFinished(WebView webView, String str) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(str, "url");
            super.onPageFinished(webView, str);
            com.transsion.lib_web.download_render.utils.a aVar = com.transsion.lib_web.download_render.utils.a.f55142a;
            String originUrl = this.f55089a.k0().getOriginUrl();
            String originalUrl = webView.getOriginalUrl();
            if (originalUrl == null) {
                originalUrl = "";
            }
            aVar.k(originUrl, originalUrl, this.f55090b.getProgress());
            this.f55089a.K0(webView, str);
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(str, "url");
            super.onPageStarted(webView, str, bitmap);
            this.f55089a.L0(webView, str, bitmap);
        }

        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
            this.f55089a.M0(webView, i11, str, str2);
        }

        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(webResourceRequest, "request");
            Intrinsics.h(webResourceResponse, "errorResponse");
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            this.f55089a.O0(webView, webResourceRequest, webResourceResponse);
        }

        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            this.f55089a.f55077m = true;
            this.f55089a.S0(LoadStatus.FAILED);
            if (this.f55089a.l0() == webView) {
                this.f55089a.V0((BridgeWebView) null);
            }
            gm.n nVar = gm.n.f61586a;
            String classTag = this.f55089a.getClassTag();
            boolean c11 = nVar.c(webView, renderProcessGoneDetail, classTag + "_visible");
            this.f55089a.P0(renderProcessGoneDetail);
            return c11;
        }

        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            WebResourceResponse a11;
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(webResourceRequest, "request");
            com.transsion.lib_web.zip.loader.d m02 = this.f55089a.m0();
            if (m02 == null || (a11 = m02.a(webResourceRequest)) == null) {
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }
            return a11;
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(str, "url");
            if (!Intrinsics.c(str, "yy://__QUEUE_MESSAGE__")) {
                this.f55089a.k0().setOriginUrl(str);
            }
            if (h.f61581a.a(str, this.f55089a.getContext())) {
                return true;
            }
            if (!StringsKt.W(str, "http", false, 2, (Object) null) || this.f55089a.f55071g == null) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            gm.f Z = this.f55089a.f55071g;
            if (Z == null) {
                return true;
            }
            Z.a(str);
            return true;
        }

        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Intrinsics.h(webView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(webResourceRequest, "request");
            Intrinsics.h(webResourceError, "error");
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            this.f55089a.N0(webView, webResourceRequest, webResourceError);
        }

        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String str;
            Uri url;
            if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (str = url.toString()) == null) {
                str = "";
            }
            if (!Intrinsics.c(str, "yy://__QUEUE_MESSAGE__")) {
                this.f55089a.k0().setOriginUrl(str);
            }
            if (h.f61581a.a(str, this.f55089a.getContext())) {
                return true;
            }
            if (!StringsKt.W(str, "http", false, 2, (Object) null) || this.f55089a.f55071g == null) {
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
            gm.f Z = this.f55089a.f55071g;
            if (Z == null) {
                return true;
            }
            Z.a(str);
            return true;
        }
    }

    public void onConnected() {
        n.a.a(this);
    }

    public void onDisconnected() {
    }

    public void P0(RenderProcessGoneDetail renderProcessGoneDetail) {
    }
}
