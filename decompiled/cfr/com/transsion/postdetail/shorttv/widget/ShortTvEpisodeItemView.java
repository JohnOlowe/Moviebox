/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.core.content.b;
import com.blankj.utilcode.util.i;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.transsion.postdetail.R$color;
import com.transsion.postdetail.R$drawable;
import com.transsion.postdetail.R$mipmap;
import com.transsion.postdetail.R$string;
import jg.c;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvEpisodeItemView
extends ConstraintLayout {
    private final TextView a;
    private final ImageView b;
    private final ImageView c;

    public ShortTvEpisodeItemView(Context object) {
        Intrinsics.h(object, "context");
        super((Context)object);
        Object object2 = this.getContext();
        this.a = object = new TextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Object object4 = this.getContext();
        this.c = object3 = new ImageView((Context)object4);
        int n8 = R$drawable.post_detail_short_tv_episode_bg;
        ((View)object).setBackgroundResource(n8);
        object4 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object4).I = "h,1:1";
        ((ConstraintLayout$b)object4).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object4);
        float f9 = 16.0f;
        ((TextView)object).setTextSize(f9);
        Object object5 = this.getContext();
        int n9 = R$color.post_detail_short_tv_episode_tv_color;
        object5 = androidx.core.content.b.getColorStateList((Context)object5, n9);
        ((TextView)object).setTextColor((ColorStateList)object5);
        object5 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object5);
        ((TextView)object).setGravity(17);
        int n10 = R$drawable.post_detail_short_tv_lock;
        ((ImageView)object2).setImageResource(n10);
        int n11 = -2;
        object = new ConstraintLayout$b(n11, n11);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        n10 = i.e(f9);
        int n12 = i.e(4.0f);
        object4 = new ConstraintLayout$b(n10, n10);
        ((ConstraintLayout$b)object4).l = 0;
        ((ConstraintLayout$b)object4).t = 0;
        ((ViewGroup.MarginLayoutParams)object4).setMargins(n12, n12, n12, n12);
        object = this.getContext();
        n11 = com.tn.lib.widget.R$color.color_07B84E;
        n10 = androidx.core.content.b.getColor((Context)object, n11);
        ((ImageView)object3).setColorFilter(n10);
        this.addView((View)object3, (ViewGroup.LayoutParams)object4);
        n10 = n12 * 2;
        this.setPadding(n12, 0, n12, n10);
    }

    public ShortTvEpisodeItemView(Context object, AttributeSet object2) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object2 = this.getContext();
        this.a = object = new TextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Object object4 = this.getContext();
        this.c = object3 = new ImageView((Context)object4);
        int n8 = R$drawable.post_detail_short_tv_episode_bg;
        ((View)object).setBackgroundResource(n8);
        object4 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object4).I = "h,1:1";
        ((ConstraintLayout$b)object4).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object4);
        float f9 = 16.0f;
        ((TextView)object).setTextSize(f9);
        Object object5 = this.getContext();
        int n9 = R$color.post_detail_short_tv_episode_tv_color;
        object5 = androidx.core.content.b.getColorStateList((Context)object5, n9);
        ((TextView)object).setTextColor((ColorStateList)object5);
        object5 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object5);
        ((TextView)object).setGravity(17);
        int n10 = R$drawable.post_detail_short_tv_lock;
        ((ImageView)object2).setImageResource(n10);
        int n11 = -2;
        object = new ConstraintLayout$b(n11, n11);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        n10 = i.e(f9);
        int n12 = i.e(4.0f);
        object4 = new ConstraintLayout$b(n10, n10);
        ((ConstraintLayout$b)object4).l = 0;
        ((ConstraintLayout$b)object4).t = 0;
        ((ViewGroup.MarginLayoutParams)object4).setMargins(n12, n12, n12, n12);
        object = this.getContext();
        n11 = com.tn.lib.widget.R$color.color_07B84E;
        n10 = androidx.core.content.b.getColor((Context)object, n11);
        ((ImageView)object3).setColorFilter(n10);
        this.addView((View)object3, (ViewGroup.LayoutParams)object4);
        n10 = n12 * 2;
        this.setPadding(n12, 0, n12, n10);
    }

    public ShortTvEpisodeItemView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object2 = this.getContext();
        this.a = object = new TextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Object object4 = this.getContext();
        this.c = object3 = new ImageView((Context)object4);
        int n9 = R$drawable.post_detail_short_tv_episode_bg;
        ((View)object).setBackgroundResource(n9);
        object4 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object4).I = "h,1:1";
        ((ConstraintLayout$b)object4).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object4);
        float f9 = 16.0f;
        ((TextView)object).setTextSize(f9);
        Object object5 = this.getContext();
        int n10 = R$color.post_detail_short_tv_episode_tv_color;
        object5 = androidx.core.content.b.getColorStateList((Context)object5, n10);
        ((TextView)object).setTextColor((ColorStateList)object5);
        object5 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object5);
        ((TextView)object).setGravity(17);
        int n11 = R$drawable.post_detail_short_tv_lock;
        ((ImageView)object2).setImageResource(n11);
        int n12 = -2;
        object = new ConstraintLayout$b(n12, n12);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        n11 = i.e(f9);
        int n13 = i.e(4.0f);
        object4 = new ConstraintLayout$b(n11, n11);
        ((ConstraintLayout$b)object4).l = 0;
        ((ConstraintLayout$b)object4).t = 0;
        ((ViewGroup.MarginLayoutParams)object4).setMargins(n13, n13, n13, n13);
        object = this.getContext();
        n12 = com.tn.lib.widget.R$color.color_07B84E;
        n11 = androidx.core.content.b.getColor((Context)object, n12);
        ((ImageView)object3).setColorFilter(n11);
        this.addView((View)object3, (ViewGroup.LayoutParams)object4);
        n11 = n13 * 2;
        this.setPadding(n13, 0, n13, n11);
    }

    public ShortTvEpisodeItemView(Context object, AttributeSet object2, int n8, int n9) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8, n9);
        object2 = this.getContext();
        this.a = object = new TextView((Context)object2);
        Object object3 = this.getContext();
        this.b = object2 = new ImageView((Context)object3);
        Object object4 = this.getContext();
        this.c = object3 = new ImageView((Context)object4);
        n9 = R$drawable.post_detail_short_tv_episode_bg;
        ((View)object).setBackgroundResource(n9);
        object4 = new ConstraintLayout$b(-1, 0);
        ((ConstraintLayout$b)object4).I = "h,1:1";
        ((ConstraintLayout$b)object4).i = 0;
        this.addView((View)object, (ViewGroup.LayoutParams)object4);
        float f9 = 16.0f;
        ((TextView)object).setTextSize(f9);
        Object object5 = this.getContext();
        int n10 = R$color.post_detail_short_tv_episode_tv_color;
        object5 = androidx.core.content.b.getColorStateList((Context)object5, n10);
        ((TextView)object).setTextColor((ColorStateList)object5);
        object5 = Typeface.DEFAULT_BOLD;
        ((TextView)object).setTypeface((Typeface)object5);
        ((TextView)object).setGravity(17);
        int n11 = R$drawable.post_detail_short_tv_lock;
        ((ImageView)object2).setImageResource(n11);
        int n12 = -2;
        object = new ConstraintLayout$b(n12, n12);
        ((ConstraintLayout$b)object).i = 0;
        ((ConstraintLayout$b)object).v = 0;
        this.addView((View)object2, (ViewGroup.LayoutParams)object);
        n11 = i.e(f9);
        int n13 = i.e(4.0f);
        object4 = new ConstraintLayout$b(n11, n11);
        ((ConstraintLayout$b)object4).l = 0;
        ((ConstraintLayout$b)object4).t = 0;
        ((ViewGroup.MarginLayoutParams)object4).setMargins(n13, n13, n13, n13);
        object = this.getContext();
        n12 = com.tn.lib.widget.R$color.color_07B84E;
        n11 = androidx.core.content.b.getColor((Context)object, n12);
        ((ImageView)object3).setColorFilter(n11);
        this.addView((View)object3, (ViewGroup.LayoutParams)object4);
        n11 = n13 * 2;
        this.setPadding(n13, 0, n13, n11);
    }

    public final void showDownloadStatus(boolean n8) {
        ImageView imageView = this.b;
        int n9 = R$mipmap.post_detail_short_tv_downloaded;
        imageView.setImageResource(n9);
        imageView = this.b;
        n8 = n8 != 0 ? 0 : 8;
        ((View)imageView).setVisibility(n8);
    }

    public final void showIndex(int n8) {
        if (n8 == 0) {
            TextView textView = this.a;
            Object object = this.getContext();
            int n9 = R$string.short_tv_trailer;
            object = ((Context)object).getString(n9);
            textView.setText((CharSequence)object);
        } else {
            TextView textView = this.a;
            String string2 = String.valueOf(n8);
            textView.setText(string2);
        }
    }

    public final void showLockImg(boolean n8) {
        ImageView imageView = this.b;
        int n9 = R$drawable.post_detail_short_tv_lock;
        imageView.setImageResource(n9);
        imageView = this.b;
        n8 = n8 != 0 ? 0 : 8;
        ((View)imageView).setVisibility(n8);
    }

    public final void showPlayingImg(boolean bl) {
        if (bl) {
            Object object = this.c.getTag();
            if (object == null) {
                this.c.setTag("playing");
                object = Glide.with(this.c);
                int n8 = R$drawable.post_detail_short_tv_playing;
                Object object2 = n8;
                object = ((RequestManager)object).load((Integer)object2);
                object2 = this.c;
                ((RequestBuilder)object).into((ImageView)object2);
            }
            object = this.c;
            jg.c.k((View)object);
        } else {
            ImageView imageView = this.c;
            jg.c.g(imageView);
        }
        this.a.setSelected(bl);
    }
}

