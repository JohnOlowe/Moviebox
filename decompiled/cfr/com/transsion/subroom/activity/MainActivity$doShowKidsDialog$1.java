/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import ak.o;
import android.content.Context;
import com.transsion.baselib.kids.KidsAccountManager;
import com.transsion.subroom.activity.MainActivity;
import com.transsion.usercenter.kids.AccountSwitchDialog;
import com.transsion.usercenter.kids.CreateKidsProfileDialog;
import com.transsion.usercenter.kids.CreateKidsProfileDialog$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class MainActivity$doShowKidsDialog$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ MainActivity this$0;

    MainActivity$doShowKidsDialog$1(MainActivity mainActivity, Continuation continuation) {
        this.this$0 = mainActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        MainActivity mainActivity = this.this$0;
        object = new MainActivity$doShowKidsDialog$1(mainActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (MainActivity$doShowKidsDialog$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((MainActivity$doShowKidsDialog$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block20: {
            block19: {
                block15: {
                    block17: {
                        block18: {
                            block16: {
                                block12: {
                                    block13: {
                                        block14: {
                                            var2_2 = IntrinsicsKt.f();
                                            var3_3 = this.label;
                                            var4_4 = 2 != 0;
                                            var5_5 = true;
                                            if (!var3_3) break block12;
                                            if (var3_3 == var5_5) break block13;
                                            if (var3_3 != var4_4) break block14;
                                            ResultKt.b(var1_1);
                                            break block15;
                                        }
                                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        throw var1_1;
                                    }
                                    ResultKt.b(var1_1);
                                    break block16;
                                }
                                ResultKt.b(var1_1);
                                var1_1 = o.a;
                                var6_6 = var1_1.j();
                                if (!var6_6) {
                                    return Unit.a;
                                }
                                var1_1 = KidsAccountManager.a;
                                var7_7 = var1_1.f();
                                if (var7_7 != null) {
                                    var3_3 = var1_1.j();
                                    if (var3_3) {
                                        a$a.f(a.a, "MainActivity", "switchDialogSuppressed.", false, 4, null);
                                        return Unit.a;
                                    }
                                    this.label = var5_5;
                                    if ((var1_1 = var1_1.o(this)) == var2_2) {
                                        return var2_2;
                                    } else {
                                        ** GOTO lbl33
                                    }
                                }
                                break block17;
                            }
                            var1_1 = (Boolean)var1_1;
                            var6_6 = var1_1.booleanValue();
                            if (!var6_6) {
                                return Unit.a;
                            }
                            var1_1 = this.this$0;
                            var6_6 = var1_1.isDestroyed();
                            if (var6_6 || (var6_6 = (var1_1 = this.this$0).isFinishing())) break block18;
                            var1_1 = AccountSwitchDialog.g.a(var5_5);
                            var2_2 = this.this$0;
                            var7_7 = "AccountSwitchDialog";
                            var1_1.X((Context)var2_2, (String)var7_7);
                            break block19;
                        }
                        return Unit.a;
                    }
                    var3_3 = var1_1.g();
                    if (var3_3) {
                        a$a.f(a.a, "MainActivity", "createDialogSuppressed.", false, 4, null);
                        return Unit.a;
                    }
                    this.label = var4_4;
                    if ((var1_1 = var1_1.o(this)) == var2_2) {
                        return var2_2;
                    }
                }
                var1_1 = (Boolean)var1_1;
                var6_6 = var1_1.booleanValue();
                if (!var6_6) {
                    return Unit.a;
                }
                var1_1 = this.this$0;
                var6_6 = var1_1.isDestroyed();
                if (var6_6 || (var6_6 = (var1_1 = this.this$0).isFinishing())) break block20;
                var2_2 = CreateKidsProfileDialog.h;
                var8_8 = 1;
                var3_3 = false;
                var4_4 = true;
                var5_5 = false;
                var1_1 = CreateKidsProfileDialog$a.b((CreateKidsProfileDialog$a)var2_2, false, var4_4, false, var8_8, null);
                var2_2 = this.this$0;
                var7_7 = "CreateKidsProfileDialog";
                var1_1.X((Context)var2_2, (String)var7_7);
            }
            return Unit.a;
        }
        return Unit.a;
    }
}

