/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.feedback.bean;

import java.io.Serializable;
import java.util.List;

public final class RequestFeedbackEntity
implements Serializable {
    private String content;
    private String email;
    private List imageUrl;
    private String logId;
    private String pageName;
    private String subjectId;
    private String tempBucket;
    private String uid;
    private String whatsApp;

    public final String getContent() {
        return this.content;
    }

    public final String getEmail() {
        return this.email;
    }

    public final List getImageUrl() {
        return this.imageUrl;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getTempBucket() {
        return this.tempBucket;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getWhatsApp() {
        return this.whatsApp;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setEmail(String string2) {
        this.email = string2;
    }

    public final void setImageUrl(List list2) {
        this.imageUrl = list2;
    }

    public final void setLogId(String string2) {
        this.logId = string2;
    }

    public final void setPageName(String string2) {
        this.pageName = string2;
    }

    public final void setSubjectId(String string2) {
        this.subjectId = string2;
    }

    public final void setTempBucket(String string2) {
        this.tempBucket = string2;
    }

    public final void setUid(String string2) {
        this.uid = string2;
    }

    public final void setWhatsApp(String string2) {
        this.whatsApp = string2;
    }
}

