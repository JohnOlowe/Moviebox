/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.bean;

public class SelfDestroyInfo {
    public int destroy;
    public int interval;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SelfDestroyInfo{interval=");
        int n8 = this.interval;
        stringBuilder.append(n8);
        stringBuilder.append(", destroy=");
        n8 = this.destroy;
        stringBuilder.append(n8);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

