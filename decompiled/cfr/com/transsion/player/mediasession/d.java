/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.mediasession;

import android.support.v4.media.session.MediaControllerCompat$e;
import com.transsion.player.mediasession.MediaBrowserCompatHelper;
import com.transsion.player.mediasession.MediaItem;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ MediaItem a;

    public /* synthetic */ d(MediaItem mediaItem) {
        this.a = mediaItem;
    }

    public final Object invoke(Object object) {
        MediaItem mediaItem = this.a;
        object = (MediaControllerCompat$e)object;
        return MediaBrowserCompatHelper.b(mediaItem, (MediaControllerCompat$e)object);
    }
}

