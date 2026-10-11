/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import com.transsion.ad.monopoly.MonopolyAdManager;
import com.transsion.ad.strategy.AdObserveNetworkState;
import com.transsion.ad.strategy.g;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import oi.a;

final class AdObserveNetworkState$onConnected$2
extends SuspendLambda
implements Function2 {
    int label;

    AdObserveNetworkState$onConnected$2(Continuation continuation) {
        super(2, continuation);
    }

    public static /* synthetic */ Unit a(boolean bl) {
        return AdObserveNetworkState$onConnected$2.d(bl);
    }

    private static final Unit d(boolean bl) {
        AdObserveNetworkState.d(bl);
        a a9 = a.a;
        String string2 = AdObserveNetworkState.b(AdObserveNetworkState.a);
        CharSequence charSequence = new StringBuilder();
        charSequence.append(string2);
        charSequence.append(" --> onConnected() --> \u5e7f\u544a\u8bf7\u6c42\u7ed3\u679c--> result == ");
        charSequence.append(bl);
        charSequence = charSequence.toString();
        a.g(a9, null, (String)charSequence, 0, false, 13, null);
        AdObserveNetworkState.c().set(false);
        return Unit.a;
    }

    public final Continuation create(Object object, Continuation continuation) {
        object = new AdObserveNetworkState$onConnected$2(continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AdObserveNetworkState$onConnected$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AdObserveNetworkState$onConnected$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            int n8;
            Object object2;
            block7: {
                int n9;
                block3: {
                    block4: {
                        block5: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block3;
                            if (n10 == n9) break block4;
                            if (n10 != n8) break block5;
                            ResultKt.b(object);
                            break block6;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block7;
                }
                ResultKt.b(object);
                this.label = n9;
                long l8 = 500L;
                object = u0.a(l8, this);
                if (object == object2) {
                    return object2;
                }
            }
            Object object3 = a.a;
            object = AdObserveNetworkState.b(AdObserveNetworkState.a);
            CharSequence charSequence = new StringBuilder();
            charSequence.append((String)object);
            charSequence.append(" --> onConnected() --> \u7f51\u7edc\u53d8\u5316\uff0c\u8bf7\u6c42\u5e7f\u544a\u914d\u7f6e");
            String string2 = charSequence.toString();
            int n11 = 13;
            a.g((a)object3, null, string2, 0, false, n11, null);
            object = MonopolyAdManager.a;
            charSequence = AdObserveNetworkState.a();
            if (charSequence == null) {
                charSequence = "";
            }
            object3 = new g();
            this.label = n8;
            if ((object = ((MonopolyAdManager)object).b((String)charSequence, (Function1)object3, this)) == object2) {
                return object2;
            }
        }
        return Unit.a;
    }
}

