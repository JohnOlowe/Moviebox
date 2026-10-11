/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment$d;
import kotlin.jvm.functions.Function0;

public final class y
implements Function0 {
    public final /* synthetic */ ShortTVDownloadReFragment a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Subject c;
    public final /* synthetic */ int d;

    public /* synthetic */ y(ShortTVDownloadReFragment shortTVDownloadReFragment, String string2, Subject subject, int n8) {
        this.a = shortTVDownloadReFragment;
        this.b = string2;
        this.c = subject;
        this.d = n8;
    }

    public final Object invoke() {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.a;
        String string2 = this.b;
        Subject subject = this.c;
        int n8 = this.d;
        return ShortTVDownloadReFragment$d.c(shortTVDownloadReFragment, string2, subject, n8);
    }
}

