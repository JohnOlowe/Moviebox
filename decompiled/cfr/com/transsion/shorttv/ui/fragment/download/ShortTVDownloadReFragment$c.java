/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;
import com.transsion.shorttv.ui.fragment.download.ShortTvDownloadReBaseFragment;
import com.transsion.shorttv.viewmodel.ShortTvDownloadViewModel;
import kotlin.Unit;
import qs.i;

public final class ShortTVDownloadReFragment$c
implements c0 {
    final /* synthetic */ ShortTVDownloadReFragment a;
    final /* synthetic */ i b;
    final /* synthetic */ Subject c;
    final /* synthetic */ int d;

    ShortTVDownloadReFragment$c(ShortTVDownloadReFragment shortTVDownloadReFragment, i i8, Subject subject, int n8) {
        this.a = shortTVDownloadReFragment;
        this.b = i8;
        this.c = subject;
        this.d = n8;
    }

    public void a(Unit object) {
        int n8;
        ShortTVDownloadReFragment.O0(this.a);
        object = this.a.h0();
        if (object != null && (object = ((ShortTvDownloadViewModel)object).j()) != null) {
            ((LiveData)object).o(this);
        }
        object = this.a.h0();
        int n9 = 0;
        Object object2 = null;
        if (object != null && (object = ((ShortTvDownloadViewModel)object).j()) != null) {
            ((b0)object).q(null);
        }
        if ((object = this.a.h0()) != null && (object = ((ShortTvDownloadViewModel)object).p()) != null) {
            object2 = object = ((LiveData)object).f();
            object2 = (Subject)object;
        }
        if (object2 != null && (n8 = ((Subject)object2).isPaid()) == (n9 = 1)) {
            this.a.g0().R0(n9);
            this.a.g0().S0();
            ShortTVDownloadReFragment.P0(this.a);
            object = this.a;
            object2 = ((ShortTvDownloadReBaseFragment)object).h0();
            long l8 = object2 != null && (object2 = ((ShortTvDownloadViewModel)object2).r()) != null && (object2 = (Long)((LiveData)object2).f()) != null ? (Long)object2 : 0L;
            ShortTVDownloadReFragment.M0((ShortTVDownloadReFragment)object, l8);
        } else {
            object = this.a;
            object2 = this.b.getUserId();
            Subject subject = this.c;
            int n10 = this.d;
            ShortTVDownloadReFragment.G0((ShortTVDownloadReFragment)object, (String)object2, subject, n10);
        }
    }
}

