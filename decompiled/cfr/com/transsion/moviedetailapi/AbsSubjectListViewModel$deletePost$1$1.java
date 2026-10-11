/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi;

import bh.b;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.moviedetailapi.AbsSubjectListViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import okhttp3.RequestBody;
import vg.a;

final class AbsSubjectListViewModel$deletePost$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $postId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AbsSubjectListViewModel this$0;

    AbsSubjectListViewModel$deletePost$1$1(String string2, AbsSubjectListViewModel absSubjectListViewModel, Continuation continuation) {
        this.$postId = string2;
        this.this$0 = absSubjectListViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$postId;
        AbsSubjectListViewModel absSubjectListViewModel = this.this$0;
        AbsSubjectListViewModel$deletePost$1$1 absSubjectListViewModel$deletePost$1$1 = new AbsSubjectListViewModel$deletePost$1$1(string2, absSubjectListViewModel, continuation);
        absSubjectListViewModel$deletePost$1$1.L$0 = object;
        return absSubjectListViewModel$deletePost$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (AbsSubjectListViewModel$deletePost$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsSubjectListViewModel$deletePost$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            String string2;
            Object object2;
            int n8;
            int n9;
            Object object3;
            block7: {
                block3: {
                    block4: {
                        block5: {
                            object3 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block3;
                            if (n10 == n8) break block4;
                            if (n10 != n9) break block5;
                            ResultKt.b(object);
                            break block6;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object2 = (c)this.L$0;
                    ResultKt.b(object);
                    break block7;
                }
                ResultKt.b(object);
                object2 = object = this.L$0;
                object2 = (c)object;
                object = this.$postId;
                Object object4 = new StringBuilder();
                ((StringBuilder)object4).append("{\"postId\": \"");
                ((StringBuilder)object4).append((String)object);
                ((StringBuilder)object4).append("\"}");
                object = ((StringBuilder)object4).toString();
                object = b.a.a(object);
                object4 = AbsSubjectListViewModel.i(this.this$0);
                String string3 = a.a.a();
                Intrinsics.e(object);
                this.L$0 = object2;
                this.label = n8;
                object = object4.b(string3, (RequestBody)object, this);
                if (object == object3) {
                    return object3;
                }
            }
            object = (BaseDto)object;
            if (object != null) {
                string2 = this.$postId;
                ((BaseDto)object).setData(string2);
            }
            n8 = 0;
            string2 = null;
            this.L$0 = null;
            this.label = n9;
            if ((object = object2.emit(object, this)) == object3) {
                return object3;
            }
        }
        return Unit.a;
    }
}

