/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel$getOutsideLocalFileList$1$invokeSuspend$$inlined$sortByDescending$1;
import com.transsnet.downloader.viewmodel.a0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class HistoricalPlayRecordViewModel$getOutsideLocalFileList$1
extends SuspendLambda
implements Function2 {
    long J$0;
    Object L$0;
    int label;
    final /* synthetic */ HistoricalPlayRecordViewModel this$0;

    HistoricalPlayRecordViewModel$getOutsideLocalFileList$1(HistoricalPlayRecordViewModel historicalPlayRecordViewModel, Continuation continuation) {
        this.this$0 = historicalPlayRecordViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HistoricalPlayRecordViewModel historicalPlayRecordViewModel = this.this$0;
        object = new HistoricalPlayRecordViewModel$getOutsideLocalFileList$1(historicalPlayRecordViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoricalPlayRecordViewModel$getOutsideLocalFileList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoricalPlayRecordViewModel$getOutsideLocalFileList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        long l8;
        Object object4 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            l8 = this.J$0;
            object3 = (List)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            long l9 = System.currentTimeMillis();
            a0.a.t("\u83b7\u53d6\u672c\u5730\u89c6\u9891\u5217\u8868 --> \u5f00\u59cb \u5f00\u59cb \u5f00\u59cb ");
            object = new ArrayList();
            object2 = this.this$0;
            this.L$0 = object;
            this.J$0 = l9;
            this.label = n9;
            object2 = HistoricalPlayRecordViewModel.s((HistoricalPlayRecordViewModel)object2, (List)object, this);
            if (object2 == object4) {
                return object4;
            }
            l8 = l9;
            object3 = object;
        }
        int n10 = object3.size();
        if (n10 > n9) {
            object = new HistoricalPlayRecordViewModel$getOutsideLocalFileList$1$invokeSuspend$$inlined$sortByDescending$1();
            CollectionsKt.A((List)object3, (Comparator)object);
        }
        object = HistoricalPlayRecordViewModel.A(this.this$0, (List)object3, false, 2, null);
        this.this$0.J().n(object);
        a0 a02 = a0.a;
        long l10 = System.currentTimeMillis() - l8;
        int n11 = object3.size();
        n10 = object.size();
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("\u83b7\u53d6\u672c\u5730\u89c6\u9891\u5217\u8868 --> \u7ed3\u675f \u7ed3\u675f \u7ed3\u675f \u8017\u65f6 = ");
        ((StringBuilder)object2).append(l10);
        ((StringBuilder)object2).append("\uff0c orginalSize:");
        ((StringBuilder)object2).append(n11);
        ((StringBuilder)object2).append(",size\uff1a");
        ((StringBuilder)object2).append(n10);
        object = ((StringBuilder)object2).toString();
        a02.t((String)object);
        return Unit.a;
    }
}

