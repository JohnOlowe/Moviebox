/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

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
import com.blankj.utilcode.util.a0;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.noober.background.drawable.DrawableCreator$Builder;
import com.noober.background.view.BLTextView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$drawable;
import com.transsion.shorttv.R$mipmap;
import kotlin.jvm.internal.Intrinsics;
import yr.b;

public final class ShortTvDownloadEpItemView
extends ConstraintLayout {
    private final BLTextView a;
    private final ImageView b;
    private final ImageView c;
    private final ImageView d;
    private final ImageView e;

    public ShortTvDownloadEpItemView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        Object object2 = this.getContext();
        this.a = object = new BLTextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Object object4 = this.getContext();
        this.c = object3 = new ImageView((Context)object4);
        Object object5 = this.getContext();
        this.d = object4 = new ImageView((Context)object5);
        Context context = this.getContext();
        this.e = object5 = new ImageView(context);
        int n8 = a0.a(4.0f);
        int n9 = a0.a(6.0f);
        Object object6 = new DrawableCreator$Builder();
        float f9 = n8;
        object6 = ((DrawableCreator$Builder)object6).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n10 = R$color.short_tv_white_10;
        int n11 = resources.getColor(n10);
        object6 = ((DrawableCreator$Builder)object6).setSolidColor(n11).build();
        ((View)object).setBackground((Drawable)object6);
        object6 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object6).I = "h,1:1";
        ((ConstraintLayout$b)object6).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object6);
        ((TextView)object).setTextSize(16.0f);
        object6 = this.getContext();
        n11 = R$color.short_tv_selector_download_ep_text;
        object6 = androidx.core.content.b.getColorStateList((Context)object6, n11);
        ((TextView)object).setTextColor((ColorStateList)object6);
        object6 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object6);
        ((TextView)object).setGravity(17);
        int n12 = R$mipmap.short_tv_ic_lock_new;
        ((ImageView)object2).setImageResource(n12);
        int n13 = -2;
        object = new ConstraintLayout$b(n13, n13);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        n12 = R$mipmap.short_tv_ic_download_sub;
        ((ImageView)object3).setImageResource(n12);
        object = new ConstraintLayout$b(n13, n13);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object3, (ViewGroup.LayoutParams)object);
        object = this.getContext();
        int n14 = R$drawable.short_tv_selector_download_group_check;
        object = androidx.core.content.b.getDrawable((Context)object, n14);
        ((ImageView)object5).setImageDrawable((Drawable)object);
        n14 = n9 * 2;
        object = new ConstraintLayout$b(n14, n14);
        ((ConstraintLayout$b)object).v = 0;
        ((ConstraintLayout$b)object).l = 0;
        ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n9);
        ((ViewGroup.MarginLayoutParams)object).bottomMargin = n9;
        this.addView((View)object5, (ViewGroup.LayoutParams)object);
        n14 = n8 * 4;
        object = new ConstraintLayout$b(n14, n14);
        ((ConstraintLayout$b)object).l = 0;
        ((ConstraintLayout$b)object).t = 0;
        ((ViewGroup.MarginLayoutParams)object).setMargins(n8, n8, n8, n8);
        object2 = this.getContext();
        int n15 = R$color.short_tv_main;
        n14 = androidx.core.content.b.getColor((Context)object2, n15);
        ((ImageView)object4).setColorFilter(n14);
        this.addView((View)object4, (ViewGroup.LayoutParams)object);
        n12 = n8 * 2;
        this.setPadding(n8, 0, n8, n12);
    }

    public ShortTvDownloadEpItemView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object2 = this.getContext();
        this.a = object = new BLTextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Object object4 = this.getContext();
        this.c = object3 = new ImageView((Context)object4);
        Object object5 = this.getContext();
        this.d = object4 = new ImageView((Context)object5);
        Context context = this.getContext();
        this.e = object5 = new ImageView(context);
        int n8 = a0.a(4.0f);
        int n9 = a0.a(6.0f);
        Object object6 = new DrawableCreator$Builder();
        float f9 = n8;
        object6 = ((DrawableCreator$Builder)object6).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n10 = R$color.short_tv_white_10;
        int n11 = resources.getColor(n10);
        object6 = ((DrawableCreator$Builder)object6).setSolidColor(n11).build();
        ((View)object).setBackground((Drawable)object6);
        object6 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object6).I = "h,1:1";
        ((ConstraintLayout$b)object6).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object6);
        ((TextView)object).setTextSize(16.0f);
        object6 = this.getContext();
        n11 = R$color.short_tv_selector_download_ep_text;
        object6 = androidx.core.content.b.getColorStateList((Context)object6, n11);
        ((TextView)object).setTextColor((ColorStateList)object6);
        object6 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object6);
        ((TextView)object).setGravity(17);
        int n12 = R$mipmap.short_tv_ic_lock_new;
        ((ImageView)object2).setImageResource(n12);
        int n13 = -2;
        object = new ConstraintLayout$b(n13, n13);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        n12 = R$mipmap.short_tv_ic_download_sub;
        ((ImageView)object3).setImageResource(n12);
        object = new ConstraintLayout$b(n13, n13);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object3, (ViewGroup.LayoutParams)object);
        object = this.getContext();
        int n14 = R$drawable.short_tv_selector_download_group_check;
        object = androidx.core.content.b.getDrawable((Context)object, n14);
        ((ImageView)object5).setImageDrawable((Drawable)object);
        n14 = n9 * 2;
        object = new ConstraintLayout$b(n14, n14);
        ((ConstraintLayout$b)object).v = 0;
        ((ConstraintLayout$b)object).l = 0;
        ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n9);
        ((ViewGroup.MarginLayoutParams)object).bottomMargin = n9;
        this.addView((View)object5, (ViewGroup.LayoutParams)object);
        n14 = n8 * 4;
        object = new ConstraintLayout$b(n14, n14);
        ((ConstraintLayout$b)object).l = 0;
        ((ConstraintLayout$b)object).t = 0;
        ((ViewGroup.MarginLayoutParams)object).setMargins(n8, n8, n8, n8);
        object2 = this.getContext();
        int n15 = R$color.short_tv_main;
        n14 = androidx.core.content.b.getColor((Context)object2, n15);
        ((ImageView)object4).setColorFilter(n14);
        this.addView((View)object4, (ViewGroup.LayoutParams)object);
        n12 = n8 * 2;
        this.setPadding(n8, 0, n8, n12);
    }

    public ShortTvDownloadEpItemView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = this.getContext();
        this.a = object = new BLTextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Object object4 = this.getContext();
        this.c = object3 = new ImageView((Context)object4);
        Object object5 = this.getContext();
        this.d = object4 = new ImageView((Context)object5);
        Context context = this.getContext();
        this.e = object5 = new ImageView(context);
        int n9 = a0.a(4.0f);
        int n10 = a0.a(6.0f);
        Object object6 = new DrawableCreator$Builder();
        float f9 = n9;
        object6 = ((DrawableCreator$Builder)object6).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n11 = R$color.short_tv_white_10;
        int n12 = resources.getColor(n11);
        object6 = ((DrawableCreator$Builder)object6).setSolidColor(n12).build();
        ((View)object).setBackground((Drawable)object6);
        object6 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object6).I = "h,1:1";
        ((ConstraintLayout$b)object6).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object6);
        ((TextView)object).setTextSize(16.0f);
        object6 = this.getContext();
        n12 = R$color.short_tv_selector_download_ep_text;
        object6 = androidx.core.content.b.getColorStateList((Context)object6, n12);
        ((TextView)object).setTextColor((ColorStateList)object6);
        object6 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object6);
        ((TextView)object).setGravity(17);
        int n13 = R$mipmap.short_tv_ic_lock_new;
        ((ImageView)object2).setImageResource(n13);
        int n14 = -2;
        object = new ConstraintLayout$b(n14, n14);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        n13 = R$mipmap.short_tv_ic_download_sub;
        ((ImageView)object3).setImageResource(n13);
        object = new ConstraintLayout$b(n14, n14);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object3, (ViewGroup.LayoutParams)object);
        object = this.getContext();
        int n15 = R$drawable.short_tv_selector_download_group_check;
        object = androidx.core.content.b.getDrawable((Context)object, n15);
        ((ImageView)object5).setImageDrawable((Drawable)object);
        n15 = n10 * 2;
        object = new ConstraintLayout$b(n15, n15);
        ((ConstraintLayout$b)object).v = 0;
        ((ConstraintLayout$b)object).l = 0;
        ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n10);
        ((ViewGroup.MarginLayoutParams)object).bottomMargin = n10;
        this.addView((View)object5, (ViewGroup.LayoutParams)object);
        n15 = n9 * 4;
        object = new ConstraintLayout$b(n15, n15);
        ((ConstraintLayout$b)object).l = 0;
        ((ConstraintLayout$b)object).t = 0;
        ((ViewGroup.MarginLayoutParams)object).setMargins(n9, n9, n9, n9);
        object2 = this.getContext();
        n8 = R$color.short_tv_main;
        n15 = androidx.core.content.b.getColor((Context)object2, n8);
        ((ImageView)object4).setColorFilter(n15);
        this.addView((View)object4, (ViewGroup.LayoutParams)object);
        n13 = n9 * 2;
        this.setPadding(n9, 0, n9, n13);
    }

    public ShortTvDownloadEpItemView(Context object, AttributeSet object2, int n8, int n9) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8, n9);
        object2 = this.getContext();
        this.a = object = new BLTextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Object object4 = this.getContext();
        this.c = object3 = new ImageView((Context)object4);
        Object object5 = this.getContext();
        this.d = object4 = new ImageView((Context)object5);
        Context context = this.getContext();
        this.e = object5 = new ImageView(context);
        int n10 = a0.a(4.0f);
        int n11 = a0.a(6.0f);
        Object object6 = new DrawableCreator$Builder();
        float f9 = n10;
        object6 = ((DrawableCreator$Builder)object6).setCornersRadius(f9);
        Resources resources = this.getContext().getResources();
        int n12 = R$color.short_tv_white_10;
        int n13 = resources.getColor(n12);
        object6 = ((DrawableCreator$Builder)object6).setSolidColor(n13).build();
        ((View)object).setBackground((Drawable)object6);
        object6 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object6).I = "h,1:1";
        ((ConstraintLayout$b)object6).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object6);
        ((TextView)object).setTextSize(16.0f);
        object6 = this.getContext();
        n13 = R$color.short_tv_selector_download_ep_text;
        object6 = androidx.core.content.b.getColorStateList((Context)object6, n13);
        ((TextView)object).setTextColor((ColorStateList)object6);
        object6 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object6);
        ((TextView)object).setGravity(17);
        int n14 = R$mipmap.short_tv_ic_lock_new;
        ((ImageView)object2).setImageResource(n14);
        int n15 = -2;
        object = new ConstraintLayout$b(n15, n15);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        n14 = R$mipmap.short_tv_ic_download_sub;
        ((ImageView)object3).setImageResource(n14);
        object = new ConstraintLayout$b(n15, n15);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object3, (ViewGroup.LayoutParams)object);
        object = this.getContext();
        int n16 = R$drawable.short_tv_selector_download_group_check;
        object = androidx.core.content.b.getDrawable((Context)object, n16);
        ((ImageView)object5).setImageDrawable((Drawable)object);
        n16 = n11 * 2;
        object = new ConstraintLayout$b(n16, n16);
        ((ConstraintLayout$b)object).v = 0;
        ((ConstraintLayout$b)object).l = 0;
        ((ViewGroup.MarginLayoutParams)object).setMarginEnd(n11);
        ((ViewGroup.MarginLayoutParams)object).bottomMargin = n11;
        this.addView((View)object5, (ViewGroup.LayoutParams)object);
        n16 = n10 * 4;
        object = new ConstraintLayout$b(n16, n16);
        ((ConstraintLayout$b)object).l = 0;
        ((ConstraintLayout$b)object).t = 0;
        ((ViewGroup.MarginLayoutParams)object).setMargins(n10, n10, n10, n10);
        object2 = this.getContext();
        n8 = R$color.short_tv_main;
        n16 = androidx.core.content.b.getColor((Context)object2, n8);
        ((ImageView)object4).setColorFilter(n16);
        this.addView((View)object4, (ViewGroup.LayoutParams)object);
        n14 = n10 * 2;
        this.setPadding(n10, 0, n10, n14);
    }

    public final void setSelect(boolean bl) {
        this.e.setSelected(bl);
        ((View)this.e).setVisibility(0);
    }

    public final void showDownloadedImg(boolean bl) {
        ImageView imageView = this.c;
        int n8 = 8;
        int n9 = bl ? 0 : n8;
        ((View)imageView).setVisibility(n9);
        if (bl) {
            ImageView imageView2 = this.e;
            ((View)imageView2).setVisibility(n8);
        }
    }

    public final void showIndex(int n8) {
        BLTextView bLTextView = this.a;
        String string2 = String.valueOf(n8);
        bLTextView.setText(string2);
    }

    public final void showLockedImg(boolean n8) {
        ImageView imageView = this.b;
        n8 = n8 != 0 ? 0 : 8;
        ((View)imageView).setVisibility(n8);
    }

    public final void showPlayingImg(boolean bl) {
        Object object;
        int n8;
        Object object2;
        if (bl && (object2 = this.d.getTag()) == null) {
            this.d.setTag("playing");
            object2 = Glide.with(this.d);
            n8 = R$mipmap.short_tv_ic_playing;
            object = n8;
            object2 = ((RequestManager)object2).load((Integer)object);
            object = this.d;
            ((RequestBuilder)object2).into((ImageView)object);
        }
        object2 = this.d;
        if (bl) {
            n8 = 0;
            object = null;
        } else {
            n8 = 8;
        }
        ((View)object2).setVisibility(n8);
        ((View)this.a).setSelected(bl);
    }

    public final void useForDownloadList() {
        yr.b.b(this.d);
    }

    public final void useForEpList() {
        yr.b.b(this.e);
        yr.b.b(this.c);
    }
}

