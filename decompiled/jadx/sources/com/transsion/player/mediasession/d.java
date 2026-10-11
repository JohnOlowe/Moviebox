package com.transsion.player.mediasession;

import android.support.v4.media.session.MediaControllerCompat;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class d implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaItem f57283a;

    public /* synthetic */ d(MediaItem mediaItem) {
        this.f57283a = mediaItem;
    }

    public final Object invoke(Object obj) {
        return MediaBrowserCompatHelper.s(this.f57283a, (MediaControllerCompat.e) obj);
    }
}
