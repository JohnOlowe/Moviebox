/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.home.bean.ugc.UGCFilterResponse;
import com.transsion.home.viewmodel.UGCFilterViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a$a;
import vg.a;

final class UGCFilterViewModel$getFilterItems$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $category;
    int label;
    final /* synthetic */ UGCFilterViewModel this$0;

    UGCFilterViewModel$getFilterItems$1(String string2, UGCFilterViewModel uGCFilterViewModel, Continuation continuation) {
        this.$category = string2;
        this.this$0 = uGCFilterViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$category;
        UGCFilterViewModel uGCFilterViewModel = this.this$0;
        object = new UGCFilterViewModel$getFilterItems$1(string2, uGCFilterViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UGCFilterViewModel$getFilterItems$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UGCFilterViewModel$getFilterItems$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        CharSequence charSequence;
        Object object2;
        boolean bl;
        String string2;
        StringBuilder stringBuilder;
        boolean bl2;
        Object object3;
        block9: {
            int n8;
            block8: {
                block7: {
                    block6: {
                        object3 = IntrinsicsKt.f();
                        bl2 = this.label;
                        stringBuilder = null;
                        string2 = "UGCFilterViewModel";
                        bl = true;
                        if (bl2) {
                            if (bl2 != bl) {
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block6;
                        }
                        ResultKt.b(object);
                        try {
                            object = lg.a.a;
                            object2 = this.$category;
                            charSequence = new StringBuilder();
                            String string3 = "getFilterItems: category=";
                            charSequence.append(string3);
                            charSequence.append((String)object2);
                            object2 = charSequence.toString();
                            ((a$a)object).c(string2, (String)object2, false);
                            object = this.this$0;
                            object = UGCFilterViewModel.f((UGCFilterViewModel)object);
                            object2 = a.a;
                            object2 = ((vg.a$a)object2).a();
                            charSequence = this.$category;
                            this.label = bl;
                            object = object.c((String)object2, (String)charSequence, this);
                            if (object != object3) break block6;
                            return object3;
                        }
                        catch (Exception exception2) {}
                    }
                    object = (BaseDto)object;
                    object3 = this.this$0;
                    object3 = ((UGCFilterViewModel)object3).k();
                    ((b0)object3).n(object);
                    object3 = lg.a.a;
                    object = ((BaseDto)object).getData();
                    object = (UGCFilterResponse)object;
                    if (object == null || (object = ((UGCFilterResponse)object).getItems()) == null) break block7;
                    n8 = object.size();
                    break block8;
                    break block9;
                }
                n8 = 0;
                object = null;
            }
            object2 = new StringBuilder();
            charSequence = "getFilterItems success: items size=";
            ((StringBuilder)object2).append((String)charSequence);
            ((StringBuilder)object2).append(n8);
            object = ((StringBuilder)object2).toString();
            ((a$a)object3).c(string2, (String)object, false);
            return Unit.a;
        }
        exception2.printStackTrace();
        object3 = this.this$0.k();
        bl2 = false;
        ((b0)object3).n(null);
        object3 = lg.a.a;
        String string4 = exception2.getMessage();
        object2 = this.$category;
        stringBuilder = new StringBuilder();
        charSequence = "getFilterItems error: ";
        stringBuilder.append((String)charSequence);
        stringBuilder.append(string4);
        stringBuilder.append(", category=");
        stringBuilder.append((String)object2);
        string4 = stringBuilder.toString();
        ((a$a)object3).i(string2, string4, bl);
        return Unit.a;
    }
}

