/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.test.ad_config;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.o;
import com.transsion.ad.db.plan.MbAdDbPlans;
import com.transsion.ad.test.TestBaseActivity;
import com.transsion.ad.test.ad_config.d;
import ji.w;
import kotlin.jvm.internal.Intrinsics;

public final class TestAdPlanDetailActivity
extends TestBaseActivity {
    private w a;

    public String getLogTag() {
        return "ad_";
    }

    /*
     * Unable to fully structure code
     */
    protected void onCreate(Bundle var1_1) {
        block6: {
            block5: {
                super.onCreate((Bundle)var1_1);
                this.a = var1_1 = w.c(this.getLayoutInflater());
                var2_2 = "binding";
                var3_3 = null;
                if (var1_1 == null) {
                    Intrinsics.z((String)var2_2);
                    var4_4 = 0;
                    var1_1 = null;
                }
                var1_1 = var1_1.b();
                this.setContentView((View)var1_1);
                var4_4 = Build.VERSION.SDK_INT;
                var5_5 = 33;
                var6_6 = "MbAdDbPlans";
                if (var4_4 < var5_5) break block5;
                var1_1 = this.getIntent();
                if (var1_1 == null) ** GOTO lbl-1000
                var7_7 = MbAdDbPlans.class;
                var1_1 = (MbAdDbPlans)d.a((Intent)var1_1, var6_6, var7_7);
                break block6;
            }
            var1_1 = this.getIntent();
            if (var1_1 != null) {
                var1_1 = var1_1.getSerializableExtra(var6_6);
            } else lbl-1000:
            // 2 sources

            {
                var4_4 = 0;
                var1_1 = null;
            }
        }
        var7_7 = this.a;
        if (var7_7 == null) {
            Intrinsics.z((String)var2_2);
        } else {
            var3_3 = var7_7;
        }
        var2_2 = var3_3.b;
        var1_1 = o.f().toJson(var1_1);
        Intrinsics.g(var1_1, "toJson(...)");
        var2_2.setJson((String)var1_1, 4);
    }
}

