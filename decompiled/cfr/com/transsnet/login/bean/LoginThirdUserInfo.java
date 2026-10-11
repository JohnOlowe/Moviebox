/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.bean;

import com.transsnet.loginapi.bean.UserInfo;
import java.io.Serializable;

public final class LoginThirdUserInfo
extends UserInfo
implements Serializable {
    private boolean reg;

    public final boolean getReg() {
        return this.reg;
    }

    public final void setReg(boolean bl) {
        this.reg = bl;
    }
}

