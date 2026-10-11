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
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.widget.a0;
import com.transsnet.downloader.widget.b0;
import com.transsnet.downloader.widget.c0;
import com.transsnet.downloader.widget.z;
import j00.b;
import java.util.Collection;
import jg.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import py.h1;

public final class FileManagerTabTitleView
extends FrameLayout
implements b {
    private final h1 a;
    private final int b;
    private final int c;

    public FileManagerTabTitleView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public FileManagerTabTitleView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public FileManagerTabTitleView(Context object, AttributeSet attributeSet, int n8) {
        int n9;
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = this.getContext();
        int n10 = R$layout.view_download_top_tab;
        View.inflate((Context)object, n10, this);
        object = h1.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        object = this.getContext();
        n10 = R$color.white_80;
        this.b = n9 = androidx.core.content.b.getColor((Context)object, n10);
        object = this.getContext();
        n10 = R$color.new_text_05;
        this.c = n9 = androidx.core.content.b.getColor((Context)object, n10);
    }

    public static /* synthetic */ CharSequence a(String string2) {
        return FileManagerTabTitleView.h(string2);
    }

    public static /* synthetic */ CharSequence b(FileManagerTabTitleView fileManagerTabTitleView, String string2) {
        return FileManagerTabTitleView.f(fileManagerTabTitleView, string2);
    }

    public static /* synthetic */ CharSequence c(FileManagerTabTitleView fileManagerTabTitleView, String string2) {
        return FileManagerTabTitleView.g(fileManagerTabTitleView, string2);
    }

    public static /* synthetic */ CharSequence d(String string2) {
        return FileManagerTabTitleView.e(string2);
    }

    private static final CharSequence e(String string2) {
        return string2;
    }

    private static final CharSequence f(FileManagerTabTitleView object, String string2) {
        object = ((View)object).getContext();
        int n8 = R$string.downloading_Local_files;
        object = ((Context)object).getString(n8);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    private static final CharSequence g(FileManagerTabTitleView object, String string2) {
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
        TnTextView tnTextView = this.a.b;
        n9 = this.b;
        tnTextView.setTextColor(n9);
        tnTextView = this.a.b;
        n9 = R$drawable.bg_shape_download_tab_unselected;
        tnTextView.setBackgroundResource(n9);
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
        tnTextView = this.a.b;
        n9 = R$drawable.bg_shape_download_tab_selected;
        tnTextView.setBackgroundResource(n9);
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
        z z8 = new z(string2);
        tnTextView.setTextAction(z8);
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
                c0 c02 = new c0((String)object);
                ((TnTextView)object2).setTextAction(c02);
            } else {
                object = this.a.b;
                b0 b02 = new b0(this, (String)object2);
                ((TnTextView)object).setTextAction(b02);
            }
        } else {
            object = this.a.b;
            a0 a02 = new a0(this, (String)object2);
            ((TnTextView)object).setTextAction(a02);
        }
    }
}

