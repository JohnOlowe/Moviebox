/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.photoview;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.transsion.photoview.PhotoViewAttachment;

class PhotoViewAttachment$b
extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ PhotoViewAttachment a;

    PhotoViewAttachment$b(PhotoViewAttachment photoViewAttachment) {
        this.a = photoViewAttachment;
    }

    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f9, float f10) {
        PhotoViewAttachment.o(this.a);
        return false;
    }

    public void onLongPress(MotionEvent object) {
        object = PhotoViewAttachment.g(this.a);
        if (object != null) {
            object = PhotoViewAttachment.g(this.a);
            ImageView imageView = PhotoViewAttachment.e(this.a);
            object.onLongClick(imageView);
        }
    }
}

