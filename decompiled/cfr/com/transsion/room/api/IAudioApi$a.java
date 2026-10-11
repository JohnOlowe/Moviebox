/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.api;

import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.room.api.IAudioApi;

public abstract class IAudioApi$a {
    public static /* synthetic */ void a(IAudioApi object, AudioBean audioBean, boolean bl, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                bl = true;
            }
            object.d(audioBean, bl);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
        throw object;
    }
}

