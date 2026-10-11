/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.playeroverlayad;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.transsion.ad.scene.a;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdContainer;
import com.transsion.shorttv.ad.playeroverlayad.b;
import com.transsion.shorttv.ad.playeroverlayad.c;
import com.transsion.shorttv.ad.playeroverlayad.d;
import com.transsion.shorttv.ad.playeroverlayad.e$a;
import com.transsion.shorttv.ad.playeroverlayad.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

public final class e {
    private final String a;
    private final n0 b;
    private final STCommonNativeAdHelper c;
    private ShortTvPlayerOverlayAdContainer d;
    private e7.e e;
    private Long f;
    private long g;

    public e(String string2, n0 n02) {
        Intrinsics.h(string2, "sceneId");
        Intrinsics.h(n02, "lifecycleScope");
        this.a = string2;
        this.b = n02;
        STCommonNativeAdHelper sTCommonNativeAdHelper = new STCommonNativeAdHelper(string2, n02);
        sTCommonNativeAdHelper.r("overlay");
        this.c = sTCommonNativeAdHelper;
    }

    public static /* synthetic */ Unit a(e e9, boolean bl) {
        return com.transsion.shorttv.ad.playeroverlayad.e.n(e9, bl);
    }

    public static /* synthetic */ void b(ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer, e e9) {
        com.transsion.shorttv.ad.playeroverlayad.e.m(shortTvPlayerOverlayAdContainer, e9);
    }

    public static /* synthetic */ void c(e e9, Function0 function0, View view) {
        com.transsion.shorttv.ad.playeroverlayad.e.l(e9, function0, view);
    }

    public static final /* synthetic */ void d(e e9, Long l8) {
        e9.f = l8;
    }

    public static final /* synthetic */ void e(e e9, Function0 function0) {
        e9.o(function0);
    }

    private final void g() {
        e7.e e9 = this.e;
        if (e9 != null) {
            e9.d();
        }
        this.e = null;
    }

    private static final void l(e e9, Function0 function0, View view) {
        e9.o(function0);
    }

    private static final void m(ShortTvPlayerOverlayAdContainer frameLayout, e e9) {
        if ((frameLayout = frameLayout.getNativeAdView()) != null) {
            STCommonNativeAdHelper sTCommonNativeAdHelper = e9.c;
            Object object = com.cloud.sdk.commonutil.util.e.a();
            String string2 = "getContext(...)";
            Intrinsics.g(object, string2);
            f f9 = new f((Context)object);
            object = new d(e9);
            sTCommonNativeAdHelper.s(f9, (NativeWrapperAdView)frameLayout, (Function1)object);
        }
    }

    private static final Unit n(e e9, boolean bl) {
        if (bl) {
            long l8;
            e9.g = l8 = System.currentTimeMillis();
        }
        return Unit.a;
    }

    private final void o(Function0 function0) {
        this.f();
        function0.invoke();
    }

    public final void f() {
        Object object = this.c;
        int n8 = 0;
        int n9 = 1;
        STCommonNativeAdHelper.n((STCommonNativeAdHelper)object, 0, n9, null);
        this.g();
        this.f = null;
        object = this.d;
        if (object != null) {
            ((ShortTvPlayerOverlayAdContainer)object).removeAdView();
        }
        if ((object = this.d) != null) {
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
        this.d = null;
        this.g = 0L;
    }

    public final long h() {
        return this.g;
    }

    public final void i(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.c.q(function1);
    }

    public final void j() {
        this.g();
        ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer = this.d;
        if (shortTvPlayerOverlayAdContainer != null) {
            shortTvPlayerOverlayAdContainer.removeAdView();
        }
        if ((shortTvPlayerOverlayAdContainer = this.d) != null) {
            int n8 = 8;
            shortTvPlayerOverlayAdContainer.setVisibility(n8);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void k(ShortTvPlayerOverlayAdContainer view, Function0 function0) {
        block8: {
            long l8;
            Object object;
            e$a e$a;
            block7: {
                long l9;
                Object object2;
                Intrinsics.h(view, "adContainerView");
                Intrinsics.h(function0, "timerEndCallback");
                e$a = null;
                view.setVisibility(0);
                view.bringToFront();
                object = ((ShortTvPlayerOverlayAdContainer)view).getCloseView();
                if (object != null) {
                    object2 = new b(this, function0);
                    ((View)object).setOnClickListener((View.OnClickListener)object2);
                }
                ((ShortTvPlayerOverlayAdContainer)view).addAdView();
                object = new c((ShortTvPlayerOverlayAdContainer)view, this);
                view.post((Runnable)object);
                this.d = view;
                this.g();
                object = this.f;
                if (object != null) break block7;
                object = com.transsion.ad.scene.a.a;
                object2 = "ShortTvPlayerOverlayScene";
                int n8 = ((a)object).e((String)object2);
                l8 = n8;
                long l10 = ((Number)(object = Long.valueOf(l8))).longValue();
                long l11 = l10 - (l9 = 0L);
                long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l12 <= 0) {
                    n8 = 0;
                    object = null;
                }
                if (object == null) break block8;
            }
            l8 = (Long)object;
            TextView textView = ((ShortTvPlayerOverlayAdContainer)view).getCountdownView();
            if (textView != null) {
                textView.setVisibility(0);
            }
            long l13 = l8 * 1000L;
            e$a = new e$a(this, (ShortTvPlayerOverlayAdContainer)view, function0, l13);
            this.e = e$a;
            e$a.g();
            return;
        }
        if ((view = ((ShortTvPlayerOverlayAdContainer)view).getCountdownView()) != null) {
            int n9 = 8;
            view.setVisibility(n9);
        }
    }
}

