/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

import com.transsion.push.bean.PushNotification$Builder;

public class PushNotification {
    private int btnId;
    private String channelId;
    private int contentBigId;
    private int contentId;
    private String iconColor;
    private int iconId;
    private int imgBigId;
    private int layoutId;
    private boolean showDefaultLargeIcon;
    private int smallIcon;
    private int styleId;
    private int titleId;
    private int type;

    private PushNotification(PushNotification$Builder object) {
        String string2;
        int n8;
        this.checkParam((PushNotification$Builder)object);
        this.styleId = n8 = PushNotification$Builder.access$000((PushNotification$Builder)object);
        this.channelId = string2 = PushNotification$Builder.access$100((PushNotification$Builder)object);
        this.type = n8 = PushNotification$Builder.access$200((PushNotification$Builder)object);
        this.smallIcon = n8 = PushNotification$Builder.access$300((PushNotification$Builder)object);
        this.layoutId = n8 = PushNotification$Builder.access$400((PushNotification$Builder)object);
        this.iconId = n8 = PushNotification$Builder.access$500((PushNotification$Builder)object);
        this.titleId = n8 = PushNotification$Builder.access$600((PushNotification$Builder)object);
        this.contentId = n8 = PushNotification$Builder.access$700((PushNotification$Builder)object);
        this.btnId = n8 = PushNotification$Builder.access$800((PushNotification$Builder)object);
        this.imgBigId = n8 = PushNotification$Builder.access$900((PushNotification$Builder)object);
        this.contentBigId = n8 = PushNotification$Builder.access$1000((PushNotification$Builder)object);
        n8 = PushNotification$Builder.access$1100((PushNotification$Builder)object) ? 1 : 0;
        this.showDefaultLargeIcon = n8;
        this.iconColor = object = PushNotification$Builder.access$1200((PushNotification$Builder)object);
    }

    private void checkParam(PushNotification$Builder object) {
        int n8 = PushNotification$Builder.access$300((PushNotification$Builder)object);
        if (n8 > 0) {
            return;
        }
        object = new RuntimeException("smallIcon must set values");
        throw object;
    }

    public int getBtnId() {
        return this.btnId;
    }

    public String getChannelId() {
        return this.channelId;
    }

    public int getContentBigId() {
        return this.contentBigId;
    }

    public int getContentId() {
        return this.contentId;
    }

    public String getIconColor() {
        return this.iconColor;
    }

    public int getIconId() {
        return this.iconId;
    }

    public int getImgBigId() {
        return this.imgBigId;
    }

    public int getLayoutId() {
        return this.layoutId;
    }

    public boolean getShowDefaultLargeIcon() {
        return this.showDefaultLargeIcon;
    }

    public int getSmallIcon() {
        return this.smallIcon;
    }

    public int getStyleId() {
        return this.styleId;
    }

    public int getTitleId() {
        return this.titleId;
    }

    public int getType() {
        return this.type;
    }
}

