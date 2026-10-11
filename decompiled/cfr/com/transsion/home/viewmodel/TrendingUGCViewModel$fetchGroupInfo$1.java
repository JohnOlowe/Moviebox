/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.RoomEntranceResponse;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import ol.e$a;
import rl.e;

final class TrendingUGCViewModel$fetchGroupInfo$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function0 $useCache;
    int label;
    final /* synthetic */ TrendingUGCViewModel this$0;

    TrendingUGCViewModel$fetchGroupInfo$1(TrendingUGCViewModel trendingUGCViewModel, Function0 function0, Continuation continuation) {
        this.this$0 = trendingUGCViewModel;
        this.$useCache = function0;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TrendingUGCViewModel trendingUGCViewModel = this.this$0;
        Function0 function0 = this.$useCache;
        object = new TrendingUGCViewModel$fetchGroupInfo$1(trendingUGCViewModel, function0, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TrendingUGCViewModel$fetchGroupInfo$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TrendingUGCViewModel$fetchGroupInfo$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2;
        block9: {
            block8: {
                int n8;
                int n9;
                block7: {
                    object2 = IntrinsicsKt.f();
                    int n10 = this.label;
                    n9 = 1;
                    if (n10 != 0) {
                        if (n10 != n9) {
                            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            throw object;
                        }
                        ResultKt.b(object);
                        break block7;
                    }
                    ResultKt.b(object);
                    try {
                        object = this.this$0;
                        ol.e e9 = TrendingUGCViewModel.l((TrendingUGCViewModel)object);
                        this.label = n9;
                        int n11 = 3;
                        int n12 = 1;
                        object = e$a.c(e9, null, n11, this, n12, null);
                        if (object != object2) break block7;
                        return object2;
                    }
                    catch (Exception exception2) {}
                }
                object = (BaseDto)object;
                object2 = ((BaseDto)object).getData();
                object2 = (RoomEntranceResponse)object2;
                if (object2 == null || (object2 = ((RoomEntranceResponse)object2).getGroups()) == null || (n8 = (object2 = (Collection)object2).isEmpty() ^ n9) != n9) break block8;
                object2 = this.this$0;
                object2 = ((TrendingUGCViewModel)object2).B();
                Object object3 = ((BaseDto)object).getData();
                ((b0)object2).n(object3);
                object = ((BaseDto)object).getData();
                object = o.j(object);
                object2 = e.a;
                object2 = ((e)object2).b();
                object3 = "trending_room_entrance_cache_v2";
                ((MMKV)object2).putString((String)object3, (String)object);
                return Unit.a;
                break block9;
            }
            object = this.$useCache;
            object.invoke();
            return Unit.a;
        }
        object2 = this.$useCache;
        object2.invoke();
        exception2.printStackTrace();
        return Unit.a;
    }
}

