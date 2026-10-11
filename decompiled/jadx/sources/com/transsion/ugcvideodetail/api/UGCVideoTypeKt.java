package com.transsion.ugcvideodetail.api;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.o;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$string;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCategory;
import dk.a;
import ej.f;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import sm.f;

/* compiled from: source */
public abstract class UGCVideoTypeKt {

    /* renamed from: a  reason: collision with root package name */
    private static String f68141a;

    /* renamed from: b  reason: collision with root package name */
    private static Map f68142b;

    /* renamed from: c  reason: collision with root package name */
    private static final Lazy f68143c = LazyKt.b(new b());

    /* access modifiers changed from: private */
    public static final int b() {
        return a.b(12);
    }

    private static final Map c() {
        String str;
        Map map = null;
        ConfigBean d11 = f.d(f.f2508c.a(), "sa_ugc_category_icon_config", false, 2, (Object) null);
        if (d11 != null) {
            str = d11.getValue();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        if (Intrinsics.c(str, f68141a)) {
            return f68142b;
        }
        try {
            Object e11 = o.e(str, new UGCVideoTypeKt$getCachedIconMap$type$1().getType());
            Intrinsics.g(e11, "fromJson(...)");
            Map map2 = (Map) e11;
            f68141a = str;
            f68142b = map2;
            map = map2;
        } catch (Throwable unused) {
        }
        return map;
    }

    private static final int d() {
        return ((Number) f68143c.getValue()).intValue();
    }

    public static final int e(String str) {
        if (Intrinsics.c(str, UGCVideoType.MOVIE.getValue())) {
            return R$drawable.ic_tag_movie;
        }
        if (Intrinsics.c(str, UGCVideoType.TV.getValue())) {
            return R$drawable.ic_tag_tv;
        }
        if (Intrinsics.c(str, UGCVideoType.MUSIC.getValue())) {
            return R$drawable.ic_tag_music;
        }
        if (Intrinsics.c(str, UGCVideoType.EDUCATION.getValue())) {
            return R$drawable.ic_tag_edu;
        }
        if (Intrinsics.c(str, UGCVideoType.SHORT_TV.getValue())) {
            return R$drawable.ic_tag_short_tv;
        }
        if (Intrinsics.c(str, UGCVideoType.SPORT.getValue())) {
            return R$drawable.ic_tag_sport;
        }
        if (Intrinsics.c(str, UGCVideoType.ROOM.getValue())) {
            return R$drawable.ic_tag_room;
        }
        if (Intrinsics.c(str, UGCVideoType.POST.getValue())) {
            return R$drawable.ic_tag_room;
        }
        if (Intrinsics.c(str, UGCVideoType.NOVEL.getValue())) {
            return R$drawable.ic_tag_novel;
        }
        if (Intrinsics.c(str, UGCVideoType.LIVE.getValue())) {
            return R$drawable.ic_tag_live;
        }
        if (Intrinsics.c(str, UGCVideoType.KIDS.getValue())) {
            return R$drawable.ic_tag_kids;
        }
        if (Intrinsics.c(str, UGCVideoType.RECREATION.getValue())) {
            return R$drawable.ic_tag_breakdown;
        }
        return R$drawable.ic_tag_default;
    }

    private static final String f(UGCVideo uGCVideo) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Map c11 = c();
        if (c11 == null) {
            return null;
        }
        UGCVideoCategory cateLev4 = uGCVideo.getCateLev4();
        if (cateLev4 != null) {
            num = cateLev4.getId();
        } else {
            num = null;
        }
        UGCVideoCategory cateLev3 = uGCVideo.getCateLev3();
        if (cateLev3 != null) {
            num2 = cateLev3.getId();
        } else {
            num2 = null;
        }
        UGCVideoCategory cateLev2 = uGCVideo.getCateLev2();
        if (cateLev2 != null) {
            num3 = cateLev2.getId();
        } else {
            num3 = null;
        }
        UGCVideoCategory cateLev1 = uGCVideo.getCateLev1();
        if (cateLev1 != null) {
            num4 = cateLev1.getId();
        } else {
            num4 = null;
        }
        for (Number intValue : CollectionsKt.p(num, num2, num3, num4)) {
            String str = (String) c11.get(String.valueOf(intValue.intValue()));
            if (str != null) {
                return str;
            }
        }
        return null;
    }

