/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview;

import java.io.Serializable;

public class ImageInfo
implements Serializable {
    public int alreadyShow = 0;
    public String bigImageUrl;
    public float imageViewHeight;
    public float imageViewWidth;
    public int imageViewX;
    public int imageViewY;
    public String thumbnailUrl;

    public String getBigImageUrl() {
        return this.bigImageUrl;
    }

    public float getImageViewHeight() {
        return this.imageViewHeight;
    }

    public float getImageViewWidth() {
        return this.imageViewWidth;
    }

    public int getImageViewX() {
        return this.imageViewX;
    }

    public int getImageViewY() {
        return this.imageViewY;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public void setBigImageUrl(String string2) {
        this.bigImageUrl = string2;
    }

    public void setImageViewHeight(int n8) {
        float f9;
        this.imageViewHeight = f9 = (float)n8;
    }

    public void setImageViewWidth(int n8) {
        float f9;
        this.imageViewWidth = f9 = (float)n8;
    }

    public void setImageViewX(int n8) {
        this.imageViewX = n8;
    }

    public void setImageViewY(int n8) {
        this.imageViewY = n8;
    }

    public void setThumbnailUrl(String string2) {
        this.thumbnailUrl = string2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ImageInfo{imageViewY=");
        int c9 = this.imageViewY;
        stringBuilder.append(c9);
        stringBuilder.append(", imageViewX=");
        int n8 = this.imageViewX;
        stringBuilder.append(n8);
        stringBuilder.append(", imageViewWidth=");
        float f9 = this.imageViewWidth;
        stringBuilder.append(f9);
        stringBuilder.append(", imageViewHeight=");
        f9 = this.imageViewHeight;
        stringBuilder.append(f9);
        stringBuilder.append(", bigImageUrl='");
        String string2 = this.bigImageUrl;
        stringBuilder.append(string2);
        char c10 = '\'';
        stringBuilder.append(c10);
        stringBuilder.append(", thumbnailUrl='");
        String string3 = this.thumbnailUrl;
        stringBuilder.append(string3);
        stringBuilder.append(c10);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

