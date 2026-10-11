/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.UGCRankAllData;
import com.transsion.home.viewmodel.UGCRankingViewModel;
import com.transsion.moviedetailapi.bean.Pager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import ol.d;
import ol.d$a;

final class UGCRankingViewModel$startRequest$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isLoadMore;
    int label;
    final /* synthetic */ UGCRankingViewModel this$0;

    UGCRankingViewModel$startRequest$1(boolean bl, UGCRankingViewModel uGCRankingViewModel, Continuation continuation) {
        this.$isLoadMore = bl;
        this.this$0 = uGCRankingViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isLoadMore;
        UGCRankingViewModel uGCRankingViewModel = this.this$0;
        object = new UGCRankingViewModel$startRequest$1(bl, uGCRankingViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCRankingViewModel$startRequest$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCRankingViewModel$startRequest$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2;
        boolean bl;
        Object object3;
        int n8;
        Object object4;
        block14: {
            int n9;
            String string2;
            Object object5;
            Object object6;
            String string3;
            int n10;
            block13: {
                block12: {
                    block11: {
                        object4 = IntrinsicsKt.f();
                        n10 = this.label;
                        n8 = 1;
                        if (n10 != 0) {
                            if (n10 != n8) {
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block11;
                        }
                        ResultKt.b(object);
                        try {
                            object3 = a.a;
                            string3 = "UGCRankingViewModel";
                            bl = this.$isLoadMore;
                            object2 = this.this$0;
                            object2 = UGCRankingViewModel.d((UGCRankingViewModel)object2);
                            object6 = this.this$0;
                            object6 = UGCRankingViewModel.c((UGCRankingViewModel)object6);
                            object5 = this.this$0;
                            object5 = UGCRankingViewModel.f((UGCRankingViewModel)object5);
                            CharSequence charSequence = new StringBuilder();
                            string2 = "startRequest: isLoadMore=";
                            charSequence.append(string2);
                            charSequence.append(bl);
                            object = ", page=";
                            charSequence.append((String)object);
                            charSequence.append((String)object2);
                            object = ", category=";
                            charSequence.append((String)object);
                            charSequence.append((String)object6);
                            object = ", tabId=";
                            charSequence.append((String)object);
                            charSequence.append((String)object5);
                            object6 = charSequence.toString();
                            n9 = 4;
                            string2 = null;
                            object5 = null;
                            a$a.f((a$a)object3, string3, (String)object6, false, n9, null);
                            object = this.this$0;
                            object3 = UGCRankingViewModel.e((UGCRankingViewModel)object);
                            object = this.this$0;
                            object5 = UGCRankingViewModel.c((UGCRankingViewModel)object);
                            object = this.this$0;
                            object6 = UGCRankingViewModel.f((UGCRankingViewModel)object);
                            object = this.this$0;
                            charSequence = UGCRankingViewModel.d((UGCRankingViewModel)object);
                            this.label = n8;
                            string3 = null;
                            string2 = null;
                            int n11 = 17;
                            object = d$a.b((d)object3, null, (String)object6, (String)object5, (String)charSequence, 0, this, n11, null);
                            if (object != object4) break block11;
                            return object4;
                        }
                        catch (Exception exception2) {}
                    }
                    object = (BaseDto)object;
                    object4 = a.a;
                    string3 = "UGCRankingViewModel";
                    object2 = ((BaseDto)object).getData();
                    object2 = (UGCRankAllData)object2;
                    if (object2 == null || (object2 = ((UGCRankAllData)object2).getItems()) == null) break block12;
                    n10 = object2.size();
                    object2 = Boxing.d(n10);
                    break block13;
                    break block14;
                }
                n10 = 0;
                object2 = null;
            }
            object3 = ((BaseDto)object).getData();
            object3 = (UGCRankAllData)object3;
            object3 = object3 != null && (object3 = ((UGCRankAllData)object3).getPager()) != null ? ((Pager)object3).getHasMore() : null;
            object6 = new StringBuilder();
            object5 = "startRequest: received data, items size=";
            ((StringBuilder)object6).append((String)object5);
            ((StringBuilder)object6).append(object2);
            object2 = ", hasMore=";
            ((StringBuilder)object6).append((String)object2);
            ((StringBuilder)object6).append(object3);
            object6 = ((StringBuilder)object6).toString();
            n9 = 4;
            string2 = null;
            object5 = null;
            object3 = object4;
            a$a.f((a$a)object4, string3, (String)object6, false, n9, null);
            object2 = this.this$0;
            object3 = ((BaseDto)object).getData();
            object3 = (UGCRankAllData)object3;
            UGCRankingViewModel.g((UGCRankingViewModel)object2, (UGCRankAllData)object3);
            object2 = this.this$0;
            object3 = ((BaseDto)object).getData();
            object3 = (UGCRankAllData)object3;
            UGCRankingViewModel.b((UGCRankingViewModel)object2, (UGCRankAllData)object3);
            n10 = this.$isLoadMore;
            if (n10 != 0) {
                object2 = this.this$0;
                object2 = ((UGCRankingViewModel)object2).j();
                object3 = ((BaseDto)object).getData();
                ((b0)object2).n(object3);
                object2 = this.this$0;
                object3 = ((BaseDto)object).getData();
                object3 = (UGCRankAllData)object3;
                if (object3 == null || (object3 = ((UGCRankAllData)object3).getPager()) == null || (object3 = ((Pager)object3).getNextPage()) == null) {
                    object = ((BaseDto)object).getData();
                    object3 = (object = (UGCRankAllData)object) != null && (object = ((UGCRankAllData)object).getPager()) != null ? (object = ((Pager)object).getPage()) : null;
                    if (object3 == null) {
                        object = this.this$0;
                        object3 = UGCRankingViewModel.d((UGCRankingViewModel)object);
                    }
                }
                UGCRankingViewModel.h((UGCRankingViewModel)object2, (String)object3);
                string3 = "UGCRankingViewModel";
                object = this.this$0;
                object = UGCRankingViewModel.d((UGCRankingViewModel)object);
                object2 = new StringBuilder();
                object3 = "startRequest: loadMore completed, nextPage=";
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append((String)object);
                object6 = ((StringBuilder)object2).toString();
                n9 = 4;
                string2 = null;
                object5 = null;
                object3 = object4;
                a$a.f((a$a)object4, string3, (String)object6, false, n9, null);
                return Unit.a;
            }
            object2 = this.this$0;
            object2 = ((UGCRankingViewModel)object2).k();
            object3 = ((BaseDto)object).getData();
            ((b0)object2).n(object3);
            object2 = this.this$0;
            object = ((BaseDto)object).getData();
            object = (UGCRankAllData)object;
            if (object == null || (object = ((UGCRankAllData)object).getPager()) == null || (object = ((Pager)object).getNextPage()) == null) {
                object = "1";
            }
            UGCRankingViewModel.h((UGCRankingViewModel)object2, (String)object);
            string3 = "UGCRankingViewModel";
            object = this.this$0;
            object = UGCRankingViewModel.d((UGCRankingViewModel)object);
            object2 = new StringBuilder();
            object3 = "startRequest: initial load completed, nextPage=";
            ((StringBuilder)object2).append((String)object3);
            ((StringBuilder)object2).append((String)object);
            object6 = ((StringBuilder)object2).toString();
            n9 = 4;
            string2 = null;
            object5 = null;
            object3 = object4;
            a$a.f((a$a)object4, string3, (String)object6, false, n9, null);
            return Unit.a;
        }
        exception2.printStackTrace();
        object4 = a.a;
        Object object7 = exception2.getMessage();
        object2 = new StringBuilder();
        object3 = "startRequest: exception ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append((String)object7);
        object7 = ((StringBuilder)object2).toString();
        object2 = "UGCRankingViewModel";
        ((a$a)object4).i((String)object2, (String)object7, n8 != 0);
        bl = this.$isLoadMore;
        if (bl) {
            object7 = this.this$0.j();
            ((b0)object7).n(null);
            return Unit.a;
        }
        object7 = this.this$0.k();
        ((b0)object7).n(null);
        return Unit.a;
    }
}

