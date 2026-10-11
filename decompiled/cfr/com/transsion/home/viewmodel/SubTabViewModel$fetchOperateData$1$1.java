/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.home.bean.SubOperateData;
import com.transsion.home.viewmodel.SubTabViewModel;
import com.transsion.home.viewmodel.SubTabViewModel$fetchOperateData$1$1$invokeSuspend$$inlined$sortedBy$1;
import com.transsion.home.viewmodel.SubTabViewModel$fetchOperateData$1$1$operationTask$1;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

final class SubTabViewModel$fetchOperateData$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $grade;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ Ref$ObjectRef $operateData;
    final /* synthetic */ int $tabId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SubTabViewModel this$0;

    SubTabViewModel$fetchOperateData$1$1(Ref$ObjectRef ref$ObjectRef, SubTabViewModel subTabViewModel, int n8, boolean bl, String string2, Continuation continuation) {
        this.$operateData = ref$ObjectRef;
        this.this$0 = subTabViewModel;
        this.$tabId = n8;
        this.$isRefresh = bl;
        this.$grade = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = this.$operateData;
        SubTabViewModel subTabViewModel = this.this$0;
        int n8 = this.$tabId;
        boolean bl = this.$isRefresh;
        String string2 = this.$grade;
        SubTabViewModel$fetchOperateData$1$1 subTabViewModel$fetchOperateData$1$1 = new SubTabViewModel$fetchOperateData$1$1(ref$ObjectRef, subTabViewModel, n8, bl, string2, continuation);
        subTabViewModel$fetchOperateData$1$1.L$0 = object;
        return subTabViewModel$fetchOperateData$1$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubTabViewModel$fetchOperateData$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubTabViewModel$fetchOperateData$1$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3 = IntrinsicsKt.f();
        int n8 = this.label;
        List list2 = null;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            object3 = (Ref$ObjectRef)this.L$0;
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            Object object4 = object = this.L$0;
            object4 = (n0)object;
            object = this.this$0;
            n8 = this.$tabId;
            String string2 = this.$grade;
            SubTabViewModel$fetchOperateData$1$1$operationTask$1 subTabViewModel$fetchOperateData$1$1$operationTask$1 = new SubTabViewModel$fetchOperateData$1$1$operationTask$1((SubTabViewModel)object, n8, string2, null);
            int n10 = 3;
            string2 = null;
            object = i.b((n0)object4, null, null, subTabViewModel$fetchOperateData$1$1$operationTask$1, n10, null);
            this.L$0 = object2 = this.$operateData;
            this.label = n9;
            object = object.i(this);
            if (object == object3) {
                return object3;
            }
            object3 = object2;
        }
        ((Ref$ObjectRef)object3).element = object;
        object3 = object = this.$operateData.element;
        object3 = (SubOperateData)object;
        if (object3 != null) {
            if ((object = (SubOperateData)object) != null && (object = ((SubOperateData)object).getItems()) != null) {
                object = (Iterable)object;
                object2 = new SubTabViewModel$fetchOperateData$1$1$invokeSuspend$$inlined$sortedBy$1();
                if ((object = CollectionsKt.I0((Iterable)object, (Comparator)object2)) != null) {
                    object = (Collection)object;
                    list2 = CollectionsKt.U0((Collection)object);
                }
            }
            ((SubOperateData)object3).setItems(list2);
        }
        object = this.this$0;
        object3 = (SubOperateData)this.$operateData.element;
        SubTabViewModel.h((SubTabViewModel)object, (SubOperateData)object3);
        object = this.this$0;
        int n11 = this.$tabId;
        object2 = (SubOperateData)this.$operateData.element;
        SubTabViewModel.i((SubTabViewModel)object, n11, (SubOperateData)object2);
        boolean bl = this.$isRefresh;
        if (bl) {
            object = this.this$0.q();
            object3 = this.$operateData.element;
            ((b0)object).n(object3);
            object = this.this$0;
            SubTabViewModel.k((SubTabViewModel)object, n9);
            return Unit.a;
        }
        object = this.this$0.p();
        object3 = this.$operateData.element;
        ((b0)object).n(object3);
        return Unit.a;
    }
}

