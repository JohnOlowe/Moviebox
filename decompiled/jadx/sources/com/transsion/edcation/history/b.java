package com.transsion.edcation.history;

import android.view.View;
import com.transsion.baselib.db.video.VideoDetailPlayBean;

/* compiled from: source */
public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EducationHistoryAdapter f53277a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VideoDetailPlayBean f53278b;

    public /* synthetic */ b(EducationHistoryAdapter educationHistoryAdapter, VideoDetailPlayBean videoDetailPlayBean) {
        this.f53277a = educationHistoryAdapter;
        this.f53278b = videoDetailPlayBean;
    }

    public final void onClick(View view) {
        EducationHistoryAdapter.G1(this.f53277a, this.f53278b, view);
    }
}
