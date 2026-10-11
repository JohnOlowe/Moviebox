/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.blankj.utilcode.util.o;
import com.google.gson.reflect.TypeToken;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$string;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.ugcvideodetail.api.UGCVideoType;
import com.transsion.ugcvideodetail.api.UGCVideoTypeKt$getCachedIconMap$type$1;
import com.transsion.ugcvideodetail.api.b;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoCategory;
import dk.a;
import ej.f$a;
import ej.f$b;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import sm.f;

public abstract class UGCVideoTypeKt {
    private static String a;
    private static Map b;
    private static final Lazy c;

    static {
        b b9 = new b();
        c = LazyKt.b(b9);
    }

    public static /* synthetic */ int a() {
        return UGCVideoTypeKt.b();
    }

    private static final int b() {
        return dk.a.b(12);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final Map c() {
        Object object = f.c.a();
        Object object2 = "sa_ugc_category_icon_config";
        String string2 = null;
        int n8 = 2;
        Object object3 = null;
        if ((object = f.d((f)object, (String)object2, false, n8, null)) == null) return null;
        object = ((ConfigBean)object).getValue();
        if (object == null) return null;
        int n9 = object.length();
        if (n9 == 0) return null;
        object2 = a;
        n9 = Intrinsics.c(object, object2) ? 1 : 0;
        if (n9 != 0) {
            return b;
        }
        try {
            object2 = new UGCVideoTypeKt$getCachedIconMap$type$1();
            object2 = ((TypeToken)object2).getType();
        }
        catch (Throwable throwable) {
            return object3;
        }
        object2 = o.e((String)object, (Type)object2);
        string2 = "fromJson(...)";
        Intrinsics.g(object2, string2);
        object2 = (Map)object2;
        a = object;
        b = object2;
        object3 = object2;
        return object3;
    }

    private static final int d() {
        return ((Number)c.getValue()).intValue();
    }

    public static final int e(String string2) {
        int n8;
        String string3 = UGCVideoType.MOVIE.getValue();
        boolean bl = Intrinsics.c(string2, string3);
        n8 = bl ? R$drawable.ic_tag_movie : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.TV.getValue())) ? R$drawable.ic_tag_tv : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.MUSIC.getValue())) ? R$drawable.ic_tag_music : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.EDUCATION.getValue())) ? R$drawable.ic_tag_edu : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.SHORT_TV.getValue())) ? R$drawable.ic_tag_short_tv : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.SPORT.getValue())) ? R$drawable.ic_tag_sport : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.ROOM.getValue())) ? R$drawable.ic_tag_room : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.POST.getValue())) ? R$drawable.ic_tag_room : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.NOVEL.getValue())) ? R$drawable.ic_tag_novel : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.LIVE.getValue())) ? R$drawable.ic_tag_live : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.KIDS.getValue())) ? R$drawable.ic_tag_kids : ((n8 = (int)(Intrinsics.c(string2, string3 = UGCVideoType.RECREATION.getValue()) ? 1 : 0)) != 0 ? R$drawable.ic_tag_breakdown : R$drawable.ic_tag_default)))))))))));
        return n8;
    }

    private static final String f(UGCVideo object) {
        int n8;
        Map map2 = UGCVideoTypeKt.c();
        Object object2 = null;
        if (map2 == null) {
            return null;
        }
        Object object3 = ((UGCVideo)object).getCateLev4();
        if (object3 != null) {
            object3 = ((UGCVideoCategory)object3).getId();
        } else {
            n8 = 0;
            object3 = null;
        }
        Serializable serializable = ((UGCVideo)object).getCateLev3();
        serializable = serializable != null ? serializable.getId() : null;
        Serializable serializable2 = ((UGCVideo)object).getCateLev2();
        serializable2 = serializable2 != null ? serializable2.getId() : null;
        object = ((UGCVideo)object).getCateLev1();
        object = object != null ? ((UGCVideoCategory)object).getId() : null;
        int n9 = 4;
        Object[] objectArray = new Integer[n9];
        objectArray[0] = object3;
        objectArray[1] = serializable;
        objectArray[2] = serializable2;
        n8 = 3;
        objectArray[n8] = object;
        object = ((Iterable)CollectionsKt.p(objectArray)).iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            n8 = ((Number)object.next()).intValue();
            object3 = String.valueOf(n8);
            if ((object3 = (String)map2.get(object3)) == null) continue;
            object2 = object3;
            break;
        }
        return object2;
    }

    public static final int g(String string2) {
        int n8;
        String string3 = UGCVideoType.MOVIE.getValue();
        boolean bl = Intrinsics.c(string2, string3);
        n8 = bl ? R$string.ugc_video_movie : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.TV.getValue())) ? R$string.ugc_video_tv_shows : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.MUSIC.getValue())) ? R$string.ugc_video_music : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.EDUCATION.getValue())) ? R$string.ugc_video_education : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.SHORT_TV.getValue())) ? R$string.ugc_video_short_tv : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.SPORT.getValue())) ? R$string.ugc_video_sports : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.ROOM.getValue())) ? R$string.ugc_video_buzzbox : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.POST.getValue())) ? R$string.ugc_video_buzzbox : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.NOVEL.getValue())) ? R$string.ugc_video_novel : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.LIVE.getValue())) ? R$string.ugc_video_live : ((bl = Intrinsics.c(string2, string3 = UGCVideoType.KIDS.getValue())) ? R$string.ugc_video_kids : ((n8 = (int)(Intrinsics.c(string2, string3 = UGCVideoType.RECREATION.getValue()) ? 1 : 0)) != 0 ? R$string.ugc_video_recreation : R$string.ugc_video_video)))))))))));
        return n8;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final void h(ImageView object, UGCVideo object2, Integer object3) {
        int n8;
        Intrinsics.h(object, "imageView");
        Intrinsics.h(object2, "ugcVideo");
        String string2 = ((UGCVideo)object2).getCategory();
        int n9 = UGCVideoTypeKt.e(string2);
        object2 = UGCVideoTypeKt.f((UGCVideo)object2);
        if (object2 != null && (n8 = object2.length()) != 0) {
            Object object4 = ((View)object).getLayoutParams();
            if (object4 == null) {
                object = new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                throw object;
            }
            int n10 = object3 != null ? (Integer)object3 : UGCVideoTypeKt.d();
            ((ViewGroup.LayoutParams)object4).width = n10;
            int n11 = object3 != null ? (Integer)object3 : UGCVideoTypeKt.d();
            ((ViewGroup.LayoutParams)object4).height = n11;
            ((View)object).setLayoutParams((ViewGroup.LayoutParams)object4);
            object3 = ej.f.a;
            object4 = ((View)object).getContext();
            String string3 = "getContext(...)";
            Intrinsics.g(object4, string3);
            object3 = ((f$a)object3).m((Context)object4);
            object2 = ((f$b)object3).g((String)object2).i(n9);
            ((f$b)object2).d((ImageView)object);
            return;
        }
        ((ImageView)object).setImageResource(n9);
    }

    public static /* synthetic */ void i(ImageView imageView, UGCVideo uGCVideo, Integer n8, int n9, Object object) {
        if ((n9 &= 4) != 0) {
            n8 = null;
        }
        UGCVideoTypeKt.h(imageView, uGCVideo, n8);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static final void j(ImageView object, Integer object2, Integer object3, Integer object4, Integer object5, String string2) {
        int n8;
        Intrinsics.h(object, "imageView");
        int n9 = UGCVideoTypeKt.e(string2);
        Map map2 = UGCVideoTypeKt.c();
        int n10 = 4;
        Object[] objectArray = new Integer[n10];
        objectArray[0] = object5;
        int n11 = 1;
        objectArray[n11] = object4;
        int n12 = 2;
        objectArray[n12] = object3;
        int n13 = 3;
        objectArray[n13] = object2;
        object2 = ((Iterable)CollectionsKt.p(objectArray)).iterator();
        do {
            n13 = object2.hasNext() ? 1 : 0;
            n12 = 0;
            object4 = null;
            if (n13 == 0) break;
            object3 = (Number)object2.next();
            n13 = ((Number)object3).intValue();
            if (map2 == null) continue;
            object3 = String.valueOf(n13);
            object4 = object3 = map2.get(object3);
            object4 = (String)object3;
        } while (object4 == null);
        if (object4 != null && (n8 = object4.length()) != 0) {
            object2 = ((View)object).getLayoutParams();
            if (object2 != null) {
                ((ViewGroup.LayoutParams)object2).width = n13 = UGCVideoTypeKt.d();
                ((ViewGroup.LayoutParams)object2).height = n13 = UGCVideoTypeKt.d();
                ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
                object2 = ej.f.a;
                object3 = ((View)object).getContext();
                object5 = "getContext(...)";
                Intrinsics.g(object3, (String)object5);
                object2 = ((f$a)object2).m((Context)object3).g((String)object4).i(n9);
                ((f$b)object2).d((ImageView)object);
                return;
            }
            object = new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            throw object;
        }
        ((ImageView)object).setImageResource(n9);
    }
}

