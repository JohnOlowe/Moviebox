/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.ps;

import android.content.Context;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.commercialization.gameres.ps.PSGameResLoader;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import mk.a;

final class PSGameResLoader$loadGameInfo$1$5$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $itemId;
    final /* synthetic */ String $pageName;
    final /* synthetic */ List $response;
    int label;
    final /* synthetic */ PSGameResLoader this$0;

    PSGameResLoader$loadGameInfo$1$5$1(List list2, Function1 function1, PSGameResLoader pSGameResLoader, Context context, String string2, String string3, Continuation continuation) {
        this.$response = list2;
        this.$callback = function1;
        this.this$0 = pSGameResLoader;
        this.$context = context;
        this.$pageName = string2;
        this.$itemId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        List list2 = this.$response;
        Function1 function1 = this.$callback;
        PSGameResLoader pSGameResLoader = this.this$0;
        Context context = this.$context;
        String string2 = this.$pageName;
        String string3 = this.$itemId;
        object = new PSGameResLoader$loadGameInfo$1$5$1(list2, function1, pSGameResLoader, context, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PSGameResLoader$loadGameInfo$1$5$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PSGameResLoader$loadGameInfo$1$5$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 != 0) {
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = this.$response;
        n8 = 0;
        Function1 function1 = null;
        if (object != null && !(bl = object.isEmpty())) {
            Object object2;
            object = (RecommendInfo)CollectionsKt.k0(this.$response);
            if (object != null) {
                object = ((RecommendInfo)object).getExists();
                boolean bl2 = true;
                object2 = Boxing.a(bl2);
                bl = Intrinsics.c(object, object2);
            } else {
                bl = false;
                object = null;
            }
            if (bl) {
                object = (RecommendInfo)CollectionsKt.k0(this.$response);
                if (object != null) {
                    function1 = this.$callback;
                    object2 = this.this$0;
                    Context context = this.$context;
                    String string2 = this.$pageName;
                    String string3 = this.$itemId;
                    a$a a$a = lg.a.a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("PSGameRes getGameInfo, success:");
                    stringBuilder.append(object);
                    String string4 = stringBuilder.toString();
                    int n9 = 4;
                    String string5 = "GameResLoader";
                    a$a.f(a$a, string5, string4, false, n9, null);
                    object = ((PSGameResLoader)object2).d(string2, string3, (RecommendInfo)object);
                    object = ((PSGameResLoader)object2).e(context, (a)object);
                    function1.invoke(object);
                    return Unit.a;
                }
                object = this.$callback;
                object.invoke(null);
                return Unit.a;
            }
        }
        object = this.$callback;
        object.invoke(null);
        return Unit.a;
    }
}

