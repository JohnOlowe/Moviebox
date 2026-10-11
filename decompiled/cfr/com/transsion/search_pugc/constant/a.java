/*
 * Decompiled with CFR 0.152.
 */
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
import com.transsion.search_pugc.constant.ResultCollectItemWrapper$Type;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

public abstract class a {
    public static /* synthetic */ CharSequence a(String string2) {
        return a.e(string2);
    }

    public static /* synthetic */ Navigator b(boolean bl, Navigator navigator) {
        return a.i(bl, navigator);
    }

    public static final Navigator c(Navigator object, String object2) {
        String string2 = "<this>";
        Intrinsics.h(object, string2);
        if (object2 != null && (object2 = ((Navigator)object).K(string2 = "ops", (String)object2)) != null) {
            object = object2;
        }
        return object;
    }

    public static final SpannableString d(String object, Context context, String object2) {
        int n8;
        Intrinsics.h(object, "<this>");
        Intrinsics.h(context, "context");
        SpannableString spannableString = new SpannableString((CharSequence)object);
        if (object2 != null && (n8 = StringsKt.q0((CharSequence)object2)) == 0) {
            Object object3;
            n8 = R$color.color_keyword;
            int n9 = b.getColor(context, n8);
            object2 = ((Object)StringsKt.n1((CharSequence)object2)).toString();
            Object object4 = new Regex("\\s+");
            int n10 = 0;
            IntRange intRange = null;
            object2 = ((Regex)object4).split((CharSequence)object2, 0);
            Object object5 = new ArrayList();
            object2 = object2.iterator();
            while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object3 = object4 = object2.next();
                object3 = (String)object4;
                boolean bl = StringsKt.q0((CharSequence)object3);
                if (bl) continue;
                object5.add(object4);
            }
            int n11 = object5.isEmpty();
            if (n11 != 0) {
                return spannableString;
            }
            c c9 = new c();
            int n12 = 30;
            object3 = "[\\s\\p{Punct}]+";
            object2 = CollectionsKt.s0(object5, (CharSequence)object3, null, null, 0, null, c9, n12, null);
            object5 = RegexOption.IGNORE_CASE;
            object4 = new Regex((String)object2, (RegexOption)object5);
            n11 = 2;
            int n13 = 0;
            object5 = null;
            object = Regex.findAll$default((Regex)object4, (CharSequence)object, 0, n11, null).iterator();
            while ((n11 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                object2 = (MatchResult)object.next();
                object4 = new ForegroundColorSpan(n9);
                intRange = object2.b();
                n10 = intRange.f();
                object2 = object2.b();
                n11 = ((IntProgression)object2).h() + 1;
                n13 = 33;
                spannableString.setSpan(object4, n10, n11, n13);
            }
        }
        return spannableString;
    }

    private static final CharSequence e(String string2) {
        Intrinsics.h(string2, "it");
        return Regex.Companion.c(string2);
    }

    public static final void f(UGCVerticalRank object, String string2) {
        Intrinsics.h(object, "<this>");
        Navigator navigator = TheRouter.c("/home/ugc_film_list");
        String string3 = ((UGCVerticalRank)object).getId();
        navigator = navigator.K("filmType", string3);
        string3 = "filmListTitle";
        String string4 = ((UGCVerticalRank)object).getTitle();
        navigator = navigator.K(string3, string4);
        object = ((UGCVerticalRank)object).getVideos();
        object = object != null && (object = (UGCVideo)CollectionsKt.k0((List)object)) != null ? ((UGCVideo)object).getCategory() : null;
        navigator.K("videoType", (String)object);
        k.p(a.c(navigator, string2));
    }

    public static final void g(UGCVideo uGCVideo, boolean bl) {
        Intrinsics.h(uGCVideo, "<this>");
        d d9 = new d(bl);
        pv.b.a(uGCVideo, d9);
    }

    public static /* synthetic */ void h(UGCVideo uGCVideo, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        a.g(uGCVideo, bl);
    }

    private static final Navigator i(boolean bl, Navigator navigator) {
        Intrinsics.h(navigator, "navigator");
        return navigator.z("ugc_without_history", bl);
    }

    public static final String j(long l8) {
        long l9 = 60;
        long l10 = l8 / l9;
        Long l11 = l10;
        Object object = Long.valueOf(l8 %= l9);
        int n8 = 2;
        Object[] objectArray = new Object[n8];
        objectArray[0] = l11;
        objectArray[1] = object;
        object = Arrays.copyOf(objectArray, n8);
        object = String.format("%02d:%02d", object);
        Intrinsics.g(object, "format(...)");
        return object;
    }

    public static final List k(List object) {
        Intrinsics.h(object, "<this>");
        object = (Iterable)object;
        int n8 = CollectionsKt.v((Iterable)object, 10);
        ArrayList<ResultCollectItemWrapper> arrayList = new ArrayList<ResultCollectItemWrapper>(n8);
        object = object.iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            UGCVideo uGCVideo = (UGCVideo)object.next();
            ResultCollectItemWrapper$Type resultCollectItemWrapper$Type = ResultCollectItemWrapper$Type.DATA;
            ResultCollectItemWrapper resultCollectItemWrapper = new ResultCollectItemWrapper(uGCVideo, resultCollectItemWrapper$Type);
            arrayList.add(resultCollectItemWrapper);
        }
        return arrayList;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static final String l(String string2) {
        int n8;
        int n9;
        Object object;
        int n10;
        block19: {
            Object var1_1 = null;
            n10 = 1;
            object = "<this>";
            Intrinsics.h(string2, (String)object);
            try {
                n9 = Integer.parseInt(string2);
                n8 = 1000;
                if (n9 >= n8) break block19;
            }
            catch (NumberFormatException numberFormatException) {
                return string2;
            }
            return String.valueOf(n9);
        }
        n8 = 1000000;
        String string3 = ".0";
        String string4 = "format(...)";
        if (n9 < n8) {
            String string5 = "%.1fk";
            double d9 = n9;
            double d10 = 1000.0;
            d9 /= d10;
            object = d9;
            Object[] objectArray = new Object[n10];
            objectArray[0] = object;
            Object[] objectArray2 = Arrays.copyOf(objectArray, n10);
            String string6 = String.format(string5, objectArray2);
            Intrinsics.g(string6, string4);
            return StringsKt.J0(string6, string3);
        }
        n8 = 1000000000;
        if (n9 >= n8) return "999M+";
        String string7 = "%.1fM";
        double d11 = n9;
        double d12 = 1000000.0;
        d11 /= d12;
        object = d11;
        Object[] objectArray = new Object[n10];
        objectArray[0] = object;
        Object[] objectArray3 = Arrays.copyOf(objectArray, n10);
        String string8 = String.format(string7, objectArray3);
        Intrinsics.g(string8, string4);
        return StringsKt.J0(string8, string3);
    }
}

