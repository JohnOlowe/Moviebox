/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import com.google.android.gms.tasks.OnFailureListener;
import com.transsion.room.helper.LocationPlaceHelper;

public final class j
implements OnFailureListener {
    public final void onFailure(Exception exception) {
        LocationPlaceHelper.d(exception);
    }
}

