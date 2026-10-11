/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.renderer;

import android.content.Context;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer;
import com.transsion.mpush.core.renderer.AbsPermanentNotificationRenderer$loadImages$deferredList$1$1$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

final class AbsPermanentNotificationRenderer$loadImages$deferredList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ int $loadSize;
    final /* synthetic */ List $messages;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbsPermanentNotificationRenderer this$0;

    AbsPermanentNotificationRenderer$loadImages$deferredList$1(int n8, List list2, AbsPermanentNotificationRenderer absPermanentNotificationRenderer, Context context, Continuation continuation) {
        this.$loadSize = n8;
        this.$messages = list2;
        this.this$0 = absPermanentNotificationRenderer;
        this.$context = context;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        int n8 = this.$loadSize;
        List list2 = this.$messages;
        AbsPermanentNotificationRenderer absPermanentNotificationRenderer = this.this$0;
        Context context = this.$context;
        AbsPermanentNotificationRenderer$loadImages$deferredList$1 absPermanentNotificationRenderer$loadImages$deferredList$1 = new AbsPermanentNotificationRenderer$loadImages$deferredList$1(n8, list2, absPermanentNotificationRenderer, context, continuation);
        absPermanentNotificationRenderer$loadImages$deferredList$1.L$0 = object;
        return absPermanentNotificationRenderer$loadImages$deferredList$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsPermanentNotificationRenderer$loadImages$deferredList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsPermanentNotificationRenderer$loadImages$deferredList$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (n0)this.L$0;
            n8 = 0;
            int n9 = this.$loadSize;
            Object object2 = RangesKt.t(0, n9);
            List list2 = this.$messages;
            AbsPermanentNotificationRenderer absPermanentNotificationRenderer = this.this$0;
            Context context = this.$context;
            n9 = CollectionsKt.v((Iterable)object2, 10);
            ArrayList<Object> arrayList = new ArrayList<Object>(n9);
            Iterator iterator = object2.iterator();
            while ((n8 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                object2 = iterator;
                int n10 = ((IntIterator)iterator).a();
                AbsPermanentNotificationRenderer$loadImages$deferredList$1$1$1 absPermanentNotificationRenderer$loadImages$deferredList$1$1$1 = new AbsPermanentNotificationRenderer$loadImages$deferredList$1$1$1(list2, n10, absPermanentNotificationRenderer, context, null);
                int n11 = 3;
                n9 = 0;
                object2 = object;
                object2 = i.b((n0)object, null, null, absPermanentNotificationRenderer$loadImages$deferredList$1$1$1, n11, null);
                arrayList.add(object2);
            }
            return arrayList;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

