/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback;

import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.usercenter.setting.labelsfeedback.LabelsFeedbackActivity;
import com.transsion.usercenter.setting.labelsfeedback.model.FbDataModel;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOption;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOption$a;
import com.transsion.usercenter.setting.labelsfeedback.model.FbOptionList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import vg.a$a;
import yw.a;
import zg.c;

final class LabelsFeedbackActivity$onCreate$5
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ LabelsFeedbackActivity this$0;

    LabelsFeedbackActivity$onCreate$5(LabelsFeedbackActivity labelsFeedbackActivity, Continuation continuation) {
        this.this$0 = labelsFeedbackActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LabelsFeedbackActivity labelsFeedbackActivity = this.this$0;
        object = new LabelsFeedbackActivity$onCreate$5(labelsFeedbackActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LabelsFeedbackActivity$onCreate$5)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LabelsFeedbackActivity$onCreate$5)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        Object object2;
        int n8;
        Object object3;
        block7: {
            object3 = IntrinsicsKt.f();
            n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 != n9) {
                    object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    throw object;
                }
                ResultKt.b(object);
                break block7;
            }
            ResultKt.b(object);
            object = c.e.a();
            object2 = a.class;
            object = (a)((c)object).h((Class)object2);
            try {
                object2 = vg.a.a;
                object2 = ((a$a)object2).a();
                this.label = n9;
                object = object.b((String)object2, this);
                if (object != object3) break block7;
                return object3;
            }
            catch (Exception exception2) {}
        }
        object = (BaseDto)object;
        object = ((BaseDto)object).getData();
        object = (FbOptionList)object;
        if (object == null) return Unit.a;
        object3 = this.this$0;
        object2 = LabelsFeedbackActivity.l0((LabelsFeedbackActivity)object3);
        if (object2 == null) {
            object2 = "model";
            Intrinsics.z((String)object2);
            n8 = 0;
            object2 = null;
        }
        List list2 = ((FbOptionList)object).getLabelList();
        ((FbDataModel)object2).setOptions(list2);
        object3 = LabelsFeedbackActivity.k0((LabelsFeedbackActivity)object3);
        ((RecyclerView$Adapter)object3).notifyDataSetChanged();
        object3 = FbOption.Companion;
        ((FbOption$a)object3).d((FbOptionList)object);
        return Unit.a;
        exception2.printStackTrace();
        return Unit.a;
    }
}

