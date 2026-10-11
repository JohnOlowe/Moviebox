/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.transsion.home.bean.SubOperateData;
import com.transsion.home.viewmodel.SubTabViewModel;
import com.transsion.home.viewmodel.SubTabViewModel$fetchOperateData$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.l2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class SubTabViewModel$fetchOperateData$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $grade;
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ Ref$ObjectRef $operateData;
    final /* synthetic */ int $tabId;
    int label;
    final /* synthetic */ SubTabViewModel this$0;

    SubTabViewModel$fetchOperateData$1(boolean bl, SubTabViewModel subTabViewModel, Ref$ObjectRef ref$ObjectRef, int n8, String string2, Continuation continuation) {
        this.$isRefresh = bl;
        this.this$0 = subTabViewModel;
        this.$operateData = ref$ObjectRef;
        this.$tabId = n8;
        this.$grade = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        boolean bl = this.$isRefresh;
        SubTabViewModel subTabViewModel = this.this$0;
        Ref$ObjectRef ref$ObjectRef = this.$operateData;
        int n8 = this.$tabId;
        String string2 = this.$grade;
        object = new SubTabViewModel$fetchOperateData$1(bl, subTabViewModel, ref$ObjectRef, n8, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SubTabViewModel$fetchOperateData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SubTabViewModel$fetchOperateData$1)object).invokeSuspend(object2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2 = IntrinsicsKt.f();
        boolean bl = this.label;
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            try {
                ResultKt.b(object);
                return Unit.a;
            }
            catch (Exception exception2) {}
        } else {
            ResultKt.b(object);
            {
                Ref$ObjectRef ref$ObjectRef = this.$operateData;
                SubTabViewModel subTabViewModel = this.this$0;
                int n8 = this.$tabId;
                boolean bl3 = this.$isRefresh;
                String string2 = this.$grade;
                Object object3 = object;
                object = new SubTabViewModel$fetchOperateData$1$1(ref$ObjectRef, subTabViewModel, n8, bl3, string2, null);
                this.label = bl2;
                object = l2.c((Function2)object, this);
                if (object != object2) return Unit.a;
                return object2;
            }
        }
        exception2.printStackTrace();
        object2 = a.a;
        Object object4 = exception2.getMessage();
        CharSequence charSequence = new StringBuilder();
        String string3 = "exceptionHandler ";
        charSequence.append(string3);
        charSequence.append((String)object4);
        object4 = charSequence.toString();
        charSequence = "SubTabFragment";
        ((a$a)object2).i((String)charSequence, (String)object4, bl2);
        int n9 = this.$isRefresh;
        object2 = null;
        if (n9 != 0) {
            object4 = this.this$0.q();
            ((b0)object4).n(null);
            return Unit.a;
        }
        object4 = (SubOperateData)this.$operateData.element;
        if (object4 != null && (object4 = ((SubOperateData)object4).getItems()) != null) {
            n9 = object4.size();
        } else {
            n9 = 0;
            object4 = null;
        }
        if (n9 > 0) {
            object4 = this.this$0.p();
            object2 = this.$operateData.element;
            ((b0)object4).n(object2);
            return Unit.a;
        }
        object4 = this.this$0.p();
        ((b0)object4).n(null);
        return Unit.a;
    }
}

