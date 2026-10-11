package com.transsion.push.bean;

/* compiled from: source */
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

    /* compiled from: source */
    public static class Builder {
        /* access modifiers changed from: private */
        public int btnId;
        /* access modifiers changed from: private */
        public String channelId;
        /* access modifiers changed from: private */
        public int contentBigId;
        /* access modifiers changed from: private */
        public int contentId;
        /* access modifiers changed from: private */
        public String iconColor;
        /* access modifiers changed from: private */
        public int iconId;
        /* access modifiers changed from: private */
        public int imgBigId;
        /* access modifiers changed from: private */
        public int layoutId;
        /* access modifiers changed from: private */
        public boolean showDefaultLargeIcon;
        /* access modifiers changed from: private */
        public int smallIcon;
        /* access modifiers changed from: private */
        public int styleId;
        /* access modifiers changed from: private */
        public int titleId;
        /* access modifiers changed from: private */
        public int type;

        public PushNotification build() {
            return new PushNotification(this);
        }

        public Builder setBtnId(int i11) {
            this.btnId = i11;
            return this;
        }

        public Builder setChannelId(String str) {
            this.channelId = str;
            return this;
        }

        public Builder setContentBigId(int i11) {
            this.contentBigId = i11;
            return this;
        }

        public Builder setContentId(int i11) {
            this.contentId = i11;
            return this;
        }

        public Builder setIconColor(String str) {
            this.iconColor = str;
            return this;
        }

        public Builder setIconId(int i11) {
            this.iconId = i11;
            return this;
        }

        public Builder setImgBigId(int i11) {
            this.imgBigId = i11;
            return this;
        }

        public Builder setLayoutId(int i11) {
            this.layoutId = i11;
            return this;
        }

        public Builder setShowDefaultLargeIcon(boolean z10) {
            this.showDefaultLargeIcon = z10;
            return this;
        }

        public Builder setSmallIcon(int i11) {
            this.smallIcon = i11;
            return this;
        }

        public Builder setStyleId(int i11) {
            this.styleId = i11;
            return this;
        }

        public Builder setTitleId(int i11) {
            this.titleId = i11;
            return this;
        }

        public Builder setType(int i11) {
            this.type = i11;
            return this;
        }
    }

    private void checkParam(Builder builder) {
        if (builder.smallIcon <= 0) {
            throw new RuntimeException("smallIcon must set values");
        }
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

    private PushNotification(Builder builder) {
        checkParam(builder);
        this.styleId = builder.styleId;
        this.channelId = builder.channelId;
        this.type = builder.type;
        this.smallIcon = builder.smallIcon;
        this.layoutId = builder.layoutId;
        this.iconId = builder.iconId;
        this.titleId = builder.titleId;
        this.contentId = builder.contentId;
        this.btnId = builder.btnId;
        this.imgBigId = builder.imgBigId;
        this.contentBigId = builder.contentBigId;
        this.showDefaultLargeIcon = builder.showDefaultLargeIcon;
        this.iconColor = builder.iconColor;
    }
}
