/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.play.detail.widget;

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
import com.transsion.play.detail.R$layout;
import j00.b;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import un.a;

public final class PlayDetailResTabTitleView
extends FrameLayout
implements b {
    private final a a;
    private final int b;
    private final int c;

    public PlayDetailResTabTitleView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public PlayDetailResTabTitleView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public PlayDetailResTabTitleView(Context object, AttributeSet attributeSet, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = this.getContext();
        int n10 = R$layout.view_play_detail_tab;
        View.inflate((Context)object, n10, this);
        object = un.a.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        ((a)object).b.setTextSize(16.0f);
        object = this.getContext();
        n10 = R$color.white_80;
        this.b = n9 = androidx.core.content.b.getColor((Context)object, n10);
        object = this.getContext();
        n10 = R$color.white;
        this.c = n9 = androidx.core.content.b.getColor((Context)object, n10);
    }

    public static /* synthetic */ CharSequence a(String string2) {
        return PlayDetailResTabTitleView.b(string2);
    }

    private static final CharSequence b(String string2) {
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
        TnTextView tnTextView = this.a.b;
        n9 = this.b;
        tnTextView.setTextColor(n9);
        this.a.b.setTextSize(14.0f);
        tnTextView = this.a.b;
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.d((Context)object);
        tnTextView.setTypeface((Typeface)object);
    }

    public void onEnter(int n8, int n9, float f9, boolean bl) {
    }

    public void onLeave(int n8, int n9, float f9, boolean bl) {
    }

    public void onSelected(int n8, int n9) {
        TnTextView tnTextView = this.a.b;
        n9 = this.c;
        tnTextView.setTextColor(n9);
        this.a.b.setTextSize(16.0f);
        tnTextView = this.a.b;
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.a((Context)object);
        tnTextView.setTypeface((Typeface)object);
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
        TnTextView tnTextView = this.a.b;
        zn.a a9 = new zn.a(string2);
        tnTextView.setTextAction(a9);
    }
}

