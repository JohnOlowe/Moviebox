/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.shorttv_pugc.ShorttvModel$UGCVideo;
import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.n0;
import rt.a;
import rt.a$a;

final class ShortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $collectionId;
    final /* synthetic */ String $subjectId;
    final /* synthetic */ Ref$ObjectRef $ugcVideoIdMutable;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1(Ref$ObjectRef ref$ObjectRef, ShortTvViewModel shortTvViewModel, String string2, String string3, Continuation continuation) {
        this.$ugcVideoIdMutable = ref$ObjectRef;
        this.this$0 = shortTvViewModel;
        this.$collectionId = string2;
        this.$subjectId = string3;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Ref$ObjectRef ref$ObjectRef = this.$ugcVideoIdMutable;
        ShortTvViewModel shortTvViewModel = this.this$0;
        String string2 = this.$collectionId;
        String string3 = this.$subjectId;
        ShortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1 shortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1 = new ShortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1(ref$ObjectRef, shortTvViewModel, string2, string3, continuation);
        shortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1.L$0 = object;
        return shortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvViewModel$requestFirstVideo$1$2$1$ugcVideoDeferred$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block12: {
            block9: {
                block11: {
                    block10: {
                        block6: {
                            block7: {
                                block8: {
                                    var2_2 = IntrinsicsKt.f();
                                    var3_3 = this.label;
                                    var4_4 = 2;
                                    var5_5 = 1;
                                    if (var3_3 == 0) break block6;
                                    if (var3_3 == var5_5) break block7;
                                    if (var3_3 != var4_4) break block8;
                                    ResultKt.b(var1_1);
                                    break block9;
                                }
                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var1_1;
                            }
                            var6_6 = (n0)this.L$0;
                            ResultKt.b(var1_1);
                            break block10;
                        }
                        ResultKt.b(var1_1);
                        var1_1 = (n0)this.L$0;
                        var7_8 = var6_7 = this.$ugcVideoIdMutable.element;
                        var7_8 = (String)var6_7;
                        if (var7_8 != null) {
                            var6_7 = this.this$0;
                            var8_9 = this.$collectionId;
                            var9_10 = ShortTvViewModel.i((ShortTvViewModel)var6_7);
                            this.L$0 = var1_1;
                            this.label = var5_5;
                            var10_11 = 0;
                            var11_12 = 4;
                            var1_1 = a$a.b((a)var9_10, (String)var7_8, (String)var8_9, null, this, var11_12, null);
                            if (var1_1 == var2_2) {
                                return var2_2;
                            } else {
                                ** GOTO lbl34
                            }
                        }
                        break block11;
                    }
                    var1_1 = (ShorttvModel$UGCVideo)((BaseDto)var1_1).getData();
                    if (var1_1 != null) break block12;
                }
                var1_1 = this.this$0;
                var9_10 = this.$subjectId;
                var12_13 = ShortTvViewModel.i((ShortTvViewModel)var1_1);
                this.L$0 = null;
                this.label = var4_4;
                var7_8 = null;
                var10_11 = 2;
                var8_9 = this;
                var1_1 = a$a.c(var12_13, (String)var9_10, null, this, var10_11, null);
                if (var1_1 == var2_2) {
                    return var2_2;
                }
            }
            var1_1 = (ShorttvModel$UGCVideo)((BaseDto)var1_1).getData();
        }
        return var1_1;
    }
}

