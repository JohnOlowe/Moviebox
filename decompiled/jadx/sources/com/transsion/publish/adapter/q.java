package com.transsion.publish.adapter;

import android.media.MediaPlayer;
import kotlin.jvm.internal.Ref;

/* compiled from: source */
public final /* synthetic */ class q implements MediaPlayer.OnCompletionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f59311a;

    public /* synthetic */ q(Ref.ObjectRef objectRef) {
        this.f59311a = objectRef;
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        r.s(this.f59311a, mediaPlayer);
    }
}
