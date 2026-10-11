package com.transsion.moviedetail.fragment;

import android.view.View;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import java.util.List;

/* compiled from: source */
public final /* synthetic */ class w0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ResourcesSeasonList f56153a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ResourceDetectorFragment f56154b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f56155c;

    public /* synthetic */ w0(ResourcesSeasonList resourcesSeasonList, ResourceDetectorFragment resourceDetectorFragment, List list) {
        this.f56153a = resourcesSeasonList;
        this.f56154b = resourceDetectorFragment;
        this.f56155c = list;
    }

    public final void onClick(View view) {
        ResourceDetectorFragment.f1(this.f56153a, this.f56154b, this.f56155c, view);
    }
}
