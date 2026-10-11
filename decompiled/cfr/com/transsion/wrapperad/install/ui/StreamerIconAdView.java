/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install.ui;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.blankj.utilcode.util.a0;
import com.blankj.utilcode.util.y;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.icon.BiddingWrapperIconView;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.ad.scene.d;
import com.transsion.wrapperad.R$id;
import com.transsion.wrapperad.R$layout;
import com.transsion.wrapperad.install.ui.StreamerIconAdView$a;
import com.transsion.wrapperad.install.ui.StreamerIconAdView$b;
import com.transsion.wrapperad.install.ui.StreamerIconAdView$showAdView$4;
import com.transsion.wrapperad.install.ui.StreamerIconAdView$startCountDownIfNeeded$1;
import com.transsion.wrapperad.install.ui.g;
import com.transsion.wrapperad.install.ui.h;
import com.transsion.wrapperad.install.ui.i;
import com.transsion.wrapperad.install.ui.j;
import di.a;
import fy.c;
import ii.b;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.t1$a;
import lg.a$a;

public final class StreamerIconAdView
extends FrameLayout {
    public static final StreamerIconAdView$a Companion;
    private static long m;
    private View a;
    private BiddingWrapperIconView b;
    private View c;
    private BiddingWrapperIconBean d;
    private final BiddingIconAdManager e;
    private final c f;
    private boolean g;
    private t1 h;
    private final String i;
    private final Lazy j;
    private final Lazy k;
    private final a l;

    static {
        StreamerIconAdView$a streamerIconAdView$a;
        Companion = streamerIconAdView$a = new StreamerIconAdView$a(null);
    }

    public StreamerIconAdView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public StreamerIconAdView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public StreamerIconAdView(Context context, AttributeSet object, int n8) {
        Intrinsics.h(context, "context");
        super(context, (AttributeSet)object, n8);
        this.e = object = new BiddingIconAdManager();
        this.f = object = new c(context);
        this.i = "StreamerIconAdScene";
        object = new g(this);
        this.j = object = LazyKt.b((Function0)object);
        object = new h(this);
        this.k = object = LazyKt.b((Function0)object);
        this.l = object = new StreamerIconAdView$b(this, context);
    }

    public /* synthetic */ StreamerIconAdView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(StreamerIconAdView streamerIconAdView, Activity activity, View view) {
        StreamerIconAdView.k(streamerIconAdView, activity, view);
    }

    public static final /* synthetic */ void access$cancelCountDown(StreamerIconAdView streamerIconAdView) {
        streamerIconAdView.e();
    }

    public static final /* synthetic */ void access$closeAd(StreamerIconAdView streamerIconAdView, Activity activity, boolean bl) {
        streamerIconAdView.f(activity, bl);
    }

    public static final /* synthetic */ void access$dismissCoordinator(StreamerIconAdView streamerIconAdView, boolean bl) {
        streamerIconAdView.h(bl);
    }

    public static final /* synthetic */ a access$getAdListener$p(StreamerIconAdView streamerIconAdView) {
        return streamerIconAdView.l;
    }

    public static final /* synthetic */ BiddingIconAdManager access$getAdManager$p(StreamerIconAdView streamerIconAdView) {
        return streamerIconAdView.e;
    }

    public static final /* synthetic */ String access$getClassTag(StreamerIconAdView streamerIconAdView) {
        return streamerIconAdView.getClassTag();
    }

    public static final /* synthetic */ int access$getCountDownSeconds(StreamerIconAdView streamerIconAdView) {
        return streamerIconAdView.getCountDownSeconds();
    }

    public static final /* synthetic */ BiddingWrapperIconView access$getIconView$p(StreamerIconAdView streamerIconAdView) {
        return streamerIconAdView.b;
    }

    public static final /* synthetic */ String access$getSceneId$p(StreamerIconAdView streamerIconAdView) {
        return streamerIconAdView.i;
    }

    public static final /* synthetic */ c access$getViewBinderProvider$p(StreamerIconAdView streamerIconAdView) {
        return streamerIconAdView.f;
    }

    public static final /* synthetic */ BiddingWrapperIconBean access$getWrapperIconBean$p(StreamerIconAdView streamerIconAdView) {
        return streamerIconAdView.d;
    }

    public static final /* synthetic */ void access$setLastShowTimestamp$cp(long l8) {
        m = l8;
    }

    public static final /* synthetic */ void access$setShowingNotified$p(StreamerIconAdView streamerIconAdView, boolean bl) {
        streamerIconAdView.g = bl;
    }

    public static final /* synthetic */ void access$setWrapperIconBean$p(StreamerIconAdView streamerIconAdView, BiddingWrapperIconBean biddingWrapperIconBean) {
        streamerIconAdView.d = biddingWrapperIconBean;
    }

    public static final /* synthetic */ void access$startCountDownIfNeeded(StreamerIconAdView streamerIconAdView, AppCompatActivity appCompatActivity) {
        streamerIconAdView.n(appCompatActivity);
    }

    public static /* synthetic */ Unit b(StreamerIconAdView streamerIconAdView) {
        return StreamerIconAdView.l(streamerIconAdView);
    }

    public static /* synthetic */ int c(StreamerIconAdView streamerIconAdView) {
        return StreamerIconAdView.g(streamerIconAdView);
    }

    public static /* synthetic */ boolean d(StreamerIconAdView streamerIconAdView) {
        return StreamerIconAdView.m(streamerIconAdView);
    }

    private final void e() {
        t1 t12 = this.h;
        if (t12 != null) {
            int n8 = 1;
            t1$a.b(t12, null, n8, null);
        }
        this.h = null;
    }

    private final void f(Activity activity, boolean bl) {
        this.e();
        this.setVisibility(8);
        this.e.I();
        this.h(true);
        this.i(activity, bl);
        this.d = null;
    }

    private static final int g(StreamerIconAdView object) {
        Object object2 = com.transsion.ad.scene.d.a;
        object = ((StreamerIconAdView)object).i;
        int n8 = (object = ((d)object2).b((String)object)) != null && (object = ((JsonObject)object).get((String)(object2 = "delayClose"))) != null ? ((JsonElement)object).getAsInt() : 15;
        return n8;
    }

    private final String getClassTag() {
        String string2 = StreamerIconAdView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final int getCountDownSeconds() {
        return ((Number)this.k.getValue()).intValue();
    }

    private final boolean getShowClose() {
        return (Boolean)this.j.getValue();
    }

    private final void h(boolean bl) {
        boolean bl2 = this.g;
        if (bl2) {
            bl2 = false;
            this.g = false;
            b b9 = ii.b.a;
            String string2 = this.i;
            b9.e(string2, bl);
        }
        this.setVisibility(8);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void i(Activity object, boolean bl) {
        block2: {
            Serializable serializable;
            Object object2;
            int n8;
            Object object3;
            block5: {
                block6: {
                    block3: {
                        block4: {
                            object3 = this.d;
                            if (object3 == null) break block2;
                            int n9 = ((BiddingWrapperIconBean)object3).getType();
                            n8 = 1;
                            object2 = "";
                            if (n9 == n8) break block3;
                            n8 = 2;
                            if (n9 == n8) break block4;
                            object3 = new Pair(object2, object2);
                            break block5;
                        }
                        if ((object3 = ((BiddingWrapperIconBean)object3).getNativeInfo()) != null && (object3 = ((TAdNativeInfo)object3).getPackageName()) != null) {
                            object2 = object3;
                        }
                        object3 = "hisavana";
                        serializable = new Pair(object3, object2);
                        break block6;
                    }
                    if ((object3 = ((BiddingWrapperIconBean)object3).getRecommendInfo()) != null && (object3 = ((RecommendInfo)object3).getPackageName()) != null) {
                        object2 = object3;
                    }
                    object3 = "ps";
                    serializable = new Pair(object3, object2);
                }
                object3 = serializable;
            }
            object = object.getClass().getSimpleName();
            serializable = new HashMap();
            object2 = this.i;
            serializable.put("dialog_name", object2);
            serializable.put("page_name", object);
            Object object4 = ((Pair)object3).getFirst();
            serializable.put("ad_source", object4);
            object3 = ((Pair)object3).getSecond();
            serializable.put("package_name", object3);
            String string2 = String.valueOf(bl);
            serializable.put("is_auto_close", string2);
            object = ri.c.a;
            string2 = this.i;
            int n10 = 106;
            object3 = n10;
            n8 = 6;
            ((ri.c)object).c(string2, (Map)((Object)serializable), (Integer)object3, n8);
        }
    }

    private final void j(Activity object) {
        boolean bl;
        int n8 = 0;
        Object object2 = null;
        Object object3 = null;
        if (object != null && !(bl = ((Activity)object).isFinishing()) && !(bl = ((Activity)object).isDestroyed())) {
            int n9;
            Object object4 = this.a;
            if (object4 == null) {
                object4 = LayoutInflater.from(this.getContext());
                n9 = R$layout.streamer_icon_ad_container_layout;
                this.a = object4 = ((LayoutInflater)object4).inflate(n9, null);
                this.addView((View)object4);
                object4 = this.a;
                if (object4 != null) {
                    n9 = R$id.iconView;
                    object4 = (BiddingWrapperIconView)((View)object4).findViewById(n9);
                } else {
                    bl = false;
                    object4 = null;
                }
                this.b = object4;
                object4 = this.a;
                if (object4 != null) {
                    n9 = R$id.ivClose;
                    object4 = ((View)object4).findViewById(n9);
                } else {
                    bl = false;
                    object4 = null;
                }
                this.c = object4;
                if (object4 != null) {
                    n9 = this.getShowClose() ? 1 : 0;
                    if (n9 == 0) {
                        n8 = 8;
                    }
                    ((View)object4).setVisibility(n8);
                }
                if ((object2 = this.c) != null) {
                    object4 = new i(this, (Activity)object);
                    ((View)object2).setOnClickListener((View.OnClickListener)object4);
                }
            }
            if ((object = this.d) != null) {
                boolean bl2;
                long l8;
                object4 = lg.a.a;
                object2 = this.getClassTag();
                Object object5 = new StringBuilder();
                ((StringBuilder)object5).append((String)object2);
                ((StringBuilder)object5).append(" --> showAdView() --> \u590d\u7528\u7f13\u5b58\u5e7f\u544a\uff0c\u8df3\u8fc7\u8bf7\u6c42");
                String string2 = ((StringBuilder)object5).toString();
                int n10 = 4;
                object5 = "StreamerIcon";
                Object var11_15 = null;
                a$a.f((a$a)object4, (String)object5, string2, false, n10, null);
                object2 = this.b;
                if (object2 != null) {
                    object4 = this.e;
                    object5 = this.f;
                    ((BiddingWrapperIconView)object2).showData((BiddingIconAdManager)object4, (BiddingWrapperIconBean)object, (r)object5);
                }
                m = l8 = System.currentTimeMillis();
                this.g = bl2 = true;
                object = ii.b.a;
                object2 = this.i;
                object4 = new j(this);
                ((b)object).f((String)object2, (Function0)object4);
                object = this.getContext();
                n8 = object instanceof AppCompatActivity;
                if (n8 != 0) {
                    object3 = object;
                    object3 = (AppCompatActivity)object;
                }
                if (object3 != null) {
                    this.n((AppCompatActivity)object3);
                }
                return;
            }
            object4 = lg.a.a;
            object = this.getClassTag();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(" --> showAdView() --> \u5f00\u59cb\u52a0\u8f7d\u5e7f\u544a");
            String string3 = ((StringBuilder)object2).toString();
            int n11 = 4;
            String string4 = "StreamerIcon";
            StreamerIconAdView$showAdView$4 streamerIconAdView$showAdView$4 = null;
            a$a.f((a$a)object4, string4, string3, false, n11, null);
            object = this.getContext();
            n8 = object instanceof AppCompatActivity;
            if (n8 != 0) {
                object = (AppCompatActivity)object;
            } else {
                boolean bl3 = false;
                object = null;
            }
            if (object != null && (object4 = v.a((u)object)) != null) {
                streamerIconAdView$showAdView$4 = new StreamerIconAdView$showAdView$4(this, null);
                n11 = 3;
                n9 = 0;
                string4 = null;
                string3 = null;
                kotlinx.coroutines.i.d((n0)object4, null, null, streamerIconAdView$showAdView$4, n11, null);
            }
            return;
        }
        object = ii.b.a;
        String string5 = this.i;
        ii.b.d((b)object, string5, false, 2, null);
    }

    private static final void k(StreamerIconAdView streamerIconAdView, Activity activity, View object) {
        a$a a$a = lg.a.a;
        object = streamerIconAdView.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> closeView clicked --> \u7528\u6237\u624b\u52a8\u5173\u95ed\u5e7f\u544a");
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "StreamerIcon", string2, false, 4, null);
        streamerIconAdView.e();
        streamerIconAdView.f(activity, false);
    }

    private static final Unit l(StreamerIconAdView object) {
        Object object2 = lg.a.a;
        String string2 = ((StreamerIconAdView)object).getClassTag();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> \u9ad8\u4f18\u62a2\u5360\uff0c\u5173\u95ed\u5e7f\u544a");
        charSequence = charSequence.toString();
        a$a.f((a$a)object2, "StreamerIcon", (String)charSequence, false, 4, null);
        ((StreamerIconAdView)object).e();
        ((View)object).setVisibility(8);
        ((StreamerIconAdView)object).g = false;
        object2 = ii.b.a;
        object = ((StreamerIconAdView)object).i;
        ((b)object2).e((String)object, true);
        return Unit.a;
    }

    private static final boolean m(StreamerIconAdView object) {
        Object object2 = com.transsion.ad.scene.d.a;
        object = ((StreamerIconAdView)object).i;
        boolean bl = (object = ((d)object2).b((String)object)) != null && (object = ((JsonObject)object).get((String)(object2 = "showClose"))) != null ? ((JsonElement)object).getAsBoolean() : true;
        return bl;
    }

    private final void n(AppCompatActivity object) {
        int n8 = this.getCountDownSeconds();
        if (n8 <= 0) {
            return;
        }
        t1 t12 = this.h;
        if (t12 != null) {
            int n9 = 1;
            t1$a.b(t12, null, n9, null);
        }
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)object);
        StreamerIconAdView$startCountDownIfNeeded$1 streamerIconAdView$startCountDownIfNeeded$1 = new StreamerIconAdView$startCountDownIfNeeded$1(this, (AppCompatActivity)object, null);
        this.h = object = kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, streamerIconAdView$startCountDownIfNeeded$1, 3, null);
    }

    private final void o(int n8) {
        ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.width = n8;
        this.setLayoutParams(layoutParams);
    }

    public final void onActivityPause() {
        a$a a$a = lg.a.a;
        String string2 = this.getClassTag();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> onActivityPause");
        charSequence = charSequence.toString();
        int n8 = 4;
        string2 = "StreamerIcon";
        a$a.f(a$a, string2, (String)charSequence, false, n8, null);
        int bl = this.getVisibility();
        if (bl == 0) {
            this.e();
            this.setVisibility(8);
            boolean bl2 = true;
            this.h(bl2);
        }
    }

    public final void onActivityResume(Activity activity) {
        Object object = lg.a.a;
        String string2 = this.getClassTag();
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> onActivityResume");
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f((a$a)object, "StreamerIcon", (String)charSequence, false, n8, null);
        this.setVisibility(8);
        object = ii.b.a;
        string2 = this.i;
        boolean bl = ((b)object).a(string2);
        if (!bl) {
            return;
        }
        this.j(activity);
    }

    protected void onConfigurationChanged(Configuration object) {
        CharSequence charSequence = "newConfig";
        Intrinsics.h(object, (String)charSequence);
        super.onConfigurationChanged((Configuration)object);
        int n8 = ((Configuration)object).orientation;
        int n9 = 1;
        float f9 = Float.MIN_VALUE;
        int n10 = 2;
        if (n8 != n9) {
            if (n8 == n10) {
                a$a a$a = lg.a.a;
                object = this.getClassTag();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object);
                object = " --> onConfigurationChanged() --> \u6a2a\u5c4f \u6a21\u5f0f";
                ((StringBuilder)charSequence).append((String)object);
                String string2 = ((StringBuilder)charSequence).toString();
                int n11 = 4;
                String string3 = "StreamerIcon";
                a$a.f(a$a, string3, string2, false, n11, null);
                float f10 = 336.0f;
                n8 = a0.a(f10);
                this.o(n8);
            }
        } else {
            a$a a$a = lg.a.a;
            object = this.getClassTag();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object);
            object = " --> onConfigurationChanged() --> \u7ad6\u5c4f \u6a21\u5f0f";
            ((StringBuilder)charSequence).append((String)object);
            String string4 = ((StringBuilder)charSequence).toString();
            int n12 = 4;
            String string5 = "StreamerIcon";
            a$a.f(a$a, string5, string4, false, n12, null);
            n8 = y.e();
            f9 = 12.0f;
            n9 = a0.a(f9) * n10;
            this.o(n8 -= n9);
        }
    }

    public final void onDestroy() {
        this.e.I();
    }
}

