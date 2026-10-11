/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.music;

import android.text.TextUtils;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.music.MusicReport;
import com.transsion.baseui.music.n;
import com.transsion.player.mediasession.i;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MusicReport$saveLocal$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ n $musicPlayDurationBean;
    int label;

    MusicReport$saveLocal$1(n n8, Continuation continuation) {
        this.$musicPlayDurationBean = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        n n8 = this.$musicPlayDurationBean;
        object = new MusicReport$saveLocal$1(n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MusicReport$saveLocal$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MusicReport$saveLocal$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        Object object4;
        block7: {
            Throwable throwable2;
            block6: {
                IntrinsicsKt.f();
                int n8 = this.label;
                if (n8 != 0) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = this.$musicPlayDurationBean;
                try {
                    boolean bl;
                    object4 = Result.Companion;
                    object4 = MusicReport.a;
                    object3 = object4 = MusicReport.a((MusicReport)object4);
                    object3 = (Iterable)object4;
                    object3 = object3.iterator();
                    while (bl = object3.hasNext()) {
                        String string2;
                        object2 = object3.next();
                        String string3 = ((n)(object2 = (n)object2)).d();
                        boolean bl2 = TextUtils.equals(string3, string2 = ((n)object).d());
                        if (!bl2) continue;
                        long l8 = ((n)object2).c();
                        long l9 = ((n)object).c();
                        ((n)object2).m(l8 += l9);
                        l8 = ((n)object2).b();
                        l9 = ((n)object).b();
                        ((n)object2).l(l8 += l9);
                        l8 = ((n)object2).f();
                        l9 = ((n)object).f();
                        ((n)object2).o(l8 += l9);
                    }
                }
                catch (Throwable throwable2) {
                    break block6;
                }
                boolean bl = object4.isEmpty();
                if (bl) {
                    object4.add(object);
                }
                object = b.a;
                object = ((b)object).b();
                object3 = "music_play_duration";
                object4 = o.j(object4);
                ((MMKV)object).putString((String)object3, (String)object4);
                object = Unit.a;
                object = Result.constructor-impl(object);
                break block7;
            }
            object4 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object4 = i.a;
            object3 = new StringBuilder();
            object2 = "MusicReport --> saveLocal() --> it = ";
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(object);
            object = ((StringBuilder)object3).toString();
            ((i)object4).b((String)object);
        }
        return Unit.a;
    }
}

