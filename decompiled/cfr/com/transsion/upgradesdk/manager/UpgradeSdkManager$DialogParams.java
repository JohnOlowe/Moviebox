/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.manager;

import android.app.Activity;
import com.transsion.upgradesdk.manager.UpgradeDialogCallback;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

public class UpgradeSdkManager$DialogParams {
    private WeakReference activityRef;
    public UpgradeDialogCallback callback;
    public Integer cancelButtonTextColor;
    public Integer confirmButtonTextColor;
    public int dialogStyle = 0;
    public boolean isManualClick;

    public UpgradeSdkManager$DialogParams(Activity activity, boolean bl, UpgradeDialogCallback upgradeDialogCallback) {
        WeakReference<Activity> weakReference;
        this.activityRef = weakReference = new WeakReference<Activity>(activity);
        this.isManualClick = bl;
        this.callback = upgradeDialogCallback;
    }

    public Activity getActivity() {
        Object object = this.activityRef;
        object = object != null ? (Activity)((Reference)object).get() : null;
        return object;
    }
}

