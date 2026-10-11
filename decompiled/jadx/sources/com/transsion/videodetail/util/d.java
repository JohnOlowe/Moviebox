package com.transsion.videodetail.util;

import com.transsion.moviedetailapi.bean.ResourcesSeason;
import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f69987a = new d();

    private d() {
    }

    public final List a(VideoDetailViewModel videoDetailViewModel, int i11) {
        int i12;
        List<ResourcesSeason> seasons;
        Intrinsics.h(videoDetailViewModel, "viewModel");
        ResourcesSeasonList resourcesSeasonList = (ResourcesSeasonList) videoDetailViewModel.z().f();
        if (resourcesSeasonList == null || (seasons = resourcesSeasonList.getSeasons()) == null) {
            i12 = 1;
        } else {
            i12 = seasons.size();
        }
        ArrayList arrayList = new ArrayList();
        List<VideoDetailMediaSource> list = (List) videoDetailViewModel.s().f();
        if (list != null) {
            if (i12 <= 1) {
                arrayList.addAll(list);
            } else {
                for (VideoDetailMediaSource videoDetailMediaSource : list) {
                    if (videoDetailMediaSource.getSe() == i11) {
                        arrayList.add(videoDetailMediaSource);
                    }
                }
            }
        }
        return arrayList;
    }
}
