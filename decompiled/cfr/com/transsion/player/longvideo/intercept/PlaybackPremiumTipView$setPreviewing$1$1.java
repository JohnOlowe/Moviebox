/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.baselib.helper.f;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.PlaybackPremiumTipView;
import com.transsion.postdetail.R$string;
import go.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import ti.n;

final class PlaybackPremiumTipView$setPreviewing$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $bean;
    final /* synthetic */ a $longVdPlayerBean;
    final /* synthetic */ PlaybackInterceptionManager $manager;
    int label;
    final /* synthetic */ PlaybackPremiumTipView this$0;

    PlaybackPremiumTipView$setPreviewing$1$1(PlaybackPremiumTipView playbackPremiumTipView, a a9, a a10, PlaybackInterceptionManager playbackInterceptionManager, Continuation continuation) {
        this.this$0 = playbackPremiumTipView;
        this.$bean = a9;
        this.$longVdPlayerBean = a10;
        this.$manager = playbackInterceptionManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PlaybackPremiumTipView playbackPremiumTipView = this.this$0;
        a a9 = this.$bean;
        a a10 = this.$longVdPlayerBean;
        PlaybackInterceptionManager playbackInterceptionManager = this.$manager;
        object = new PlaybackPremiumTipView$setPreviewing$1$1(playbackPremiumTipView, a9, a10, playbackInterceptionManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PlaybackPremiumTipView$setPreviewing$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PlaybackPremiumTipView$setPreviewing$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        PlaybackPremiumTipView$setPreviewing$1$1 playbackPremiumTipView$setPreviewing$1$1 = this;
        Object object6 = IntrinsicsKt.f();
        int n9 = this.label;
        int n10 = 1;
        if (n9 != 0) {
            if (n9 != n10) {
                object6 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object6;
            }
            ResultKt.b(object);
            object5 = object;
        } else {
            ResultKt.b(object);
            object5 = PlaybackPremiumTipView.access$getPlaybackRecordDao(this.this$0);
            object4 = this.$bean.m();
            if (object4 == null || (object4 = ((Subject)object4).getSubjectId()) == null) {
                object4 = "";
            }
            object3 = playbackPremiumTipView$setPreviewing$1$1.$longVdPlayerBean;
            int n11 = ((a)object3).l();
            object2 = playbackPremiumTipView$setPreviewing$1$1.$longVdPlayerBean;
            int n12 = ((a)object2).e();
            playbackPremiumTipView$setPreviewing$1$1.label = n10;
            if ((object5 = object5.a((String)object4, n11, n12, playbackPremiumTipView$setPreviewing$1$1)) == object6) {
                return object6;
            }
        }
        object5 = (PlaybackRecordTable)object5;
        object6 = "PlaybackPremiumTipView --> onRenderFirstFrame() --> \u8bd5\u770b\u63d0\u793a --> pageName = ";
        if (object5 != null && (n9 = (int)(((PlaybackRecordTable)object5).getRewardUnlock() ? 1 : 0)) == n10) {
            object4 = lg.a.a;
            object5 = playbackPremiumTipView$setPreviewing$1$1.$bean.i();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object6);
            stringBuilder.append((String)object5);
            object6 = " --> \u5f53\u524d\u5df2\u7ecf\u89e3\u9501\uff0c\u4e0d\u5c55\u793a\u63d0\u793a";
            stringBuilder.append((String)object6);
            object2 = stringBuilder.toString();
            int n13 = 4;
            object3 = "premium_p";
            Object var14_15 = null;
            a$a.f((a$a)object4, (String)object3, (String)object2, false, n13, null);
            return Unit.a;
        }
        a$a a$a = lg.a.a;
        object5 = playbackPremiumTipView$setPreviewing$1$1.$bean.i();
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object6);
        ((StringBuilder)object4).append((String)object5);
        ((StringBuilder)object4).append(" --> \u8bd5\u770b\u63d0\u793a");
        String string2 = ((StringBuilder)object4).toString();
        int n14 = 4;
        String string3 = "premium_p";
        a$a.f(a$a, string3, string2, false, n14, null);
        object6 = playbackPremiumTipView$setPreviewing$1$1.this$0;
        n9 = 0;
        ((View)object6).setVisibility(0);
        object6 = playbackPremiumTipView$setPreviewing$1$1.this$0.getBinding().d;
        int n15 = 8;
        ((View)object6).setVisibility(n15);
        playbackPremiumTipView$setPreviewing$1$1.this$0.getBinding().c.setVisibility(0);
        object6 = playbackPremiumTipView$setPreviewing$1$1.this$0;
        object5 = n.a.b();
        PlaybackPremiumTipView.access$setTraceId$p((PlaybackPremiumTipView)object6, (String)object5);
        object4 = f.a;
        object3 = playbackPremiumTipView$setPreviewing$1$1.$bean.i();
        String string4 = PlaybackPremiumTipView.access$getTraceId$p(playbackPremiumTipView$setPreviewing$1$1.this$0);
        String string5 = playbackPremiumTipView$setPreviewing$1$1.$bean.o();
        object2 = "player/resolution_upgrade";
        ((f)object4).h((String)object3, (String)object2, string4, string5, 0);
        object6 = playbackPremiumTipView$setPreviewing$1$1.$bean.m();
        if (object6 != null && (object6 = ((Subject)object6).getVipInfo()) != null && (object6 = ((VipInfo)object6).getRequireMemberType()) != null && (n8 = ((Integer)object6).intValue()) == n10) {
            object6 = playbackPremiumTipView$setPreviewing$1$1.this$0.getBinding().e;
            object5 = playbackPremiumTipView$setPreviewing$1$1.this$0.getContext();
            n10 = R$string.p_v2_previewing;
            object5 = ((Context)object5).getString(n10);
            ((TextView)object6).setText((CharSequence)object5);
            object6 = playbackPremiumTipView$setPreviewing$1$1.this$0.getBinding().f;
            object5 = playbackPremiumTipView$setPreviewing$1$1.this$0.getContext();
            n10 = R$string.p_v2_unlock_full_access;
            object5 = ((Context)object5).getString(n10);
            ((TextView)object6).setText((CharSequence)object5);
        } else {
            object6 = playbackPremiumTipView$setPreviewing$1$1.this$0.getBinding().e;
            object5 = playbackPremiumTipView$setPreviewing$1$1.this$0.getContext();
            n10 = R$string.p_v2_hd_previewing;
            object5 = ((Context)object5).getString(n10);
            ((TextView)object6).setText((CharSequence)object5);
            object6 = playbackPremiumTipView$setPreviewing$1$1.this$0.getBinding().f;
            object5 = playbackPremiumTipView$setPreviewing$1$1.this$0.getContext();
            n10 = R$string.p_v2_unlock_hd;
            object5 = ((Context)object5).getString(n10);
            ((TextView)object6).setText((CharSequence)object5);
        }
        object6 = playbackPremiumTipView$setPreviewing$1$1.this$0;
        object5 = playbackPremiumTipView$setPreviewing$1$1.$bean.i();
        String string6 = playbackPremiumTipView$setPreviewing$1$1.$bean.o();
        object4 = playbackPremiumTipView$setPreviewing$1$1.$manager;
        PlaybackPremiumTipView.access$setClick((PlaybackPremiumTipView)object6, (String)object5, string6, (PlaybackInterceptionManager)object4);
        return Unit.a;
    }
}

