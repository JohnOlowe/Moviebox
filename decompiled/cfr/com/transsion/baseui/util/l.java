/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.Utils;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$color;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.util.UrlContent;
import com.transsion.baseui.util.g;
import com.transsion.baseui.util.l$a;
import com.transsion.baseui.util.l$b;
import com.transsion.baseui.widget.d;
import hk.a;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public abstract class l {
    private static final Pattern a = Pattern.compile("(?i:http|https|rtsp|ftp)://");

    public static final /* synthetic */ void a(String string2) {
        l.d(string2);
    }

    public static final SpannableString b(TextView textView, CharSequence charSequence, boolean bl, g g9, Function2 function2) {
        int n8;
        int n9;
        boolean bl2;
        Object object = textView;
        CharSequence charSequence2 = charSequence;
        Object object2 = g9;
        int n10 = 0;
        Object object3 = null;
        if (textView != null) {
            textView.setOnTouchListener(null);
        }
        if (bl2 = TextUtils.isEmpty(charSequence)) {
            object = new SpannableString("");
            return object;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object4 = Patterns.WEB_URL.matcher(charSequence2);
        Object object5 = Utils.a();
        int n11 = R$color.color_0ba7ff;
        int n12 = b.getColor((Context)object5, n11);
        CharSequence charSequence3 = charSequence2;
        while ((n11 = (int)(((Matcher)object4).find() ? 1 : 0)) != 0) {
            int n13;
            Object object6;
            Object object7;
            int n14;
            Object object8;
            boolean bl3;
            Object object9;
            Object object10;
            Object object11;
            int n15;
            int n16;
            String string2 = ((Matcher)object4).group();
            Intrinsics.e(string2);
            Object object12 = ")";
            int n17 = 0;
            int n18 = 2;
            n11 = StringsKt.G(string2, (String)object12, false, n18, null) ? 1 : 0;
            if (n11 != 0) {
                Intrinsics.e(string2);
                n16 = 4;
                n15 = 0;
                object11 = ")";
                object10 = "";
                object9 = null;
                string2 = StringsKt.Q(string2, (String)object11, (String)object10, false, n16, null);
            }
            if (charSequence3 != null) {
                Intrinsics.e(string2);
                bl3 = false;
                object10 = null;
                n9 = 0;
                object8 = null;
                n14 = 0;
                object7 = null;
                object12 = charSequence3;
                object6 = string2;
                n18 = 6;
                n13 = 0;
                object11 = null;
                n17 = StringsKt.o0(charSequence3, string2, 0, false, n18, null);
            } else {
                n13 = 0;
                object11 = null;
            }
            Intrinsics.e(string2);
            n15 = 4;
            object10 = "%20";
            object9 = " ";
            n16 = 0;
            n11 = 0;
            object12 = null;
            object11 = string2;
            object6 = StringsKt.Q(string2, (String)object10, (String)object9, false, n15, null);
            object8 = a.matcher((CharSequence)object6);
            n14 = ((Matcher)object8).find();
            if (n14 != 0) {
                object8 = ((Matcher)object8).group();
                object7 = "group(...)";
                Intrinsics.g(object8, (String)object7);
                int n19 = 4;
                String string3 = "";
                String[] stringArray = object8;
                object11 = StringsKt.Q((String)object6, (String)object8, string3, false, n19, null);
                object8 = Patterns.DOMAIN_NAME.matcher((CharSequence)object11);
                n14 = ((Matcher)object8).find();
                if (n14 != 0) {
                    object8 = ((Matcher)object8).group();
                    Intrinsics.e(object8);
                    object7 = ".";
                    n18 = 2;
                    bl3 = StringsKt.c0((CharSequence)object8, (CharSequence)object7, false, n18, null);
                    if (bl3) {
                        stringArray = new String[]{object7};
                        n19 = 6;
                        string3 = null;
                        n10 = (object8 = StringsKt.S0((CharSequence)object8, stringArray, false, 0, n19, null)).size();
                        if (n10 > n18) {
                            object3 = object8.get(0);
                            object8 = new StringBuilder();
                            ((StringBuilder)object8).append(object3);
                            ((StringBuilder)object8).append((String)object7);
                            object10 = ((StringBuilder)object8).toString();
                            n15 = 4;
                            object9 = "";
                            n16 = 0;
                            object11 = StringsKt.Q((String)object11, (String)object10, (String)object9, false, n15, null);
                        }
                    }
                } else {
                    n18 = 2;
                }
                if ((n10 = ((String)object11).length()) > (n9 = 24)) {
                    n10 = ((String)object11).length();
                    object7 = "...";
                    object3 = StringsKt.M0((CharSequence)object11, n9, n10, (CharSequence)object7);
                    object11 = object3.toString();
                }
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("-");
                ((StringBuilder)object3).append((String)object11);
                object3 = ((StringBuilder)object3).toString();
                object11 = String.valueOf(charSequence3);
                Intrinsics.e(string2);
                n15 = 4;
                n16 = 0;
                object10 = string2;
                object9 = object3;
                charSequence3 = StringsKt.S((String)object11, string2, (String)object3, false, n15, null);
                object8 = Utils.a();
                n14 = R$mipmap.base_ic_url_link;
                object8 = b.getDrawable((Context)object8, n14);
                if (object8 != null) {
                    n14 = ((Drawable)object8).getMinimumWidth();
                    n13 = ((Drawable)object8).getMinimumHeight();
                    ((Drawable)object8).setBounds(0, 0, n14, n13);
                }
                object9 = object8 != null ? (object12 = new d((Drawable)object8, n18)) : null;
                n9 = bl ? 1 : 0;
                object7 = function2;
                object12 = new l$a(function2, (String)object6, bl, n12);
                object11 = object6;
                object10 = object12;
                object6 = new UrlContent((ClickableSpan)object12, (ImageSpan)object9, string2, (String)object3, n17);
                arrayList.add(object6);
                n10 = 0;
                object3 = null;
                continue;
            }
            n9 = bl ? 1 : 0;
            object7 = function2;
        }
        n10 = arrayList.isEmpty();
        if (n10 != 0) {
            object = new SpannableString(charSequence2);
            return object;
        }
        charSequence2 = new SpannableString(charSequence3);
        object3 = arrayList.iterator();
        while ((n8 = object3.hasNext()) != 0) {
            object4 = (UrlContent)object3.next();
            object5 = ((UrlContent)object4).getIconSpan();
            n11 = ((UrlContent)object4).getIndexOfUrl();
            int n20 = ((UrlContent)object4).getIndexOfUrl() + 1;
            n9 = 33;
            ((SpannableString)charSequence2).setSpan(object5, n11, n20, n9);
            object5 = ((UrlContent)object4).getClickableSpan();
            n11 = ((UrlContent)object4).getIndexOfUrl();
            n20 = ((UrlContent)object4).getIndexOfUrl();
            object4 = ((UrlContent)object4).getUrl();
            n8 = ((String)object4).length();
            ((SpannableString)charSequence2).setSpan(object5, n11, n20 += n8, n9);
        }
        if (object2 != null) {
            object2.a(arrayList);
        }
        if (object != null) {
            object2 = new a((Spannable)charSequence2);
            ((View)object).setOnTouchListener((View.OnTouchListener)object2);
        }
        if (object != null) {
            object2 = Utils.a();
            n10 = R$color.cl17;
            int n21 = b.getColor((Context)object2, n10);
            ((TextView)object).setHighlightColor(n21);
        }
        return charSequence2;
    }

    public static final SpannableStringBuilder c(TextView textView, CharSequence charSequence, boolean bl, int n8, g g9, Function2 function2) {
        Object object;
        int n9;
        float f9;
        int n10;
        Object object2;
        int n11;
        int n12;
        Object object3;
        Object object4;
        int n13;
        String string2;
        boolean bl2;
        Object object5 = textView;
        int n14 = n8;
        g g10 = g9;
        int n15 = 0;
        Object object6 = null;
        if (textView != null) {
            textView.setOnTouchListener(null);
        }
        if (bl2 = TextUtils.isEmpty(charSequence)) {
            object5 = new SpannableStringBuilder("");
            return object5;
        }
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object7 = Patterns.WEB_URL.matcher(charSequence);
        Object object8 = Utils.a();
        int n16 = R$color.color_0ba7ff;
        int n17 = b.getColor((Context)object8, n16);
        Object object9 = charSequence;
        while (true) {
            Matcher matcher;
            String string3;
            int n18;
            int n19;
            Object object10;
            Object object11;
            Object object12;
            int n20;
            n16 = ((Matcher)object7).find() ? 1 : 0;
            string2 = "...";
            n13 = 0;
            if (n16 == 0) break;
            object4 = ((Matcher)object7).group();
            Intrinsics.e(object4);
            object3 = ")";
            n12 = 2;
            n11 = StringsKt.G((String)object4, (String)object3, false, n12, null);
            if (n11 != 0) {
                Intrinsics.e(object4);
                n20 = 4;
                object12 = ")";
                object11 = "";
                object10 = object4;
                object4 = StringsKt.Q((String)object4, (String)object12, (String)object11, false, n20, null);
            }
            Object object13 = object4;
            if (object9 != null) {
                Intrinsics.e(object4);
                n19 = 6;
                object12 = null;
                n18 = 0;
                object2 = null;
                n10 = 0;
                f9 = 0.0f;
                string3 = null;
                object4 = object9;
                object3 = object13;
                n12 = n19;
                matcher = object7;
                n9 = 0;
                object7 = null;
                n13 = StringsKt.o0((CharSequence)object9, (String)object13, 0, false, n19, null);
            } else {
                matcher = object7;
                n9 = 0;
                object7 = null;
            }
            Intrinsics.e(object13);
            n20 = 4;
            object12 = "%20";
            object11 = " ";
            object10 = object13;
            object4 = StringsKt.Q((String)object13, (String)object12, (String)object11, false, n20, null);
            object3 = a.matcher((CharSequence)object4);
            n18 = ((Matcher)object3).find();
            if (n18 != 0) {
                object3 = ((Matcher)object3).group();
                Intrinsics.g(object3, "group(...)");
                int n21 = 4;
                String string4 = "";
                object3 = StringsKt.Q((String)object4, (String)object3, string4, false, n21, null);
                object2 = Patterns.DOMAIN_NAME.matcher((CharSequence)object3);
                n10 = ((Matcher)object2).find() ? 1 : 0;
                if (n10 != 0) {
                    object2 = ((Matcher)object2).group();
                    Intrinsics.e(object2);
                    string3 = ".";
                    n12 = 2;
                    n19 = StringsKt.c0((CharSequence)object2, string3, false, n12, null) ? 1 : 0;
                    if (n19 != 0) {
                        object12 = new String[]{string3};
                        n20 = 6;
                        object11 = null;
                        object10 = object2;
                        n15 = (object2 = StringsKt.S0((CharSequence)object2, object12, false, 0, n20, null)).size();
                        if (n15 > n12) {
                            object6 = object2.get(0);
                            object2 = new StringBuilder();
                            ((StringBuilder)object2).append(object6);
                            ((StringBuilder)object2).append(string3);
                            object12 = ((StringBuilder)object2).toString();
                            n20 = 4;
                            object11 = "";
                            object10 = object3;
                            object3 = StringsKt.Q((String)object3, (String)object12, (String)object11, false, n20, null);
                        }
                    }
                } else {
                    n12 = 2;
                }
                if ((n15 = ((String)object3).length()) > (n18 = 24)) {
                    n15 = ((String)object3).length();
                    object6 = StringsKt.M0((CharSequence)object3, n18, n15, string2);
                    object3 = object6.toString();
                }
                object6 = new StringBuilder();
                object2 = "-";
                ((StringBuilder)object6).append((String)object2);
                ((StringBuilder)object6).append((String)object3);
                object6 = ((StringBuilder)object6).toString();
                object10 = String.valueOf(object9);
                Intrinsics.e(object13);
                n20 = 4;
                object12 = object13;
                object11 = object6;
                object9 = StringsKt.S((String)object10, (String)object13, (String)object6, false, n20, null);
                object3 = Utils.a();
                n18 = R$mipmap.base_ic_url_link;
                object3 = b.getDrawable((Context)object3, n18);
                if (object3 != null) {
                    n18 = ((Drawable)object3).getMinimumWidth();
                    n10 = ((Drawable)object3).getMinimumHeight();
                    ((Drawable)object3).setBounds(0, 0, n18, n10);
                }
                object11 = object3 != null ? (object7 = new d((Drawable)object3, n12)) : null;
                n11 = bl ? 1 : 0;
                object2 = function2;
                object7 = new l$b(function2, (String)object4, bl, n17);
                object10 = object4;
                object12 = object7;
                object4 = new UrlContent((ClickableSpan)object7, (ImageSpan)object11, (String)object13, (String)object6, n13);
                arrayList.add(object4);
                object7 = matcher;
                n15 = 0;
                object6 = null;
                continue;
            }
            n11 = bl ? 1 : 0;
            object2 = function2;
            object7 = matcher;
        }
        n9 = 0;
        object7 = null;
        if (object5 != null) {
            object4 = object8 = textView.getPaint();
        } else {
            n16 = 0;
            object4 = null;
        }
        if (object5 != null) {
            n11 = n17 = textView.getWidth();
        } else {
            n11 = 0;
            object3 = null;
        }
        object2 = Layout.Alignment.ALIGN_NORMAL;
        n12 = 0;
        n13 = 0;
        n10 = 1065353216;
        f9 = 1.0f;
        object8 = object6;
        object6 = new StaticLayout(charSequence, (TextPaint)object4, n11, (Layout.Alignment)((Object)object2), f9, 0.0f, false);
        n17 = ((StaticLayout)object6).getLineCount();
        int n22 = 33;
        if (n14 < n17) {
            n14 += -1;
            n14 = ((Layout)object6).getLineEnd(n14) + -13;
            n13 = object9 != null ? object9.length() : 0;
            if (n13 > (n17 = 30) && n14 > 0 && n14 < (n13 = object9 != null ? object9.length() : 0)) {
                if (object9 != null) {
                    object = ((Object)object9.subSequence(0, n14)).toString();
                } else {
                    n14 = 0;
                    object = null;
                }
                object9 = object;
            }
            object6 = new SpannableStringBuilder((CharSequence)object9);
            object = arrayList.iterator();
            while ((n9 = object.hasNext()) != 0) {
                object7 = (UrlContent)object.next();
                n17 = ((UrlContent)object7).getIndexOfUrl();
                object4 = ((UrlContent)object7).getUrl();
                n16 = ((String)object4).length();
                if ((n17 += n16) >= (n16 = ((SpannableStringBuilder)object6).length())) continue;
                object8 = ((UrlContent)object7).getIconSpan();
                n16 = ((UrlContent)object7).getIndexOfUrl();
                n11 = ((UrlContent)object7).getIndexOfUrl() + 1;
                ((SpannableStringBuilder)object6).setSpan(object8, n16, n11, n22);
                object8 = ((UrlContent)object7).getClickableSpan();
                n16 = ((UrlContent)object7).getIndexOfUrl();
                n11 = ((UrlContent)object7).getIndexOfUrl();
                object7 = ((UrlContent)object7).getUrl();
                n9 = ((String)object7).length();
                ((SpannableStringBuilder)object6).setSpan(object8, n16, n11 += n9, n22);
            }
            ((SpannableStringBuilder)object6).append(string2);
            object = " More";
            ((SpannableStringBuilder)object6).append((CharSequence)object);
            n14 = ((SpannableStringBuilder)object6).length() + -5;
            n9 = ((SpannableStringBuilder)object6).length();
            object4 = Utils.a();
            object3 = "getApp(...)";
            Intrinsics.g(object4, (String)object3);
            object4 = jg.a.c((Context)object4);
            object8 = new ph.a((Typeface)object4);
            ((SpannableStringBuilder)object6).setSpan(object8, n14, n9, n22);
            object4 = ((Context)Utils.a()).getResources();
            n11 = R$color.brand_new_50;
            n16 = ((Resources)object4).getColor(n11);
            object8 = new ForegroundColorSpan(n16);
            ((SpannableStringBuilder)object6).setSpan(object8, n14, n9, n22);
        } else {
            object6 = new SpannableStringBuilder((CharSequence)object9);
            object = arrayList.iterator();
            while ((n9 = object.hasNext()) != 0) {
                object7 = (UrlContent)object.next();
                object8 = ((UrlContent)object7).getIconSpan();
                n16 = ((UrlContent)object7).getIndexOfUrl();
                n11 = ((UrlContent)object7).getIndexOfUrl() + 1;
                ((SpannableStringBuilder)object6).setSpan(object8, n16, n11, n22);
                object8 = ((UrlContent)object7).getClickableSpan();
                n16 = ((UrlContent)object7).getIndexOfUrl();
                n11 = ((UrlContent)object7).getIndexOfUrl();
                object7 = ((UrlContent)object7).getUrl();
                n9 = ((String)object7).length();
                ((SpannableStringBuilder)object6).setSpan(object8, n16, n11 += n9, n22);
            }
        }
        if (g10 != null) {
            g10.a(arrayList);
        }
        if (object5 != null) {
            object = new a((Spannable)object6);
            ((View)object5).setOnTouchListener((View.OnTouchListener)object);
        }
        if (object5 != null) {
            object = Utils.a();
            int n23 = R$color.cl17;
            n14 = b.getColor((Context)object, n23);
            ((TextView)object5).setHighlightColor(n14);
        }
        return object6;
    }

    private static final void d(String string2) {
        Navigator.x(TheRouter.c("/web/web").K("url", string2), null, null, 3, null);
    }

    public static final void e(TextView textView, CharSequence charSequence, Function2 function2) {
        Intrinsics.h(textView, "<this>");
        charSequence = l.b(textView, charSequence, true, null, function2);
        textView.setText(charSequence);
    }

    public static final void f(TextView textView, CharSequence charSequence, boolean bl, Function2 function2) {
        Intrinsics.h(textView, "<this>");
        charSequence = l.b(textView, charSequence, bl, null, function2);
        textView.setText(charSequence);
    }

    public static final void g(TextView textView, CharSequence charSequence, int n8, Function2 function2) {
        Intrinsics.h(textView, "<this>");
        charSequence = l.c(textView, charSequence, true, n8, null, function2);
        textView.setText(charSequence);
    }

    public static /* synthetic */ void h(TextView textView, CharSequence charSequence, int n8, Function2 function2, int n9, Object object) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            n8 = 10;
        }
        if ((n9 &= 4) != 0) {
            function2 = null;
        }
        l.g(textView, charSequence, n8, function2);
    }
}

