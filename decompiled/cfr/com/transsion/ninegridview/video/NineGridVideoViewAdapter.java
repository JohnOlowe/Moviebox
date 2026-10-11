/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.video;

import android.content.Context;
import android.content.Intent;
import com.blankj.utilcode.util.d;
import com.transsion.moviedetailapi.bean.Image;
import com.transsion.ninegridview.preview.GifImagePreviewActivity;
import com.transsion.ninegridview.video.NineGridItemView;
import com.transsion.ninegridview.video.NineGridVideoView;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public class NineGridVideoViewAdapter
implements Serializable {
    private final List imageList;
    private int statusHeight;

    public NineGridVideoViewAdapter(List list2) {
        int n8;
        Intrinsics.h(list2, "imageList");
        this.imageList = list2;
        this.statusHeight = n8 = d.c();
    }

    public final NineGridItemView generateItemView(Context context) {
        Intrinsics.h(context, "context");
        NineGridItemView nineGridItemView = new NineGridItemView(context);
        return nineGridItemView;
    }

    public final List getImageList() {
        return this.imageList;
    }

    public final void onItemClick(Context context, NineGridVideoView nineGridVideoView, int n8, List object) {
        Intrinsics.h(context, "context");
        Intrinsics.h(nineGridVideoView, "nineGridVideoView");
        Iterator iterator = GifImagePreviewActivity.class;
        Intent intent = new Intent(context, (Class<?>)((Object)iterator));
        if (object != null) {
            boolean bl;
            iterator = object;
            iterator = ((Iterable)object).iterator();
            while (bl = iterator.hasNext()) {
                Image image = (Image)iterator.next();
                int[] nArray = new int[2];
                nineGridVideoView.getLocationInWindow(nArray);
                int n9 = nArray[0];
                image.setImageViewX(n9);
                int n10 = nArray[1];
                n9 = this.statusHeight;
                image.setImageViewY(n10 -= n9);
                float f9 = nineGridVideoView.getHeight();
                image.setImageViewHeight(f9);
                n10 = nineGridVideoView.getWidth();
                f9 = n10;
                image.setImageViewWidth(f9);
            }
        }
        Intrinsics.f(object, "null cannot be cast to non-null type java.io.Serializable");
        object = (Serializable)object;
        intent.putExtra("image_list", (Serializable)object);
        intent.putExtra("CURRENT_ITEM", n8);
        context.startActivity(intent);
    }
}

