/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.aha;

import androidx.lifecycle.b0;
import bh.b;
import bh.b$a;
import com.transsion.bean.AhaGameResponse;
import com.transsion.commercialization.aha.AhaGameQuery;
import com.transsion.commercialization.aha.AhaGameRequest;
import com.transsion.commercialization.aha.GameRecommendViewModel;
import com.transsion.commercialization.aha.g;
import com.transsion.commercialization.aha.g$a;
import java.io.Serializable;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import okhttp3.RequestBody;

final class GameRecommendViewModel$getAllGame$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ GameRecommendViewModel this$0;

    GameRecommendViewModel$getAllGame$1(GameRecommendViewModel gameRecommendViewModel, Continuation continuation) {
        this.this$0 = gameRecommendViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        GameRecommendViewModel gameRecommendViewModel = this.this$0;
        object = new GameRecommendViewModel$getAllGame$1(gameRecommendViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (GameRecommendViewModel$getAllGame$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((GameRecommendViewModel$getAllGame$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        Serializable serializable;
        Object object2;
        Object object3;
        Object object4;
        boolean bl;
        Object object5;
        block10: {
            boolean bl2;
            boolean bl3;
            block9: {
                block11: {
                    object5 = IntrinsicsKt.f();
                    bl3 = this.label;
                    bl = true;
                    if (bl3) {
                        if (bl3 != bl) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object5 = (GameRecommendViewModel)this.L$0;
                        try {
                            ResultKt.b(object);
                            break block9;
                        }
                        finally {
                            break block10;
                        }
                    }
                    ResultKt.b(object);
                    object = this.this$0;
                    try {
                        object4 = Result.Companion;
                        object4 = GameRecommendViewModel.f((GameRecommendViewModel)object);
                        object3 = g.a;
                        object3 = ((g$a)object3).a();
                        object2 = b.a;
                        int n8 = GameRecommendViewModel.e((GameRecommendViewModel)object);
                        int n9 = 10;
                        AhaGameQuery ahaGameQuery = new AhaGameQuery(n8, n9);
                        serializable = new AhaGameRequest(ahaGameQuery);
                        object2 = ((b$a)object2).a(serializable);
                        this.L$0 = object;
                        this.label = bl;
                        object4 = object4.a((Map)object3, (RequestBody)object2, this);
                        if (object4 != object5) break block11;
                        return object5;
                    }
                    catch (Throwable throwable2) {}
                }
                object5 = object;
                object = object4;
            }
            object = (AhaGameResponse)object;
            object4 = ((AhaGameResponse)object).getCode();
            if (object4 != null && (bl3 = ((Integer)object4).intValue()) == (bl2 = 1000 != 0)) {
                bl3 = GameRecommendViewModel.e((GameRecommendViewModel)object5) + bl;
                GameRecommendViewModel.g((GameRecommendViewModel)object5, bl3 ? 1 : 0);
            }
            object4 = GameRecommendViewModel.c((GameRecommendViewModel)object5);
            ((b0)object4).n(object);
            object4 = a.a;
            object3 = GameRecommendViewModel.d((GameRecommendViewModel)object5);
            object5 = GameRecommendViewModel.d((GameRecommendViewModel)object5);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append((String)object5);
            object5 = " --> getAllGame() --> postAhaGameRecommendList = ";
            ((StringBuilder)object2).append((String)object5);
            ((StringBuilder)object2).append(object);
            object = ((StringBuilder)object2).toString();
            ((a$a)object4).c((String)object3, (String)object, bl);
            object = Unit.a;
            return Result.constructor-impl(object);
        }
        object5 = Result.Companion;
        object = Result.constructor-impl(ResultKt.a(throwable2));
        object5 = this.this$0;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return Unit.a;
        }
        object4 = a.a;
        object3 = GameRecommendViewModel.d((GameRecommendViewModel)object5);
        object2 = GameRecommendViewModel.d((GameRecommendViewModel)object5);
        serializable = new StringBuilder();
        ((StringBuilder)serializable).append((String)object2);
        object2 = " --> getAllGame() --> \u52a0\u8f7d\u5931\u8d25\u4e86 it = ";
        ((StringBuilder)serializable).append((String)object2);
        ((StringBuilder)serializable).append(object);
        object = ((StringBuilder)serializable).toString();
        ((a$a)object4).c((String)object3, (String)object, bl);
        object = GameRecommendViewModel.c((GameRecommendViewModel)object5);
        object5 = null;
        ((b0)object).n(null);
        return Unit.a;
    }
}

