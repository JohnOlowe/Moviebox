/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.attribution;

import com.transsion.athena.attribution.AttrLog;
import com.transsion.athena.attribution.ReferrerTask;
import g5.a;
import g5.c;
import g5.d;

class ReferrerTask$1
implements c {
    final /* synthetic */ ReferrerTask this$0;

    ReferrerTask$1(ReferrerTask referrerTask) {
        this.this$0 = referrerTask;
    }

    public void onInstallReferrerServiceDisconnected() {
        a a9 = ReferrerTask.access$000(this.this$0);
        if (a9 != null) {
            a9 = ReferrerTask.access$000(this.this$0);
            a9.a();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onInstallReferrerSetupFinished(int var1_1) {
        block6: {
            block5: {
                block7: {
                    block8: {
                        if (var1_1 == 0) break block7;
                        var2_2 = 1;
                        if (var1_1 == var2_2) break block8;
                        var2_2 = 2;
                        if (var1_1 != var2_2) break block5;
                        var3_3 = "InstallReferrerResponse.FEATURE_NOT_SUPPORTED";
                        try {
                            AttrLog.d((String)var3_3);
                            break block5;
                        }
                        catch (Throwable var3_4) {
                            break block6;
                        }
                        catch (Exception var3_5) {
                            ** GOTO lbl-1000
                        }
                    }
                    var3_3 = "InstallReferrerResponse.SERVICE_UNAVAILABLE";
                    AttrLog.d((String)var3_3);
                    break block5;
                }
                var3_3 = "InstallReferrerResponse.OK";
                AttrLog.d((String)var3_3);
                var3_3 = this.this$0;
                var3_3 = ReferrerTask.access$000((ReferrerTask)var3_3);
                var3_3 = var3_3.b();
                var4_6 = this.this$0;
                ReferrerTask.access$100(var4_6, (d)var3_3);
                var3_3 = this.this$0;
                ReferrerTask.access$200((ReferrerTask)var3_3);
            }
            var3_3 = ReferrerTask.access$000(this.this$0);
            if (var3_3 == null) return;
lbl31:
            // 2 sources

            while (true) {
                var3_3 = ReferrerTask.access$000(this.this$0);
                var3_3.a();
                return;
            }
lbl-1000:
            // 1 sources

            {
                AttrLog.printStackTrace(var3_5);
            }
            var3_3 = ReferrerTask.access$000(this.this$0);
            if (var3_3 == null) return;
            ** while (true)
        }
        var4_7 = ReferrerTask.access$000(this.this$0);
        if (var4_7 == null) throw var3_4;
        var4_7 = ReferrerTask.access$000(this.this$0);
        var4_7.a();
        throw var3_4;
    }
}

