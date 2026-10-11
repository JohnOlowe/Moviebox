/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview;

import android.content.Context;
import android.widget.ImageView;
import com.blankj.utilcode.util.y;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.R$color;
import com.transsion.ninegridview.video.NineGridItemView;
import ej.f;
import ej.f$a;
import ej.f$b;
import pn.b;

public final class c
implements b {
    public void a(Context object, ImageView imageView, String string2, int n8, int n9, String string3) {
        if (object != null && imageView != null && string2 != null) {
            Object object2 = ImageView.ScaleType.CENTER_CROP;
            imageView.setScaleType((ImageView.ScaleType)((Object)object2));
            imageView.getLayoutParams().width = n8;
            imageView.getLayoutParams().height = n9;
            object2 = f.a;
            object = ((f$a)object2).m((Context)object).g(string2);
            int n10 = R$color.ic_default_bg_color;
            object = ((f$b)object).i(n10);
            if (string3 == null) {
                string3 = "";
            }
            object = ((f$b)object).l(string3).m(n8).c(n9);
            ((f$b)object).d(imageView);
        }
    }

    public void b(Context object, NineGridItemView view, Image object2, int n8, int n9) {
        Object object3;
        int n10 = 0;
        Object object4 = null;
        view = view != null ? ((NineGridItemView)view).getImageView() : null;
        object3 = object2 != null && (object3 = ((Image)object2).getGifBean()) != null ? ((GifBean)object3).getVideoUrl() : null;
        if (object3 != null) {
            object3 = ((Image)object2).getGifBean();
            if (object3 != null) {
                object4 = ((GifBean)object3).getFirstFrameUrl();
            }
        } else if (object2 != null) {
            object4 = ((Image)object2).getUrl();
        }
        if (n8 <= 0) {
            n8 = y.e();
        }
        if (object != null && view != null) {
            view.getLayoutParams().width = n8;
            view.getLayoutParams().height = n9;
            object = f.a.m((Context)object);
            object3 = "";
            if (object4 == null) {
                object4 = object3;
            }
            object = ((f$b)object).g((String)object4);
            n10 = R$color.ic_default_bg_color;
            object = ((f$b)object).i(n10);
            if (object2 != null && (object2 = ((Image)object2).getThumbnail()) != null) {
                object3 = object2;
            }
            object = ((f$b)object).l((String)object3).m(n8).c(n9);
            ((f$b)object).d((ImageView)view);
        }
    }
}

