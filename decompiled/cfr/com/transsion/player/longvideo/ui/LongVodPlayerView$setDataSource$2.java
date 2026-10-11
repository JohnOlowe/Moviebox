/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import com.transsion.player.longvideo.helper.w;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.mediasession.MediaItem;
import go.a;
import go.c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;

final class LongVodPlayerView$setDataSource$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ a $bean;
    int label;
    final /* synthetic */ LongVodPlayerView this$0;

    LongVodPlayerView$setDataSource$2(LongVodPlayerView longVodPlayerView, a a9, Continuation continuation) {
        this.this$0 = longVodPlayerView;
        this.$bean = a9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LongVodPlayerView longVodPlayerView = this.this$0;
        a a9 = this.$bean;
        object = new LongVodPlayerView$setDataSource$2(longVodPlayerView, a9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LongVodPlayerView$setDataSource$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LongVodPlayerView$setDataSource$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        a a9;
        Object object2 = IntrinsicsKt.f();
        boolean bl = this.label;
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = LongVodPlayerView.access$getResolutionHelper$p(this.this$0);
            a9 = this.$bean;
            this.label = bl2;
            object = ((w)object).a(a9, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (c)object;
        if (object != null) {
            String string2;
            String string3;
            object2 = this.this$0;
            a9 = this.$bean;
            boolean bl3 = LongVodPlayerView.access$isNewPlayer$p((LongVodPlayerView)object2);
            LongVodPlayerView.access$showVideoLoading((LongVodPlayerView)object2, bl3);
            Object object3 = LongVodPlayerView.access$getSubtitleHelper$p((LongVodPlayerView)object2);
            if (object3 != null) {
                ((LongVodSubtitleHelper)object3).T(a9, (c)object);
            }
            if (bl3 = a9.w()) {
                LongVodPlayerView.access$initMp4Resolution((LongVodPlayerView)object2, a9, (c)object);
            }
            LongVodPlayerView.access$setCurPlayStream$p((LongVodPlayerView)object2, (c)object);
            object3 = LongVodPlayerView.access$getPlaybackInterceptionManager$p((LongVodPlayerView)object2);
            if (object3 != null) {
                string3 = ((c)object).e();
                string2 = "mp4";
                ((PlaybackInterceptionManager)object3).S(string3, string2);
            }
            if ((object3 = LongVodPlayerView.access$getPlayerCallback$p((LongVodPlayerView)object2)) != null) {
                string3 = ((c)object).e();
                object3.h(string3);
            }
            LongVodPlayerView.access$reportSetData((LongVodPlayerView)object2, a9, (c)object);
            boolean bl4 = LongVodPlayerView.access$isNewPlayer$p((LongVodPlayerView)object2);
            if (bl4) {
                LongVodPlayerView.access$setPlayerDataSourceAdPrepare((LongVodPlayerView)object2, (c)object);
            } else {
                LongVodPlayerView.access$setPauseViewStatus((LongVodPlayerView)object2, bl2);
                LongVodPlayerView.access$getPlayerControl$p((LongVodPlayerView)object2).play();
                object = LongVodPlayerView.access$getSubtitleHelper$p((LongVodPlayerView)object2);
                if (object != null) {
                    ((LongVodSubtitleHelper)object).e0(bl2);
                }
            }
            object3 = lg.a.a;
            int n8 = 4;
            string3 = "LongVodPlayerView";
            string2 = "setDataSource, reset isNewPlayer";
            a$a.v((a$a)object3, string3, string2, false, n8, null);
            LongVodPlayerView.access$setNewPlayer$p((LongVodPlayerView)object2, bl2);
        }
        if ((object = MusicFloatManager.h.b().q()) != null) {
            object2 = LongVodPlayerView.access$getPageName$p(this.this$0);
            ((MediaItem)object).setPageName((String)object2);
        }
        return Unit.a;
    }
}

