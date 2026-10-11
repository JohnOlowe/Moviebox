/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.manager;

import com.transsion.upgradesdk.bean.UpgradeInfo;

public interface UpgradeInfoCallback {
    public void onRequestFail(String var1);

    public void onRequestSuccess(UpgradeInfo var1);
}

