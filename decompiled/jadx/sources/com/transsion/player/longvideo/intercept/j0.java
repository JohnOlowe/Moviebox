package com.transsion.player.longvideo.intercept;

import com.transsion.baselib.db.video.PlaybackRecordTable;
import com.transsion.player.ui.longvideo.a;
import ho.j;

/* compiled from: source */
public final /* synthetic */ class j0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoContentInterceptManager f57031a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f57032b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PlaybackRecordTable f57033c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j f57034d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ d f57035e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ a f57036f;

    public /* synthetic */ j0(VideoContentInterceptManager videoContentInterceptManager, int i11, PlaybackRecordTable playbackRecordTable, j jVar, d dVar, a aVar) {
        this.f57031a = videoContentInterceptManager;
        this.f57032b = i11;
        this.f57033c = playbackRecordTable;
        this.f57034d = jVar;
        this.f57035e = dVar;
        this.f57036f = aVar;
    }

    public final void run() {
        VideoContentInterceptManager.k(this.f57031a, this.f57032b, this.f57033c, this.f57034d, this.f57035e, this.f57036f);
    }
}
