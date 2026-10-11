/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.therouter.TheRouter;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.memberapi.IPremiumApi$a;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.VideoContentInterceptView$a;
import com.transsion.player.longvideo.intercept.VideoPremiumInterceptView;
import com.transsion.player.longvideo.intercept.VideoResolutionRatioInterceptView;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.m0;
import go.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class VideoContentInterceptView
extends FrameLayout {
    private VideoPremiumInterceptView a;
    private VideoResolutionRatioInterceptView b;

    public VideoContentInterceptView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public VideoContentInterceptView(Context object, AttributeSet attributeSet) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet);
        object = new m0();
        this.setOnClickListener((View.OnClickListener)object);
    }

    public /* synthetic */ VideoContentInterceptView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(View view) {
        VideoContentInterceptView.b(view);
    }

    private static final void b(View view) {
    }

    private final String getClassTag() {
        String string2 = PlaybackInterceptionManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void onShowPremium(PlaybackInterceptionManager object, a objectArray) {
        String string2;
        Object object2;
        Intrinsics.h(object, "interceptionManager");
        this.removeAllViews();
        this.setVisibility(0);
        VideoPremiumInterceptView videoPremiumInterceptView = this.a;
        String string3 = "getContext(...)";
        if (videoPremiumInterceptView == null) {
            object2 = this.getContext();
            Intrinsics.g(object2, string3);
            int n8 = 2;
            string2 = null;
            this.a = videoPremiumInterceptView = new VideoPremiumInterceptView((Context)object2, null, n8, null);
        }
        if ((videoPremiumInterceptView = this.a) != null) {
            videoPremiumInterceptView.setInterceptionManager((PlaybackInterceptionManager)object);
        }
        if ((object = this.a) != null) {
            ((VideoPremiumInterceptView)object).setLongVdPlayerBean((a)objectArray);
        }
        object = this.a;
        this.addView((View)object);
        objectArray = new Object[]{};
        object2 = object = TheRouter.d(IPremiumApi.class, objectArray);
        object2 = (IPremiumApi)object;
        if (object2 != null) {
            Context context = this.getContext();
            Intrinsics.g(context, string3);
            int n9 = 60;
            string2 = "MainDialogInterstitialScene";
            IPremiumApi$a.c((IPremiumApi)object2, context, string2, null, null, null, null, n9, null);
        }
    }

    public final void onShowResolutionRatio(PlaybackRecordTable object, String object2, PlaybackInterceptionManager playbackInterceptionManager, a a9, d d9) {
        Intrinsics.h(playbackInterceptionManager, "interceptionManager");
        this.removeAllViews();
        this.setVisibility(0);
        Object object3 = lg.a.a;
        Object object4 = this.getClassTag();
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object4);
        charSequence.append(" --> onShowResolutionRatio() --> \u5c55\u793a\u5206\u8fa8\u7387\u62e6\u622a");
        String string2 = charSequence.toString();
        int n8 = 4;
        charSequence = "premium_p";
        a$a.f((a$a)object3, (String)charSequence, string2, false, n8, null);
        object4 = this.b;
        if (object4 == null) {
            object3 = this.getContext();
            charSequence = "getContext(...)";
            Intrinsics.g(object3, (String)charSequence);
            int n9 = 2;
            string2 = null;
            this.b = object4 = new VideoResolutionRatioInterceptView((Context)object3, null, n9, null);
        }
        if ((object4 = this.b) != null) {
            ((VideoResolutionRatioInterceptView)object4).setGenre((String)object2);
        }
        if ((object2 = this.b) != null) {
            ((VideoResolutionRatioInterceptView)object2).setVideoDetailPlayBean((PlaybackRecordTable)object);
        }
        if ((object = this.b) != null) {
            ((VideoResolutionRatioInterceptView)object).setVideoDetailPlayBean(a9);
        }
        if ((object = this.b) != null) {
            ((VideoResolutionRatioInterceptView)object).setPlaybackManager(playbackInterceptionManager);
        }
        if ((object = this.b) != null) {
            object2 = new VideoContentInterceptView$a(this, d9);
            ((VideoResolutionRatioInterceptView)object).setPlaybackCallback((d)object2);
        }
        object = this.b;
        this.addView((View)object);
    }
}

