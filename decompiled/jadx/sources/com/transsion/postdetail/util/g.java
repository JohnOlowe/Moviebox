package com.transsion.postdetail.util;

import com.transsion.moviedetailapi.bean.FirstFrame;
import com.transsion.moviedetailapi.bean.Group;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.moviedetailapi.bean.Media;
import com.transsion.moviedetailapi.bean.MediaType;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.moviedetailapi.bean.User;
import com.transsion.moviedetailapi.bean.Video;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import ej.f;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f59053a = new g();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f59054b;

    private g() {
    }

    private final void a(PostSubjectItem postSubjectItem) {
        List<Image> image;
        Media media = postSubjectItem.getMedia();
        if (media != null && (image = media.getImage()) != null) {
            for (Image url : image) {
                String url2 = url.getUrl();
                if (url2 != null) {
                    f.a aVar = f.f61182a;
                    String e11 = f.a.e(aVar, url2, aVar.c(), false, true, 4, (Object) null);
                    a.C0299a aVar2 = a.f27369a;
                    a.C0299a.r(aVar2, "PostImage", new String[]{"3----preloadImage:" + e11}, false, 4, (Object) null);
                    f.a.j(aVar, e11, url2, aVar.c(), (Function1) null, 8, (Object) null);
                }
            }
        }
    }

    private final void c(PostSubjectItem postSubjectItem) {
        List<Video> video;
        Video video2;
        int i11;
        int i12;
        FirstFrame firstFrame;
        String url;
        Media media = postSubjectItem.getMedia();
        if (media != null && (video = media.getVideo()) != null && (video2 = (Video) CollectionsKt.k0(video)) != null) {
            Integer height = video2.getHeight();
            boolean z10 = false;
            if (height != null) {
                i11 = height.intValue();
            } else {
                i11 = 0;
            }
            Integer width = video2.getWidth();
            if (width != null) {
                i12 = width.intValue();
            } else {
                i12 = 0;
            }
            if (i11 > i12) {
                z10 = true;
            }
            int i13 = 280;
            if (z10) {
                dk.a.b(280);
            } else {
                dk.a.b(162);
            }
            if (z10) {
                i13 = Sdk$SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE;
            }
            int b11 = dk.a.b(i13);
            Media media2 = postSubjectItem.getMedia();
            if (media2 != null && (firstFrame = media2.getFirstFrame()) != null && (url = firstFrame.getUrl()) != null) {
                f.a aVar = f.f61182a;
                String e11 = f.a.e(aVar, url, b11, false, true, 4, (Object) null);
                a.C0299a.r(a.f27369a, "PostImage", new String[]{"4-----preloadVideoImage:" + e11}, false, 4, (Object) null);
                f.a.j(aVar, e11, url, b11, (Function1) null, 8, (Object) null);
            }
        }
    }

    public final void b(List list) {
        String str;
        String avatar;
        String avatar2;
        List<PostSubjectItem> list2 = list;
        Intrinsics.h(list2, "dataList");
        for (PostSubjectItem postSubjectItem : list2) {
            Group group = postSubjectItem.getGroup();
            if (!(group == null || (avatar2 = group.getAvatar()) == null)) {
                f.a aVar = f.f61182a;
                String e11 = f.a.e(aVar, avatar2, dk.a.b(36), false, true, 4, (Object) null);
                a.C0299a aVar2 = a.f27369a;
                a.C0299a.r(aVar2, "PostImage", new String[]{"1--preloadRoomAvatar:" + e11}, false, 4, (Object) null);
                f.a.j(aVar, e11, avatar2, dk.a.b(36), (Function1) null, 8, (Object) null);
            }
            User user = postSubjectItem.getUser();
            if (!(user == null || (avatar = user.getAvatar()) == null)) {
                f.a aVar3 = f.f61182a;
                String e12 = f.a.e(aVar3, avatar, dk.a.b(16), false, true, 4, (Object) null);
                a.C0299a aVar4 = a.f27369a;
                a.C0299a.r(aVar4, "PostImage", new String[]{"2---preloadUserAvatar:" + e12}, false, 4, (Object) null);
                f.a aVar5 = aVar3;
                String str2 = avatar;
                f.a.j(aVar5, f.a.e(aVar5, avatar, dk.a.b(16), false, true, 4, (Object) null), str2, dk.a.b(16), (Function1) null, 8, (Object) null);
            }
            Media media = postSubjectItem.getMedia();
            if (media != null) {
                str = media.getMediaType();
            } else {
                str = null;
            }
            if (Intrinsics.c(str, MediaType.IMAGE.getValue())) {
                f59053a.a(postSubjectItem);
            } else if (Intrinsics.c(str, MediaType.VIDEO.getValue())) {
                f59053a.c(postSubjectItem);
            }
        }
    }

    public final void d(boolean z10) {
        f59054b = z10;
    }
}
