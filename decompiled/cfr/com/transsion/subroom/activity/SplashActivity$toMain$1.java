/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.transsion.baselib.report.launch.RoomInstallReferrer;
import com.transsion.baselib.report.launch.RoomInstallReferrer$a;
import com.transsion.subroom.activity.SplashActivity;
import com.transsion.subroom.activity.SplashActivity$toMain$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import yg.b;
import yg.b$a;

final class SplashActivity$toMain$1
extends SuspendLambda
implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SplashActivity this$0;

    SplashActivity$toMain$1(SplashActivity splashActivity, Continuation continuation) {
        this.this$0 = splashActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SplashActivity splashActivity = this.this$0;
        SplashActivity$toMain$1 splashActivity$toMain$1 = new SplashActivity$toMain$1(splashActivity, continuation);
        splashActivity$toMain$1.L$0 = object;
        return splashActivity$toMain$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SplashActivity$toMain$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SplashActivity$toMain$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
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
            object = (n0)this.L$0;
            object2 = RoomInstallReferrer.a;
            this.label = n9;
            object = ((RoomInstallReferrer)object2).f((n0)object, this);
            if (object == object3) {
                return object3;
            }
        }
        object = b.a;
        object3 = this.this$0.getApplication();
        object2 = "getApplication(...)";
        Intrinsics.g(object3, (String)object2);
        object = ((b$a)object).e((Context)object3);
        object3 = "gp";
        boolean bl = TextUtils.equals((CharSequence)object, (CharSequence)object3);
        if (bl) {
            object = RoomInstallReferrer.a;
            object3 = this.this$0.getApplication();
            Intrinsics.g(object3, (String)object2);
            object2 = new SplashActivity$toMain$1$1();
            ((RoomInstallReferrer)object).e((Application)object3, (RoomInstallReferrer$a)object2);
            return Unit.a;
        }
        object = RoomInstallReferrer.a;
        object3 = this.this$0.getApplication();
        Intrinsics.g(object3, (String)object2);
        object2 = "unknown";
        n9 = 0;
        ((RoomInstallReferrer)object).i((Application)object3, (String)object2, null);
        return Unit.a;
    }
}

