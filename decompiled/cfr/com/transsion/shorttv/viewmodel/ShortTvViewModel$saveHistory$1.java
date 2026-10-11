/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import qs.d;

final class ShortTvViewModel$saveHistory$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ long $progress;
    final /* synthetic */ ShortTVItem $shortTVItem;
    final /* synthetic */ Subject $subject;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$saveHistory$1(ShortTvViewModel shortTvViewModel, Subject subject, ShortTVItem shortTVItem, long l8, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$subject = subject;
        this.$shortTVItem = shortTVItem;
        this.$progress = l8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        Subject subject = this.$subject;
        ShortTVItem shortTVItem = this.$shortTVItem;
        long l8 = this.$progress;
        object = new ShortTvViewModel$saveHistory$1(shortTvViewModel, subject, shortTVItem, l8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$saveHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$saveHistory$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            Object object2;
            int n8;
            Object object3;
            block9: {
                int n9;
                block5: {
                    block6: {
                        block7: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block5;
                            if (n10 == n9) break block6;
                            if (n10 != n8) break block7;
                            ResultKt.b(object);
                            break block8;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object = this.this$0;
                object2 = ((ShortTvViewModel)object).A0();
                if (object2 != null) {
                    Subject subject = this.$subject;
                    ShortTVItem shortTVItem = this.$shortTVItem;
                    long l8 = this.$progress;
                    this.label = n9;
                    object = object2.a(subject, shortTVItem, l8, this);
                    if (object == object3) {
                        return object3;
                    }
                }
            }
            object = this.this$0;
            d d9 = ((ShortTvViewModel)object).s0();
            if (d9 != null) {
                object = this.$subject.getSubjectId();
                if (object == null) {
                    object = "";
                }
                object2 = object;
                int n11 = this.$shortTVItem.getEp();
                long l9 = this.$progress;
                this.label = n8;
                object = d9.d((String)object2, n11, l9, this);
                if (object == object3) {
                    return object3;
                }
            }
        }
        return Unit.a;
    }
}

