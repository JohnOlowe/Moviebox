/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import bq.e0;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.tencent.mmkv.MMKV;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.TnTextView;
import com.transsion.moviedetailapi.bean.RoomTabBadge;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.room.R$layout;
import com.transsion.room.view.RoomHomeTabTitleView$a;
import com.transsion.room.view.b;
import dk.a;
import java.util.Collection;
import jg.c;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public final class RoomHomeTabTitleView
extends FrameLayout
implements j00.b {
    public static final RoomHomeTabTitleView$a Companion;
    public static final String KEY_TAB_BADGE = "key_tab_badge_";
    private final e0 a;
    private final int b;
    private final int c;
    private RoomTabItem d;

    static {
        RoomHomeTabTitleView$a roomHomeTabTitleView$a;
        Companion = roomHomeTabTitleView$a = new RoomHomeTabTitleView$a(null);
    }

    public RoomHomeTabTitleView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public RoomHomeTabTitleView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public RoomHomeTabTitleView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object = this.getContext();
        int n9 = R$layout.room_view_top_tab_item_view;
        View.inflate((Context)object, n9, this);
        object = e0.a(this);
        Intrinsics.g(object, "bind(...)");
        this.a = object;
        object2 = this.getContext();
        n8 = R$color.white_80;
        this.b = n9 = androidx.core.content.b.getColor((Context)object2, n8);
        object2 = this.getContext();
        n8 = R$color.text_01;
        this.c = n9 = androidx.core.content.b.getColor((Context)object2, n8);
        ((e0)object).c.setTextSize(18.0f);
        this.setPadding(0, 0, 0, 0);
        object = ((e0)object).c;
        object2 = this.getContext();
        Intrinsics.g(object2, "getContext(...)");
        object2 = jg.a.a((Context)object2);
        ((TextView)object).setTypeface((Typeface)object2);
    }

    public static /* synthetic */ CharSequence a(String string2) {
        return RoomHomeTabTitleView.c(string2);
    }

    private final void b() {
        View view = this.a.b;
        Intrinsics.g(view, "tvBadge");
        jg.c.g(view);
        view = this.a.d;
        Intrinsics.g(view, "vBadge");
        jg.c.g(view);
    }

    private static final CharSequence c(String string2) {
        return string2;
    }

    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.a.c.getPaint().getFontMetrics();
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
        Object object = ((Object)this.a.c.getText()).toString();
        int n8 = 0;
        String[] stringArray = null;
        String string2 = "\n";
        int n9 = 2;
        int n10 = StringsKt.c0((CharSequence)object, string2, false, n9, null);
        if (n10 != 0) {
            object = ((Object)this.a.c.getText()).toString();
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
                String string3 = object[i8];
                Intrinsics.e(string3);
                int n12 = string3.length();
                int n13 = string2.length();
                if (n12 <= n13) continue;
                string2 = string3;
            }
        } else {
            object = this.a.c.getText();
            string2 = object.toString();
        }
        object = this.a.c.getPaint();
        n8 = string2.length();
        object.getTextBounds(string2, 0, n8, rect);
        int n14 = rect.width();
        n10 = this.getLeft();
        n8 = this.getWidth() / n9;
        return (n10 += n8) - (n14 /= n9);
    }

    public int getContentRight() {
        Rect rect = new Rect();
        Object object = ((Object)this.a.c.getText()).toString();
        int n8 = 0;
        String[] stringArray = null;
        String string2 = "\n";
        int n9 = 2;
        int n10 = StringsKt.c0((CharSequence)object, string2, false, n9, null);
        if (n10 != 0) {
            object = ((Object)this.a.c.getText()).toString();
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
                String string3 = object[i8];
                Intrinsics.e(string3);
                int n12 = string3.length();
                int n13 = string2.length();
                if (n12 <= n13) continue;
                string2 = string3;
            }
        } else {
            object = this.a.c.getText();
            string2 = object.toString();
        }
        object = this.a.c.getPaint();
        n8 = string2.length();
        object.getTextBounds(string2, 0, n8, rect);
        int n14 = rect.width();
        n10 = this.getLeft();
        n8 = this.getWidth() / n9;
        return (n10 += n8) + (n14 /= n9);
    }

    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.a.c.getPaint().getFontMetrics();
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
        TnTextView tnTextView = this.a.c;
        n9 = this.b;
        tnTextView.setTextColor(n9);
        this.a.c.setTextSize(16.0f);
        tnTextView = this.a.c;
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
        Object object = this.a.c;
        n9 = this.c;
        ((TextView)object).setTextColor(n9);
        object = this.a.c;
        n9 = 1099956224;
        float f9 = 18.0f;
        ((TextView)object).setTextSize(f9);
        object = this.a.c;
        Object object2 = this.getContext();
        String string2 = "getContext(...)";
        Intrinsics.g(object2, string2);
        object2 = jg.a.a((Context)object2);
        ((TextView)object).setTypeface((Typeface)object2);
        this.b();
        object = this.d;
        if (object != null) {
            object2 = com.transsion.baselib.report.launch.b.a.b();
            string2 = ((RoomTabItem)object).getTabId();
            n8 = ((RoomTabItem)object).getBadgeJsonStr().hashCode();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "key_tab_badge__";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            string2 = "_";
            stringBuilder.append(string2);
            stringBuilder.append(n8);
            object = stringBuilder.toString();
            boolean bl = true;
            ((MMKV)object2).putBoolean((String)object, bl);
        }
    }

    public final void setBadge(RoomTabItem object) {
        if (object == null) {
            return;
        }
        Object object2 = ((RoomTabItem)object).getBadge();
        if (object2 != null) {
            int n8;
            MMKV mMKV = com.transsion.baselib.report.launch.b.a.b();
            String string2 = ((RoomTabItem)object).getTabId();
            int n9 = ((RoomTabItem)object).getBadgeJsonStr().hashCode();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "key_tab_badge__";
            stringBuilder.append(string3);
            stringBuilder.append(string2);
            stringBuilder.append("_");
            stringBuilder.append(n9);
            string2 = stringBuilder.toString();
            n9 = 0;
            float f9 = 0.0f;
            int n10 = mMKV.getBoolean(string2, false);
            if (n10 != 0) {
                return;
            }
            this.d = object;
            object = ((RoomTabBadge)object2).getText();
            n10 = 1;
            float f10 = Float.MIN_VALUE;
            int n11 = 0;
            float f11 = 0.0f;
            string2 = null;
            int n12 = 2;
            string3 = "#";
            String string4 = "vBadge";
            String string5 = "tvBadge";
            int n13 = 3;
            if (object != null && (n8 = object.length()) != 0) {
                object = this.a.b;
                Intrinsics.g(object, string5);
                jg.c.k((View)object);
                object = this.a.d;
                Intrinsics.g(object, string4);
                jg.c.g((View)object);
                object = this.a.b;
                string4 = ((RoomTabBadge)object2).getText();
                ((TextView)object).setText(string4);
                object = this.a.b;
                string4 = ((RoomTabBadge)object2).getText();
                ((TextView)object).setText(string4);
                object = ((RoomTabBadge)object2).getBgHue();
                if (object != null && (n8 = object.length()) != 0 && (object = ((RoomTabBadge)object2).getBgHue()) != null && (n8 = (int)(StringsKt.W((String)object, string3, false, n12, null) ? 1 : 0)) == n10) {
                    object = new DrawableCreator$Builder();
                    n10 = dk.a.b(n13);
                    f10 = n10;
                    n11 = dk.a.b(n13);
                    f11 = n11;
                    n9 = dk.a.b(n13);
                    f9 = n9;
                    n12 = 0;
                    stringBuilder = null;
                    object = ((DrawableCreator$Builder)object).setCornersRadius(0.0f, f10, f11, f9);
                    int n14 = Color.parseColor(((RoomTabBadge)object2).getBgHue());
                    object = ((DrawableCreator$Builder)object).setSolidColor(n14).build();
                    object2 = this.a.b;
                    ((View)object2).setBackground((Drawable)object);
                }
            } else {
                object = this.a.b;
                Intrinsics.g(object, string5);
                jg.c.g((View)object);
                object = this.a.d;
                Intrinsics.g(object, string4);
                jg.c.k((View)object);
                object = ((RoomTabBadge)object2).getBgHue();
                if (object != null && (n8 = object.length()) != 0 && (object = ((RoomTabBadge)object2).getBgHue()) != null && (n8 = (int)(StringsKt.W((String)object, string3, false, n12, null) ? 1 : 0)) == n10) {
                    object = new DrawableCreator$Builder();
                    n10 = dk.a.b(n13);
                    f10 = n10;
                    object = ((DrawableCreator$Builder)object).setCornersRadius(f10);
                    int n15 = Color.parseColor(((RoomTabBadge)object2).getBgHue());
                    object = ((DrawableCreator$Builder)object).setSolidColor(n15).build();
                    object2 = this.a.d;
                    ((View)object2).setBackground((Drawable)object);
                }
            }
        } else {
            this.b();
        }
    }

    public final void setTitle(String string2) {
        Intrinsics.h(string2, "title");
        TnTextView tnTextView = this.a.c;
        b b9 = new b(string2);
        tnTextView.setTextAction(b9);
    }
}

