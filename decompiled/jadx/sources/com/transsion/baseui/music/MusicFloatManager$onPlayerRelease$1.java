package com.transsion.baseui.music;

import ao.e;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.i;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.baseui.music.MusicFloatManager$onPlayerRelease$1", f = "MusicFloatManager.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class MusicFloatManager$onPlayerRelease$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ e $mediaSource;
    int label;
    final /* synthetic */ MusicFloatManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MusicFloatManager$onPlayerRelease$1(MusicFloatManager musicFloatManager, e eVar, Continuation<? super MusicFloatManager$onPlayerRelease$1> continuation) {
        super(2, continuation);
        this.this$0 = musicFloatManager;
        this.$mediaSource = eVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicFloatManager$onPlayerRelease$1(this.this$0, this.$mediaSource, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        MediaItem i11;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            i iVar = i.f57297a;
            String d11 = this.this$0.p();
            e eVar = this.$mediaSource;
            if (eVar == null || (i11 = eVar.i()) == null) {
                str = null;
            } else {
                str = i11.getSubjectId();
            }
            iVar.a(d11 + " --> onPlayerRelease() --> subjectId = " + str);
            g g11 = this.this$0.f52656e;
            if (g11 != null) {
                g11.removePlayerListener(this.this$0);
            }
            this.this$0.f52656e = null;
            CopyOnWriteArrayList<f> f11 = this.this$0.f52655d;
            e eVar2 = this.$mediaSource;
            for (f onPlayerRelease : f11) {
                onPlayerRelease.onPlayerRelease(eVar2);
            }
            this.this$0.B((MediaItem) null);
            this.this$0.C((String) null);
            MusicReport.f52668a.c();
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MusicFloatManager$onPlayerRelease$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
