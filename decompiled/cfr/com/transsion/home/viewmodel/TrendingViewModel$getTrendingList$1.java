/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import bh.b;
import bh.b$a;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.TrendingRequestEntity;
import com.transsion.home.bean.TrendingRespData;
import com.transsion.home.viewmodel.TrendingViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a$a;
import okhttp3.RequestBody;
import rl.e;
import vg.a;

final class TrendingViewModel$getTrendingList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $nextPage;
    final /* synthetic */ TrendingRequestEntity $requestEntity;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TrendingViewModel this$0;

    TrendingViewModel$getTrendingList$1(TrendingRequestEntity trendingRequestEntity, TrendingViewModel trendingViewModel, String string2, Continuation continuation) {
        this.$requestEntity = trendingRequestEntity;
        this.this$0 = trendingViewModel;
        this.$nextPage = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TrendingRequestEntity trendingRequestEntity = this.$requestEntity;
        TrendingViewModel trendingViewModel = this.this$0;
        String string2 = this.$nextPage;
        TrendingViewModel$getTrendingList$1 trendingViewModel$getTrendingList$1 = new TrendingViewModel$getTrendingList$1(trendingRequestEntity, trendingViewModel, string2, continuation);
        trendingViewModel$getTrendingList$1.L$0 = object;
        return trendingViewModel$getTrendingList$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TrendingViewModel$getTrendingList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TrendingViewModel$getTrendingList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        block12: {
            int n8;
            Object object6;
            Object object7;
            int n9;
            block11: {
                int n10;
                block10: {
                    object5 = IntrinsicsKt.f();
                    int n11 = this.label;
                    n9 = 1;
                    if (n11 != 0) {
                        if (n11 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        object5 = (String)this.L$2;
                        object7 = (TrendingViewModel)this.L$1;
                        object4 = (n0)this.L$0;
                        ResultKt.b(object);
                    } else {
                        ResultKt.b(object);
                        object4 = object = this.L$0;
                        object4 = (n0)object;
                        object = b.a;
                        object7 = this.$requestEntity;
                        object7 = o.j(object7);
                        object3 = "toJson(...)";
                        Intrinsics.g(object7, (String)object3);
                        object = ((b$a)object).a(object7);
                        if (object == null) return Unit.a;
                        object7 = this.this$0;
                        object3 = this.$nextPage;
                        object2 = TrendingViewModel.S((TrendingViewModel)object7);
                        object6 = a.a;
                        object6 = ((vg.a$a)object6).a();
                        this.L$0 = object4;
                        this.L$1 = object7;
                        this.L$2 = object3;
                        this.label = n9;
                        if ((object = object2.b((String)object6, (RequestBody)object, this)) == object5) {
                            return object5;
                        }
                        object5 = object3;
                    }
                    try {
                        object = (BaseDto)object;
                        object3 = ((BaseDto)object).getCode();
                        object2 = "0";
                        n10 = Intrinsics.c(object3, object2);
                        if (n10 == 0) {
                            a$a a$a = lg.a.a;
                            object4 = "TrendingViewModel";
                            object5 = ((BaseDto)object).getCode();
                            object3 = ((BaseDto)object).getMsg();
                            object2 = new StringBuilder();
                            object6 = "code ";
                            ((StringBuilder)object2).append((String)object6);
                            ((StringBuilder)object2).append((String)object5);
                            object5 = " message ";
                            ((StringBuilder)object2).append((String)object5);
                            ((StringBuilder)object2).append((String)object3);
                            object3 = ((StringBuilder)object2).toString();
                            int n12 = 4;
                            Object var11_14 = null;
                            object2 = null;
                            a$a.f(a$a, (String)object4, (String)object3, false, n12, null);
                            object5 = ((TrendingViewModel)object7).X();
                            object = ((BaseDto)object).getData();
                            ((b0)object5).n(object);
                            return Unit.a;
                        }
                        object2 = lg.a.a;
                        object6 = "TrendingViewModel";
                        object3 = ((BaseDto)object).getData();
                        if ((object3 = (TrendingRespData)object3) == null || (object3 = ((TrendingRespData)object3).getItems()) == null) break block10;
                        n10 = object3.size();
                        object3 = Boxing.d(n10);
                        break block11;
                    }
                    catch (Exception exception2) {}
                    break block12;
                }
                n10 = 0;
                object3 = null;
            }
            CharSequence charSequence = new StringBuilder();
            String string2 = "success ";
            charSequence.append(string2);
            charSequence.append(object3);
            object3 = " ";
            charSequence.append((String)object3);
            charSequence.append(object4);
            object4 = "@PostListViewModel";
            charSequence.append((String)object4);
            charSequence = charSequence.toString();
            int n13 = 4;
            string2 = null;
            a$a.f((a$a)object2, (String)object6, (String)charSequence, false, n13, null);
            object7 = ((TrendingViewModel)object7).X();
            object4 = ((BaseDto)object).getData();
            ((b0)object7).n(object4);
            object7 = "1";
            boolean bl = Intrinsics.c(object5, object7);
            if (!bl) return Unit.a;
            object5 = e.a;
            object5 = ((e)object5).b();
            object7 = "trending_operation_grid_feeds";
            object = ((BaseDto)object).getData();
            if ((object = (TrendingRespData)object) != null && (object = ((TrendingRespData)object).getPerRow()) != null && (n8 = ((Integer)object).intValue()) == n9) {
                n9 = 0;
                Object var16_20 = null;
            }
            ((MMKV)object5).putBoolean((String)object7, n9 != 0);
            return Unit.a;
        }
        a$a a$a = lg.a.a;
        object5 = exception2.getMessage();
        object3 = String.valueOf(object5);
        int n14 = 4;
        Object var11_15 = null;
        object4 = "TrendingViewModel";
        object2 = null;
        a$a.f(a$a, (String)object4, (String)object3, false, n14, null);
        exception2.printStackTrace();
        b0 b02 = this.this$0.X();
        b02.n(null);
        return Unit.a;
    }
}

