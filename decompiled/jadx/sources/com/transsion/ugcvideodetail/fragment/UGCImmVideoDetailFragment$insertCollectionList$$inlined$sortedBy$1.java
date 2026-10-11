package com.transsion.ugcvideodetail.fragment;

import com.transsion.ugcvideodetail.api.bean.UGCImmVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UGCImmVideoDetailFragment$insertCollectionList$$inlined$sortedBy$1<T> implements Comparator {
    public final int compare(T t11, T t12) {
        int i11;
        UGCVideo ugcVideo = ((UGCImmVideo) t11).getUgcVideo();
        int i12 = -1;
        if (ugcVideo != null) {
            i11 = ugcVideo.videoUGCPosition();
        } else {
            i11 = -1;
        }
        Integer valueOf = Integer.valueOf(i11);
        UGCVideo ugcVideo2 = ((UGCImmVideo) t12).getUgcVideo();
        if (ugcVideo2 != null) {
            i12 = ugcVideo2.videoUGCPosition();
        }
        return ComparisonsKt.d(valueOf, Integer.valueOf(i12));
    }
}
