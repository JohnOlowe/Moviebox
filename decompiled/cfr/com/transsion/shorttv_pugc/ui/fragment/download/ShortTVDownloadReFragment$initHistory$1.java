/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

import com.transsion.shorttv_pugc.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment$initHistory$1$1$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class ShortTVDownloadReFragment$initHistory$1
extends SuspendLambda
implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ ShortTVDownloadReFragment this$0;

    ShortTVDownloadReFragment$initHistory$1(ShortTVDownloadReFragment shortTVDownloadReFragment, Continuation continuation) {
        this.this$0 = shortTVDownloadReFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.this$0;
        object = new ShortTVDownloadReFragment$initHistory$1(shortTVDownloadReFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTVDownloadReFragment$initHistory$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTVDownloadReFragment$initHistory$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block6: {
            block9: {
                block8: {
                    block7: {
                        block3: {
                            block4: {
                                block5: {
                                    var2_2 = IntrinsicsKt.f();
                                    var3_3 = this.label;
                                    var4_4 = 2;
                                    var5_5 = 1;
                                    if (var3_3 == 0) break block3;
                                    if (var3_3 == var5_5) break block4;
                                    if (var3_3 != var4_4) break block5;
                                    ResultKt.b(var1_1);
                                    break block6;
                                }
                                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                throw var1_1;
                            }
                            var6_6 = (ShortTVDownloadReFragment)this.L$0;
                            ResultKt.b(var1_1);
                            break block7;
                        }
                        ResultKt.b(var1_1);
                        var1_1 = ShortTVDownloadReFragment.F0(this.this$0);
                        if (var1_1 == null) break block6;
                        var6_6 = this.this$0;
                        var7_7 = var6_6.g0().O();
                        if (var7_7 != null) {
                            this.L$0 = var6_6;
                            this.label = var5_5;
                            if ((var1_1 = var7_7.c((String)var1_1, this)) == var2_2) {
                                return var2_2;
                            } else {
                                ** GOTO lbl29
                            }
                        }
                        break block8;
                    }
                    var1_1 = (ShortTvInnerPlayBean)var1_1;
                    break block9;
                }
                var1_1 = null;
            }
            var8_8 = y0.c();
            var7_7 = new ShortTVDownloadReFragment$initHistory$1$1$1(var6_6, (ShortTvInnerPlayBean)var1_1, null);
            this.L$0 = null;
            this.label = var4_4;
            var1_1 = i.g(var8_8, (Function2)var7_7, this);
            if (var1_1 == var2_2) {
                return var2_2;
            }
        }
        return Unit.a;
    }
}

