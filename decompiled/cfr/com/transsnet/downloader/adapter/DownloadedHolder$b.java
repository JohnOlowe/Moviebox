/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import ao.e;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.adapter.DownloadedHolder;
import java.lang.ref.SoftReference;

public final class DownloadedHolder$b
extends aq.e {
    final /* synthetic */ AudioBean b;
    final /* synthetic */ DownloadBean c;
    final /* synthetic */ DownloadedHolder d;

    DownloadedHolder$b(AudioBean audioBean, DownloadBean downloadBean, DownloadedHolder downloadedHolder, SoftReference softReference) {
        this.b = audioBean;
        this.c = downloadBean;
        this.d = downloadedHolder;
        super(softReference);
    }

    public void onCompletion(e object) {
        object = this.b;
        int n8 = 6;
        ((AudioBean)object).setStatus(n8);
        this.c.setAudioStatus(n8);
        object = this.d;
        SoftReference softReference = this.a();
        AudioBean audioBean = this.b;
        String string2 = this.c.getResourceId();
        if (string2 == null) {
            string2 = this.c.getUrl();
        }
        DownloadedHolder.x((DownloadedHolder)object, softReference, audioBean, string2);
    }

    public void onProgress(long l8, e object) {
        object = this.b;
        Object object2 = l8;
        ((AudioBean)object).setReadProcess((Long)object2);
        object2 = this.d;
        SoftReference softReference = this.a();
        object = this.b;
        String string2 = this.c.getResourceId();
        if (string2 == null) {
            string2 = this.c.getUrl();
        }
        DownloadedHolder.x((DownloadedHolder)object2, softReference, (AudioBean)object, string2);
    }

    public void onVideoPause(e object) {
        object = this.b;
        int n8 = 4;
        ((AudioBean)object).setStatus(n8);
        this.c.setAudioStatus(n8);
        object = this.d;
        SoftReference softReference = this.a();
        AudioBean audioBean = this.b;
        String string2 = this.c.getResourceId();
        if (string2 == null) {
            string2 = this.c.getUrl();
        }
        DownloadedHolder.x((DownloadedHolder)object, softReference, audioBean, string2);
    }

    public void onVideoStart(e object) {
        Object object2;
        long l8;
        long l9;
        long l10;
        long l11;
        object = this.b;
        int n8 = 3;
        ((AudioBean)object).setStatus(n8);
        this.c.setAudioStatus(n8);
        object = this.b.getDuration();
        if (object != null && (l11 = (l10 = (l9 = ((Long)object).longValue()) - (l8 = 0L)) == 0L ? 0 : (l10 < 0L ? -1 : 1)) == false) {
            object = this.b;
            object2 = DownloadedHolder.t(this.d);
            if (object2 != null) {
                l9 = object2.e();
                object2 = l9;
            } else {
                n8 = 0;
                object2 = null;
            }
            ((AudioBean)object).setDuration((Long)object2);
        }
        object = this.d;
        object2 = this.a();
        AudioBean audioBean = this.b;
        String string2 = this.c.getResourceId();
        if (string2 == null) {
            string2 = this.c.getUrl();
        }
        DownloadedHolder.x((DownloadedHolder)object, (SoftReference)object2, audioBean, string2);
    }
}

