/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.view.View;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.videodetail.StreamDetailFragment;

public final class l
implements View.OnClickListener {
    public final /* synthetic */ StreamDetailFragment a;
    public final /* synthetic */ Subject b;

    public /* synthetic */ l(StreamDetailFragment streamDetailFragment, Subject subject) {
        this.a = streamDetailFragment;
        this.b = subject;
    }

    public final void onClick(View view) {
        StreamDetailFragment streamDetailFragment = this.a;
        Subject subject = this.b;
        StreamDetailFragment.E0(streamDetailFragment, subject, view);
    }
}

