/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.noober.background.view.BLView;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.widget.GradientTextView;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.widget.v0;
import com.transsnet.downloader.widget.w0;
import com.transsnet.downloader.widget.x0;
import com.transsnet.downloader.widget.y0;
import j00.b;
import java.util.Collection;
import jg.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import py.g1;

public final class UGCSecondTabTitleView
extends FrameLayout
implements b {
    private final g1 a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;

    public UGCSecondTabTitleView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public UGCSecondTabTitleView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public UGCSecondTabTitleView(Context object, AttributeSet attributeSet, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = this.getContext();
        int n10 = R$layout.view_download_top_second_tab;
        View.inflate((Context)object, n10, this);
        object = g1.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        object = this.getContext();
        n10 = R$color.white_80;
        this.b = n9 = androidx.core.content.b.getColor((Context)object, n10);
        object = this.getContext();
        n10 = R$color.brand_new_gradient_start;
        this.c = n9 = androidx.core.content.b.getColor((Context)object, n10);
        object = this.getContext();
        n10 = R$color.brand_new_gradient_center;
        this.d = n9 = androidx.core.content.b.getColor((Context)object, n10);
        object = this.getContext();
        n10 = R$color.brand_new_gradient_end;
        this.e = n9 = androidx.core.content.b.getColor((Context)object, n10);
    }

    public static /* synthetic */ CharSequence a(String string2) {
        return UGCSecondTabTitleView.h(string2);
    }

    public static /* synthetic */ CharSequence b(UGCSecondTabTitleView uGCSecondTabTitleView, String string2) {
        return UGCSecondTabTitleView.f(uGCSecondTabTitleView, string2);
    }

    public static /* synthetic */ CharSequence c(UGCSecondTabTitleView uGCSecondTabTitleView, String string2) {
        return UGCSecondTabTitleView.g(uGCSecondTabTitleView, string2);
    }

    public static /* synthetic */ CharSequence d(String string2) {
        return UGCSecondTabTitleView.e(string2);
    }

    private static final CharSequence e(String string2) {
        return string2;
    }

    private static final CharSequence f(UGCSecondTabTitleView object, String string2) {
        object = ((View)object).getContext();
        int n8 = R$string.downloading_Local_files;
        object = ((Context)object).getString(n8);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    private static final CharSequence g(UGCSecondTabTitleView object, String string2) {
        object = ((View)object).getContext();
        int n8 = R$string.download_transfer_tab_received;
        object = ((Context)object).getString(n8);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    private static final CharSequence h(String string2) {
        return string2;
    }

    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.a.b.getPaint().getFontMetrics();
        Intrinsics.g(fontMetrics, "getFontMetrics(...)");
        float f9 = fontMetrics.bottom;
        float f10 = fontMetrics.top;
        f9 -= f10;
        int n8 = this.getHeight();
        int n9 = 2;
        f10 = n8 / n9;
        float f11 = n9;
        return (int)(f10 + (f9 /= f11));
    }

    public int getContentLeft() {
        Rect rect = new Rect();
        Object object = ((Object)this.a.b.getText()).toString();
        int n8 = 0;
        String[] stringArray = null;
        String string2 = "\n";
        int n9 = 2;
        int n10 = StringsKt.c0((CharSequence)object, string2, false, n9, null);
        if (n10 != 0) {
            object = ((Object)this.a.b.getText()).toString();
            string2 = "\\n";
            stringArray = new Regex(string2);
            n8 = (object = stringArray.split((CharSequence)object, 0)).isEmpty() ? 1 : 0;
            if (n8 == 0) {
                int n11;
                n8 = object.size();
                stringArray = object.listIterator(n8);
                while ((n11 = stringArray.hasPrevious()) != 0) {
                    string2 = (String)stringArray.previous();
                    n11 = string2.length();
                    if (n11 == 0) continue;
                    object = (Iterable)object;
                    n8 = stringArray.nextIndex() + 1;
                    object = CollectionsKt.K0((Iterable)object, n8);
                    break;
                }
            } else {
                object = CollectionsKt.l();
            }
            object = (Collection)object;
            stringArray = new String[]{};
            object = object.toArray(stringArray);
            n8 = ((String[])object).length;
            string2 = "";
            for (int i8 = 0; i8 < n8; ++i8) {
                int n12;
                String string3 = object[i8];
                int n13 = string3.length();
                if (n13 <= (n12 = string2.length())) continue;
                string2 = string3;
            }
        } else {
            object = this.a.b.getText();
            string2 = object.toString();
        }
        object = this.a.b.getPaint();
        n8 = string2.length();
        object.getTextBounds(string2, 0, n8, rect);
        int n14 = rect.width();
        n10 = this.getLeft();
        n8 = this.getWidth() / n9;
        return (n10 += n8) - (n14 /= n9);
    }

    public int getContentRight() {
        Rect rect = new Rect();
        Object object = ((Object)this.a.b.getText()).toString();
        int n8 = 0;
        String[] stringArray = null;
        String string2 = "\n";
        int n9 = 2;
        int n10 = StringsKt.c0((CharSequence)object, string2, false, n9, null);
        if (n10 != 0) {
            object = ((Object)this.a.b.getText()).toString();
            string2 = "\\n";
            stringArray = new Regex(string2);
            n8 = (object = stringArray.split((CharSequence)object, 0)).isEmpty() ? 1 : 0;
            if (n8 == 0) {
                int n11;
                n8 = object.size();
                stringArray = object.listIterator(n8);
                while ((n11 = stringArray.hasPrevious()) != 0) {
                    string2 = (String)stringArray.previous();
                    n11 = string2.length();
                    if (n11 == 0) continue;
                    object = (Iterable)object;
                    n8 = stringArray.nextIndex() + 1;
                    object = CollectionsKt.K0((Iterable)object, n8);
                    break;
                }
            } else {
                object = CollectionsKt.l();
            }
            object = (Collection)object;
            stringArray = new String[]{};
            object = object.toArray(stringArray);
            n8 = ((String[])object).length;
            string2 = "";
            for (int i8 = 0; i8 < n8; ++i8) {
                int n12;
                String string3 = object[i8];
                int n13 = string3.length();
                if (n13 <= (n12 = string2.length())) continue;
                string2 = string3;
            }
        } else {
            object = this.a.b.getText();
            string2 = object.toString();
        }
        object = this.a.b.getPaint();
        n8 = string2.length();
        object.getTextBounds(string2, 0, n8, rect);
        int n14 = rect.width();
        n10 = this.getLeft();
        n8 = this.getWidth() / n9;
        return (n10 += n8) + (n14 /= n9);
    }

    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.a.b.getPaint().getFontMetrics();
        Intrinsics.g(fontMetrics, "getFontMetrics(...)");
        float f9 = fontMetrics.bottom;
        float f10 = fontMetrics.top;
        f9 -= f10;
        int n8 = this.getHeight();
        int n9 = 2;
        f10 = n8 / n9;
        float f11 = n9;
        return (int)(f10 - (f9 /= f11));
    }

    public void onDeselected(int n8, int n9) {
        GradientTextView gradientTextView = this.a.b;
        n9 = this.b;
        gradientTextView.setGradientColors(n9, n9, n9);
        n9 = R$color.transparent;
        gradientTextView.setBackgroundResource(n9);
        Object object = gradientTextView.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.d((Context)object);
        gradientTextView.setTypeface((Typeface)object);
    }

    public void onEnter(int n8, int n9, float f9, boolean bl) {
    }

    public void onLeave(int n8, int n9, float f9, boolean bl) {
    }

    public void onSelected(int n8, int n9) {
        GradientTextView gradientTextView = this.a.b;
        n9 = this.c;
        int n10 = this.d;
        int n11 = this.e;
        gradientTextView.setGradientColors(n9, n10, n11);
        n9 = R$drawable.bg_shape_download_tab_second_selected;
        gradientTextView.setBackgroundResource(n9);
        Object object = gradientTextView.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.a((Context)object);
        gradientTextView.setTypeface((Typeface)object);
    }

    public final void setDotVisibility(boolean n8) {
        BLView bLView = this.a.c;
        String string2 = "vDot";
        Intrinsics.g(bLView, string2);
        n8 = n8 != 0 ? 0 : 8;
        bLView.setVisibility(n8);
    }

    public final void setTitle(String string2) {
        Intrinsics.h(string2, "title");
        GradientTextView gradientTextView = this.a.b;
        v0 v02 = new v0(string2);
        gradientTextView.setTextAction(v02);
    }

    public final void setTitle(String object, int n8, int n9) {
        Object object2;
        CharSequence charSequence = "title";
        Intrinsics.h(object, (String)charSequence);
        if (n8 > 0) {
            charSequence = new StringBuilder();
            String string2 = " ";
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append(n8);
            object2 = ((StringBuilder)charSequence).toString();
        } else {
            object2 = "";
        }
        int n10 = 1;
        if (n9 != n10) {
            n10 = 2;
            if (n9 != n10) {
                object2 = this.a.b;
                y0 y02 = new y0((String)object);
                ((TnTextView)object2).setTextAction(y02);
            } else {
                object = this.a.b;
                x0 x02 = new x0(this, (String)object2);
                ((TnTextView)object).setTextAction(x02);
            }
        } else {
            object = this.a.b;
            w0 w02 = new w0(this, (String)object2);
            ((TnTextView)object).setTextAction(w02);
        }
    }
}

