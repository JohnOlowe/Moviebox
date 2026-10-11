/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config;

import com.transsion.base.infras_config.InfraInitManager;
import com.transsion.base.infras_config.model.ConfigInitData;
import io.reactivex.rxjava3.core.j;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;

final class InfraInitManager$init$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $baseUrl;
    final /* synthetic */ List $sourceVersions;
    final /* synthetic */ String $version;
    private /* synthetic */ Object L$0;
    int label;

    InfraInitManager$init$2(List list2, String string2, String string3, Continuation continuation) {
        this.$sourceVersions = list2;
        this.$version = string2;
        this.$baseUrl = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$sourceVersions;
        String string2 = this.$version;
        String string3 = this.$baseUrl;
        InfraInitManager$init$2 infraInitManager$init$2 = new InfraInitManager$init$2(list2, string2, string3, continuation);
        infraInitManager$init$2.L$0 = object;
        return infraInitManager$init$2;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (InfraInitManager$init$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((InfraInitManager$init$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = (n0)this.L$0;
            object = this.$sourceVersions;
            Object object2 = this.$version;
            String string2 = this.$baseUrl;
            Object object3 = Result.Companion;
            object3 = InfraInitManager.a;
            object = ((InfraInitManager)object3).h((List)object, (String)object2, string2);
            object = ((j)object).a();
            object2 = "blockingFirst(...)";
            Intrinsics.g(object, (String)object2);
            object = (ConfigInitData)object;
            try {
                object = Result.constructor-impl(object);
            }
            catch (Throwable throwable) {
                object2 = Result.Companion;
                object = Result.constructor-impl(ResultKt.a(throwable));
            }
            return Result.box-impl(object);
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

