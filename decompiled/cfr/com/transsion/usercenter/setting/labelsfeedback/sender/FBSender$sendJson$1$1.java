/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.sender;

import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkManager;
import androidx.work.h0;
import androidx.work.v;
import androidx.work.w;
import androidx.work.w$b$c;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender$a;
import com.transsion.usercenter.setting.labelsfeedback.sender.b;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class FBSender$sendJson$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Application $application;
    final /* synthetic */ String $json;
    final /* synthetic */ LiveData $liveData;
    final /* synthetic */ FBSender$a $observer;
    final /* synthetic */ AtomicBoolean $schedulingFailureHandled;
    final /* synthetic */ v $senderWorker;
    final /* synthetic */ FBSender $this_runCatching;
    final /* synthetic */ WorkManager $workManager;
    private /* synthetic */ Object L$0;
    int label;

    FBSender$sendJson$1$1(LiveData liveData, FBSender$a fBSender$a, WorkManager workManager, v v8, Application application, AtomicBoolean atomicBoolean, FBSender fBSender, String string2, Continuation continuation) {
        this.$liveData = liveData;
        this.$observer = fBSender$a;
        this.$workManager = workManager;
        this.$senderWorker = v8;
        this.$application = application;
        this.$schedulingFailureHandled = atomicBoolean;
        this.$this_runCatching = fBSender;
        this.$json = string2;
        super(2, continuation);
    }

    public static /* synthetic */ void a(n0 n02, w w8, LiveData liveData, FBSender$a fBSender$a, AtomicBoolean atomicBoolean, FBSender fBSender, String string2) {
        FBSender$sendJson$1$1.d(n02, w8, liveData, fBSender$a, atomicBoolean, fBSender, string2);
    }

    private static final void d(n0 object, w object2, LiveData liveData, FBSender$a fBSender$a, AtomicBoolean atomicBoolean, FBSender fBSender, String string2) {
        object = Result.Companion;
        object = object2.a();
        object = object.get();
        object = (w$b$c)object;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            liveData.o(fBSender$a);
            object2 = null;
            boolean bl = true;
            boolean bl2 = atomicBoolean.compareAndSet(false, bl);
            if (bl2) {
                FBSender.b(fBSender, string2, (Throwable)object);
            }
        }
    }

    public final Continuation create(Object object, Continuation continuation) {
        LiveData liveData = this.$liveData;
        FBSender$a fBSender$a = this.$observer;
        WorkManager workManager = this.$workManager;
        v v8 = this.$senderWorker;
        Application application = this.$application;
        AtomicBoolean atomicBoolean = this.$schedulingFailureHandled;
        FBSender fBSender = this.$this_runCatching;
        String string2 = this.$json;
        FBSender$sendJson$1$1 fBSender$sendJson$1$1 = new FBSender$sendJson$1$1(liveData, fBSender$a, workManager, v8, application, atomicBoolean, fBSender, string2, continuation);
        fBSender$sendJson$1$1.L$0 = object;
        return fBSender$sendJson$1$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FBSender$sendJson$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FBSender$sendJson$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            Object object2 = object = this.L$0;
            object2 = (n0)object;
            Object object3 = this.$liveData;
            Object object4 = this.$observer;
            object = this.$workManager;
            Object object5 = this.$senderWorker;
            Application application = this.$application;
            AtomicBoolean atomicBoolean = this.$schedulingFailureHandled;
            FBSender fBSender = this.$this_runCatching;
            String string2 = this.$json;
            Object object6 = Result.Companion;
            ((LiveData)object3).k((c0)object4);
            object6 = "feedback work name";
            Object object7 = ExistingWorkPolicy.REPLACE;
            object = ((WorkManager)object).a((String)object6, (ExistingWorkPolicy)((Object)object7), (v)object5);
            object6 = ((h0)object).a();
            object = "enqueue(...)";
            Intrinsics.g(object6, (String)object);
            object = object6.a();
            object5 = object7;
            object7 = new b((n0)object2, (w)object6, (LiveData)object3, (FBSender$a)object4, atomicBoolean, fBSender, string2);
            object5 = androidx.core.content.b.getMainExecutor(application);
            object.addListener((Runnable)object7, (Executor)object5);
            object = Unit.a;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object5 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            object5 = this.$liveData;
            object2 = this.$observer;
            object6 = this.$schedulingFailureHandled;
            object3 = this.$this_runCatching;
            object4 = this.$json;
            object = Result.exceptionOrNull-impl(object);
            if (object != null) {
                ((LiveData)object5).o((c0)object2);
                object5 = null;
                boolean bl = true;
                n8 = ((AtomicBoolean)object6).compareAndSet(false, bl) ? 1 : 0;
                if (n8 != 0) {
                    FBSender.b((FBSender)object3, (String)object4, (Throwable)object);
                }
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

