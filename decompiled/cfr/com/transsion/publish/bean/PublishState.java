/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.bean;

import com.transsion.publish.bean.PublishState$a;
import java.io.Serializable;

public final class PublishState
implements Serializable {
    public static final PublishState$a Companion;
    public static final int HIDE = 2;
    public static final int SHOW = 1;
    private int state;

    static {
        PublishState$a publishState$a;
        Companion = publishState$a = new PublishState$a(null);
    }

    public PublishState(int n8) {
        this.state = n8;
    }

    public final int getState() {
        return this.state;
    }

    public final void setState(int n8) {
        this.state = n8;
    }
}

