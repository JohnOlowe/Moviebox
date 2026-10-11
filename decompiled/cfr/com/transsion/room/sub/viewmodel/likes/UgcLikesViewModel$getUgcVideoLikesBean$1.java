/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.viewmodel.likes;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.room.sub.bean.likes.GetUgcVideoLikesBean;
import com.transsion.room.sub.viewmodel.likes.UgcLikesViewModel;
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
import vg.a;

final class UgcLikesViewModel$getUgcVideoLikesBean$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $page;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ UgcLikesViewModel this$0;

    UgcLikesViewModel$getUgcVideoLikesBean$1(String string2, String string3, UgcLikesViewModel ugcLikesViewModel, Continuation continuation) {
        this.$page = string2;
        this.$userId = string3;
        this.this$0 = ugcLikesViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$page;
        String string3 = this.$userId;
        UgcLikesViewModel ugcLikesViewModel = this.this$0;
        object = new UgcLikesViewModel$getUgcVideoLikesBean$1(string2, string3, ugcLikesViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UgcLikesViewModel$getUgcVideoLikesBean$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UgcLikesViewModel$getUgcVideoLikesBean$1)object).invokeSuspend(object2);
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
        String string2;
        int n8;
        Object object4;
        block9: {
            int n9;
            int n10;
            String string3;
            block8: {
                int n11;
                block7: {
                    block6: {
                        object4 = IntrinsicsKt.f();
                        n11 = this.label;
                        n8 = 1;
                        if (n11 != 0) {
                            if (n11 != n8) {
                                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw object;
                            }
                            ResultKt.b(object);
                            break block6;
                        }
                        ResultKt.b(object);
                        try {
                            object = lg.a.a;
                            string2 = "UgcLikesViewModel";
                            object3 = this.$page;
                            object2 = new StringBuilder();
                            string3 = "Likes page:";
                            ((StringBuilder)object2).append(string3);
                            ((StringBuilder)object2).append((String)object3);
                            string3 = ((StringBuilder)object2).toString();
                            n10 = 4;
                            n9 = 0;
                            object2 = object;
                            a$a.f((a$a)object, string2, string3, false, n10, null);
                            string2 = "UgcLikesViewModel";
                            n11 = UgcLikesViewModel.c();
                            object2 = new StringBuilder();
                            string3 = "Likes perPage:";
                            ((StringBuilder)object2).append(string3);
                            ((StringBuilder)object2).append(n11);
                            string3 = ((StringBuilder)object2).toString();
                            n10 = 4;
                            n9 = 0;
                            object2 = object;
                            a$a.f((a$a)object, string2, string3, false, n10, null);
                            string2 = "UgcLikesViewModel";
                            object3 = this.$userId;
                            object2 = new StringBuilder();
                            string3 = "Likes userId:";
                            ((StringBuilder)object2).append(string3);
                            ((StringBuilder)object2).append((String)object3);
                            string3 = ((StringBuilder)object2).toString();
                            n10 = 4;
                            n9 = 0;
                            object2 = object;
                            a$a.f((a$a)object, string2, string3, false, n10, null);
                            object = this.this$0;
                            object2 = UgcLikesViewModel.d((UgcLikesViewModel)object);
                            object = a.a;
                            string2 = ((vg.a$a)object).a();
                            string3 = this.$page;
                            n9 = UgcLikesViewModel.c();
                            String string4 = this.$userId;
                            this.label = n8;
                            object = object2.b(string2, string3, n9, string4, this);
                            if (object != object4) break block6;
                            return object4;
                        }
                        catch (Exception exception2) {}
                    }
                    object = (BaseDto)object;
                    object4 = lg.a.a;
                    string2 = "UgcLikesViewModel";
                    object3 = new StringBuilder();
                    object2 = "Likes getUgcVideoLikesBean ";
                    ((StringBuilder)object3).append((String)object2);
                    ((StringBuilder)object3).append(object);
                    string3 = ((StringBuilder)object3).toString();
                    n10 = 4;
                    n9 = 0;
                    object2 = object4;
                    a$a.f((a$a)object4, string2, string3, false, n10, null);
                    object3 = ((BaseDto)object).getData();
                    object3 = (GetUgcVideoLikesBean)object3;
                    if (object3 == null || (object3 = ((GetUgcVideoLikesBean)object3).getItems()) == null) break block7;
                    n11 = object3.size();
                    object3 = Boxing.d(n11);
                    break block8;
                    break block9;
                }
                n11 = 0;
                object3 = null;
            }
            string2 = "UgcLikesViewModel";
            object2 = new StringBuilder();
            string3 = "Likes getUgcVideoLikesBean size:";
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(object3);
            string3 = ((StringBuilder)object2).toString();
            n10 = 4;
            n9 = 0;
            object2 = object4;
            a$a.f((a$a)object4, string2, string3, false, n10, null);
            object4 = this.this$0;
            object4 = ((UgcLikesViewModel)object4).f();
            object = ((BaseDto)object).getData();
            ((b0)object4).n(object);
            return Unit.a;
        }
        exception2.printStackTrace();
        object4 = lg.a.a;
        object3 = UgcLikesViewModel.class.getSimpleName();
        Intrinsics.g(object3, "getSimpleName(...)");
        String string5 = exception2.getMessage();
        object2 = new StringBuilder();
        string2 = "exceptionHandler ";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(string5);
        string5 = ((StringBuilder)object2).toString();
        ((a$a)object4).i((String)object3, string5, n8 != 0);
        return Unit.a;
    }
}

