/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv._channel.ui.viewmodel;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv._channel.ui.viewmodel.ShortTvPlayListViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import nr.a;
import nr.a$a;

final class ShortTvPlayListViewModel$getPlayList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $category;
    final /* synthetic */ String $label;
    final /* synthetic */ String $recType;
    final /* synthetic */ int $tabId;
    final /* synthetic */ String $topIds;
    int label;
    final /* synthetic */ ShortTvPlayListViewModel this$0;

    ShortTvPlayListViewModel$getPlayList$1(ShortTvPlayListViewModel shortTvPlayListViewModel, String string2, String string3, String string4, String string5, int n8, Continuation continuation) {
        this.this$0 = shortTvPlayListViewModel;
        this.$label = string2;
        this.$category = string3;
        this.$recType = string4;
        this.$topIds = string5;
        this.$tabId = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvPlayListViewModel shortTvPlayListViewModel = this.this$0;
        String string2 = this.$label;
        String string3 = this.$category;
        String string4 = this.$recType;
        String string5 = this.$topIds;
        int n8 = this.$tabId;
        object = new ShortTvPlayListViewModel$getPlayList$1(shortTvPlayListViewModel, string2, string3, string4, string5, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvPlayListViewModel$getPlayList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvPlayListViewModel$getPlayList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object invokeSuspend(Object object) {
        Exception exception2;
        ShortTvPlayListViewModel$getPlayList$1 shortTvPlayListViewModel$getPlayList$1;
        block8: {
            Object object2;
            int n8;
            Object object3;
            block7: {
                shortTvPlayListViewModel$getPlayList$1 = this;
                object3 = IntrinsicsKt.f();
                int n9 = this.label;
                n8 = 1;
                if (n9 != 0) {
                    if (n9 != n8) {
                        object3 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object3;
                    }
                    ResultKt.b(object);
                    object2 = object;
                    break block7;
                }
                ResultKt.b(object);
                try {
                    object2 = this.this$0;
                    object2 = ShortTvPlayListViewModel.d((ShortTvPlayListViewModel)object2);
                    ShortTvPlayListViewModel shortTvPlayListViewModel = this.this$0;
                    int n10 = shortTvPlayListViewModel.e();
                    ShortTvPlayListViewModel shortTvPlayListViewModel2 = this.this$0;
                    int n11 = ShortTvPlayListViewModel.c(shortTvPlayListViewModel2);
                    String string2 = this.$label;
                    String string3 = this.$category;
                    String string4 = this.$recType;
                    String string5 = this.$topIds;
                    int n12 = this.$tabId;
                    this.label = n8;
                    n8 = 0;
                    int n13 = 1;
                    object2 = a$a.a((a)object2, null, n10, n11, string2, string3, string4, string5, n12, this, n13, null);
                    if (object2 != object3) break block7;
                    return object3;
                }
                catch (Exception exception2) {}
            }
            object2 = (BaseDto)object2;
            object3 = ((BaseDto)object2).getData();
            if (object3 != null) {
                object3 = shortTvPlayListViewModel$getPlayList$1.this$0;
                object3 = ((ShortTvPlayListViewModel)object3).g();
                object2 = ((BaseDto)object2).getData();
                ((b0)object3).n(object2);
                object3 = shortTvPlayListViewModel$getPlayList$1.this$0;
                int n14 = ((ShortTvPlayListViewModel)object3).e();
                object2 = shortTvPlayListViewModel$getPlayList$1.this$0;
                n8 = n14 + 1;
                ((ShortTvPlayListViewModel)object2).i(n8);
                Boxing.d(n14);
                return Unit.a;
            }
            break block8;
            object3 = shortTvPlayListViewModel$getPlayList$1.this$0;
            object3 = ((ShortTvPlayListViewModel)object3).g();
            ((b0)object3).n(null);
            return Unit.a;
        }
        exception2.printStackTrace();
        b0 b02 = shortTvPlayListViewModel$getPlayList$1.this$0.g();
        b02.n(null);
        return Unit.a;
    }
}

