package com.transsion.player.exo;

import android.app.Notification;
import android.app.PendingIntent;
import androidx.media3.common.util.a1;
import androidx.media3.exoplayer.offline.DownloadManager;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.scheduler.PlatformScheduler;
import co.a;
import com.transsion.player.R$mipmap;
import com.transsion.player.R$string;
import f2.f;
import java.util.List;

/* compiled from: source */
public class DemoDownloadService extends DownloadService {
    public DemoDownloadService() {
        super(0, 1000, "download_channel", R$string.exo_download_notification_channel_name, 0);
    }

    /* access modifiers changed from: protected */
    public DownloadManager m() {
        DownloadManager h11 = a.h(this);
        a.i(this);
        return h11;
    }

    /* access modifiers changed from: protected */
    public Notification n(List list, int i11) {
        return a.i(this).b(this, R$mipmap.player_ic_download, (PendingIntent) null, (String) null, list, i11);
    }

    /* access modifiers changed from: protected */
    public f q() {
        if (a1.f11692a >= 21) {
            return new PlatformScheduler(this, 1);
        }
        return null;
    }
}
