package com.transsion.ninegridview.preview;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.blankj.utilcode.util.d;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.NineGridView;
import com.transsion.ninegridview.NineGridViewAdapter;
import com.transsion.ninegridview.NineGridViewNew;
import java.io.Serializable;
import java.util.List;

/* compiled from: source */
public class NineGridViewClickAdapter extends NineGridViewAdapter {
    private int statusHeight = d.c();

    public NineGridViewClickAdapter(Context context, List<ImageInfo> list) {
        super(context, list);
    }

    public int getStatusHeight(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e11) {
            e11.printStackTrace();
            return -1;
        }
    }

    /* access modifiers changed from: protected */
    public void onImageItemClick(Context context, NineGridView nineGridView, int i11, List<ImageInfo> list) {
        View view;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ImageInfo imageInfo = list.get(i12);
            if (i12 < nineGridView.getMaxSize()) {
                view = nineGridView.getChildAt(i12);
            } else {
                view = nineGridView.getChildAt(nineGridView.getMaxSize() - 1);
            }
            imageInfo.imageViewWidth = (float) view.getWidth();
            imageInfo.imageViewHeight = (float) view.getHeight();
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            imageInfo.imageViewX = iArr[0];
            imageInfo.imageViewY = iArr[1] - this.statusHeight;
        }
        Intent intent = new Intent(context, ImagePreviewActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable(ImagePreviewActivity.IMAGE_INFO, (Serializable) list);
        bundle.putInt("CURRENT_ITEM", i11);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* access modifiers changed from: protected */
    public void onImageItemClick(Context context, NineGridViewNew nineGridViewNew, int i11, List<ImageInfo> list) {
        View view;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ImageInfo imageInfo = list.get(i12);
            if (i12 < nineGridViewNew.getMaxSize()) {
                view = nineGridViewNew.getChildAt(i12);
            } else {
                view = nineGridViewNew.getChildAt(nineGridViewNew.getMaxSize() - 1);
            }
            imageInfo.imageViewWidth = (float) view.getWidth();
            imageInfo.imageViewHeight = (float) view.getHeight();
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            imageInfo.imageViewX = iArr[0];
            imageInfo.imageViewY = iArr[1] - this.statusHeight;
        }
        Intent intent = new Intent(context, ImagePreviewActivity.class);
        Bundle bundle = new Bundle();
        bundle.putSerializable(ImagePreviewActivity.IMAGE_INFO, (Serializable) list);
        bundle.putInt("CURRENT_ITEM", i11);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }
}
