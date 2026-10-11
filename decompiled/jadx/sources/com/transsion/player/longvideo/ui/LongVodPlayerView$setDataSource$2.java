package com.transsion.player.longvideo.ui;

import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.player.longvideo.helper.LongVodSubtitleHelper;
import com.transsion.player.longvideo.helper.w;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.mediasession.MediaItem;
import fo.a;
import go.a;
import go.c;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.ui.LongVodPlayerView$setDataSource$2", f = "LongVodPlayerView.kt", l = {2692}, m = "invokeSuspend")
/* compiled from: source */
final class LongVodPlayerView$setDataSource$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $bean;
    int label;
    final /* synthetic */ LongVodPlayerView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    LongVodPlayerView$setDataSource$2(LongVodPlayerView longVodPlayerView, a aVar, Continuation<? super LongVodPlayerView$setDataSource$2> continuation) {
        super(2, continuation);
        this.this$0 = longVodPlayerView;
        this.$bean = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LongVodPlayerView$setDataSource$2(this.this$0, this.$bean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            w access$getResolutionHelper$p = this.this$0.f57134f0;
            a aVar = this.$bean;
            this.label = 1;
            obj = access$getResolutionHelper$p.a(aVar, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c cVar = (c) obj;
        if (cVar != null) {
            LongVodPlayerView longVodPlayerView = this.this$0;
            a aVar2 = this.$bean;
            longVodPlayerView.w2(longVodPlayerView.F);
            LongVodSubtitleHelper access$getSubtitleHelper$p = longVodPlayerView.f57130d0;
            if (access$getSubtitleHelper$p != null) {
                access$getSubtitleHelper$p.T(aVar2, cVar);
            }
            if (aVar2.w()) {
                longVodPlayerView.V0(aVar2, cVar);
            }
            longVodPlayerView.L = cVar;
            PlaybackInterceptionManager access$getPlaybackInterceptionManager$p = longVodPlayerView.C0;
            if (access$getPlaybackInterceptionManager$p != null) {
                access$getPlaybackInterceptionManager$p.S(cVar.e(), "mp4");
            }
            a.b access$getPlayerCallback$p = longVodPlayerView.f57128c0;
            if (access$getPlayerCallback$p != null) {
                access$getPlayerCallback$p.h(cVar.e());
            }
            longVodPlayerView.P1(aVar2, cVar);
            if (longVodPlayerView.F) {
                longVodPlayerView.setPlayerDataSourceAdPrepare(cVar);
            } else {
                longVodPlayerView.setPauseViewStatus(true);
                longVodPlayerView.f57131e.play();
                LongVodSubtitleHelper access$getSubtitleHelper$p2 = longVodPlayerView.f57130d0;
                if (access$getSubtitleHelper$p2 != null) {
                    access$getSubtitleHelper$p2.e0(true);
                }
            }
            a.C0299a.v(lg.a.f27369a, LongVodPlayerView.TAG, "setDataSource, reset isNewPlayer", false, 4, (Object) null);
            longVodPlayerView.F = true;
        }
        MediaItem q11 = MusicFloatManager.f52649h.b().q();
        if (q11 != null) {
            q11.setPageName(this.this$0.f57141j);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((LongVodPlayerView$setDataSource$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
