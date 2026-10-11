/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.RankAllData;
import com.transsion.home.viewmodel.RankAllViewModel;
import com.transsion.moviedetailapi.bean.Pager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import ol.d;
import ol.d$a;

final class RankAllViewModel$startRequest$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isLoadMore;
    int label;
    final /* synthetic */ RankAllViewModel this$0;

    RankAllViewModel$startRequest$1(boolean bl, RankAllViewModel rankAllViewModel, Continuation continuation) {
        this.$isLoadMore = bl;
        this.this$0 = rankAllViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isLoadMore;
        RankAllViewModel rankAllViewModel = this.this$0;
        object = new RankAllViewModel$startRequest$1(bl, rankAllViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (RankAllViewModel$startRequest$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((RankAllViewModel$startRequest$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        String string2;
        Object object2;
        int n8;
        int n9;
        Object object3;
        block13: {
            block12: {
                block11: {
                    block10: {
                        object3 = IntrinsicsKt.f();
                        int n10 = this.label;
                        n9 = 1;
                        if (n10 != 0) {
                            if (n10 != n9) {
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block10;
                        }
                        ResultKt.b(object);
                        try {
                            n8 = this.$isLoadMore;
                            if (n8 != 0) {
                                object = this.this$0;
                                n8 = RankAllViewModel.c((RankAllViewModel)object) + n9;
                            } else {
                                object = this.this$0;
                                n8 = RankAllViewModel.c((RankAllViewModel)object);
                            }
                            object = this.this$0;
                            object2 = RankAllViewModel.e((RankAllViewModel)object);
                            object = this.this$0;
                            String string3 = RankAllViewModel.b((RankAllViewModel)object);
                            object = this.this$0;
                            int n11 = RankAllViewModel.f((RankAllViewModel)object);
                            object = this.this$0;
                            String string4 = RankAllViewModel.d((RankAllViewModel)object);
                            this.label = n9;
                            string2 = null;
                            int n12 = 17;
                            object = d$a.a((d)object2, null, n11, string3, n8, 0, string4, this, n12, null);
                            if (object != object3) break block10;
                            return object3;
                        }
                        catch (Exception exception2) {}
                    }
                    object = (BaseDto)object;
                    object3 = this.this$0;
                    Object object4 = ((BaseDto)object).getData();
                    object4 = (RankAllData)object4;
                    RankAllViewModel.g((RankAllViewModel)object3, (RankAllData)object4);
                    boolean bl = this.$isLoadMore;
                    if (!bl) {
                        object3 = this.this$0;
                        object3 = ((RankAllViewModel)object3).j();
                        object = ((BaseDto)object).getData();
                        ((b0)object3).n(object);
                        return Unit.a;
                    }
                    object3 = ((BaseDto)object).getData();
                    object3 = (RankAllData)object3;
                    object4 = this.this$0;
                    object4 = ((RankAllViewModel)object4).i();
                    ((b0)object4).n(object3);
                    object3 = this.this$0;
                    object = ((BaseDto)object).getData();
                    object = (RankAllData)object;
                    if (object == null || (object = ((RankAllData)object).getPager()) == null || (object = ((Pager)object).getPage()) == null || (object = StringsKt.v((String)object)) == null) break block11;
                    n8 = (Integer)object;
                    break block12;
                    break block13;
                }
                object = this.this$0;
                n8 = RankAllViewModel.c((RankAllViewModel)object) + n9;
            }
            RankAllViewModel.h((RankAllViewModel)object3, n8);
            return Unit.a;
        }
        exception2.printStackTrace();
        object3 = a.a;
        String string5 = RankAllViewModel.class.getSimpleName();
        Intrinsics.g(string5, "getSimpleName(...)");
        Object object5 = exception2.getMessage();
        object2 = new StringBuilder();
        string2 = "exceptionHandler ";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append((String)object5);
        object5 = ((StringBuilder)object2).toString();
        ((a$a)object3).i(string5, (String)object5, n9 != 0);
        n8 = this.$isLoadMore ? 1 : 0;
        boolean bl = false;
        object3 = null;
        if (n8 != 0) {
            object5 = this.this$0.i();
            ((b0)object5).n(null);
            return Unit.a;
        }
        object5 = this.this$0.j();
        ((b0)object5).n(null);
        return Unit.a;
    }
}

