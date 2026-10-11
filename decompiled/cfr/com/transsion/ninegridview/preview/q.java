/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.R$drawable;
import com.transsion.ninegridview.R$id;
import com.transsion.ninegridview.R$layout;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import com.transsion.ninegridview.preview.n;
import com.transsion.ninegridview.preview.o;
import com.transsion.ninegridview.preview.p;
import com.transsion.ninegridview.preview.q$a;
import com.transsion.photoview.PhotoView;
import com.transsion.photoview.i;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import oh.h;

public class q
extends PagerAdapter {
    private final List a;
    private final Context b;
    private View c;

    public q(Context context, List list2) {
        this.a = list2;
        this.b = context;
    }

    public static /* synthetic */ void a(q q8, View view) {
        q8.i(view);
    }

    public static /* synthetic */ void b(q q8, View view) {
        q8.h(view);
    }

    public static /* synthetic */ void c(q q8, ImageInfo imageInfo, PhotoView photoView) {
        q8.j(imageInfo, photoView);
    }

    static /* bridge */ /* synthetic */ Context d(q q8) {
        return q8.b;
    }

    private /* synthetic */ void h(View view) {
        ((ImagePreviewActivity)this.b).finishActivityAnim();
    }

    private /* synthetic */ void i(View view) {
        ((ImagePreviewActivity)this.b).finishActivityAnim();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private /* synthetic */ void j(ImageInfo object, PhotoView photoView) {
        Object object2;
        Object object3;
        block17: {
            try {
                object3 = f.a;
            }
            catch (Exception exception) {
                return;
            }
            object2 = this.b;
            object3 = ((f$a)object3).m((Context)object2);
            object2 = ((ImageInfo)object).bigImageUrl;
            if (object2 != null) break block17;
            object2 = "";
        }
        object3 = ((f$b)object3).g((String)object2);
        int n8 = R$drawable.ic_default_color;
        object3 = ((f$b)object3).i(n8);
        n8 = 0;
        object2 = null;
        object3 = ((f$b)object3).j(0);
        boolean bl = true;
        object3 = ((f$b)object3).f(bl);
        object = ((ImageInfo)object).thumbnailUrl;
        object = ((f$b)object3).l((String)object);
        object = ((f$b)object).e(bl);
        object = ((f$b)object).k(false);
        object = ((f$b)object).h(false);
        ((f$b)object).d(photoView);
    }

    public void destroyItem(ViewGroup viewGroup, int n8, Object object) {
        object = (View)object;
        viewGroup.removeView((View)object);
    }

    public PhotoView e() {
        View view = this.c;
        int n8 = R$id.pv;
        return (PhotoView)view.findViewById(n8);
    }

    public ImageView f() {
        View view = this.c;
        int n8 = R$id.thumb;
        return (ImageView)view.findViewById(n8);
    }

    public View g() {
        return this.c;
    }

    public int getCount() {
        List list2 = this.a;
        if (list2 == null) {
            return 0;
        }
        return list2.size();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object instantiateItem(ViewGroup viewGroup, int n8) {
        ImageInfo imageInfo;
        Object object;
        Object object2;
        int n9;
        Object object3;
        block9: {
            float f9;
            int n10;
            Context context;
            float f10;
            float f11;
            int n11;
            block8: {
                object3 = LayoutInflater.from(this.b);
                n9 = R$layout.item_photoview;
                n11 = 0;
                f11 = 0.0f;
                object3 = ((LayoutInflater)object3).inflate(n9, viewGroup, false);
                n9 = R$id.root;
                object2 = ((View)object3).findViewById(n9);
                object = new n(this);
                ((View)object2).setOnClickListener((View.OnClickListener)object);
                object2 = this.a;
                imageInfo = (ImageInfo)object2.get(n8);
                if (imageInfo == null) {
                    return object3;
                }
                try {
                    f10 = imageInfo.imageViewWidth;
                    object = h.a;
                    context = this.b;
                    n10 = ((h)object).e(context);
                }
                catch (Exception exception) {}
                f9 = n10;
                n9 = f10 == f9 ? 0 : (f10 > f9 ? 1 : -1);
                if (n9 > 0) break block8;
                f10 = imageInfo.imageViewHeight;
                context = this.b;
                n10 = ((h)object).c(context);
                f9 = n10;
                n9 = f10 == f9 ? 0 : (f10 > f9 ? 1 : -1);
                if (n9 <= 0) break block9;
            }
            f10 = imageInfo.imageViewWidth;
            f9 = imageInfo.imageViewHeight;
            f10 /= f9;
            context = this.b;
            n10 = ((h)object).e(context);
            f9 = n10;
            imageInfo.imageViewWidth = f9;
            context = this.b;
            n11 = ((h)object).e(context);
            f11 = (float)n11 / f10;
            imageInfo.imageViewHeight = f11;
        }
        n9 = R$id.pv;
        object2 = (PhotoView)((View)object3).findViewById(n9);
        object = ImageView.ScaleType.FIT_CENTER;
        ((PhotoView)object2).setScaleType((ImageView.ScaleType)((Object)object));
        object = new o(this);
        ((PhotoView)object2).setOnClickListener((View.OnClickListener)object);
        object = new q$a(this);
        ((PhotoView)object2).setSlideUpAndDownListener((i)object);
        object = new p(this, imageInfo, (PhotoView)object2);
        ((View)object2).post((Runnable)object);
        viewGroup.addView((View)object3);
        return object3;
    }

    public boolean isViewFromObject(View view, Object object) {
        boolean bl;
        if (view == object) {
            bl = true;
        } else {
            bl = false;
            view = null;
        }
        return bl;
    }

    public void setPrimaryItem(ViewGroup viewGroup, int n8, Object object) {
        super.setPrimaryItem(viewGroup, n8, object);
        this.c = object = (View)object;
    }
}

