/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.ps;

import android.content.Context;
import bh.b;
import com.transsion.commercialization.gameres.ps.PSGameResLoader;
import com.transsion.commercialization.gameres.ps.PSGameResLoader$loadGameInfo$1$3;
import com.transsion.commercialization.gameres.ps.PSGameResLoader$loadGameInfo$1$4;
import com.transsion.commercialization.gameres.ps.PSGameResLoader$loadGameInfo$1$5;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import kotlinx.coroutines.flow.d;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;
import qi.a;

final class PSGameResLoader$loadGameInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $itemId;
    final /* synthetic */ String $pageName;
    int label;
    final /* synthetic */ PSGameResLoader this$0;

    PSGameResLoader$loadGameInfo$1(String string2, PSGameResLoader pSGameResLoader, Function1 function1, Context context, String string3, Continuation continuation) {
        this.$itemId = string2;
        this.this$0 = pSGameResLoader;
        this.$callback = function1;
        this.$context = context;
        this.$pageName = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$itemId;
        PSGameResLoader pSGameResLoader = this.this$0;
        Function1 function1 = this.$callback;
        Context context = this.$context;
        String string3 = this.$pageName;
        object = new PSGameResLoader$loadGameInfo$1(string2, pSGameResLoader, function1, context, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PSGameResLoader$loadGameInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PSGameResLoader$loadGameInfo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                ResultKt.b(object);
                return Unit.a;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = new JSONObject();
        Object object3 = new JSONArray();
        Object object4 = this.$itemId;
        ((JSONArray)object3).put(object4);
        object4 = Unit.a;
        object4 = "itemIds";
        ((JSONObject)object).put((String)object4, object3);
        object3 = a.a;
        long l8 = System.currentTimeMillis();
        object3 = ((qi.a$a)object3).a(l8).entrySet().iterator();
        while (true) {
            Object object5;
            boolean bl;
            if (!(bl = object3.hasNext())) {
                object = ((JSONObject)object).toString();
                Intrinsics.g(object, "toString(...)");
                object3 = lg.a.a;
                object4 = new StringBuilder();
                ((StringBuilder)object4).append("PSGameRes loadGameInfo,bodyStr:");
                ((StringBuilder)object4).append((String)object);
                ((StringBuilder)object4).append(" ");
                object4 = ((StringBuilder)object4).toString();
                ((a$a)object3).c("GameResLoader", (String)object4, n9 != 0);
                object = b.a.a(object);
                object4 = this.this$0;
                object3 = new PSGameResLoader$loadGameInfo$1$3((PSGameResLoader)object4, (RequestBody)object, null);
                object = d.s((Function2)object3);
                object3 = new PSGameResLoader$loadGameInfo$1$4(null);
                object = d.f((kotlinx.coroutines.flow.b)object, (Function3)object3);
                object5 = this.$callback;
                PSGameResLoader pSGameResLoader = this.this$0;
                Context context = this.$context;
                String string2 = this.$pageName;
                String string3 = this.$itemId;
                object4 = object3;
                object3 = new PSGameResLoader$loadGameInfo$1$5((Function1)object5, pSGameResLoader, context, string2, string3);
                this.label = n9;
                object = object.a((c)object3, this);
                if (object != object2) return Unit.a;
                return object2;
            }
            object4 = object3.next();
            object5 = (String)object4.getKey();
            object4 = object4.getValue();
            ((JSONObject)object).put((String)object5, object4);
        }
    }
}

