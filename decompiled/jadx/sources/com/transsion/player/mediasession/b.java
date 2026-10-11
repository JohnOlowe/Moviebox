package com.transsion.player.mediasession;

import android.support.v4.media.session.MediaControllerCompat;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaItem f57282a;

    public /* synthetic */ b(MediaItem mediaItem) {
        this.f57282a = mediaItem;
    }

    public final Object invoke(Object obj) {
        return MediaBrowserCompatHelper.u(this.f57282a, (MediaControllerCompat.e) obj);
    }
}
