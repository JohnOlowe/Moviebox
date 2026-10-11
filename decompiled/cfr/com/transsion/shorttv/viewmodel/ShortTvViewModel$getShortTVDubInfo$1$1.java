/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.c;
import os.a;
import os.a$a;

final class ShortTvViewModel$getShortTVDubInfo$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $subjectId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$getShortTVDubInfo$1$1(ShortTvViewModel shortTvViewModel, String string2, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$subjectId = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string2 = this.$subjectId;
        ShortTvViewModel$getShortTVDubInfo$1$1 shortTvViewModel$getShortTVDubInfo$1$1 = new ShortTvViewModel$getShortTVDubInfo$1$1(shortTvViewModel, string2, continuation);
        shortTvViewModel$getShortTVDubInfo$1$1.L$0 = object;
        return shortTvViewModel$getShortTVDubInfo$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (ShortTvViewModel$getShortTVDubInfo$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$getShortTVDubInfo$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block5: {
            Object object2;
            int n8;
            int n9;
            Object object3;
            block6: {
                block2: {
                    block3: {
                        block4: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block2;
                            if (n10 == n8) break block3;
                            if (n10 != n9) break block4;
                            ResultKt.b(object);
                            break block5;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block6;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                a a9 = ShortTvViewModel.t(this.this$0);
                String string2 = this.$subjectId;
                this.L$0 = object2;
                this.label = n8;
                int n11 = 1;
                object = a$a.b(a9, null, string2, this, n11, null);
                if (object == object3) {
                    return object3;
                }
            }
            object = ((BaseDto)object).getData();
            n8 = 0;
            this.L$0 = null;
            this.label = n9;
            object = object2.emit(object, this);
            if (object == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

