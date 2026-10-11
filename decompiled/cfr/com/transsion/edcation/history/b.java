/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import android.view.View;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.edcation.history.EducationHistoryAdapter;

public final class b
implements View.OnClickListener {
    public final /* synthetic */ EducationHistoryAdapter a;
    public final /* synthetic */ VideoDetailPlayBean b;

    public /* synthetic */ b(EducationHistoryAdapter educationHistoryAdapter, VideoDetailPlayBean videoDetailPlayBean) {
        this.a = educationHistoryAdapter;
        this.b = videoDetailPlayBean;
    }

    public final void onClick(View view) {
        EducationHistoryAdapter educationHistoryAdapter = this.a;
        VideoDetailPlayBean videoDetailPlayBean = this.b;
        EducationHistoryAdapter.B1(educationHistoryAdapter, videoDetailPlayBean, view);
    }
}

