/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.LayoutType;
import com.transsnet.downloader.viewmodel.DownloadViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ly.g;
import r6.i;

public final class k
extends BaseProviderMultiAdapter
implements i {
    public k(DownloadViewModel downloadViewModel) {
        super(null, 1, null);
        BaseItemProvider baseItemProvider = new g();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        super();
        this.F1(baseItemProvider);
        super(downloadViewModel);
        this.F1(baseItemProvider);
    }

    /*
     * Unable to fully structure code
     */
    protected int N1(List var1_1, int var2_2) {
        var3_3 = "data";
        Intrinsics.h(var1_1, var3_3);
        var1_1 = (DownloadBean)var1_1.get(var2_2);
        var2_2 = (int)var1_1.isInnerRes();
        if (var2_2 == 0) {
            return LayoutType.DONE_LAYOUT.ordinal();
        }
        var2_2 = (int)var1_1.isFroYouList();
        if (var2_2 != 0) {
            return LayoutType.FOR_YOU.ordinal();
        }
        var4_4 = var1_1.getStatus();
        if (var4_4 == (var2_2 = 10)) ** GOTO lbl-1000
        var2_2 = 14;
        if (var4_4 == var2_2) ** GOTO lbl23
        switch (var4_4) {
            default: {
                var1_1 = LayoutType.DONE_LAYOUT;
                var4_4 = var1_1.ordinal();
                break;
            }
            case 0: 
            case 1: 
            case 2: 
            case 3: 
            case 4: 
            case 6: 
            case 7: {
                var1_1 = LayoutType.NO_DONE_LAYOUT;
                var4_4 = var1_1.ordinal();
                break;
            }
lbl23:
            // 1 sources

            var1_1 = LayoutType.ALL_EP_BTN;
            var4_4 = var1_1.ordinal();
            break;
            case 5: lbl-1000:
            // 2 sources

            {
                var1_1 = LayoutType.DONE_LAYOUT;
                var4_4 = var1_1.ordinal();
            }
        }
        return var4_4;
    }
}

