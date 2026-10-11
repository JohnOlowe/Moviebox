/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.audio.player.AudioPlayer;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.audio.AudioBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class AudioPlayer$initPlayer$1$onPrepare$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ AudioPlayer this$0;

    AudioPlayer$initPlayer$1$onPrepare$1(AudioPlayer audioPlayer, Continuation continuation) {
        this.this$0 = audioPlayer;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AudioPlayer audioPlayer = this.this$0;
        object = new AudioPlayer$initPlayer$1$onPrepare$1(audioPlayer, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AudioPlayer$initPlayer$1$onPrepare$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AudioPlayer$initPlayer$1$onPrepare$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        int n9;
        Long l8;
        Object object2 = IntrinsicsKt.f();
        int n10 = this.label;
        int n11 = 1;
        if (n10 != 0) {
            if (n10 != n11) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = this.this$0.t();
            if (object == null) return Unit.a;
            object = AppDatabase.p;
            Object object3 = Utils.a();
            String string2 = "getApp(...)";
            Intrinsics.g(object3, string2);
            object = ((AppDatabase$g1)object).b((Context)object3).o1();
            object3 = this.this$0.t();
            Intrinsics.e(object3);
            object3 = ((AudioBean)object3).getAudioUrl();
            this.label = n11;
            object = object.c((String)object3, this);
            if (object == object2) {
                return object2;
            }
        }
        object = (AudioBean)object;
        long l9 = 0L;
        long l10 = object != null && (l8 = ((AudioBean)object).getReadProcess()) != null ? l8 : l9;
        if (object != null && (n9 = ((AudioBean)object).getStatus()) == (n8 = 6)) {
            return Unit.a;
        }
        n9 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
        if (n9 <= 0) return Unit.a;
        object = this.this$0.v();
        if (object == null) return Unit.a;
        object.seekTo(l10);
        return Unit.a;
    }
}

