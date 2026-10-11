/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.noober.background.view.BLTextView;
import com.transsnet.downloader.R$color;
import com.transsnet.downloader.R$drawable;
import com.transsnet.downloader.R$mipmap;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadShortTvEpItemView
extends ConstraintLayout {
    private final BLTextView a;
    private final ImageView b;
    private final ImageView c;

    public DownloadShortTvEpItemView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        Object object2 = this.getContext();
        this.a = object = new BLTextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Context context = this.getContext();
        this.c = object3 = new ImageView(context);
        int n8 = a0.a(4.0f);
        int n9 = a0.a(6.0f);
        Object object4 = new DrawableCreator$Builder();
        float f9 = n8;
        object4 = ((DrawableCreator$Builder)object4).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n10 = com.tn.lib.widget.R$color.white_10;
        int n11 = resources.getColor(n10);
        object4 = ((DrawableCreator$Builder)object4).setSolidColor(n11).build();
        ((View)object).setBackground((Drawable)object4);
        object4 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object4).I = "h,1:1";
        ((ConstraintLayout$b)object4).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object4);
        ((TextView)object).setTextSize(16.0f);
        object4 = this.getContext();
        n11 = R$color.selector_download_short_tv_ep_text;
        object4 = androidx.core.content.b.getColorStateList((Context)object4, n11);
        ((TextView)object).setTextColor((ColorStateList)object4);
        object4 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object4);
        ((TextView)object).setGravity(17);
        int n12 = R$mipmap.ic_short_tv_lock;
        ((ImageView)object2).setImageResource(n12);
        int n13 = -2;
        object = new ConstraintLayout$b(n13, n13);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        object = this.getContext();
        int n14 = R$drawable.selector_download_group_check;
        object = androidx.core.content.b.getDrawable((Context)object, n14);
        ((ImageView)object3).setImageDrawable((Drawable)object);
        n14 = n9 * 2;
        object = new ConstraintLayout$b(n14, n14);
        ((ConstraintLayout$b)object).v = 0;
        ((ConstraintLayout$b)object).l = 0;
        ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n9);
        ((ViewGroup.MarginLayoutParams)object).bottomMargin = n9;
        this.addView((View)object3, (ViewGroup.LayoutParams)object);
        n12 = n8 * 2;
        this.setPadding(n8, 0, n8, n12);
    }

    public DownloadShortTvEpItemView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object2 = this.getContext();
        this.a = object = new BLTextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Context context = this.getContext();
        this.c = object3 = new ImageView(context);
        int n8 = a0.a(4.0f);
        int n9 = a0.a(6.0f);
        Object object4 = new DrawableCreator$Builder();
        float f9 = n8;
        object4 = ((DrawableCreator$Builder)object4).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n10 = com.tn.lib.widget.R$color.white_10;
        int n11 = resources.getColor(n10);
        object4 = ((DrawableCreator$Builder)object4).setSolidColor(n11).build();
        ((View)object).setBackground((Drawable)object4);
        object4 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object4).I = "h,1:1";
        ((ConstraintLayout$b)object4).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object4);
        ((TextView)object).setTextSize(16.0f);
        object4 = this.getContext();
        n11 = R$color.selector_download_short_tv_ep_text;
        object4 = androidx.core.content.b.getColorStateList((Context)object4, n11);
        ((TextView)object).setTextColor((ColorStateList)object4);
        object4 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object4);
        ((TextView)object).setGravity(17);
        int n12 = R$mipmap.ic_short_tv_lock;
        ((ImageView)object2).setImageResource(n12);
        int n13 = -2;
        object = new ConstraintLayout$b(n13, n13);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        object = this.getContext();
        int n14 = R$drawable.selector_download_group_check;
        object = androidx.core.content.b.getDrawable((Context)object, n14);
        ((ImageView)object3).setImageDrawable((Drawable)object);
        n14 = n9 * 2;
        object = new ConstraintLayout$b(n14, n14);
        ((ConstraintLayout$b)object).v = 0;
        ((ConstraintLayout$b)object).l = 0;
        ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n9);
        ((ViewGroup.MarginLayoutParams)object).bottomMargin = n9;
        this.addView((View)object3, (ViewGroup.LayoutParams)object);
        n12 = n8 * 2;
        this.setPadding(n8, 0, n8, n12);
    }

    public DownloadShortTvEpItemView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = this.getContext();
        this.a = object = new BLTextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Context context = this.getContext();
        this.c = object3 = new ImageView(context);
        int n9 = a0.a(4.0f);
        int n10 = a0.a(6.0f);
        Object object4 = new DrawableCreator$Builder();
        float f9 = n9;
        object4 = ((DrawableCreator$Builder)object4).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n11 = com.tn.lib.widget.R$color.white_10;
        int n12 = resources.getColor(n11);
        object4 = ((DrawableCreator$Builder)object4).setSolidColor(n12).build();
        ((View)object).setBackground((Drawable)object4);
        object4 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object4).I = "h,1:1";
        ((ConstraintLayout$b)object4).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object4);
        ((TextView)object).setTextSize(16.0f);
        object4 = this.getContext();
        n12 = R$color.selector_download_short_tv_ep_text;
        object4 = androidx.core.content.b.getColorStateList((Context)object4, n12);
        ((TextView)object).setTextColor((ColorStateList)object4);
        object4 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object4);
        ((TextView)object).setGravity(17);
        int n13 = R$mipmap.ic_short_tv_lock;
        ((ImageView)object2).setImageResource(n13);
        int n14 = -2;
        object = new ConstraintLayout$b(n14, n14);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        object = this.getContext();
        int n15 = R$drawable.selector_download_group_check;
        object = androidx.core.content.b.getDrawable((Context)object, n15);
        ((ImageView)object3).setImageDrawable((Drawable)object);
        n15 = n10 * 2;
        object = new ConstraintLayout$b(n15, n15);
        ((ConstraintLayout$b)object).v = 0;
        ((ConstraintLayout$b)object).l = 0;
        ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n10);
        ((ViewGroup.MarginLayoutParams)object).bottomMargin = n10;
        this.addView((View)object3, (ViewGroup.LayoutParams)object);
        n13 = n9 * 2;
        this.setPadding(n9, 0, n9, n13);
    }

    public DownloadShortTvEpItemView(Context object, AttributeSet object2, int n8, int n9) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8, n9);
        object2 = this.getContext();
        this.a = object = new BLTextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Context context = this.getContext();
        this.c = object3 = new ImageView(context);
        n9 = a0.a(4.0f);
        int n10 = a0.a(6.0f);
        Object object4 = new DrawableCreator$Builder();
        float f9 = n9;
        object4 = ((DrawableCreator$Builder)object4).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n11 = com.tn.lib.widget.R$color.white_10;
        int n12 = resources.getColor(n11);
        object4 = ((DrawableCreator$Builder)object4).setSolidColor(n12).build();
        ((View)object).setBackground((Drawable)object4);
        object4 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object4).I = "h,1:1";
        ((ConstraintLayout$b)object4).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object4);
        ((TextView)object).setTextSize(16.0f);
        object4 = this.getContext();
        n12 = R$color.selector_download_short_tv_ep_text;
        object4 = androidx.core.content.b.getColorStateList((Context)object4, n12);
        ((TextView)object).setTextColor((ColorStateList)object4);
        object4 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object4);
        ((TextView)object).setGravity(17);
        int n13 = R$mipmap.ic_short_tv_lock;
        ((ImageView)object2).setImageResource(n13);
        int n14 = -2;
        object = new ConstraintLayout$b(n14, n14);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        object = this.getContext();
        int n15 = R$drawable.selector_download_group_check;
        object = androidx.core.content.b.getDrawable((Context)object, n15);
        ((ImageView)object3).setImageDrawable((Drawable)object);
        n15 = n10 * 2;
        object = new ConstraintLayout$b(n15, n15);
        ((ConstraintLayout$b)object).v = 0;
        ((ConstraintLayout$b)object).l = 0;
        ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n10);
        ((ViewGroup.MarginLayoutParams)object).bottomMargin = n10;
        this.addView((View)object3, (ViewGroup.LayoutParams)object);
        n13 = n9 * 2;
        this.setPadding(n9, 0, n9, n13);
    }

    public final void setSelect(boolean bl) {
        this.c.setSelected(bl);
    }

    public final void showDownloadImg(boolean n8) {
        ImageView imageView;
        if (n8 != 0) {
            jg.c.g(this.c);
            imageView = this.b;
            int n9 = R$mipmap.ic_short_tv_download_sub;
            imageView.setImageResource(n9);
        }
        imageView = this.b;
        n8 = n8 != 0 ? 0 : 8;
        ((View)imageView).setVisibility(n8);
    }

    public final void showIndex(int n8) {
        BLTextView bLTextView = this.a;
        String string2 = String.valueOf(n8);
        bLTextView.setText(string2);
    }

    public final void showLockImg(boolean n8) {
        ImageView imageView;
        if (n8 != 0) {
            jg.c.g(this.c);
            imageView = this.b;
            int n9 = R$mipmap.ic_short_tv_lock;
            imageView.setImageResource(n9);
        } else {
            imageView = this.c;
            jg.c.k(imageView);
        }
        imageView = this.b;
        n8 = n8 != 0 ? 0 : 8;
        ((View)imageView).setVisibility(n8);
    }
}

