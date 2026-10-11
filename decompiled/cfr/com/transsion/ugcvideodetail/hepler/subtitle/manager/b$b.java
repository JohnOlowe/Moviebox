/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.hepler.subtitle.manager;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.ugcvideodetail.hepler.subtitle.manager.b;
import kotlin.jvm.functions.Function1;

public abstract class b$b {
    public static /* synthetic */ void a(b object, DownloadBean downloadBean, Function1 function1, int n8, Object object2) {
        if (object2 == null) {
            if ((n8 &= 2) != 0) {
                function1 = null;
            }
            object.e(downloadBean, function1);
            return;
        }
        object = new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onVideoPageInNet2CheckSubtitle");
        throw object;
    }
}

