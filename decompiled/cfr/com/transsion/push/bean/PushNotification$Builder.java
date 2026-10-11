/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

import com.transsion.push.bean.PushNotification;

public class PushNotification$Builder {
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

    static /* synthetic */ int access$000(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.styleId;
    }

    static /* synthetic */ String access$100(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.channelId;
    }

    static /* synthetic */ int access$1000(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.contentBigId;
    }

    static /* synthetic */ boolean access$1100(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.showDefaultLargeIcon;
    }

    static /* synthetic */ String access$1200(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.iconColor;
    }

    static /* synthetic */ int access$200(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.type;
    }

    static /* synthetic */ int access$300(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.smallIcon;
    }

    static /* synthetic */ int access$400(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.layoutId;
    }

    static /* synthetic */ int access$500(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.iconId;
    }

    static /* synthetic */ int access$600(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.titleId;
    }

    static /* synthetic */ int access$700(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.contentId;
    }

    static /* synthetic */ int access$800(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.btnId;
    }

    static /* synthetic */ int access$900(PushNotification$Builder pushNotification$Builder) {
        return pushNotification$Builder.imgBigId;
    }

    public PushNotification build() {
        PushNotification pushNotification = new PushNotification(this, null);
        return pushNotification;
    }

    public PushNotification$Builder setBtnId(int n8) {
        this.btnId = n8;
        return this;
    }

    public PushNotification$Builder setChannelId(String string2) {
        this.channelId = string2;
        return this;
    }

    public PushNotification$Builder setContentBigId(int n8) {
        this.contentBigId = n8;
        return this;
    }

    public PushNotification$Builder setContentId(int n8) {
        this.contentId = n8;
        return this;
    }

    public PushNotification$Builder setIconColor(String string2) {
        this.iconColor = string2;
        return this;
    }

    public PushNotification$Builder setIconId(int n8) {
        this.iconId = n8;
        return this;
    }

    public PushNotification$Builder setImgBigId(int n8) {
        this.imgBigId = n8;
        return this;
    }

    public PushNotification$Builder setLayoutId(int n8) {
        this.layoutId = n8;
        return this;
    }

    public PushNotification$Builder setShowDefaultLargeIcon(boolean bl) {
        this.showDefaultLargeIcon = bl;
        return this;
    }

    public PushNotification$Builder setSmallIcon(int n8) {
        this.smallIcon = n8;
        return this;
    }

    public PushNotification$Builder setStyleId(int n8) {
        this.styleId = n8;
        return this;
    }

    public PushNotification$Builder setTitleId(int n8) {
        this.titleId = n8;
        return this;
    }

    public PushNotification$Builder setType(int n8) {
        this.type = n8;
        return this;
    }
}

