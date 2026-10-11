/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment.preload;

import ao.e;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.ShortTVItem;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.player.shorttv.preload.q;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class ShortTvVideoImmersiveDataLoader$initVideoPreload$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ ShortTVItem $it;
    int label;

    ShortTvVideoImmersiveDataLoader$initVideoPreload$2$1(ShortTVItem shortTVItem, Continuation continuation) {
        this.$it = shortTVItem;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVItem shortTVItem = this.$it;
        object = new ShortTvVideoImmersiveDataLoader$initVideoPreload$2$1(shortTVItem, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvVideoImmersiveDataLoader$initVideoPreload$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvVideoImmersiveDataLoader$initVideoPreload$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            String string2 = this.$it.getId();
            Object object2 = this.$it.getVideo();
            if (object2 == null || (object2 = ((Media)object2).getVideoAddress()) == null || (object2 = ((Video)object2).getUrl()) == null) {
                object2 = "";
            }
            object = new e(string2, (String)object2, 0, null, null, 28, null);
            q.a.t((e)object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

