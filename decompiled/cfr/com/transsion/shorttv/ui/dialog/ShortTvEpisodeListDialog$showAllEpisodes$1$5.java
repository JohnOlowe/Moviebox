/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.ui.dialog.ShortTvEpisodeListDialog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import js.e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import p6.d;
import yr.b;

final class ShortTvEpisodeListDialog$showAllEpisodes$1$5
extends SuspendLambda
implements Function2 {
    final /* synthetic */ int $selectEp;
    final /* synthetic */ String $subjectId;
    int label;
    final /* synthetic */ ShortTvEpisodeListDialog this$0;

    ShortTvEpisodeListDialog$showAllEpisodes$1$5(ShortTvEpisodeListDialog shortTvEpisodeListDialog, String string2, int n8, Continuation continuation) {
        this.this$0 = shortTvEpisodeListDialog;
        this.$subjectId = string2;
        this.$selectEp = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        ShortTvEpisodeListDialog shortTvEpisodeListDialog = this.this$0;
        String string2 = this.$subjectId;
        int n8 = this.$selectEp;
        object = new ShortTvEpisodeListDialog$showAllEpisodes$1$5(shortTvEpisodeListDialog, string2, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (ShortTvEpisodeListDialog$showAllEpisodes$1$5)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((ShortTvEpisodeListDialog$showAllEpisodes$1$5)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     */
    public final Object invokeSuspend(Object var1_1) {
        block19: {
            block18: {
                block17: {
                    block15: {
                        block16: {
                            var2_2 = IntrinsicsKt.f();
                            var3_3 = this.label;
                            var4_4 = 1;
                            if (var3_3 == 0) break block15;
                            if (var3_3 != var4_4) break block16;
                            ResultKt.b(var1_1);
                            break block17;
                        }
                        var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw var1_1;
                    }
                    ResultKt.b(var1_1);
                    var1_1 = ShortTvEpisodeListDialog.y0(this.this$0).s0();
                    if (var1_1 != null) {
                        var5_5 = this.$subjectId;
                        this.label = var4_4;
                        if ((var1_1 = var1_1.b((String)var5_5, this)) == var2_2) {
                            return var2_2;
                        } else {
                            ** GOTO lbl20
                        }
                    }
                    break block18;
                }
                var1_1 = (List)var1_1;
                if (var1_1 != null) break block19;
            }
            var1_1 = new ArrayList();
        }
        if ((var2_2 = (List)ShortTvEpisodeListDialog.y0(this.this$0).F0().f()) != null) {
            var2_2 = (Iterable)var2_2;
            var5_5 = new ArrayList();
            var2_2 = var2_2.iterator();
            while (var6_6 = var2_2.hasNext()) {
                var7_7 = var2_2.next();
                var8_8 = var7_7 instanceof e;
                if (var8_8 == 0) continue;
                var5_5.add(var7_7);
            }
        } else {
            var5_5 = CollectionsKt.l();
        }
        var1_1 = var1_1.iterator();
        while ((var9_9 = var1_1.hasNext()) != 0) {
            block14: {
                var2_2 = (ShortTVItem)var1_1.next();
                var7_7 = var5_5;
                var7_7 = ((Iterable)var5_5).iterator();
                while ((var8_8 = var7_7.hasNext()) != 0) {
                    var11_11 = var10_10 = var7_7.next();
                    var11_11 = (e)var10_10;
                    var12_12 = var11_11.c();
                    if (var12_12 != (var13_13 = var2_2.getEp())) continue;
                    break block14;
                }
                var8_8 = 0;
                var10_10 = null;
            }
            if ((var10_10 = (e)var10_10) == null || (var7_7 = var10_10.d()) != null) continue;
            var10_10.h((ShortTVItem)var2_2);
        }
        var1_1 = ShortTvEpisodeListDialog.t0(this.this$0);
        if (var1_1 != null && (var1_1 = var1_1.d) != null) {
            var2_2 = ShortTvEpisodeListDialog.s0(this.this$0);
            var7_7 = this.this$0;
            var8_8 = this.$selectEp;
            var5_5 = CollectionsKt.U0((Collection)var5_5);
            var2_2.q1((List)var5_5);
            var5_5 = ShortTvEpisodeListDialog.w0((ShortTvEpisodeListDialog)var7_7);
            var2_2.w1((d)var5_5);
            var2_2.D1(var8_8);
            var1_1.setAdapter((RecyclerView$Adapter)var2_2);
        }
        if ((var1_1 = ShortTvEpisodeListDialog.t0(this.this$0)) != null && (var1_1 = var1_1.c) != null) {
            b.b((View)var1_1);
        }
        var1_1 = ShortTvEpisodeListDialog.y0(this.this$0);
        var2_2 = this.$subjectId;
        var1_1.w0((String)var2_2, var4_4);
        var1_1 = this.this$0;
        var14_14 = ShortTvEpisodeListDialog.z0((ShortTvEpisodeListDialog)var1_1);
        var9_9 = 20;
        if (var14_14 > var9_9) {
            var1_1 = ShortTvEpisodeListDialog.y0(this.this$0);
            var2_2 = this.$subjectId;
            var3_3 = 21;
            var1_1.w0((String)var2_2, var3_3);
        }
        return Unit.a;
    }
}

