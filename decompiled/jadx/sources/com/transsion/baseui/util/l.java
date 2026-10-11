package com.transsion.baseui.util;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import bg.c;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.widget.d;
import com.transsion.web.api.WebPageIdentity;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f52718a = Pattern.compile("(?i:http|https|rtsp|ftp)://");

    /* compiled from: source */
    public static final class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function2 f52719a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f52720b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f52721c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f52722d;

        a(Function2 function2, String str, boolean z10, int i11) {
            this.f52719a = function2;
            this.f52720b = str;
            this.f52721c = z10;
            this.f52722d = i11;
        }

        public void onClick(View view) {
            Intrinsics.h(view, "widget");
            Function2 function2 = this.f52719a;
            if (function2 != null) {
                String str = this.f52720b;
                if (str == null) {
                    str = "";
                }
                function2.invoke(view, str);
            }
            if (this.f52721c) {
                l.d(this.f52720b);
            }
        }

        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.h(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f52722d);
        }
    }

    /* compiled from: source */
    public static final class b extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function2 f52723a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f52724b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f52725c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f52726d;

        b(Function2 function2, String str, boolean z10, int i11) {
            this.f52723a = function2;
            this.f52724b = str;
            this.f52725c = z10;
            this.f52726d = i11;
        }

        public void onClick(View view) {
            Intrinsics.h(view, "widget");
            Function2 function2 = this.f52723a;
            if (function2 != null) {
                String str = this.f52724b;
                if (str == null) {
                    str = "";
                }
                function2.invoke(view, str);
            }
            if (this.f52725c) {
                l.d(this.f52724b);
            }
        }

        public void updateDrawState(TextPaint textPaint) {
            Intrinsics.h(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(this.f52726d);
        }
    }

    public static final SpannableString b(TextView textView, CharSequence charSequence, boolean z10, g gVar, Function2 function2) {
        boolean z11;
        int i11;
        d dVar;
        TextView textView2 = textView;
        CharSequence charSequence2 = charSequence;
        g gVar2 = gVar;
        Object obj = null;
        if (textView2 != null) {
            textView2.setOnTouchListener((View.OnTouchListener) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            return new SpannableString("");
        }
        ArrayList<UrlContent> arrayList = new ArrayList<>();
        Matcher matcher = Patterns.WEB_URL.matcher(charSequence2);
        int color = androidx.core.content.b.getColor(Utils.a(), R$color.color_0ba7ff);
        CharSequence charSequence3 = charSequence2;
        while (matcher.find()) {
            String group = matcher.group();
            Intrinsics.e(group);
            int i12 = 0;
            if (StringsKt.G(group, ")", false, 2, obj)) {
                Intrinsics.e(group);
                group = StringsKt.Q(group, ")", "", false, 4, (Object) null);
            }
            if (charSequence3 != null) {
                Intrinsics.e(group);
                z11 = false;
                i12 = StringsKt.o0(charSequence3, group, 0, false, 6, (Object) null);
            } else {
                z11 = false;
            }
            Intrinsics.e(group);
            boolean z12 = z11;
            String Q = StringsKt.Q(group, "%20", " ", false, 4, (Object) null);
            Matcher matcher2 = f52718a.matcher(Q);
            if (matcher2.find()) {
                String group2 = matcher2.group();
                Intrinsics.g(group2, "group(...)");
                String Q2 = StringsKt.Q(Q, group2, "", false, 4, (Object) null);
                Matcher matcher3 = Patterns.DOMAIN_NAME.matcher(Q2);
                if (matcher3.find()) {
                    String group3 = matcher3.group();
                    Intrinsics.e(group3);
                    i11 = 2;
                    if (StringsKt.c0(group3, ".", z12, 2, obj)) {
                        List S0 = StringsKt.S0(group3, new String[]{"."}, false, 0, 6, (Object) null);
                        if (S0.size() > 2) {
                            Q2 = StringsKt.Q(Q2, S0.get(z12) + ".", "", false, 4, (Object) null);
                        }
                    }
                } else {
                    i11 = 2;
                }
                if (Q2.length() > 24) {
                    Q2 = StringsKt.M0(Q2, 24, Q2.length(), "...").toString();
                }
                String str = "-" + Q2;
                String valueOf = String.valueOf(charSequence3);
                Intrinsics.e(group);
                charSequence3 = StringsKt.S(valueOf, group, str, false, 4, (Object) null);
                Drawable drawable = androidx.core.content.b.getDrawable(Utils.a(), R$mipmap.base_ic_url_link);
                if (drawable != null) {
                    drawable.setBounds(z12 ? 1 : 0, z12, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                }
                if (drawable != null) {
                    dVar = new d(drawable, i11);
                } else {
                    dVar = null;
                }
                arrayList.add(new UrlContent(new a(function2, Q, z10, color), dVar, group, str, i12));
                obj = null;
            } else {
                boolean z13 = z10;
                Function2 function22 = function2;
            }
        }
        if (arrayList.isEmpty()) {
            return new SpannableString(charSequence2);
        }
        SpannableString spannableString = new SpannableString(charSequence3);
        for (UrlContent urlContent : arrayList) {
            spannableString.setSpan(urlContent.getIconSpan(), urlContent.getIndexOfUrl(), urlContent.getIndexOfUrl() + 1, 33);
            spannableString.setSpan(urlContent.getClickableSpan(), urlContent.getIndexOfUrl(), urlContent.getIndexOfUrl() + urlContent.getUrl().length(), 33);
        }
        if (gVar2 != null) {
            gVar2.a(arrayList);
        }
        if (textView2 != null) {
            textView2.setOnTouchListener(new hk.a(spannableString));
        }
        if (textView2 != null) {
            textView2.setHighlightColor(androidx.core.content.b.getColor(Utils.a(), R$color.cl17));
        }
        return spannableString;
    }

    public static final SpannableStringBuilder c(TextView textView, CharSequence charSequence, boolean z10, int i11, g gVar, Function2 function2) {
        SpannableStringBuilder spannableStringBuilder;
        Matcher matcher;
        boolean z11;
        int i12;
        TextView textView2 = textView;
        int i13 = i11;
        g gVar2 = gVar;
        Object obj = null;
        if (textView2 != null) {
            textView2.setOnTouchListener((View.OnTouchListener) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            return new SpannableStringBuilder("");
        }
        ArrayList<UrlContent> arrayList = new ArrayList<>();
        CharSequence charSequence2 = charSequence;
        Matcher matcher2 = Patterns.WEB_URL.matcher(charSequence2);
        int color = androidx.core.content.b.getColor(Utils.a(), R$color.color_0ba7ff);
        String str = charSequence2;
        while (true) {
            int i14 = 0;
            if (!matcher2.find()) {
                break;
            }
            String group = matcher2.group();
            Intrinsics.e(group);
            if (StringsKt.G(group, ")", false, 2, obj)) {
                Intrinsics.e(group);
                group = StringsKt.Q(group, ")", "", false, 4, (Object) null);
            }
            String str2 = group;
            if (str != null) {
                Intrinsics.e(str2);
                matcher = matcher2;
                z11 = false;
                i14 = StringsKt.o0(str, str2, 0, false, 6, (Object) null);
            } else {
                matcher = matcher2;
                z11 = false;
            }
            Intrinsics.e(str2);
            String Q = StringsKt.Q(str2, "%20", " ", false, 4, (Object) null);
            Matcher matcher3 = f52718a.matcher(Q);
            if (matcher3.find()) {
                String group2 = matcher3.group();
                Intrinsics.g(group2, "group(...)");
                String Q2 = StringsKt.Q(Q, group2, "", false, 4, (Object) null);
                Matcher matcher4 = Patterns.DOMAIN_NAME.matcher(Q2);
                if (matcher4.find()) {
                    String group3 = matcher4.group();
                    Intrinsics.e(group3);
                    i12 = 2;
                    if (StringsKt.c0(group3, ".", z11, 2, obj)) {
                        List S0 = StringsKt.S0(group3, new String[]{"."}, false, 0, 6, (Object) null);
                        if (S0.size() > 2) {
                            Q2 = StringsKt.Q(Q2, S0.get(z11) + ".", "", false, 4, (Object) null);
                        }
                    }
                } else {
                    i12 = 2;
                }
                if (Q2.length() > 24) {
                    Q2 = StringsKt.M0(Q2, 24, Q2.length(), "...").toString();
                }
                String str3 = "-" + Q2;
                String valueOf = String.valueOf(str);
                Intrinsics.e(str2);
                str = StringsKt.S(valueOf, str2, str3, false, 4, (Object) null);
                Drawable drawable = androidx.core.content.b.getDrawable(Utils.a(), R$mipmap.base_ic_url_link);
                if (drawable != null) {
                    drawable.setBounds(z11 ? 1 : 0, z11, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                }
                arrayList.add(new UrlContent(new b(function2, Q, z10, color), drawable != null ? new d(drawable, i12) : null, str2, str3, i14));
                matcher2 = matcher;
                obj = null;
            } else {
                boolean z12 = z10;
                Function2 function22 = function2;
                matcher2 = matcher;
            }
        }
        StaticLayout staticLayout = new StaticLayout(charSequence, textView2 != null ? textView.getPaint() : null, textView2 != null ? textView.getWidth() : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        if (i13 < staticLayout.getLineCount()) {
            int lineEnd = staticLayout.getLineEnd(i13 - 1) - 13;
            if ((str != null ? str.length() : 0) > 30 && lineEnd > 0) {
                if (lineEnd < (str != null ? str.length() : 0)) {
                    str = str != null ? str.subSequence(0, lineEnd).toString() : null;
                }
            }
            spannableStringBuilder = new SpannableStringBuilder(str);
            for (UrlContent urlContent : arrayList) {
                if (urlContent.getIndexOfUrl() + urlContent.getUrl().length() < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(urlContent.getIconSpan(), urlContent.getIndexOfUrl(), urlContent.getIndexOfUrl() + 1, 33);
                    spannableStringBuilder.setSpan(urlContent.getClickableSpan(), urlContent.getIndexOfUrl(), urlContent.getIndexOfUrl() + urlContent.getUrl().length(), 33);
                }
            }
            spannableStringBuilder.append("...");
            spannableStringBuilder.append(" More");
            int length = spannableStringBuilder.length() - 5;
            int length2 = spannableStringBuilder.length();
            Application a11 = Utils.a();
            Intrinsics.g(a11, "getApp(...)");
            spannableStringBuilder.setSpan(new ph.a(jg.a.c(a11)), length, length2, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(Utils.a().getResources().getColor(R$color.brand_new_50)), length, length2, 33);
        } else {
            spannableStringBuilder = new SpannableStringBuilder(str);
            for (UrlContent urlContent2 : arrayList) {
                spannableStringBuilder.setSpan(urlContent2.getIconSpan(), urlContent2.getIndexOfUrl(), urlContent2.getIndexOfUrl() + 1, 33);
                spannableStringBuilder.setSpan(urlContent2.getClickableSpan(), urlContent2.getIndexOfUrl(), urlContent2.getIndexOfUrl() + urlContent2.getUrl().length(), 33);
            }
        }
        if (gVar2 != null) {
            gVar2.a(arrayList);
        }
        if (textView2 != null) {
            textView2.setOnTouchListener(new hk.a(spannableStringBuilder));
        }
        if (textView2 != null) {
            textView2.setHighlightColor(androidx.core.content.b.getColor(Utils.a(), R$color.cl17));
        }
        return spannableStringBuilder;
    }

    /* access modifiers changed from: private */
    public static final void d(String str) {
        Navigator.x(TheRouter.c(WebPageIdentity.WEB_VIEW).K("url", str), (Context) null, (c) null, 3, (Object) null);
    }

    public static final void e(TextView textView, CharSequence charSequence, Function2 function2) {
        Intrinsics.h(textView, "<this>");
        textView.setText(b(textView, charSequence, true, (g) null, function2));
    }

    public static final void f(TextView textView, CharSequence charSequence, boolean z10, Function2 function2) {
        Intrinsics.h(textView, "<this>");
        textView.setText(b(textView, charSequence, z10, (g) null, function2));
    }

    public static final void g(TextView textView, CharSequence charSequence, int i11, Function2 function2) {
        Intrinsics.h(textView, "<this>");
        textView.setText(c(textView, charSequence, true, i11, (g) null, function2));
    }

    public static /* synthetic */ void h(TextView textView, CharSequence charSequence, int i11, Function2 function2, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 10;
        }
        if ((i12 & 4) != 0) {
            function2 = null;
        }
        g(textView, charSequence, i11, function2);
    }
}
