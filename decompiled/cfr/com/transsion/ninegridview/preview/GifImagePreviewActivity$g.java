/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.os.Handler;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback;
import com.transsion.moviedetailapi.bean.GifBean;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.ninegridview.preview.b;
import com.transsion.ninegridview.preview.r;
import java.util.List;
import kotlin.jvm.internal.Ref$ObjectRef;

public final class GifImagePreviewActivity$g
extends ViewPager2$OnPageChangeCallback {
    final /* synthetic */ GifImagePreviewActivity a;

    GifImagePreviewActivity$g(GifImagePreviewActivity gifImagePreviewActivity) {
        this.a = gifImagePreviewActivity;
    }

    public static /* synthetic */ void a(Ref$ObjectRef ref$ObjectRef, GifImagePreviewActivity gifImagePreviewActivity, int n8) {
        GifImagePreviewActivity$g.b(ref$ObjectRef, gifImagePreviewActivity, n8);
    }

    private static final void b(Ref$ObjectRef object, GifImagePreviewActivity object2, int n8) {
        Object object3;
        ((Ref$ObjectRef)object).element = object3 = GifImagePreviewActivity.access$getItemView((GifImagePreviewActivity)object2);
        object3 = GifImagePreviewActivity.access$getMPageChange$p((GifImagePreviewActivity)object2);
        if (object3 != null) {
            object2 = (object2 = GifImagePreviewActivity.access$getImageList$p((GifImagePreviewActivity)object2)) != null ? (Image)object2.get(n8) : null;
            object = (View)((Ref$ObjectRef)object).element;
            ((r)object3).f(n8, (Image)object2, (View)object);
        }
    }

    public void onPageSelected(int n8) {
        int n9;
        GifImagePreviewActivity.access$setCurrentItemIndex$p(this.a, n8);
        GifImagePreviewActivity.access$showPageIndex(this.a);
        Object object = GifImagePreviewActivity.access$getImageList$p(this.a);
        Object object2 = null;
        if (object != null) {
            object = (Image)object.get(n8);
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null && (object = ((Image)object).getGifBean()) != null && (object = ((GifBean)object).getVideoUrl()) != null && (n9 = object.length()) > 0) {
            Object object3;
            object = new Ref$ObjectRef();
            ((Ref$ObjectRef)object).element = object3 = GifImagePreviewActivity.access$getItemView(this.a);
            if (object3 == null) {
                object2 = GifImagePreviewActivity.access$getHandler$p(this.a);
                object3 = this.a;
                b b9 = new b((Ref$ObjectRef)object, (GifImagePreviewActivity)object3, n8);
                long l8 = 200L;
                ((Handler)object2).postDelayed(b9, l8);
            } else {
                object3 = GifImagePreviewActivity.access$getMPageChange$p(this.a);
                if (object3 != null) {
                    List list2 = GifImagePreviewActivity.access$getImageList$p(this.a);
                    if (list2 != null) {
                        object2 = (Image)list2.get(n8);
                    }
                    object = (View)((Ref$ObjectRef)object).element;
                    ((r)object3).f(n8, (Image)object2, (View)object);
                }
            }
        }
    }
}

