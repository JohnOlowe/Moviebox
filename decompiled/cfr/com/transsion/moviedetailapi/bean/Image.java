/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.moviedetailapi.bean.GifBean;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class Image
implements Serializable {
    private int alreadyShow;
    private String averageHueDark;
    private String averageHueLight;
    private String format;
    private GifBean gifBean;
    private Integer height;
    private float imageViewHeight;
    private float imageViewWidth;
    private int imageViewX;
    private int imageViewY;
    private Integer size;
    private String thumbnail;
    private String url;
    private Integer width;

    public Image() {
        this(null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, 0, 0, 16383, null);
    }

    public Image(Integer n8, Integer n9, String string2, Integer n10, String string3, String string4, GifBean gifBean, String string5, String string6, float f9, float f10, int n11, int n12, int n13) {
        this.height = n8;
        this.size = n9;
        this.url = string2;
        this.width = n10;
        this.format = string3;
        this.thumbnail = string4;
        this.gifBean = gifBean;
        this.averageHueLight = string5;
        this.averageHueDark = string6;
        this.imageViewHeight = f9;
        this.imageViewWidth = f10;
        this.imageViewX = n11;
        this.imageViewY = n12;
        this.alreadyShow = n13;
    }

    public /* synthetic */ Image(Integer serializable, Integer n8, String object, Integer object2, String object3, String string2, GifBean object4, String object5, String string3, float f9, float f10, int n9, int n10, int n11, int n12, DefaultConstructorMarker defaultConstructorMarker) {
        float f11;
        String string4;
        GifBean gifBean;
        String string5;
        String string6;
        Integer n13;
        String string7;
        Integer n14;
        Integer n15;
        int n16 = n12;
        int n17 = n12 & 1;
        String string8 = null;
        if (n17 != 0) {
            n17 = 0;
            n15 = null;
        } else {
            n15 = serializable;
        }
        int n18 = n16 & 2;
        if (n18 != 0) {
            n18 = 0;
            n14 = null;
        } else {
            n14 = n8;
        }
        int n19 = n16 & 4;
        if (n19 != 0) {
            n19 = 0;
            string7 = null;
        } else {
            string7 = object;
        }
        int n20 = n16 & 8;
        if (n20 != 0) {
            n20 = 0;
            n13 = null;
        } else {
            n13 = object2;
        }
        int n21 = n16 & 0x10;
        if (n21 != 0) {
            n21 = 0;
            string6 = null;
        } else {
            string6 = object3;
        }
        int n22 = n16 & 0x20;
        if (n22 != 0) {
            n22 = 0;
            string5 = null;
        } else {
            string5 = string2;
        }
        int n23 = n16 & 0x40;
        if (n23 != 0) {
            n23 = 0;
            gifBean = null;
        } else {
            gifBean = object4;
        }
        int n24 = n16 & 0x80;
        if (n24 != 0) {
            n24 = 0;
            string4 = null;
        } else {
            string4 = object5;
        }
        int n25 = n16 & 0x100;
        if (n25 == 0) {
            string8 = string3;
        }
        n25 = n16 & 0x200;
        float f12 = 0.0f;
        if (n25 != 0) {
            n25 = 0;
            f11 = 0.0f;
        } else {
            f11 = f9;
        }
        int n26 = n16 & 0x400;
        if (n26 == 0) {
            f12 = f10;
        }
        n26 = n16 & 0x800;
        int n27 = 0;
        n26 = n26 != 0 ? 0 : n9;
        int n28 = n16 & 0x1000;
        n28 = n28 != 0 ? 0 : n10;
        if ((n16 &= 0x2000) == 0) {
            n27 = n11;
        }
        serializable = this;
        n8 = n15;
        object = n14;
        object2 = string7;
        object3 = n13;
        string2 = string6;
        object4 = string5;
        object5 = gifBean;
        string3 = string4;
        f10 = f11;
        n10 = n26;
        n11 = n28;
        n12 = n27;
        this(n15, n14, string7, n13, string6, string5, gifBean, string4, string8, f11, f12, n26, n28, n27);
    }

    public final int getAlreadyShow() {
        return this.alreadyShow;
    }

    public final String getAverageHueDark() {
        return this.averageHueDark;
    }

    public final String getAverageHueLight() {
        return this.averageHueLight;
    }

    public final String getFormat() {
        return this.format;
    }

    public final GifBean getGifBean() {
        return this.gifBean;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final float getImageViewHeight() {
        return this.imageViewHeight;
    }

    public final float getImageViewWidth() {
        return this.imageViewWidth;
    }

    public final int getImageViewX() {
        return this.imageViewX;
    }

    public final int getImageViewY() {
        return this.imageViewY;
    }

    public final Integer getSize() {
        return this.size;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final void setAlreadyShow(int n8) {
        this.alreadyShow = n8;
    }

    public final void setAverageHueDark(String string2) {
        this.averageHueDark = string2;
    }

    public final void setAverageHueLight(String string2) {
        this.averageHueLight = string2;
    }

    public final void setFormat(String string2) {
        this.format = string2;
    }

    public final void setGifBean(GifBean gifBean) {
        this.gifBean = gifBean;
    }

    public final void setHeight(Integer n8) {
        this.height = n8;
    }

    public final void setImageViewHeight(float f9) {
        this.imageViewHeight = f9;
    }

    public final void setImageViewWidth(float f9) {
        this.imageViewWidth = f9;
    }

    public final void setImageViewX(int n8) {
        this.imageViewX = n8;
    }

    public final void setImageViewY(int n8) {
        this.imageViewY = n8;
    }

    public final void setSize(Integer n8) {
        this.size = n8;
    }

    public final void setThumbnail(String string2) {
        this.thumbnail = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setWidth(Integer n8) {
        this.width = n8;
    }
}

