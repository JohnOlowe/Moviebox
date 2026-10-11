/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.Serializable;

public final class PhotoEntity
implements Serializable {
    private boolean enableSelect;
    private int height;
    private long imageSize;
    private String imageTitle;
    private boolean isAdd;
    private String localPath;
    private String thumbPath;
    private Uri uri;
    private Bitmap videoBitmap;
    private int width;

    public final boolean getEnableSelect() {
        return this.enableSelect;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getImageSize() {
        return this.imageSize;
    }

    public final String getImageTitle() {
        return this.imageTitle;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public final String getThumbPath() {
        return this.thumbPath;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final Bitmap getVideoBitmap() {
        return this.videoBitmap;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isAdd() {
        return this.isAdd;
    }

    public final void setAdd(boolean bl) {
        this.isAdd = bl;
    }

    public final void setEnableSelect(boolean bl) {
        this.enableSelect = bl;
    }

    public final void setHeight(int n8) {
        this.height = n8;
    }

    public final void setImageSize(long l8) {
        this.imageSize = l8;
    }

    public final void setImageTitle(String string2) {
        this.imageTitle = string2;
    }

    public final void setLocalPath(String string2) {
        this.localPath = string2;
    }

    public final void setThumbPath(String string2) {
        this.thumbPath = string2;
    }

    public final void setUri(Uri uri) {
        this.uri = uri;
    }

    public final void setVideoBitmap(Bitmap bitmap2) {
        this.videoBitmap = bitmap2;
    }

    public final void setWidth(int n8) {
        this.width = n8;
    }
}

