/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv.bean.OperatingResp;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.c;
import vg.a;

final class ShortTvViewModel$getOperatingList$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $tabId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$getOperatingList$1$1(ShortTvViewModel shortTvViewModel, int n8, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        this.$tabId = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvViewModel shortTvViewModel = this.this$0;
        int n8 = this.$tabId;
        ShortTvViewModel$getOperatingList$1$1 shortTvViewModel$getOperatingList$1$1 = new ShortTvViewModel$getOperatingList$1$1(shortTvViewModel, n8, continuation);
        shortTvViewModel$getOperatingList$1$1.L$0 = object;
        return shortTvViewModel$getOperatingList$1$1;
    }

    public final Object invoke(c object, Continuation object2) {
        object = (ShortTvViewModel$getOperatingList$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$getOperatingList$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            Object object2;
            Object object3;
            Object object4;
            int n8;
            int n9;
            Object object5;
            block7: {
                block3: {
                    block4: {
                        block5: {
                            object5 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n9 = 2;
                            n8 = 1;
                            if (n10 == 0) break block3;
                            if (n10 == n8) break block4;
                            if (n10 != n9) break block5;
                            ResultKt.b(object);
                            break block6;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    object4 = (c)this.L$0;
                    ResultKt.b(object);
                    break block7;
                }
                ResultKt.b(object);
                object4 = object = this.L$0;
                object4 = (c)object;
                object = ShortTvViewModel.t(this.this$0);
                object3 = a.a.a();
                int n11 = this.$tabId;
                this.L$0 = object4;
                this.label = n8;
                object2 = "";
                object = object.i((String)object3, n11, (String)object2, this);
                if (object == object5) {
                    return object5;
                }
            }
            object = (BaseDto)object;
            object2 = ((BaseDto)object).getCode();
            object3 = "0";
            n8 = Intrinsics.c(object2, object3) ? 1 : 0;
            if (n8 != 0 && (object2 = ((BaseDto)object).getData()) != null && (object2 = (OperatingResp)((BaseDto)object).getData()) != null) {
                object3 = this.this$0;
                String string2 = "from_net";
                ((OperatingResp)object2).setSourceFrom(string2);
                ShortTvViewModel.H((ShortTvViewModel)object3, (OperatingResp)object2);
            }
            object = ((BaseDto)object).getData();
            n8 = 0;
            object2 = null;
            this.L$0 = null;
            this.label = n9;
            if ((object = object4.emit(object, this)) == object5) {
                return object5;
            }
        }
        return Unit.a;
    }
}

