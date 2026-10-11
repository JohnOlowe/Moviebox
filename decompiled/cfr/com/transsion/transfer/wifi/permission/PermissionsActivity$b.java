/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.permission;

import android.app.Activity;
import androidx.activity.u;
import com.transsion.transfer.wifi.permission.PermissionsActivity;
import com.transsion.transfer.wifi.permission.d;
import java.util.List;

public final class PermissionsActivity$b
extends u {
    final /* synthetic */ PermissionsActivity a;

    PermissionsActivity$b(PermissionsActivity permissionsActivity) {
        this.a = permissionsActivity;
        super(true);
    }

    public void handleOnBackPressed() {
        Object object = d.a;
        List list2 = PermissionsActivity.G0(this.a);
        boolean bl = ((d)object).g(list2);
        if (bl) {
            object = this.a;
            int n8 = -1;
            ((Activity)object).setResult(n8);
        } else {
            object = this.a;
            boolean bl2 = false;
            list2 = null;
            ((Activity)object).setResult(0);
        }
        this.a.finish();
    }
}