    public static final int g(String str) {
        if (Intrinsics.c(str, UGCVideoType.MOVIE.getValue())) {
            return R$string.ugc_video_movie;
        }
        if (Intrinsics.c(str, UGCVideoType.TV.getValue())) {
            return R$string.ugc_video_tv_shows;
        }
        if (Intrinsics.c(str, UGCVideoType.MUSIC.getValue())) {
            return R$string.ugc_video_music;
        }
        if (Intrinsics.c(str, UGCVideoType.EDUCATION.getValue())) {
            return R$string.ugc_video_education;
        }
        if (Intrinsics.c(str, UGCVideoType.SHORT_TV.getValue())) {
            return R$string.ugc_video_short_tv;
        }
        if (Intrinsics.c(str, UGCVideoType.SPORT.getValue())) {
            return R$string.ugc_video_sports;
        }
        if (Intrinsics.c(str, UGCVideoType.ROOM.getValue())) {
            return R$string.ugc_video_buzzbox;
        }
        if (Intrinsics.c(str, UGCVideoType.POST.getValue())) {
            return R$string.ugc_video_buzzbox;
        }
        if (Intrinsics.c(str, UGCVideoType.NOVEL.getValue())) {
            return R$string.ugc_video_novel;
        }
        if (Intrinsics.c(str, UGCVideoType.LIVE.getValue())) {
            return R$string.ugc_video_live;
        }
        if (Intrinsics.c(str, UGCVideoType.KIDS.getValue())) {
            return R$string.ugc_video_kids;
        }
        if (Intrinsics.c(str, UGCVideoType.RECREATION.getValue())) {
            return R$string.ugc_video_recreation;
        }
        return R$string.ugc_video_video;
    }

    public static final void h(ImageView imageView, UGCVideo uGCVideo, Integer num) {
        int i11;
        int i12;
        Intrinsics.h(imageView, "imageView");
        Intrinsics.h(uGCVideo, "ugcVideo");
        int e11 = e(uGCVideo.getCategory());
        String f11 = f(uGCVideo);
        if (f11 == null || f11.length() == 0) {
            imageView.setImageResource(e11);
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            if (num != null) {
                i11 = num.intValue();
            } else {
                i11 = d();
            }
            layoutParams.width = i11;
            if (num != null) {
                i12 = num.intValue();
            } else {
                i12 = d();
            }
            layoutParams.height = i12;
            imageView.setLayoutParams(layoutParams);
            f.a aVar = ej.f.f61182a;
            Context context = imageView.getContext();
            Intrinsics.g(context, "getContext(...)");
            aVar.m(context).g(f11).i(e11).d(imageView);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public static /* synthetic */ void i(ImageView imageView, UGCVideo uGCVideo, Integer num, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            num = null;
        }
        h(imageView, uGCVideo, num);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void j(android.widget.ImageView r3, java.lang.Integer r4, java.lang.Integer r5, java.lang.Integer r6, java.lang.Integer r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "imageView"
            kotlin.jvm.internal.Intrinsics.h(r3, r0)
            int r8 = e(r8)
            java.util.Map r0 = c()
            r1 = 4
            java.lang.Integer[] r1 = new java.lang.Integer[r1]
            r2 = 0
            r1[r2] = r7
            r7 = 1
            r1[r7] = r6
            r6 = 2
            r1[r6] = r5
            r5 = 3
            r1[r5] = r4
            java.util.List r4 = kotlin.collections.CollectionsKt.p(r1)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x0026:
            boolean r5 = r4.hasNext()
            r6 = 0
            if (r5 == 0) goto L_0x0046
            java.lang.Object r5 = r4.next()
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            if (r0 == 0) goto L_0x0044
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.Object r5 = r0.get(r5)
            r6 = r5
            java.lang.String r6 = (java.lang.String) r6
        L_0x0044:
            if (r6 == 0) goto L_0x0026
        L_0x0046:
            if (r6 == 0) goto L_0x0087
            int r4 = r6.length()
            if (r4 != 0) goto L_0x004f
            goto L_0x0087
        L_0x004f:
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            if (r4 == 0) goto L_0x007f
            int r5 = d()
            r4.width = r5
            int r5 = d()
            r4.height = r5
            r3.setLayoutParams(r4)
            ej.f$a r4 = ej.f.f61182a
            android.content.Context r5 = r3.getContext()
            java.lang.String r7 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r7)
            ej.f$b r4 = r4.m(r5)
            ej.f$b r4 = r4.g(r6)
            ej.f$b r4 = r4.i(r8)
            r4.d(r3)
            goto L_0x008a
        L_0x007f:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r4 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r3.<init>(r4)
            throw r3
        L_0x0087:
            r3.setImageResource(r8)
        L_0x008a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.api.UGCVideoTypeKt.j(android.widget.ImageView, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.String):void");
    }
}
