/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;
import kotlin.jvm.functions.Function3;

public final class n
implements Function3 {
    public final /* synthetic */ ShortTVDownloadReFragment a;
    public final /* synthetic */ FragmentActivity b;
    public final /* synthetic */ Subject c;
    public final /* synthetic */ int d;
    public final /* synthetic */ LinearLayoutCompat e;

    public /* synthetic */ n(ShortTVDownloadReFragment shortTVDownloadReFragment, FragmentActivity fragmentActivity, Subject subject, int n8, LinearLayoutCompat linearLayoutCompat) {
        this.a = shortTVDownloadReFragment;
        this.b = fragmentActivity;
        this.c = subject;
        this.d = n8;
        this.e = linearLayoutCompat;
    }

    public final Object invoke(Object object, Object object2, Object object3) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.a;
        FragmentActivity fragmentActivity = this.b;
        Subject subject = this.c;
        int n8 = this.d;
        LinearLayoutCompat linearLayoutCompat = this.e;
        boolean bl = (Boolean)object;
        Object object4 = object2;
        object4 = (String)object2;
        Object object5 = object3;
        object5 = (String)object3;
        return ShortTVDownloadReFragment.q0(shortTVDownloadReFragment, fragmentActivity, subject, n8, linearLayoutCompat, bl, (String)object4, (String)object5);
    }
}

