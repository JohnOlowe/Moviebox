/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.data;

import com.blankj.utilcode.util.o;
import com.tencent.mmkv.MMKV;
import com.transsion.mbwidget.d;
import com.transsion.mbwidget.data.DeskWidgetResp;
import com.transsion.mbwidget.data.WidgetDataManager;
import java.util.List;
import kotlin.Result;
import kotlin.Result$Companion;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class WidgetDataManager$saveToCache$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ DeskWidgetResp $resp;
    private /* synthetic */ Object L$0;
    int label;

    WidgetDataManager$saveToCache$1(DeskWidgetResp deskWidgetResp, Continuation continuation) {
        this.$resp = deskWidgetResp;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        DeskWidgetResp deskWidgetResp = this.$resp;
        WidgetDataManager$saveToCache$1 widgetDataManager$saveToCache$1 = new WidgetDataManager$saveToCache$1(deskWidgetResp, continuation);
        widgetDataManager$saveToCache$1.L$0 = object;
        return widgetDataManager$saveToCache$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (WidgetDataManager$saveToCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((WidgetDataManager$saveToCache$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Throwable throwable2;
        block5: {
            Object object2;
            int n8;
            block4: {
                IntrinsicsKt.f();
                n8 = this.label;
                if (n8 != 0) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                object = (n0)this.L$0;
                object = this.$resp;
                try {
                    object2 = Result.Companion;
                    object2 = ((DeskWidgetResp)object).getHotList();
                    n8 = object2.isEmpty() ? 1 : 0;
                    if (n8 == 0) break block4;
                    object2 = WidgetDataManager.c();
                    ((DeskWidgetResp)object).setHotList((List)object2);
                }
                catch (Throwable throwable2) {
                    break block5;
                }
            }
            if ((n8 = (int)((object2 = ((DeskWidgetResp)object).getInterestList()).isEmpty() ? 1 : 0)) != 0) {
                object2 = WidgetDataManager.d();
                ((DeskWidgetResp)object).setInterestList((List)object2);
            }
            object2 = d.a;
            object2 = ((d)object2).k();
            String string2 = "hot_widget_cache_key";
            object = o.j(object);
            object = ((MMKV)object2).putString(string2, (String)object);
            Result.constructor-impl(object);
            return Unit.a;
        }
        Result$Companion result$Companion = Result.Companion;
        Object object3 = ResultKt.a(throwable2);
        Result.constructor-impl(object3);
        return Unit.a;
    }
}

