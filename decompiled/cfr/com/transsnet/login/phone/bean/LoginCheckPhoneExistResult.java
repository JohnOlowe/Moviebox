/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone.bean;

import java.io.Serializable;

public final class LoginCheckPhoneExistResult
implements Serializable {
    private boolean exists;
    private boolean hasPassword;
    private boolean reset;

    public final boolean getExists() {
        return this.exists;
    }

    public final boolean getHasPassword() {
        return this.hasPassword;
    }

    public final boolean getReset() {
        return this.reset;
    }

    public final void setExists(boolean bl) {
        this.exists = bl;
    }

    public final void setHasPassword(boolean bl) {
        this.hasPassword = bl;
    }

    public final void setReset(boolean bl) {
        this.reset = bl;
    }
}

