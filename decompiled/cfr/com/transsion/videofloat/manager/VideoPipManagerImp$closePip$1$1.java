/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import com.transsion.player.orplayer.g;
import com.transsion.videofloat.manager.VideoPipManagerImp;
import com.transsion.videofloat.manager.a0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import ox.e$b;
import px.a;

final class VideoPipManagerImp$closePip$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $addCache;
    int label;
    final /* synthetic */ VideoPipManagerImp this$0;

    VideoPipManagerImp$closePip$1$1(VideoPipManagerImp videoPipManagerImp, boolean bl, Continuation continuation) {
        this.this$0 = videoPipManagerImp;
        this.$addCache = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        VideoPipManagerImp videoPipManagerImp = this.this$0;
        boolean bl = this.$addCache;
        object = new VideoPipManagerImp$closePip$1$1(videoPipManagerImp, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (VideoPipManagerImp$closePip$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((VideoPipManagerImp$closePip$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            ResultKt.b(object);
            object = VideoPipManagerImp.s(this.this$0);
            boolean bl2 = true;
            if (object != null) {
                Object object2 = this.this$0;
                boolean bl3 = this.$addCache;
                a$a a$a = lg.a.a;
                String string2 = VideoPipManagerImp.t((VideoPipManagerImp)object2);
                String string3 = ((a)object).k();
                object2 = VideoPipManagerImp.u((VideoPipManagerImp)object2);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" \u624b\u52a8\u6253\u5f00\u64ad\u653e\u9875\uff0cclosePip--- ");
                stringBuilder.append(string3);
                stringBuilder.append("\uff0c activity:");
                stringBuilder.append(object2);
                object2 = stringBuilder.toString();
                string2 = "VideoFloat-pip";
                a$a.u(string2, (String)object2, bl2);
                if (bl3) {
                    object2 = a0.a;
                    String string4 = ((a)object).k();
                    object = ((a)object).f();
                    ((a0)object2).a(string4, (g)object);
                }
            }
            e$b.b(this.this$0, null, bl2 ? 1 : 0, null);
            VideoPipManagerImp.q(this.this$0);
            VideoPipManagerImp.x(this.this$0, false);
            VideoPipManagerImp.y(this.this$0, null);
            VideoPipManagerImp.A(this.this$0, null);
            VideoPipManagerImp.C(this.this$0, null);
            VideoPipManagerImp.B(this.this$0, null);
            VideoPipManagerImp.z(this.this$0, null);
            VideoPipManagerImp.w(this.this$0, null);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

