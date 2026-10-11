/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.gameres.ps;

import com.transsion.ad.ps.model.PsLinkDto;
import com.transsion.commercialization.gameres.ps.PSGameResLoader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import lg.a;
import lg.a$a;
import okhttp3.RequestBody;

final class PSGameResLoader$loadGameInfo$1$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ RequestBody $body;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PSGameResLoader this$0;

    PSGameResLoader$loadGameInfo$1$3(PSGameResLoader pSGameResLoader, RequestBody requestBody, Continuation continuation) {
        this.this$0 = pSGameResLoader;
        this.$body = requestBody;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PSGameResLoader pSGameResLoader = this.this$0;
        RequestBody requestBody = this.$body;
        PSGameResLoader$loadGameInfo$1$3 pSGameResLoader$loadGameInfo$1$3 = new PSGameResLoader$loadGameInfo$1$3(pSGameResLoader, requestBody, continuation);
        pSGameResLoader$loadGameInfo$1$3.L$0 = object;
        return pSGameResLoader$loadGameInfo$1$3;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (PSGameResLoader$loadGameInfo$1$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PSGameResLoader$loadGameInfo$1$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            String string2;
            Object object2;
            Object object3;
            int n8;
            int n9;
            int n10;
            Object object4;
            block9: {
                block6: {
                    block7: {
                        object4 = IntrinsicsKt.f();
                        int n11 = this.label;
                        n10 = 3;
                        n9 = 2;
                        n8 = 1;
                        if (n11 == 0) break block6;
                        if (n11 == n8) break block7;
                        if (n11 != n9 && n11 != n10) {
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
                object = PSGameResLoader.c(this.this$0);
                object2 = this.$body;
                string2 = this.this$0.f();
                this.L$0 = object3;
                this.label = n8;
                object = object.a((RequestBody)object2, string2, this);
                if (object == object4) {
                    return object4;
                }
            }
            object = (PsLinkDto)object;
            int n12 = ((PsLinkDto)object).getCode();
            string2 = null;
            if (n12 == 0) {
                object = ((PsLinkDto)object).getData();
                this.L$0 = null;
                this.label = n9;
                if ((object = object3.emit(object, this)) == object4) {
                    return object4;
                }
            } else {
                a$a a$a = a.a;
                n12 = ((PsLinkDto)object).getCode();
                object = ((PsLinkDto)object).getMsg();
                StringBuilder stringBuilder = new StringBuilder();
                String string3 = "PSGameRes fail, code:";
                stringBuilder.append(string3);
                stringBuilder.append(n12);
                stringBuilder.append(", msg:");
                stringBuilder.append((String)object);
                object = stringBuilder.toString();
                object2 = "GameResLoader";
                a$a.c((String)object2, (String)object, n8 != 0);
                this.L$0 = null;
                this.label = n10;
                object = object3.emit(null, this);
                if (object == object4) {
                    return object4;
                }
            }
        }
        return Unit.a;
    }
}

