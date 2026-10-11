/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.operation;

import java.io.Serializable;

public final class OperationBean
implements Serializable {
    private int disable;
    private int enable;
    private boolean status = true;
    private int type;

    public OperationBean(int n8, int n9, int n10) {
        this.type = n8;
        this.enable = n9;
        this.disable = n10;
    }

    public final int getDisable() {
        return this.disable;
    }

    public final int getEnable() {
        return this.enable;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public final int getType() {
        return this.type;
    }

    public final void setDisable(int n8) {
        this.disable = n8;
    }

    public final void setEnable(int n8) {
        this.enable = n8;
    }

    public final void setStatus(boolean bl) {
        this.status = bl;
    }

    public final void setType(int n8) {
        this.type = n8;
    }
}

