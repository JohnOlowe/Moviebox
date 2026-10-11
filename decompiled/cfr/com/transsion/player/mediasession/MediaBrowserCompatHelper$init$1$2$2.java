/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.MediaBrowserCompat$c;
import com.transsion.player.mediasession.MediaBrowserCompatHelper;
import com.transsion.player.mediasession.MediaService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class MediaBrowserCompatHelper$init$1$2$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ Application $it;
    final /* synthetic */ MediaBrowserCompatHelper $this_runCatching;
    int label;

    MediaBrowserCompatHelper$init$1$2$2(Function1 function1, MediaBrowserCompatHelper mediaBrowserCompatHelper, Application application, Continuation continuation) {
        this.$callback = function1;
        this.$this_runCatching = mediaBrowserCompatHelper;
        this.$it = application;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$callback;
        MediaBrowserCompatHelper mediaBrowserCompatHelper = this.$this_runCatching;
        Application application = this.$it;
        object = new MediaBrowserCompatHelper$init$1$2$2(function1, mediaBrowserCompatHelper, application, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MediaBrowserCompatHelper$init$1$2$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MediaBrowserCompatHelper$init$1$2$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            Object object2;
            ResultKt.b(object);
            object = this.$callback;
            if (object != null) {
                object2 = MediaBrowserCompatHelper.g(this.$this_runCatching);
                boolean bl = object2.add(object);
                Boxing.a(bl);
            }
            object = this.$this_runCatching;
            Application application = this.$it;
            Object object3 = this.$it;
            ComponentName componentName = new ComponentName((Context)object3, MediaService.class);
            object3 = MediaBrowserCompatHelper.f(this.$this_runCatching);
            object2 = new MediaBrowserCompat(application, componentName, (MediaBrowserCompat$c)object3, null);
            MediaBrowserCompatHelper.n((MediaBrowserCompatHelper)object, (MediaBrowserCompat)object2);
            object = MediaBrowserCompatHelper.i(this.$this_runCatching);
            if (object != null) {
                ((MediaBrowserCompat)object).a();
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

