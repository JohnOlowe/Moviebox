/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInfoEpisodeList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class ShortTVFloatManager$getShortTvEpisodeList$1$2$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ BaseDto $it;
    final /* synthetic */ int $start;
    int label;

    ShortTVFloatManager$getShortTvEpisodeList$1$2$1(int n8, BaseDto baseDto, Function1 function1, Continuation continuation) {
        this.$start = n8;
        this.$it = baseDto;
        this.$callback = function1;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$start;
        BaseDto baseDto = this.$it;
        Function1 function1 = this.$callback;
        object = new ShortTVFloatManager$getShortTvEpisodeList$1$2$1(n8, baseDto, function1, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVFloatManager$getShortTvEpisodeList$1$2$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVFloatManager$getShortTvEpisodeList$1$2$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = a.a;
            n8 = this.$start;
            Object object2 = (ShortTvInfoEpisodeList)this.$it.getData();
            int n9 = 0;
            Integer n10 = null;
            if (object2 != null && (object2 = ((ShortTvInfoEpisodeList)object2).getItems()) != null && (object2 = (ShortTVItem)CollectionsKt.k0((List)object2)) != null) {
                int n11 = ((ShortTVItem)object2).getEp();
                object2 = Boxing.d(n11);
            } else {
                boolean bl = false;
                object2 = null;
            }
            Object object3 = (ShortTvInfoEpisodeList)this.$it.getData();
            if (object3 != null && (object3 = ((ShortTvInfoEpisodeList)object3).getItems()) != null && (object3 = (ShortTVItem)CollectionsKt.v0((List)object3)) != null) {
                n9 = ((ShortTVItem)object3).getEp();
                n10 = Boxing.d(n9);
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("shorttv-----getShortTvEpisodeList success, start:");
            ((StringBuilder)object3).append(n8);
            ((StringBuilder)object3).append(", startEp:");
            ((StringBuilder)object3).append(object2);
            ((StringBuilder)object3).append(", lastEp:");
            ((StringBuilder)object3).append(n10);
            Object object4 = ((StringBuilder)object3).toString();
            ((a$a)object).c("VideoFloat", (String)object4, true);
            object = this.$callback;
            object4 = this.$it.getData();
            object.invoke(object4);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

