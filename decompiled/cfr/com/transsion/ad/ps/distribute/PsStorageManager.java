/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import com.blankj.utilcode.util.o;
import com.transsion.ad.a;
import com.transsion.ad.db.pslink.PsLinkAdPlan;
import com.transsion.ad.ps.distribute.PsDbManager;
import com.transsion.ad.ps.distribute.PsStorageManager$deleteInvalidFile$1;
import com.transsion.ad.ps.model.PsLinkAdInfo;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import ti.h;

public final class PsStorageManager {
    public static final PsStorageManager a;

    static {
        PsStorageManager psStorageManager;
        a = psStorageManager = new PsStorageManager();
    }

    private PsStorageManager() {
    }

    /*
     * Unable to fully structure code
     */
    public final Object a(Continuation var1_1) {
        var2_2 = var1_1 instanceof PsStorageManager$deleteInvalidFile$1;
        if (!var2_2) ** GOTO lbl-1000
        var3_3 = var1_1;
        var3_3 = (PsStorageManager$deleteInvalidFile$1)var1_1;
        var4_4 = var3_3.label;
        var5_5 = -1 << -1;
        var6_6 = var4_4 & var5_5;
        if (var6_6 != 0) {
            var3_3.label = var4_4 -= var5_5;
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = new Iterator<T>(this, (Continuation)var1_1);
        }
        var1_1 = var3_3.result;
        var7_7 = IntrinsicsKt.f();
        var5_5 = var3_3.label;
        var6_6 = 1;
        if (var5_5 == 0) ** GOTO lbl23
        if (var5_5 == var6_6) {
            var3_3 = (HashSet)var3_3.L$0;
            ResultKt.b(var1_1);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var1_1);
            var1_1 = new HashSet();
            var8_8 = PsDbManager.a;
            var3_3.L$0 = var1_1;
            var3_3.label = var6_6;
            var3_3 = var8_8.d((Continuation)var3_3);
            if (var3_3 == var7_7) {
                return var7_7;
            }
            var9_9 = var3_3;
            var3_3 = var1_1;
            var1_1 = var9_9;
        }
        var1_1 = (List)var1_1;
        if (var1_1 != null) {
            var1_1 = ((Iterable)var1_1).iterator();
            while ((var4_4 = (int)var1_1.hasNext()) != 0) {
                var7_7 = (PsLinkAdInfo)o.d(((PsLinkAdPlan)var1_1.next()).getPsLinkAdInfoStr(), PsLinkAdInfo.class);
                var8_8 = var7_7.getPath();
                var3_3.add((Object)var8_8);
                var7_7 = var7_7.getAdvertiserAvatarPath();
                var3_3.add((Object)var7_7);
            }
        }
        var1_1 = com.transsion.ad.a.a.a();
        var4_4 = File.separatorChar;
        var8_8 = new StringBuilder();
        var8_8.append((String)var1_1);
        var8_8.append((char)var4_4);
        var1_1 = var8_8.toString();
        var7_7 = h.a;
        var8_8 = new File((String)var1_1);
        var7_7.c((File)var8_8, (HashSet)var3_3);
        return Unit.a;
    }
}

