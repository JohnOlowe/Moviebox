/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.report.launch;

import android.app.Application;
import com.transsion.baselib.report.launch.RoomInstallReferrer;
import g5.c;
import g5.d;
import kotlin.jvm.internal.Intrinsics;

public final class RoomInstallReferrer$b
implements c {
    final /* synthetic */ Application a;

    RoomInstallReferrer$b(Application application) {
        this.a = application;
    }

    public void onInstallReferrerServiceDisconnected() {
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onInstallReferrerSetupFinished(int var1_1) {
        block13: {
            var2_2 = null;
            var3_3 = "referrerClient";
            if (var1_1 != 0) ** GOTO lbl19
            var4_4 = RoomInstallReferrer.a;
            var5_6 = this.a;
            var6_10 = RoomInstallReferrer.c();
            if (var6_10 != null) ** GOTO lbl14
            Intrinsics.z(var3_3);
            var6_10 = null;
            ** GOTO lbl14
            {
                catch (Throwable var4_5) {
                    break block13;
                }
lbl14:
                // 2 sources

                var6_10 = var6_10.b();
                var7_13 = "getInstallReferrer(...)";
                Intrinsics.g(var6_10, var7_13);
                RoomInstallReferrer.a((RoomInstallReferrer)var4_4, var5_6, (d)var6_10);
lbl19:
                // 1 sources

                var5_7 = RoomInstallReferrer.a;
                var6_11 = this.a;
                var4_4 = String.valueOf(var1_1);
                RoomInstallReferrer.b(var5_7, var6_11, (String)var4_4);
                catch (Exception v0) {}
                {
                    var4_4 = RoomInstallReferrer.a;
                    var5_8 = this.a;
                    var6_12 = "unknown err";
                    RoomInstallReferrer.b((RoomInstallReferrer)var4_4, var5_8, var6_12);
                }
                try {
                    var4_4 = RoomInstallReferrer.c();
                    if (var4_4 != null) ** GOTO lbl-1000
                    ** GOTO lbl-1000
                }
                catch (Exception v1) {}
                return;
            }
            {
                var4_4 = RoomInstallReferrer.c();
                if (var4_4 == null) lbl-1000:
                // 2 sources

                {
                    Intrinsics.z(var3_3);
                } else lbl-1000:
                // 2 sources

                {
                    var2_2 = var4_4;
                }
                var2_2.a();
                return;
            }
        }
        try {
            var5_9 = RoomInstallReferrer.c();
            if (var5_9 == null) {
                Intrinsics.z(var3_3);
            } else {
                var2_2 = var5_9;
            }
            var2_2.a();
            throw var4_5;
        }
        catch (Exception v2) {
            throw var4_5;
        }
    }
}

