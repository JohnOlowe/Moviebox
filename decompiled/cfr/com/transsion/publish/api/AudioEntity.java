/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api;

import android.graphics.Bitmap;
import android.net.Uri;
import in.a;
import java.io.Serializable;

public final class AudioEntity
extends a
implements Serializable {
    private String artist;
    private Long duration;
    private boolean enableSelect;
    private int height;
    private String imageTitle;
    private boolean isAdd;
    private String localPath;
    private boolean play;
    private long size;
    private String thumbPath;
    private Uri uri;
    private Bitmap videoBitmap;
    private int width;

    public final String getArtist() {
        return this.artist;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final boolean getEnableSelect() {
        return this.enableSelect;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImageTitle() {
        return this.imageTitle;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    public final boolean getPlay() {
        return this.play;
    }

    public final long getSize() {
        return this.size;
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

    public final void setArtist(String string2) {
        this.artist = string2;
    }

    public final void setDuration(Long l8) {
        this.duration = l8;
    }

    public final void setEnableSelect(boolean bl) {
        this.enableSelect = bl;
    }

    public final void setHeight(int n8) {
        this.height = n8;
    }

    public final void setImageTitle(String string2) {
        this.imageTitle = string2;
    }

    public final void setLocalPath(String string2) {
        this.localPath = string2;
    }

    public final void setPlay(boolean bl) {
        this.play = bl;
    }

    public final void setSize(long l8) {
        this.size = l8;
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

