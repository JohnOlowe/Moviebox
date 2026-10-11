/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.viewmodel;

import android.text.TextUtils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.manager.DownloadEsHelper;
import com.transsnet.downloader.viewmodel.LocalFileViewModel;
import com.transsnet.downloader.viewmodel.a0;
import com.transsnet.downloader.viewmodel.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class LocalFileViewModel$getOutsideLocalVideoList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $fromDb;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;
    final /* synthetic */ LocalFileViewModel this$0;

    LocalFileViewModel$getOutsideLocalVideoList$1(LocalFileViewModel localFileViewModel, boolean bl, Continuation continuation) {
        this.this$0 = localFileViewModel;
        this.$fromDb = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocalFileViewModel localFileViewModel = this.this$0;
        boolean bl = this.$fromDb;
        object = new LocalFileViewModel$getOutsideLocalVideoList$1(localFileViewModel, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocalFileViewModel$getOutsideLocalVideoList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocalFileViewModel$getOutsideLocalVideoList$1)object).invokeSuspend(object2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object invokeSuspend(Object var1_1) {
        block7: {
            block8: {
                block9: {
                    var2_2 = IntrinsicsKt.f();
                    var3_3 = this.label;
                    var4_4 = 2 != 0;
                    var5_5 = true;
                    if (!var3_3) break block7;
                    if (var3_3 == var5_5) break block8;
                    if (var3_3 != var4_4) break block9;
                    var3_3 = this.Z$0;
                    var6_6 = (DownloadBean)this.L$3;
                    var7_7 = (Iterator)this.L$2;
                    var8_8 = (LocalFileViewModel)this.L$1;
                    var9_9 = (List)this.L$0;
                    ResultKt.b(var1_1);
                    ** GOTO lbl100
                }
                var1_1 = new Iterator<T>("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            var3_3 = this.Z$0;
            var6_6 = (j0)this.L$3;
            var7_7 = (Iterator)this.L$2;
            var8_8 = (LocalFileViewModel)this.L$1;
            var9_9 = (List)this.L$0;
            ResultKt.b(var1_1);
            ** GOTO lbl81
        }
        ResultKt.b(var1_1);
        var1_1 = a0.a;
        var3_3 = var1_1.a();
        if (!var3_3) {
            LocalFileViewModel.h(this.this$0).n(null);
            return Unit.a;
        }
        var10_10 = System.currentTimeMillis();
        var12_11 = a.a;
        var9_9 = this.this$0.f();
        var13_12 = 4;
        var8_8 = var12_11;
        a$a.f((a$a)var12_11, (String)var9_9, "\u5f00\u59cb\u83b7\u53d6\u7ad9\u5916\u89c6\u9891 ", false, var13_12, null);
        var1_1 = var1_1.n();
        var14_13 = new ArrayList();
        var9_9 = this.this$0.f();
        var15_14 = var1_1.size();
        var16_15 = System.currentTimeMillis() - var10_10;
        var6_6 = new StringBuilder();
        var6_6.append("getOutsideVideoDownloadList --> videos = ");
        var6_6.append(var15_14);
        var7_7 = " --- consume = ";
        var6_6.append((String)var7_7);
        var6_6.append(var16_15);
        var18_16 = var6_6.toString();
        var8_8 = var12_11;
        a$a.f((a$a)var12_11, (String)var9_9, var18_16, false, var13_12, null);
        var1_1 = (Iterable)var1_1;
        var3_3 = this.$fromDb;
        var6_6 = this.this$0;
        var1_1 = var1_1.iterator();
        block0: while (var19_17 = var1_1.hasNext()) {
            var7_7 = (j0)var1_1.next();
            var8_8 = DownloadEsHelper.m.a();
            var9_9 = var7_7.e();
            if (var9_9 == null) {
                var9_9 = "";
            }
            this.L$0 = var14_13;
            this.L$1 = var6_6;
            this.L$2 = var1_1;
            this.L$3 = var7_7;
            this.Z$0 = var3_3;
            this.label = var5_5;
            if ((var8_8 = var8_8.E((String)var9_9, var3_3, this)) == var2_2) {
                return var2_2;
            }
            var9_9 = var14_13;
            var20_18 = var7_7;
            var7_7 = var1_1;
            var1_1 = var8_8;
            var8_8 = var6_6;
            var6_6 = var20_18;
lbl81:
            // 2 sources

            var1_1 = (DownloadBean)var1_1;
            if (var1_1 != null && !(var21_19 = TextUtils.isEmpty(var18_16 = var1_1.getCover()))) {
                var9_9.add(var1_1);
lbl85:
                // 2 sources

                while (true) {
                    var1_1 = var7_7;
                    var6_6 = var8_8;
                    var14_13 = var9_9;
                    continue block0;
                    break;
                }
            }
            var6_6 = var8_8.c((j0)var6_6);
            var1_1 = DownloadEsHelper.m.a();
            this.L$0 = var9_9;
            this.L$1 = var8_8;
            this.L$2 = var7_7;
            this.L$3 = var6_6;
            this.Z$0 = var3_3;
            this.label = var4_4;
            if ((var1_1 = var1_1.T((DownloadBean)var6_6, this)) == var2_2) {
                return var2_2;
            }
lbl100:
            // 3 sources

            var9_9.add(var6_6);
            ** continue;
        }
        LocalFileViewModel.h(this.this$0).n(var14_13);
        var2_2 = a.a;
        var12_11 = this.this$0.f();
        var22_20 = this.this$0.d().size();
        var23_21 /* !! */  = new StringBuilder();
        var23_21 /* !! */ .append("\u9700\u8981\u52a0\u8f7d\u7684\u5c01\u9762 coverVideoList = ");
        var23_21 /* !! */ .append(var22_20);
        var23_21 /* !! */  = var23_21 /* !! */ .toString();
        a$a.f((a$a)var2_2, (String)var12_11, (String)var23_21 /* !! */ , false, 4, null);
        this.this$0.g();
        return Unit.a;
    }
}

