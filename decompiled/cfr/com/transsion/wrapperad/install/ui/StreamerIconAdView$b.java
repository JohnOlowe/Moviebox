/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.install.ui;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean;
import com.transsion.ad.bidding.icon.BiddingWrapperIconView;
import com.transsion.wrapperad.install.ui.StreamerIconAdView;
import com.transsion.wrapperad.install.ui.k;
import di.a;
import ii.b;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import lg.a$a;

public final class StreamerIconAdView$b
extends a {
    final /* synthetic */ StreamerIconAdView d;
    final /* synthetic */ Context e;

    StreamerIconAdView$b(StreamerIconAdView streamerIconAdView, Context context) {
        this.d = streamerIconAdView;
        this.e = context;
    }

    public static /* synthetic */ Unit x(StreamerIconAdView streamerIconAdView) {
        return StreamerIconAdView$b.y(streamerIconAdView);
    }

    private static final Unit y(StreamerIconAdView object) {
        Object object2 = lg.a.a;
        String string2 = StreamerIconAdView.access$getClassTag((StreamerIconAdView)object);
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> \u9ad8\u4f18\u62a2\u5360\uff0c\u5173\u95ed\u5e7f\u544a");
        charSequence = charSequence.toString();
        a$a.f((a$a)object2, "StreamerIcon", (String)charSequence, false, 4, null);
        StreamerIconAdView.access$cancelCountDown((StreamerIconAdView)object);
        ((View)object).setVisibility(8);
        StreamerIconAdView.access$setShowingNotified$p((StreamerIconAdView)object, false);
        object2 = b.a;
        object = StreamerIconAdView.access$getSceneId$p((StreamerIconAdView)object);
        ((b)object2).e((String)object, true);
        return Unit.a;
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        a$a a$a = lg.a.a;
        object = StreamerIconAdView.access$getClassTag(this.d);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onWrapperIconReady() --> \u6570\u636e\u4e3a\u7a7a\uff0c\u52a0\u8f7d\u5931\u8d25");
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "StreamerIcon", string2, false, 4, null);
        StreamerIconAdView.access$dismissCoordinator(this.d, false);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        StreamerIconAdView.access$setWrapperIconBean$p(this.d, null);
        StreamerIconAdView.access$dismissCoordinator(this.d, true);
        a$a a$a = lg.a.a;
        object = StreamerIconAdView.access$getClassTag(this.d);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onBiddingWrapperAdClose() --> \u5e7f\u544a\u5173\u95ed");
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "StreamerIcon", string2, false, 4, null);
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        StreamerIconAdView.access$setWrapperIconBean$p(this.d, null);
        StreamerIconAdView.access$dismissCoordinator(this.d, false);
        a$a a$a = lg.a.a;
        object = StreamerIconAdView.access$getClassTag(this.d);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onBiddingWrapperAdShowError() --> \u5e7f\u544a\u5c55\u793a\u5931\u8d25");
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "StreamerIcon", string2, false, 4, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void w(List object) {
        Object object2;
        super.w((List)object);
        boolean bl = false;
        Object object3 = null;
        if (object != null) {
            object2 = object;
            object2 = (Collection)object;
            boolean bl2 = object2.isEmpty();
            boolean bl3 = true;
            if ((bl2 ^= bl3) == bl3) {
                object2 = b.a;
                Object object4 = StreamerIconAdView.access$getSceneId$p(this.d);
                boolean bl4 = ((b)object2).a((String)object4);
                if (!bl4) {
                    return;
                }
                this.d.setVisibility(0);
                object4 = this.d;
                object = (BiddingWrapperIconBean)object.get(0);
                StreamerIconAdView.access$setWrapperIconBean$p((StreamerIconAdView)object4, (BiddingWrapperIconBean)object);
                object = StreamerIconAdView.access$getWrapperIconBean$p(this.d);
                if (object != null && (object4 = StreamerIconAdView.access$getIconView$p((StreamerIconAdView)(object3 = this.d))) != null) {
                    BiddingIconAdManager biddingIconAdManager = StreamerIconAdView.access$getAdManager$p((StreamerIconAdView)object3);
                    object3 = StreamerIconAdView.access$getViewBinderProvider$p((StreamerIconAdView)object3);
                    ((BiddingWrapperIconView)object4).showData(biddingIconAdManager, (BiddingWrapperIconBean)object, (r)object3);
                }
                a$a a$a = lg.a.a;
                object = StreamerIconAdView.access$getClassTag(this.d);
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object);
                ((StringBuilder)object3).append(" --> onWrapperIconReady() --> \u5e7f\u544a\u52a0\u8f7d\u6210\u529f");
                String string2 = ((StringBuilder)object3).toString();
                int n8 = 4;
                String string3 = "StreamerIcon";
                a$a.f(a$a, string3, string2, false, n8, null);
                long l8 = System.currentTimeMillis();
                StreamerIconAdView.access$setLastShowTimestamp$cp(l8);
                StreamerIconAdView.access$setShowingNotified$p(this.d, bl3);
                object = StreamerIconAdView.access$getSceneId$p(this.d);
                object3 = this.d;
                k k8 = new k((StreamerIconAdView)object3);
                ((b)object2).f((String)object, k8);
                object = this.e;
                bl = object instanceof AppCompatActivity;
                object = bl ? (AppCompatActivity)object : null;
                if (object == null) return;
                object3 = this.d;
                StreamerIconAdView.access$startCountDownIfNeeded((StreamerIconAdView)object3, (AppCompatActivity)object);
                return;
            }
        }
        object2 = lg.a.a;
        object = StreamerIconAdView.access$getClassTag(this.d);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onWrapperIconReady() --> \u6570\u636e\u4e3a\u7a7a\uff0c\u52a0\u8f7d\u5931\u8d25");
        String string4 = stringBuilder.toString();
        int n9 = 4;
        Object var13_16 = null;
        String string5 = "StreamerIcon";
        Object var9_11 = null;
        a$a.f((a$a)object2, string5, string4, false, n9, null);
        object = this.d;
        StreamerIconAdView.access$dismissCoordinator((StreamerIconAdView)object, false);
    }
}

