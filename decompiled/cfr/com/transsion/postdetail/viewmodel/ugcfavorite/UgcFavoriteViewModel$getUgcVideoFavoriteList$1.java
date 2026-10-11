/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel.ugcfavorite;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.postdetail.bean.favorite.FeedFavorData;
import com.transsion.postdetail.viewmodel.ugcfavorite.UgcFavoriteViewModel;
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

final class UgcFavoriteViewModel$getUgcVideoFavoriteList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $page;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ UgcFavoriteViewModel this$0;

    UgcFavoriteViewModel$getUgcVideoFavoriteList$1(UgcFavoriteViewModel ugcFavoriteViewModel, String string2, String string3, Continuation continuation) {
        this.this$0 = ugcFavoriteViewModel;
        this.$page = string2;
        this.$userId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        UgcFavoriteViewModel ugcFavoriteViewModel = this.this$0;
        String string2 = this.$page;
        String string3 = this.$userId;
        object = new UgcFavoriteViewModel$getUgcVideoFavoriteList$1(ugcFavoriteViewModel, string2, string3, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (UgcFavoriteViewModel$getUgcVideoFavoriteList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((UgcFavoriteViewModel$getUgcVideoFavoriteList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        String string2;
        Object object2;
        int n8;
        Object object3;
        block9: {
            int n9;
            Object object4;
            int n10;
            String string3;
            block8: {
                int n11;
                block7: {
                    block6: {
                        object3 = IntrinsicsKt.f();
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
                            object = this.this$0;
                            object2 = UgcFavoriteViewModel.d((UgcFavoriteViewModel)object);
                            object = a.a;
                            string2 = ((vg.a$a)object).a();
                            string3 = this.$page;
                            n10 = UgcFavoriteViewModel.c();
                            String string4 = this.$userId;
                            this.label = n8;
                            object = object2.a(string2, string3, n10, string4, this);
                            if (object != object3) break block6;
                            return object3;
                        }
                        catch (Exception exception2) {}
                    }
                    object = (BaseDto)object;
                    object3 = lg.a.a;
                    string2 = "subscription";
                    object4 = new StringBuilder();
                    object2 = "favorite data ";
                    ((StringBuilder)object4).append((String)object2);
                    ((StringBuilder)object4).append(object);
                    string3 = ((StringBuilder)object4).toString();
                    n9 = 4;
                    n10 = 0;
                    object2 = object3;
                    a$a.f((a$a)object3, string2, string3, false, n9, null);
                    object4 = ((BaseDto)object).getData();
                    object4 = (FeedFavorData)object4;
                    if (object4 == null || (object4 = ((FeedFavorData)object4).getItems()) == null) break block7;
                    n11 = object4.size();
                    object4 = Boxing.d(n11);
                    break block8;
                    break block9;
                }
                n11 = 0;
                object4 = null;
            }
            string2 = "subscription";
            object2 = new StringBuilder();
            string3 = "favorite data size ";
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(object4);
            string3 = ((StringBuilder)object2).toString();
            n9 = 4;
            n10 = 0;
            object2 = object3;
            a$a.f((a$a)object3, string2, string3, false, n9, null);
            object3 = this.this$0;
            object3 = ((UgcFavoriteViewModel)object3).e();
            object = ((BaseDto)object).getData();
            ((b0)object3).n(object);
            return Unit.a;
        }
        exception2.printStackTrace();
        object3 = lg.a.a;
        String string5 = UgcFavoriteViewModel.class.getSimpleName();
        Intrinsics.g(string5, "getSimpleName(...)");
        String string6 = exception2.getMessage();
        object2 = new StringBuilder();
        string2 = "exceptionHandler ";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(string6);
        string6 = ((StringBuilder)object2).toString();
        ((a$a)object3).i(string5, string6, n8 != 0);
        return Unit.a;
    }
}

