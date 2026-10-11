/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

import com.transsion.push.bean.PushConfig;

public class PushConfig$Builder {
    private int checkInterval;
    private boolean closeJobService;
    private String groupId;
    private int maxNotificationCount;
    private int mobileUploadInterval;
    private int uploadInterval;

    static /* synthetic */ boolean access$000(PushConfig$Builder pushConfig$Builder) {
        return pushConfig$Builder.closeJobService;
    }

    static /* synthetic */ int access$100(PushConfig$Builder pushConfig$Builder) {
        return pushConfig$Builder.checkInterval;
    }

    static /* synthetic */ int access$200(PushConfig$Builder pushConfig$Builder) {
        return pushConfig$Builder.uploadInterval;
    }

    static /* synthetic */ int access$300(PushConfig$Builder pushConfig$Builder) {
        return pushConfig$Builder.mobileUploadInterval;
    }

    static /* synthetic */ String access$400(PushConfig$Builder pushConfig$Builder) {
        return pushConfig$Builder.groupId;
    }

    static /* synthetic */ int access$500(PushConfig$Builder pushConfig$Builder) {
        return pushConfig$Builder.maxNotificationCount;
    }

    public PushConfig build() {
        PushConfig pushConfig = new PushConfig(this, null);
        return pushConfig;
    }

    public PushConfig$Builder setCheckInterval(int n8) {
        this.checkInterval = n8;
        return this;
    }

    public PushConfig$Builder setCloseJobService(boolean bl) {
        this.closeJobService = bl;
        return this;
    }

    public PushConfig$Builder setGroupId(String string2) {
        this.groupId = string2;
        return this;
    }

    public PushConfig$Builder setMaxNotificationCount(int n8) {
        this.maxNotificationCount = n8;
        return this;
    }

    public PushConfig$Builder setMobileUploadInterval(int n8) {
        this.mobileUploadInterval = n8;
        return this;
    }

    public PushConfig$Builder setUploadInterval(int n8) {
        this.uploadInterval = n8;
        return this;
    }
}

