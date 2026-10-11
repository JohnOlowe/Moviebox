/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.loginapi.bean;

import java.io.Serializable;

public abstract class SearchFilter
implements Serializable {
    private static final long serialVersionUID = 1L;

    public abstract char getAlpha(String var1);

    public abstract String getFullSpell(String var1);

    public abstract String getInputString(String var1);
}

