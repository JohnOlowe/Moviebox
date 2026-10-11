/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.exo;

import android.app.Notification;
import androidx.media3.common.util.a1;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.offline.k;
import androidx.media3.exoplayer.scheduler.PlatformScheduler;
import co.a;
import com.transsion.player.R$mipmap;
import com.transsion.player.R$string;
import f2.f;
import java.util.List;

public class DemoDownloadService
extends DownloadService {
    public DemoDownloadService() {
        int n8 = R$string.exo_download_notification_channel_name;
        super(0, 1000L, "download_channel", n8, 0);
    }

    protected DownloadManager m() {
        DownloadManager downloadManager = a.h(this);
        a.i(this);
        return downloadManager;
    }

    protected Notification n(List list2, int n8) {
        k k8 = a.i(this);
        int n9 = R$mipmap.player_ic_download;
        return k8.b(this, n9, null, null, list2, n8);
    }

    protected f q() {
        PlatformScheduler platformScheduler;
        int n8 = a1.a;
        int n9 = 21;
        if (n8 >= n9) {
            n9 = 1;
            platformScheduler = new PlatformScheduler(this, n9);
        } else {
            n8 = 0;
            platformScheduler = null;
        }
        return platformScheduler;
    }
}

