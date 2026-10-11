/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.aha;

import com.transsion.commercialization.gameres.aha.AHAGameResLoader;
import com.transsion.commercialization.gameres.aha.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;

final class AHAGameResLoader$loadGameInfo$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $itemId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AHAGameResLoader this$0;

    AHAGameResLoader$loadGameInfo$1$1(String string2, AHAGameResLoader aHAGameResLoader, Continuation continuation) {
        this.$itemId = string2;
        this.this$0 = aHAGameResLoader;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$itemId;
        AHAGameResLoader aHAGameResLoader = this.this$0;
        AHAGameResLoader$loadGameInfo$1$1 aHAGameResLoader$loadGameInfo$1$1 = new AHAGameResLoader$loadGameInfo$1$1(string2, aHAGameResLoader, continuation);
        aHAGameResLoader$loadGameInfo$1$1.L$0 = object;
        return aHAGameResLoader$loadGameInfo$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (AHAGameResLoader$loadGameInfo$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AHAGameResLoader$loadGameInfo$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            int n8;
            int n9;
            CharSequence charSequence;
            CharSequence charSequence2;
            Object object2;
            Object object3;
            int n10;
            int n11;
            int n12;
            String string2;
            Object object4;
            block9: {
                block6: {
                    block7: {
                        object4 = IntrinsicsKt.f();
                        int n13 = this.label;
                        string2 = "GameResLoader";
                        n12 = 3;
                        n11 = 2;
                        n10 = 1;
                        if (n13 == 0) break block6;
                        if (n13 == n10) break block7;
                        if (n13 != n11 && n13 != n12) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block8;
                    }
                    object3 = (c)this.L$0;
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object3 = object = this.L$0;
                object3 = (c)object;
                object = a.a;
                object2 = this.$itemId;
                charSequence2 = new StringBuilder();
                charSequence = "AHAGameRes getGameInfo,itemId:";
                charSequence2.append((String)charSequence);
                charSequence2.append((String)object2);
                object2 = charSequence2.toString();
                ((a$a)object).c(string2, (String)object2, n10 != 0);
                object = AHAGameResLoader.c(this.this$0);
                object2 = this.$itemId;
                charSequence2 = this.this$0.f();
                this.L$0 = object3;
                this.label = n10;
                object = object.a((String)object2, (String)charSequence2, this);
                if (object == object4) {
                    return object4;
                }
            }
            object = (b)object;
            object2 = ((b)object).a();
            charSequence2 = null;
            if (object2 != null && (n9 = ((Integer)object2).intValue()) == (n8 = 1000)) {
                object = ((b)object).b();
                this.L$0 = null;
                this.label = n11;
                if ((object = object3.emit(object, this)) == object4) {
                    return object4;
                }
            } else {
                a$a a$a = a.a;
                object2 = ((b)object).a();
                object = ((b)object).c();
                charSequence = new StringBuilder();
                String string3 = "AHAGameRes fail, code:";
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append(object2);
                object2 = ", msg:";
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append((String)object);
                object = ((StringBuilder)charSequence).toString();
                a$a.c(string2, (String)object, n10 != 0);
                this.L$0 = null;
                this.label = n12;
                object = object3.emit(null, this);
                if (object == object4) {
                    return object4;
                }
            }
        }
        return Unit.a;
    }
}

