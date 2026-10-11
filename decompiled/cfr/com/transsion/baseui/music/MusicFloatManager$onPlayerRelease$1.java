/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import ao.e;
import com.transsion.baseui.music.MusicFloatManager;
import com.transsion.baseui.music.MusicReport;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.mediasession.i;
import com.transsion.player.orplayer.f;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MusicFloatManager$onPlayerRelease$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ e $mediaSource;
    int label;
    final /* synthetic */ MusicFloatManager this$0;

    MusicFloatManager$onPlayerRelease$1(MusicFloatManager musicFloatManager, e e9, Continuation continuation) {
        this.this$0 = musicFloatManager;
        this.$mediaSource = e9;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MusicFloatManager musicFloatManager = this.this$0;
        e e9 = this.$mediaSource;
        object = new MusicFloatManager$onPlayerRelease$1(musicFloatManager, e9, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicFloatManager$onPlayerRelease$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicFloatManager$onPlayerRelease$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object iterator) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            boolean bl;
            ResultKt.b(iterator);
            iterator = i.a;
            Object object = MusicFloatManager.d(this.this$0);
            Object object2 = this.$mediaSource;
            if (object2 != null && (object2 = ((e)object2).i()) != null) {
                object2 = ((MediaItem)object2).getSubjectId();
            } else {
                bl = false;
                object2 = null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> onPlayerRelease() --> subjectId = ");
            stringBuilder.append((String)object2);
            object = stringBuilder.toString();
            ((i)((Object)iterator)).a((String)object);
            iterator = MusicFloatManager.g(this.this$0);
            if (iterator != null) {
                object = this.this$0;
                iterator.removePlayerListener((f)object);
            }
            MusicFloatManager.h(this.this$0, null);
            iterator = MusicFloatManager.f(this.this$0);
            object = this.$mediaSource;
            iterator = iterator.iterator();
            while (bl = iterator.hasNext()) {
                object2 = (f)iterator.next();
                object2.onPlayerRelease((e)object);
            }
            this.this$0.B(null);
            this.this$0.C(null);
            MusicReport.a.c();
            return Unit.a;
        }
        iterator = new Iterator("call to 'resume' before 'invoke' with coroutine");
        throw iterator;
    }
}

