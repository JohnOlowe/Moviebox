package com.transsion.search_pugc.constant;

import ak.k;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import androidx.core.content.b;
import br.c;
import br.d;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.search.R$color;
import com.transsion.search_pugc.constant.ResultCollectItemWrapper;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* compiled from: source */
public abstract class a {
    public static final Navigator c(Navigator navigator, String str) {
        Navigator K;
        Intrinsics.h(navigator, "<this>");
        if (str == null || (K = navigator.K("ops", str)) == null) {
            return navigator;
        }
        return K;
    }

    public static final SpannableString d(String str, Context context, String str2) {
        Intrinsics.h(str, "<this>");
        Intrinsics.h(context, "context");
        SpannableString spannableString = new SpannableString(str);
        if (str2 != null && !StringsKt.q0(str2)) {
            int color = b.getColor(context, R$color.color_keyword);
            String obj = StringsKt.n1(str2).toString();
            ArrayList arrayList = new ArrayList();
            for (Object next : new Regex("\\s+").split(obj, 0)) {
                if (!StringsKt.q0((String) next)) {
                    arrayList.add(next);
                }
            }
            if (arrayList.isEmpty()) {
                return spannableString;
            }
            for (MatchResult matchResult : Regex.findAll$default(new Regex(CollectionsKt.s0(arrayList, "[\\s\\p{Punct}]+", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new c(), 30, (Object) null), RegexOption.IGNORE_CASE), str, 0, 2, (Object) null)) {
                spannableString.setSpan(new ForegroundColorSpan(color), matchResult.b().f(), matchResult.b().h() + 1, 33);
            }
        }
        return spannableString;
    }

    /* access modifiers changed from: private */
    public static final CharSequence e(String str) {
        Intrinsics.h(str, "it");
        return Regex.Companion.c(str);
    }

    public static final void f(UGCVerticalRank uGCVerticalRank, String str) {
        String str2;
        UGCVideo uGCVideo;
        Intrinsics.h(uGCVerticalRank, "<this>");
        Navigator K = TheRouter.c("/home/ugc_film_list").K("filmType", uGCVerticalRank.getId()).K("filmListTitle", uGCVerticalRank.getTitle());
        List<UGCVideo> videos = uGCVerticalRank.getVideos();
        if (videos == null || (uGCVideo = (UGCVideo) CollectionsKt.k0(videos)) == null) {
            str2 = null;
        } else {
            str2 = uGCVideo.getCategory();
        }
        K.K("videoType", str2);
        k.p(c(K, str));
    }

    public static final void g(UGCVideo uGCVideo, boolean z10) {
        Intrinsics.h(uGCVideo, "<this>");
        pv.b.a(uGCVideo, new d(z10));
    }

    public static /* synthetic */ void h(UGCVideo uGCVideo, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = false;
        }
        g(uGCVideo, z10);
    }

    /* access modifiers changed from: private */
    public static final Navigator i(boolean z10, Navigator navigator) {
        Intrinsics.h(navigator, "navigator");
        return navigator.z("ugc_without_history", z10);
    }

    public static final String j(long j11) {
        long j12 = (long) 60;
        long j13 = j11 / j12;
        long j14 = j11 % j12;
        String format = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j13), Long.valueOf(j14)}, 2));
        Intrinsics.g(format, "format(...)");
        return format;
    }

    public static final List k(List list) {
        Intrinsics.h(list, "<this>");
        Iterable<UGCVideo> iterable = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (UGCVideo resultCollectItemWrapper : iterable) {
            arrayList.add(new ResultCollectItemWrapper(resultCollectItemWrapper, ResultCollectItemWrapper.Type.DATA));
        }
        return arrayList;
    }

    public static final String l(String str) {
        Intrinsics.h(str, "<this>");
        try {
            int parseInt = Integer.parseInt(str);
            if (parseInt < 1000) {
                return String.valueOf(parseInt);
            }
            if (parseInt < 1000000) {
                String format = String.format("%.1fk", Arrays.copyOf(new Object[]{Double.valueOf(((double) parseInt) / 1000.0d)}, 1));
                Intrinsics.g(format, "format(...)");
                return StringsKt.J0(format, ".0");
            } else if (parseInt >= 1000000000) {
                return "999M+";
            } else {
                String format2 = String.format("%.1fM", Arrays.copyOf(new Object[]{Double.valueOf(((double) parseInt) / 1000000.0d)}, 1));
                Intrinsics.g(format2, "format(...)");
                return StringsKt.J0(format2, ".0");
            }
        } catch (NumberFormatException unused) {
            return str;
        }
    }
}
