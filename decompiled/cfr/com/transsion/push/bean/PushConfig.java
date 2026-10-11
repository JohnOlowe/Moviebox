/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

import com.transsion.push.bean.PushConfig$1;
import com.transsion.push.bean.PushConfig$Builder;

public class PushConfig {
    private int checkInterval;
    private boolean closeJobService;
    private String groupId;
    private int maxNotificationCount;
    private int mobileUploadInterval;
    private int uploadInterval;

    private PushConfig(PushConfig$Builder pushConfig$Builder) {
        int n8;
        String string2;
        int n9;
        this.closeJobService = n9 = PushConfig$Builder.access$000(pushConfig$Builder);
        this.checkInterval = n9 = PushConfig$Builder.access$100(pushConfig$Builder);
        this.uploadInterval = n9 = PushConfig$Builder.access$200(pushConfig$Builder);
        this.mobileUploadInterval = n9 = PushConfig$Builder.access$300(pushConfig$Builder);
        this.groupId = string2 = PushConfig$Builder.access$400(pushConfig$Builder);
        this.maxNotificationCount = n8 = PushConfig$Builder.access$500(pushConfig$Builder);
    }

    /* synthetic */ PushConfig(PushConfig$Builder pushConfig$Builder, PushConfig$1 pushConfig$1) {
        this(pushConfig$Builder);
    }

    public int getCheckInterval() {
        return this.checkInterval;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public int getMaxNotificationCount() {
        return this.maxNotificationCount;
    }

    public int getMobileUploadInterval() {
        return this.mobileUploadInterval;
    }

    public int getUploadInterval() {
        return this.uploadInterval;
    }

    public boolean isCloseJobService() {
        return this.closeJobService;
    }
}

