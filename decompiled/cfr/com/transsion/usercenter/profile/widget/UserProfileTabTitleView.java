/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.blankj.utilcode.util.a0;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.noober.background.view.BLTextView;
import com.tn.lib.widget.R$color;
import j00.b;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import tj.a;
import tj.a$a;
import tj.c;

public final class UserProfileTabTitleView
extends BLTextView
implements b,
a {
    private final int a;
    private final c b;

    public UserProfileTabTitleView(Context object) {
        int n8;
        Intrinsics.h(object, "context");
        super((Context)object);
        int n9 = R$color.white_100;
        this.a = n8 = androidx.core.content.b.getColor((Context)object, n9);
        float f9 = 12.0f;
        this.setTextSize(f9);
        this.setGravity(17);
        n8 = a0.a(f9);
        n9 = a0.a(6.0f);
        ((View)this).setPadding(n8, n9, n8, n9);
        this.b = object = new c(this);
    }

    public void changeLocal() {
        this.b.changeLocal();
    }

    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = this.getPaint().getFontMetrics();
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
        Object object = ((Object)this.getText()).toString();
        int n8 = 0;
        String[] stringArray = null;
        String string2 = "\n";
        int n9 = 2;
        int n10 = StringsKt.c0((CharSequence)object, string2, false, n9, null);
        if (n10 != 0) {
            object = ((Object)this.getText()).toString();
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
            object = this.getText();
            string2 = object.toString();
        }
        object = this.getPaint();
        n8 = string2.length();
        object.getTextBounds(string2, 0, n8, rect);
        int n14 = rect.width();
        n10 = this.getLeft();
        n8 = this.getWidth() / n9;
        return (n10 += n8) - (n14 /= n9);
    }

    public int getContentRight() {
        Rect rect = new Rect();
        Object object = ((Object)this.getText()).toString();
        int n8 = 0;
        String[] stringArray = null;
        String string2 = "\n";
        int n9 = 2;
        int n10 = StringsKt.c0((CharSequence)object, string2, false, n9, null);
        if (n10 != 0) {
            object = ((Object)this.getText()).toString();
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
            object = this.getText();
            string2 = object.toString();
        }
        object = this.getPaint();
        n8 = string2.length();
        object.getTextBounds(string2, 0, n8, rect);
        int n14 = rect.width();
        n10 = this.getLeft();
        n8 = this.getWidth() / n9;
        return (n10 += n8) + (n14 /= n9);
    }

    public int getContentTop() {
        Paint.FontMetrics fontMetrics = this.getPaint().getFontMetrics();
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
        this.getPaint().setFakeBoldText(false);
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.d((Context)object);
        this.setTypeface((Typeface)object);
        object = new DrawableCreator$Builder();
        float f9 = a0.a(8.0f);
        object = ((DrawableCreator$Builder)object).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n10 = R$color.transparent;
        n9 = resources.getColor(n10);
        object = ((DrawableCreator$Builder)object).setSolidColor(n9).build();
        this.setBackground((Drawable)object);
        object = this.getContext();
        n9 = R$color.white_80;
        n8 = androidx.core.content.b.getColor((Context)object, n9);
        this.setTextColor(n8);
    }

    public void onEnter(int n8, int n9, float f9, boolean bl) {
    }

    public void onLeave(int n8, int n9, float f9, boolean bl) {
    }

    public void onSelected(int n8, int n9) {
        this.getPaint().setFakeBoldText(true);
        Object object = this.getContext();
        Intrinsics.g(object, "getContext(...)");
        object = jg.a.a((Context)object);
        this.setTypeface((Typeface)object);
        object = new DrawableCreator$Builder();
        float f9 = a0.a(100.0f);
        object = ((DrawableCreator$Builder)object).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n10 = R$color.white_10;
        n9 = resources.getColor(n10);
        object = ((DrawableCreator$Builder)object).setSolidColor(n9).build();
        this.setBackground((Drawable)object);
        n8 = this.a;
        this.setTextColor(n8);
    }

    public void setHintById(int n8) {
        this.b.b(n8);
    }

    public void setHintWithString(CharSequence charSequence) {
        this.b.c(charSequence);
    }

    public void setLocalChangeListener(Function0 function0) {
        a$a.a(this, function0);
    }

    public void setTextAction(Function0 function0) {
        this.b.e(function0);
    }

    public void setTextById(int n8) {
        this.b.f(n8);
    }

    public void setTextWithString(CharSequence charSequence) {
        this.b.g(charSequence);
    }
}

