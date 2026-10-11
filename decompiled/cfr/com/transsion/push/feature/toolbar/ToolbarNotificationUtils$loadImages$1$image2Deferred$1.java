/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import android.graphics.Bitmap;
import com.transsion.push.feature.toolbar.ToolbarNoticeItem;
import com.transsion.push.feature.toolbar.ToolbarNotificationUtils;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class ToolbarNotificationUtils$loadImages$1$image2Deferred$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Pair $pair;
    int label;

    ToolbarNotificationUtils$loadImages$1$image2Deferred$1(Pair pair, Continuation continuation) {
        this.$pair = pair;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Pair pair = this.$pair;
        object = new ToolbarNotificationUtils$loadImages$1$image2Deferred$1(pair, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ToolbarNotificationUtils$loadImages$1$image2Deferred$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ToolbarNotificationUtils$loadImages$1$image2Deferred$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
        } else {
            ResultKt.b(object);
            object = ((ToolbarNoticeItem)this.$pair.getSecond()).getCover();
            if (object == null) return null;
            int n10 = object.length();
            if (n10 == 0) return null;
            object = ToolbarNotificationUtils.a;
            String string2 = ((ToolbarNoticeItem)this.$pair.getSecond()).getCover();
            Intrinsics.e(string2);
            this.label = n9;
            object = ToolbarNotificationUtils.d((ToolbarNotificationUtils)object, string2, this);
            if (object != object2) return (Bitmap)object;
            return object2;
        }
        ResultKt.b(object);
        return (Bitmap)object;
    }
}

