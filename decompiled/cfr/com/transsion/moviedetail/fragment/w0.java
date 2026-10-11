/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.view.View;
import com.transsion.moviedetail.fragment.ResourceDetectorFragment;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import java.util.List;

public final class w0
implements View.OnClickListener {
    public final /* synthetic */ ResourcesSeasonList a;
    public final /* synthetic */ ResourceDetectorFragment b;
    public final /* synthetic */ List c;

    public /* synthetic */ w0(ResourcesSeasonList resourcesSeasonList, ResourceDetectorFragment resourceDetectorFragment, List list2) {
        this.a = resourcesSeasonList;
        this.b = resourceDetectorFragment;
        this.c = list2;
    }

    public final void onClick(View view) {
        ResourcesSeasonList resourcesSeasonList = this.a;
        ResourceDetectorFragment resourceDetectorFragment = this.b;
        List list2 = this.c;
        ResourceDetectorFragment.B0(resourcesSeasonList, resourceDetectorFragment, list2, view);
    }
}

