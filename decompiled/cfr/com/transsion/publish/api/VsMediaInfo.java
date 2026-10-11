/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.Serializable;

public final class VsMediaInfo
implements Serializable {
    private boolean enableSelect;
    private int height;
    private String imagePath;
    private boolean isAdd;
    private Uri uri;
    private Bitmap videoBitmap;
    private long videoDuration;
    private String videoPath;
    private long videoSize;
    private String videoTitle;
    private int width;

    public final boolean getEnableSelect() {
        return this.enableSelect;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final Bitmap getVideoBitmap() {
        return this.videoBitmap;
    }

    public final long getVideoDuration() {
        return this.videoDuration;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final long getVideoSize() {
        return this.videoSize;
    }

    public final String getVideoTitle() {
        return this.videoTitle;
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

    public final void setImagePath(String string2) {
        this.imagePath = string2;
    }

    public final void setUri(Uri uri) {
        this.uri = uri;
    }

    public final void setVideoBitmap(Bitmap bitmap2) {
        this.videoBitmap = bitmap2;
    }

    public final void setVideoDuration(long l8) {
        this.videoDuration = l8;
    }

    public final void setVideoPath(String string2) {
        this.videoPath = string2;
    }

    public final void setVideoSize(long l8) {
        this.videoSize = l8;
    }

    public final void setVideoTitle(String string2) {
        this.videoTitle = string2;
    }

    public final void setWidth(int n8) {
        this.width = n8;
    }
}

