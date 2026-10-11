package com.transsion.baseui.util;

import android.content.Context;
import android.graphics.Outline;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.core.content.b;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.R$drawable;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.k;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public abstract class q {

    /* compiled from: source */
    public static final class a extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f52728a;

        a(float f11) {
            this.f52728a = f11;
        }

        public void getOutline(View view, Outline outline) {
            Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            Intrinsics.h(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f52728a);
        }
    }

    private static final void b(SpannableStringBuilder spannableStringBuilder, Context context, int i11) {
        spannableStringBuilder.append("￼");
        spannableStringBuilder.setSpan(d(context, i11), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
    }

    public static final void c(View view, float f11) {
        Intrinsics.h(view, "<this>");
        view.setOutlineProvider(new a(f11));
        view.setClipToOutline(true);
    }

    private static final ImageSpan d(Context context, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            return new ImageSpan(context, i11, 2);
        }
        return new ImageSpan(context, i11, 1);
    }

    public static final SpannableStringBuilder e(List list, Context context) {
        Intrinsics.h(list, "array");
        Intrinsics.h(context, "context");
        CollectionsKt.I(list, new p());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i11 = 0;
        for (Object next : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            String str = (String) next;
            if (Intrinsics.c(str, "special_#shorts_icon")) {
                b(spannableStringBuilder, context, R$drawable.ic_tag_ugc_shorts);
                spannableStringBuilder.append(" ");
            } else if (Intrinsics.c(str, "special_#user_icon")) {
                b(spannableStringBuilder, context, R$drawable.ic_ugc_creator);
                spannableStringBuilder.append(" ");
            } else if (StringsKt.W(str, "dynamic_icon_#", false, 2, (Object) null)) {
                Integer v11 = StringsKt.v(StringsKt.I0(str, "dynamic_icon_#"));
                if (v11 != null) {
                    b(spannableStringBuilder, context, v11.intValue());
                    spannableStringBuilder.append(" ");
                }
            } else {
                spannableStringBuilder.append(str);
                if (i11 < list.size() - 1) {
                    b(spannableStringBuilder, context, R$mipmap.ic_subtitle_split);
                }
            }
            i11 = i12;
        }
        return spannableStringBuilder;
    }

    public static final SpannableStringBuilder f(List list, Context context, boolean z10) {
        Intrinsics.h(list, "items");
        Intrinsics.h(context, "context");
        ArrayList arrayList = new ArrayList();
        for (Object next : list) {
            k kVar = (k) next;
            if (!(kVar instanceof k.b) || ((k.b) kVar).a().length() > 0) {
                arrayList.add(next);
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i11 = 0;
        for (Object next2 : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            k kVar2 = (k) next2;
            if (kVar2 instanceof k.a) {
                b(spannableStringBuilder, context, ((k.a) kVar2).a());
                if (z10) {
                    spannableStringBuilder.append(" ");
                }
            } else if (kVar2 instanceof k.b) {
                int length = spannableStringBuilder.length();
                k.b bVar = (k.b) kVar2;
                spannableStringBuilder.append(bVar.a());
                Integer b11 = bVar.b();
                if (b11 != null) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(b.getColor(context, b11.intValue())), length, spannableStringBuilder.length(), 33);
                }
                if (i11 < arrayList.size() - 1) {
                    b(spannableStringBuilder, context, R$mipmap.ic_subtitle_split);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            i11 = i12;
        }
        return spannableStringBuilder;
    }

    public static /* synthetic */ SpannableStringBuilder g(List list, Context context, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        return f(list, context, z10);
    }

    /* access modifiers changed from: private */
    public static final boolean h(String str) {
        Intrinsics.h(str, "it");
        if (str.length() == 0) {
            return true;
        }
        return false;
    }
}
