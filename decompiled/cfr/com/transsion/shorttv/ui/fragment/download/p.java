/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import androidx.appcompat.widget.LinearLayoutCompat;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;
import kotlin.jvm.functions.Function1;

public final class p
implements Function1 {
    public final /* synthetic */ ShortTVDownloadReFragment a;
    public final /* synthetic */ LinearLayoutCompat b;
    public final /* synthetic */ Subject c;
    public final /* synthetic */ int d;

    public /* synthetic */ p(ShortTVDownloadReFragment shortTVDownloadReFragment, LinearLayoutCompat linearLayoutCompat, Subject subject, int n8) {
        this.a = shortTVDownloadReFragment;
        this.b = linearLayoutCompat;
        this.c = subject;
        this.d = n8;
    }

    public final Object invoke(Object object) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.a;
        LinearLayoutCompat linearLayoutCompat = this.b;
        Subject subject = this.c;
        int n8 = this.d;
        boolean bl = (Boolean)object;
        return ShortTVDownloadReFragment.i0(shortTVDownloadReFragment, linearLayoutCompat, subject, n8, bl);
    }
}

