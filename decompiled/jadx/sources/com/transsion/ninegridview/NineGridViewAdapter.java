package com.transsion.ninegridview;

import android.content.Context;
import android.widget.ImageView;
import java.io.Serializable;
import java.util.List;

/* compiled from: source */
public abstract class NineGridViewAdapter implements Serializable {
    protected Context context;
    private List<ImageInfo> imageInfo;

    public NineGridViewAdapter(Context context2, List<ImageInfo> list) {
        this.context = context2;
        this.imageInfo = list;
    }

    /* access modifiers changed from: protected */
    public ImageView generateImageView(Context context2) {
        NineGridViewWrapper nineGridViewWrapper = new NineGridViewWrapper(context2);
        nineGridViewWrapper.setScaleType(ImageView.ScaleType.CENTER_CROP);
        nineGridViewWrapper.setImageResource(R$drawable.ic_default_color);
        return nineGridViewWrapper;
    }

    public List<ImageInfo> getImageInfo() {
        return this.imageInfo;
    }

    /* access modifiers changed from: protected */
    public void onImageItemClick(Context context2, NineGridView nineGridView, int i11, List<ImageInfo> list) {
    }

    public void setImageInfoList(List<ImageInfo> list) {
        this.imageInfo = list;
    }

    /* access modifiers changed from: protected */
    public void onImageItemClick(Context context2, NineGridViewNew nineGridViewNew, int i11, List<ImageInfo> list) {
    }
}
