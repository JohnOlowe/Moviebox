package com.transsnet.downloader.ugc.util;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import com.transsion.web.api.WebConstants;
import hj.i;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f71828a = new e();

    private e() {
    }

    public final void a(String str, UGCVideo uGCVideo, int i11, long j11) {
        String str2;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        Pair a11 = TuplesKt.a("browse_duration", String.valueOf(j11));
        Pair a12 = TuplesKt.a("module_name", WebConstants.FIELD_ITEM);
        Pair a13 = TuplesKt.a("page_tab_name", "foryou");
        UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
        String str3 = "";
        if (belongToCollection == null || (str2 = belongToCollection.getCollectionId()) == null) {
            str2 = str3;
        }
        Pair a14 = TuplesKt.a("belong_to_collection_id", str2);
        String ugcVideoId = uGCVideo.getUgcVideoId();
        if (ugcVideoId == null) {
            ugcVideoId = str3;
        }
        Pair a15 = TuplesKt.a("content_id", ugcVideoId);
        String subjectId = uGCVideo.getSubjectId();
        if (subjectId == null) {
            subjectId = str3;
        }
        Pair a16 = TuplesKt.a("refer_subject_id", subjectId);
        Pair a17 = TuplesKt.a("content_type", "ugc_video");
        String ops = uGCVideo.getOps();
        if (ops != null) {
            str3 = ops;
        }
        i.f61672a.D(str, MapsKt.l(a11, a12, a13, a14, a15, a16, a17, TuplesKt.a("ops", str3), TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11))));
    }

    public final void b(String str, UGCVideo uGCVideo, int i11) {
        String str2;
        Intrinsics.h(str, "pageName");
        Intrinsics.h(uGCVideo, WebConstants.FIELD_ITEM);
        Pair a11 = TuplesKt.a("module_name", WebConstants.FIELD_ITEM);
        Pair a12 = TuplesKt.a("page_tab_name", "foryou");
        String ugcVideoId = uGCVideo.getUgcVideoId();
        String str3 = "";
        if (ugcVideoId == null) {
            ugcVideoId = str3;
        }
        Pair a13 = TuplesKt.a("content_id", ugcVideoId);
        UGCVideoBelongToCollection belongToCollection = uGCVideo.getBelongToCollection();
        if (belongToCollection == null || (str2 = belongToCollection.getCollectionId()) == null) {
            str2 = str3;
        }
        Pair a14 = TuplesKt.a("belong_to_collection_id", str2);
        Pair a15 = TuplesKt.a("content_type", "ugc_video");
        String subjectId = uGCVideo.getSubjectId();
        if (subjectId == null) {
            subjectId = str3;
        }
        Pair a16 = TuplesKt.a("refer_subject_id", subjectId);
        String ops = uGCVideo.getOps();
        if (ops != null) {
            str3 = ops;
        }
        i.f61672a.p(str, MapsKt.l(a11, a12, a13, a14, a15, a16, TuplesKt.a("ops", str3), TuplesKt.a(RequestParameters.POSITION, String.valueOf(i11))));
    }
}
