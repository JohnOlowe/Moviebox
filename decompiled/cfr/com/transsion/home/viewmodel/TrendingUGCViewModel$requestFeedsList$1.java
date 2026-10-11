/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import bh.b;
import bh.b$a;
import com.blankj.utilcode.util.o;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.TrendingRequestEntity;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import com.transsion.moviedetailapi.bean.Pager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;
import vg.a;

final class TrendingUGCViewModel$requestFeedsList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ TrendingRequestEntity $requestEntity;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TrendingUGCViewModel this$0;

    TrendingUGCViewModel$requestFeedsList$1(TrendingRequestEntity trendingRequestEntity, TrendingUGCViewModel trendingUGCViewModel, Continuation continuation) {
        this.$requestEntity = trendingRequestEntity;
        this.this$0 = trendingUGCViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TrendingRequestEntity trendingRequestEntity = this.$requestEntity;
        TrendingUGCViewModel trendingUGCViewModel = this.this$0;
        TrendingUGCViewModel$requestFeedsList$1 trendingUGCViewModel$requestFeedsList$1 = new TrendingUGCViewModel$requestFeedsList$1(trendingRequestEntity, trendingUGCViewModel, continuation);
        trendingUGCViewModel$requestFeedsList$1.L$0 = object;
        return trendingUGCViewModel$requestFeedsList$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TrendingUGCViewModel$requestFeedsList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TrendingUGCViewModel$requestFeedsList$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        block21: {
            block20: {
                Object object2;
                Object object3;
                Object object4;
                Object object5;
                Object object6;
                block19: {
                    object6 = IntrinsicsKt.f();
                    int n8 = this.label;
                    int n9 = 1;
                    if (n8 != 0) {
                        if (n8 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object6 = (TrendingUGCViewModel)this.L$1;
                        object5 = (n0)this.L$0;
                        ResultKt.b(object);
                        break block19;
                    }
                    ResultKt.b(object);
                    object5 = object = this.L$0;
                    object5 = (n0)object;
                    object = b.a;
                    object4 = this.$requestEntity;
                    object4 = o.j(object4);
                    object3 = "toJson(...)";
                    Intrinsics.g(object4, (String)object3);
                    object = ((b$a)object).a(object4);
                    if (object == null) break block20;
                    object4 = this.this$0;
                    object3 = TrendingUGCViewModel.l((TrendingUGCViewModel)object4);
                    object2 = a.a;
                    object2 = ((vg.a$a)object2).a();
                    this.L$0 = object5;
                    this.L$1 = object4;
                    this.label = n9;
                    if ((object = object3.i((String)object2, (RequestBody)object, this)) == object6) {
                        return object6;
                    }
                    object6 = object4;
                }
                try {
                    object = (BaseDto)object;
                    Object object7 = ((BaseDto)object).getData();
                    object7 = (TrendingRespData)object7;
                    object4 = ((BaseDto)object).getCode();
                    object3 = "0";
                    boolean bl = Intrinsics.c(object4, object3);
                    if (bl) {
                        int n10;
                        object3 = lg.a.a;
                        object2 = "TrendingUGCFragment";
                        if (object7 != null && (object = ((TrendingRespData)object7).getItems()) != null) {
                            n10 = object.size();
                            object = Boxing.d(n10);
                        } else {
                            n10 = 0;
                            object = null;
                        }
                        object4 = new StringBuilder();
                        String string2 = "success ";
                        ((StringBuilder)object4).append(string2);
                        ((StringBuilder)object4).append(object);
                        object = " ";
                        ((StringBuilder)object4).append((String)object);
                        ((StringBuilder)object4).append(object5);
                        object = "@PostListViewModel";
                        ((StringBuilder)object4).append((String)object);
                        string2 = ((StringBuilder)object4).toString();
                        int n11 = 4;
                        boolean bl2 = false;
                        a$a.f((a$a)object3, (String)object2, string2, false, n11, null);
                        if (object7 != null) {
                            object = ((TrendingRespData)object7).getPager();
                        } else {
                            n10 = 0;
                            object = null;
                        }
                        if (object != null) {
                            object = ((TrendingRespData)object7).getPager();
                            if (object == null || (object = ((Pager)object).getNextPage()) == null) {
                                object = "1";
                            }
                            TrendingUGCViewModel.r((TrendingUGCViewModel)object6, (String)object);
                            object = ((TrendingRespData)object7).getPager();
                            n10 = object != null && (object = ((Pager)object).getPerPage()) != null ? (Integer)object : 14;
                            TrendingUGCViewModel.q((TrendingUGCViewModel)object6, n10);
                        }
                    } else {
                        object4 = lg.a.a;
                        object3 = "TrendingUGCFragment";
                        object5 = ((BaseDto)object).getCode();
                        object = ((BaseDto)object).getMsg();
                        object2 = new StringBuilder();
                        String string3 = "code ";
                        ((StringBuilder)object2).append(string3);
                        ((StringBuilder)object2).append((String)object5);
                        object5 = " message ";
                        ((StringBuilder)object2).append((String)object5);
                        ((StringBuilder)object2).append((String)object);
                        object2 = ((StringBuilder)object2).toString();
                        int n12 = 4;
                        boolean bl3 = false;
                        string3 = null;
                        a$a.f((a$a)object4, (String)object3, (String)object2, false, n12, null);
                    }
                    if (object7 != null) {
                        object = ((TrendingRespData)object7).getItems();
                        if (object == null) {
                            object = CollectionsKt.l();
                        }
                        object = TrendingUGCViewModel.j((TrendingUGCViewModel)object6, (List)object);
                        ((TrendingRespData)object7).setTransferData((List)object);
                    }
                    object = ((TrendingUGCViewModel)object6).E();
                    ((b0)object).n(object7);
                    break block20;
                }
                catch (Throwable throwable2) {
                    break block21;
                }
                catch (Exception exception) {}
                {
                    object4 = lg.a.a;
                    object3 = "TrendingUGCFragment";
                    object6 = exception.getMessage();
                    object2 = String.valueOf(object6);
                    int n13 = 4;
                    boolean bl = false;
                    Object var12_16 = null;
                    a$a.f((a$a)object4, (String)object3, (String)object2, false, n13, null);
                    exception.printStackTrace();
                    object = this.this$0;
                    object = ((TrendingUGCViewModel)object).E();
                    ((b0)object).n(null);
                }
            }
            object = this.this$0;
            TrendingUGCViewModel.p((TrendingUGCViewModel)object, false);
            return Unit.a;
        }
        TrendingUGCViewModel.p(this.this$0, false);
        throw throwable2;
    }
}

