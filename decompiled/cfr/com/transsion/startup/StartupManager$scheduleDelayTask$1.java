/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import android.app.Application;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.startup.StartupManager;
import com.wecloud.load.lib.DySoLoadManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import lg.a;
import lg.a$a;
import sm.f;

final class StartupManager$scheduleDelayTask$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ StartupManager this$0;

    StartupManager$scheduleDelayTask$1(StartupManager startupManager, Continuation continuation) {
        this.this$0 = startupManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        StartupManager startupManager = this.this$0;
        object = new StartupManager$scheduleDelayTask$1(startupManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (StartupManager$scheduleDelayTask$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((StartupManager$scheduleDelayTask$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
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
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            this.label = n9;
            long l8 = 10000L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = f.c.a();
        object2 = null;
        n8 = 2;
        String string2 = "sa_dy_so_zip_info";
        Application application = null;
        object = f.d((f)object, string2, false, n8, null);
        object = object != null ? ((ConfigBean)object).getValue() : null;
        a$a a$a = a.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("d valueJson ");
        ((StringBuilder)object2).append((String)object);
        String string3 = ((StringBuilder)object2).toString();
        int n10 = 4;
        String string4 = "SoLoadManager";
        a$a.f(a$a, string4, string3, false, n10, null);
        object2 = DySoLoadManager.a;
        Object object3 = StartupManager.f(this.this$0);
        if (object3 == null) {
            object3 = "app";
            Intrinsics.z((String)object3);
        } else {
            application = object3;
        }
        object = String.valueOf(object);
        ((DySoLoadManager)object2).b(application, (String)object);
        return Unit.a;
    }
}

