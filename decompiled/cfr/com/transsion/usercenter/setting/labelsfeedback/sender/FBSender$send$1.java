/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.sender;

import android.app.Application;
import com.blankj.utilcode.util.o;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import uh.b;
import uh.b$a;

final class FBSender$send$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Application $application;
    final /* synthetic */ FbDataModel $model;
    int label;

    FBSender$send$1(FbDataModel fbDataModel, Application application, Continuation continuation) {
        this.$model = fbDataModel;
        this.$application = application;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        FbDataModel fbDataModel = this.$model;
        Application application = this.$application;
        object = new FBSender$send$1(fbDataModel, application, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (FBSender$send$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((FBSender$send$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$model;
            object = o.j(object);
            FBSender fBSender = FBSender.a;
            Intrinsics.e(object);
            Application application = this.$application;
            try {
                FBSender.c(fBSender, (String)object, application);
            }
            catch (Exception exception) {
                object = b.a;
                n8 = R$string.upload_failed;
                ((b$a)object).d(n8);
            }
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

