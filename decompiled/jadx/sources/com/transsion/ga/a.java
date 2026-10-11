package com.transsion.ga;

import com.transsion.athena.data.TrackData;

/* compiled from: source */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AthenaAnalytics f53309a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f53310b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TrackData f53311c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f53312d;

    public /* synthetic */ a(AthenaAnalytics athenaAnalytics, String str, TrackData trackData, long j11) {
        this.f53309a = athenaAnalytics;
        this.f53310b = str;
        this.f53311c = trackData;
        this.f53312d = j11;
    }

    public final void run() {
        this.f53309a.p(this.f53310b, this.f53311c, this.f53312d);
    }
}
