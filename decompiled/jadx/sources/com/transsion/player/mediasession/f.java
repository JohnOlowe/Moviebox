package com.transsion.player.mediasession;

import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import com.transsion.player.orplayer.g;
import ko.l0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f extends MediaSessionCompat.b {

    /* renamed from: i  reason: collision with root package name */
    public static final a f57284i = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    private final MediaSessionCompat f57285f;

    /* renamed from: g  reason: collision with root package name */
    private final MediaService f57286g;

    /* renamed from: h  reason: collision with root package name */
    private MediaItem f57287h;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public f(MediaSessionCompat mediaSessionCompat, MediaService mediaService) {
        Intrinsics.h(mediaService, "mediaService");
        this.f57285f = mediaSessionCompat;
        this.f57286g = mediaService;
    }

    private final void E(PlaybackStateCompat playbackStateCompat) {
        if (playbackStateCompat != null) {
            h.f57288a.o(this.f57286g, this.f57287h, Integer.valueOf(playbackStateCompat.getState()), this.f57285f);
        }
    }

    private final String F() {
        String simpleName = f.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final PlaybackStateCompat G(int i11) {
        long j11;
        Long position;
        MediaItem mediaItem = this.f57287h;
        if (mediaItem == null || (position = mediaItem.getPosition()) == null) {
            j11 = 0;
        } else {
            j11 = position.longValue();
        }
        PlaybackStateCompat a11 = new PlaybackStateCompat.d().b(775).c(i11, j11, 1.0f).a();
        MediaSessionCompat mediaSessionCompat = this.f57285f;
        if (mediaSessionCompat != null) {
            mediaSessionCompat.i(a11);
        }
        Intrinsics.e(a11);
        return a11;
    }

    public void A() {
        super.A();
        i iVar = i.f57297a;
        String F = F();
        iVar.a(F + " --> mediaSessionCallback --> onSkipToPrevious() -- 暂不处理该事件");
    }

    public void C() {
        super.C();
        i iVar = i.f57297a;
        String F = F();
        iVar.a(F + " --> mediaSessionCallback --> onStop()");
        G(1);
        g h11 = l0.f2391a.h();
        if (h11 != null) {
            h11.release();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: android.support.v4.media.session.PlaybackStateCompat} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r0v0 */
    /* JADX WARNING: type inference failed for: r0v11 */
    /* JADX WARNING: type inference failed for: r0v12 */
    /* JADX WARNING: type inference failed for: r0v13 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(java.lang.String r4, android.os.Bundle r5) {
        /*
            r3 = this;
            super.e(r4, r5)
            r0 = 0
            if (r5 == 0) goto L_0x000f
            java.lang.String r1 = "MediaItem"
            android.os.Parcelable r5 = r5.getParcelable(r1)
            com.transsion.player.mediasession.MediaItem r5 = (com.transsion.player.mediasession.MediaItem) r5
            goto L_0x0010
        L_0x000f:
            r5 = r0
        L_0x0010:
            r3.f57287h = r5
            java.lang.String r5 = "transsion_play"
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r5 == 0) goto L_0x0055
            android.support.v4.media.session.MediaSessionCompat r4 = r3.f57285f
            if (r4 == 0) goto L_0x004f
            android.support.v4.media.MediaMetadataCompat$b r5 = new android.support.v4.media.MediaMetadataCompat$b
            r5.<init>()
            com.transsion.player.mediasession.MediaItem r1 = r3.f57287h
            if (r1 == 0) goto L_0x002b
            java.lang.String r0 = r1.getMediaId()
        L_0x002b:
            java.lang.String r1 = "android.media.metadata.MEDIA_ID"
            android.support.v4.media.MediaMetadataCompat$b r5 = r5.c(r1, r0)
            com.transsion.player.mediasession.MediaItem r0 = r3.f57287h
            if (r0 == 0) goto L_0x0040
            java.lang.Long r0 = r0.getDuration()
            if (r0 == 0) goto L_0x0040
            long r0 = r0.longValue()
            goto L_0x0042
        L_0x0040:
            r0 = 0
        L_0x0042:
            java.lang.String r2 = "android.media.metadata.DURATION"
            android.support.v4.media.MediaMetadataCompat$b r5 = r5.b(r2, r0)
            android.support.v4.media.MediaMetadataCompat r5 = r5.a()
            r4.h(r5)
        L_0x004f:
            r4 = 3
            android.support.v4.media.session.PlaybackStateCompat r0 = r3.G(r4)
            goto L_0x0062
        L_0x0055:
            java.lang.String r5 = "transsion_pause"
            boolean r4 = kotlin.jvm.internal.Intrinsics.c(r4, r5)
            if (r4 == 0) goto L_0x0062
            r4 = 2
            android.support.v4.media.session.PlaybackStateCompat r0 = r3.G(r4)
        L_0x0062:
            r3.E(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.mediasession.f.e(java.lang.String, android.os.Bundle):void");
    }

    public void h() {
        super.h();
        i iVar = i.f57297a;
        String F = F();
        iVar.a(F + " --> mediaSessionCallback --> onPause()");
        E(G(2));
        g h11 = l0.f2391a.h();
        if (h11 != null) {
            h11.pause();
        }
    }

    public void i() {
        super.i();
        i iVar = i.f57297a;
        String F = F();
        iVar.a(F + " --> mediaSessionCallback --> onPlay()");
        E(G(3));
        g h11 = l0.f2391a.h();
        if (h11 != null) {
            h11.play();
        }
    }

    public void s(long j11) {
        super.s(j11);
        MediaItem mediaItem = this.f57287h;
        if (mediaItem != null) {
            mediaItem.setPosition(Long.valueOf(j11));
        }
        i iVar = i.f57297a;
        String F = F();
        MediaItem mediaItem2 = this.f57287h;
        iVar.a(F + " --> mediaSessionCallback --> onSeekTo() --> mediaItem = " + mediaItem2);
        g h11 = l0.f2391a.h();
        if (h11 != null) {
            h11.seekTo(j11);
        }
    }

    public void z() {
        super.z();
        i iVar = i.f57297a;
        String F = F();
        iVar.a(F + " --> mediaSessionCallback --> onSkipToNext() -- 暂不处理该事件");
    }
}
