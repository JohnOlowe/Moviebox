/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.preview;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.d;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.NineGridView;
import com.transsion.ninegridview.NineGridViewAdapter;
import com.transsion.ninegridview.NineGridViewNew;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.List;

public class NineGridViewClickAdapter
extends NineGridViewAdapter {
    private int statusHeight;

    public NineGridViewClickAdapter(Context context, List list2) {
        super(context, list2);
        int n8;
        this.statusHeight = n8 = d.c();
    }

    public int getStatusHeight(Context object) {
        int n8;
        Object object2 = "com.android.internal.R$dimen";
        object2 = Class.forName((String)object2);
        Object t8 = ((Class)object2).newInstance();
        String string2 = "status_bar_height";
        object2 = ((Class)object2).getField(string2);
        object2 = ((Field)object2).get(t8);
        object2 = object2.toString();
        int n9 = Integer.parseInt((String)object2);
        object = ((Context)object).getResources();
        try {
            n8 = ((Resources)object).getDimensionPixelSize(n9);
        }
        catch (Exception exception) {
            exception.printStackTrace();
            n8 = -1;
        }
        return n8;
    }

    protected void onImageItemClick(Context context, NineGridView object, int n8, List object2) {
        int n9;
        Bundle bundle = null;
        for (int i8 = 0; i8 < (n9 = object2.size()); ++i8) {
            float f9;
            View view;
            ImageInfo imageInfo = (ImageInfo)object2.get(i8);
            int n10 = ((NineGridView)object).getMaxSize();
            int n11 = 1;
            if (i8 < n10) {
                view = ((ViewGroup)object).getChildAt(i8);
            } else {
                n10 = ((NineGridView)object).getMaxSize() - n11;
                view = ((ViewGroup)object).getChildAt(n10);
            }
            imageInfo.imageViewWidth = f9 = (float)view.getWidth();
            imageInfo.imageViewHeight = f9 = (float)view.getHeight();
            int n12 = 2;
            f9 = 2.8E-45f;
            int[] nArray = new int[n12];
            view.getLocationInWindow(nArray);
            imageInfo.imageViewX = n10 = nArray[0];
            n10 = nArray[n11];
            n11 = this.statusHeight;
            imageInfo.imageViewY = n10 -= n11;
        }
        object = new Intent(context, ImagePreviewActivity.class);
        bundle = new Bundle();
        object2 = (Serializable)object2;
        bundle.putSerializable("IMAGE_INFO", (Serializable)object2);
        bundle.putInt("CURRENT_ITEM", n8);
        ((Intent)object).putExtras(bundle);
        context.startActivity((Intent)object);
    }

    protected void onImageItemClick(Context context, NineGridViewNew object, int n8, List object2) {
        int n9;
        Bundle bundle = null;
        for (int i8 = 0; i8 < (n9 = object2.size()); ++i8) {
            float f9;
            View view;
            ImageInfo imageInfo = (ImageInfo)object2.get(i8);
            int n10 = ((NineGridViewNew)object).getMaxSize();
            int n11 = 1;
            if (i8 < n10) {
                view = ((ViewGroup)object).getChildAt(i8);
            } else {
                n10 = ((NineGridViewNew)object).getMaxSize() - n11;
                view = ((ViewGroup)object).getChildAt(n10);
            }
            imageInfo.imageViewWidth = f9 = (float)view.getWidth();
            imageInfo.imageViewHeight = f9 = (float)view.getHeight();
            int n12 = 2;
            f9 = 2.8E-45f;
            int[] nArray = new int[n12];
            view.getLocationInWindow(nArray);
            imageInfo.imageViewX = n10 = nArray[0];
            n10 = nArray[n11];
            n11 = this.statusHeight;
            imageInfo.imageViewY = n10 -= n11;
        }
        object = new Intent(context, ImagePreviewActivity.class);
        bundle = new Bundle();
        object2 = (Serializable)object2;
        bundle.putSerializable("IMAGE_INFO", (Serializable)object2);
        bundle.putInt("CURRENT_ITEM", n8);
        ((Intent)object).putExtras(bundle);
        context.startActivity((Intent)object);
    }
}

