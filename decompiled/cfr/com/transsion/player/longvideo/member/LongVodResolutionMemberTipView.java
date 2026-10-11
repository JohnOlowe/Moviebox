/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.transsion.ad.strategy.r;
import com.transsion.ad.strategy.r$a;
import com.transsion.ad.strategy.r$a$a;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.player.longvideo.R$string;
import com.transsion.player.longvideo.member.LongVodResolutionMemberTipView$1$1;
import com.transsion.player.longvideo.member.LongVodResolutionMemberTipView$onShowComplete$1;
import com.transsion.player.longvideo.member.LongVodResolutionMemberTipView$showResolutionTip$1;
import com.transsion.player.longvideo.member.LongVodResolutionMemberTipView$startTimer$timerRunnable$1;
import com.transsion.player.longvideo.member.c;
import com.transsion.player.longvideo.member.q;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import go.a;
import go.b;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class LongVodResolutionMemberTipView
extends FrameLayout
implements r$a {
    private LongVodPlayerView a;
    private String b;
    private Integer c;
    private a d;
    private boolean e;
    private long f;
    private final Handler g;

    public LongVodResolutionMemberTipView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public LongVodResolutionMemberTipView(Context object, AttributeSet object2) {
        View.OnClickListener onClickListener;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        Object object3 = Looper.getMainLooper();
        this.g = object2 = new Handler((Looper)object3);
        object2 = LayoutInflater.from((Context)object);
        int n8 = R$layout.long_vod_resolution_member_tip_layout;
        object2 = ((LayoutInflater)object2).inflate(n8, (ViewGroup)this, false);
        this.addView((View)object2);
        n8 = R$id.tvRewardTip;
        object3 = (TextView)((View)object2).findViewById(n8);
        if (object3 != null) {
            onClickListener = new c(this, (Context)object);
            ((View)object3).setOnClickListener(onClickListener);
        }
        if ((object3 = (ImageView)((View)object2).findViewById(n8 = R$id.ivCloseTip)) != null) {
            super(this);
            ((View)object3).setOnClickListener(onClickListener);
        }
        if ((object2 = (TextView)((View)object2).findViewById(n8 = R$id.tvTipText)) != null) {
            object3 = q.a.d();
            int n9 = R$string.long_vod_switch_to_720p_1080p;
            int n10 = 1;
            Object[] objectArray = new Object[n10];
            objectArray[0] = object3;
            object = ((Context)object).getString(n9, objectArray);
            object3 = "getString(...)";
            Intrinsics.g(object, (String)object3);
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    public /* synthetic */ LongVodResolutionMemberTipView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(LongVodResolutionMemberTipView longVodResolutionMemberTipView, Context context, View view) {
        LongVodResolutionMemberTipView.c(longVodResolutionMemberTipView, context, view);
    }

    public static final /* synthetic */ String access$getClassTag(LongVodResolutionMemberTipView longVodResolutionMemberTipView) {
        return longVodResolutionMemberTipView.getClassTag();
    }

    public static final /* synthetic */ a access$getCurBean$p(LongVodResolutionMemberTipView longVodResolutionMemberTipView) {
        return longVodResolutionMemberTipView.d;
    }

    public static final /* synthetic */ long access$getCurrentTimestep$p(LongVodResolutionMemberTipView longVodResolutionMemberTipView) {
        return longVodResolutionMemberTipView.f;
    }

    public static final /* synthetic */ Handler access$getHandler$p(LongVodResolutionMemberTipView longVodResolutionMemberTipView) {
        return longVodResolutionMemberTipView.g;
    }

    public static final /* synthetic */ boolean access$isShowing$p(LongVodResolutionMemberTipView longVodResolutionMemberTipView) {
        return longVodResolutionMemberTipView.e;
    }

    public static final /* synthetic */ void access$setCurBean$p(LongVodResolutionMemberTipView longVodResolutionMemberTipView, a a9) {
        longVodResolutionMemberTipView.d = a9;
    }

    public static final /* synthetic */ void access$setCurrentTimestep$p(LongVodResolutionMemberTipView longVodResolutionMemberTipView, long l8) {
        longVodResolutionMemberTipView.f = l8;
    }

    public static final /* synthetic */ void access$startTimer(LongVodResolutionMemberTipView longVodResolutionMemberTipView) {
        longVodResolutionMemberTipView.e();
    }

    public static /* synthetic */ void b(LongVodResolutionMemberTipView longVodResolutionMemberTipView, View view) {
        LongVodResolutionMemberTipView.d(longVodResolutionMemberTipView, view);
    }

    private static final void c(LongVodResolutionMemberTipView longVodResolutionMemberTipView, Context context, View object) {
        boolean bl;
        LongVodResolutionMemberTipView$1$1 longVodResolutionMemberTipView$1$1;
        int n8;
        String string2;
        object = new LinkedHashMap();
        object.put("module_name", "go_ad_free");
        Object object2 = longVodResolutionMemberTipView.d;
        object2 = object2 != null ? ((a)object2).o() : null;
        object.put("subject_id", object2);
        object2 = hj.i.a;
        Object object3 = longVodResolutionMemberTipView.b;
        if (object3 == null) {
            object3 = "vip_resolution";
        }
        ((hj.i)object2).p((String)object3, (Map)object);
        object = ok.c.a;
        object2 = longVodResolutionMemberTipView.getClassTag();
        object3 = longVodResolutionMemberTipView.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> tvRewardTip.setOnClickListener{} --> target = ");
        stringBuilder.append(object3);
        object2 = stringBuilder.toString();
        ((ok.c)object).a((String)object2);
        object = longVodResolutionMemberTipView.a;
        if (object != null) {
            string2 = String.valueOf(longVodResolutionMemberTipView.c);
            n8 = 5;
            stringBuilder = null;
            longVodResolutionMemberTipView$1$1 = null;
            object3 = object2;
            object2 = new b(false, string2, null, n8, null);
            object3 = "LongVodResolutionMemberTipView";
            ((LongVodPlayerView)object).showResolutionIntercept((b)object2, (String)object3);
        }
        if ((context = (bl = context instanceof AppCompatActivity) ? (AppCompatActivity)context : null) != null && (object3 = v.a((u)((Object)context))) != null) {
            longVodResolutionMemberTipView$1$1 = new LongVodResolutionMemberTipView$1$1(longVodResolutionMemberTipView, null);
            n8 = 3;
            stringBuilder = null;
            string2 = null;
            i.d((n0)object3, null, null, longVodResolutionMemberTipView$1$1, n8, null);
        }
    }

    private static final void d(LongVodResolutionMemberTipView longVodResolutionMemberTipView, View view) {
        longVodResolutionMemberTipView.setVisibility(8);
    }

    private final void e() {
        LongVodResolutionMemberTipView$startTimer$timerRunnable$1 longVodResolutionMemberTipView$startTimer$timerRunnable$1 = new LongVodResolutionMemberTipView$startTimer$timerRunnable$1(this);
        this.g.post(longVodResolutionMemberTipView$startTimer$timerRunnable$1);
    }

    private final String getClassTag() {
        String string2 = LongVodResolutionMemberTipView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void destroy() {
        r.a.n(this);
        this.g.removeCallbacksAndMessages(null);
    }

    public double getVisibilityThreshold() {
        return r$a$a.a(this);
    }

    public View getVisibilityView() {
        return this;
    }

    public final void onShowComplete() {
        LifecycleCoroutineScope lifecycleCoroutineScope;
        Context context = this.getContext();
        boolean bl = context instanceof AppCompatActivity;
        context = bl ? (AppCompatActivity)context : null;
        if (context != null && (lifecycleCoroutineScope = v.a((u)((Object)context))) != null) {
            LongVodResolutionMemberTipView$onShowComplete$1 longVodResolutionMemberTipView$onShowComplete$1 = new LongVodResolutionMemberTipView$onShowComplete$1(this, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, longVodResolutionMemberTipView$onShowComplete$1, n8, null);
        }
    }

    public void onVisibilityChanged(boolean bl) {
        this.e = bl;
    }

    public final void showResolutionTip(boolean n8, a a9, String object, LongVodPlayerView longVodPlayerView, Integer n9) {
        Object object2 = "longVodPlayerView";
        Intrinsics.h(longVodPlayerView, (String)object2);
        if (a9 == null) {
            return;
        }
        this.b = object;
        this.a = longVodPlayerView;
        this.c = n9;
        object = this.getContext();
        boolean bl = object instanceof AppCompatActivity;
        object = bl ? (AppCompatActivity)object : null;
        if (object != null && (object2 = v.a((u)object)) != null) {
            int n10 = n8;
            object = new LongVodResolutionMemberTipView$showResolutionTip$1(a9, this, n8 != 0, n9, null);
            n10 = 3;
            i.d((n0)object2, null, null, (Function2)object, n10, null);
        }
    }
}

