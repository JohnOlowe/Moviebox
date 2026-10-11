/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview;

import android.content.Context;
import android.widget.ImageView;
import com.transsion.ninegridview.NineGridView;
import com.transsion.ninegridview.NineGridViewNew;
import com.transsion.ninegridview.NineGridViewWrapper;
import com.transsion.ninegridview.R$drawable;
import java.io.Serializable;
import java.util.List;

public abstract class NineGridViewAdapter
implements Serializable {
    protected Context context;
    private List imageInfo;

    public NineGridViewAdapter(Context context, List list2) {
        this.context = context;
        this.imageInfo = list2;
    }

    protected ImageView generateImageView(Context object) {
        NineGridViewWrapper nineGridViewWrapper = new NineGridViewWrapper((Context)object);
        object = ImageView.ScaleType.CENTER_CROP;
        nineGridViewWrapper.setScaleType((ImageView.ScaleType)((Object)object));
        int n8 = R$drawable.ic_default_color;
        nineGridViewWrapper.setImageResource(n8);
        return nineGridViewWrapper;
    }

    public List getImageInfo() {
        return this.imageInfo;
    }

    protected void onImageItemClick(Context context, NineGridView nineGridView, int n8, List list2) {
    }

    protected void onImageItemClick(Context context, NineGridViewNew nineGridViewNew, int n8, List list2) {
    }

    public void setImageInfoList(List list2) {
        this.imageInfo = list2;
    }
}

