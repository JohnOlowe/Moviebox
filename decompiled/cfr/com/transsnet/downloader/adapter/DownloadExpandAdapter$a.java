/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.DownloadExpandAdapter;
import com.transsnet.downloader.adapter.u0$b;
import com.transsnet.downloader.adapter.u0$b$a;
import com.transsnet.downloader.api.DownloadPageType;
import com.transsnet.downloader.viewmodel.DownloadListManager;
import kotlin.Unit;

public final class DownloadExpandAdapter$a
implements u0$b {
    final /* synthetic */ DownloadExpandAdapter a;

    DownloadExpandAdapter$a(DownloadExpandAdapter downloadExpandAdapter) {
        this.a = downloadExpandAdapter;
    }

    /*
     * Unable to fully structure code
     */
    public void a(int var1_1, int var2_2) {
        var3_3 = this.a.S1();
        if (var3_3 != null) {
            var3_3.a(var1_1, var2_2);
        }
        if (var2_2 != (var4_4 = 3)) {
            var4_4 = 4;
            if (var2_2 == var4_4) {
                block14: {
                    var5_5 = this.a;
                    var2_2 = DownloadExpandAdapter.H1((DownloadExpandAdapter)var5_5);
                    if (var2_2 == (var4_4 = (var3_3 = DownloadPageType.SERIES).ordinal())) {
                        block13: {
                            var5_5 = DownloadListManager.m;
                            var3_3 = (DownloadBean)var5_5.a().K().f();
                            if (var3_3 != null) {
                                try {
                                    var6_7 = var3_3.getSeriesList();
                                    if (var6_7 == null) break block13;
                                }
                                catch (Throwable v0) {
                                    try {
                                        var7_8 = Unit.a;
                                        var7_8 = DownloadListManager.m.a();
                                    }
                                    catch (Throwable var7_9) {
                                        DownloadListManager.m.a().K().q(var3_3);
                                        throw var7_9;
                                    }
lbl20:
                                    // 2 sources

                                    while (true) {
                                        var7_8 = var7_8.K();
                                        var7_8.q(var3_3);
                                        break block14;
                                        break;
                                    }
                                }
                                var7_8 = var6_7.remove(var1_1);
                                var7_8 = (DownloadBean)var7_8;
                            }
                        }
                        var7_8 = var5_5.a();
                        ** continue;
                    }
                }
                var7_8 = DownloadListManager.m;
                var3_3 = var7_8.a();
                var7_8 = var7_8.a();
                var8_10 = var7_8.V();
                var9_11 = 6;
                DownloadListManager.I((DownloadListManager)var3_3, var8_10, false, null, var9_11, null);
            }
        } else {
            this.a.notifyItemChanged(var1_1);
            var5_6 = this.a;
            DownloadExpandAdapter.I1(var5_6, var1_1);
        }
    }

    public void b(int n8, int n9, int n10, boolean bl) {
        u0$b$a.a(this, n8, n9, n10, bl);
    }
}

