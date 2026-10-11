/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.fragment;

import ao.e;
import com.therouter.TheRouter;
import com.transsion.audio.adapter.c;
import com.transsion.audio.adapter.c$a;
import com.transsion.audio.fragment.RecentListFragment;
import com.transsion.audio.player.AudioPlayer;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.room.api.IAudioApi;
import kotlin.jvm.internal.Intrinsics;

public final class RecentListFragment$b
implements c$a {
    final /* synthetic */ RecentListFragment a;
    final /* synthetic */ c b;

    RecentListFragment$b(RecentListFragment recentListFragment, c c9) {
        this.a = recentListFragment;
        this.b = c9;
    }

    public void a(AudioBean audioBean) {
        Intrinsics.h(audioBean, "item");
        RecentListFragment recentListFragment = this.a;
        c c9 = this.b;
        RecentListFragment.d0(recentListFragment, c9, audioBean);
    }

    public void b(AudioBean audioBean) {
        Object object;
        Intrinsics.h(audioBean, "item");
        Object object2 = AudioPlayer.i.a();
        boolean n8 = ((AudioPlayer)object2).y(audioBean);
        boolean bl = true;
        long l8 = 0L;
        Object object3 = IAudioApi.class;
        int n9 = 3;
        String string2 = null;
        if (n8) {
            int n10 = audioBean.getStatus();
            if (n10 == n9) {
                RecentListFragment.e0(this.a).set(bl);
                int n11 = 4;
                audioBean.setStatus(n11);
                object2 = new Object[]{};
                object2 = (IAudioApi)TheRouter.d(object3, (Object[])object2);
                if (object2 != null) {
                    object2.stop();
                }
            } else {
                RecentListFragment.e0(this.a).set(false);
                audioBean.setStatus(n9);
                object2 = new Object[]{};
                object2 = (IAudioApi)TheRouter.d(object3, (Object[])object2);
                if (object2 != null) {
                    object2.prepare();
                }
            }
        } else {
            long l9;
            object2 = audioBean.getReadProcess();
            long l10 = object2 != null ? (Long)object2 : l8;
            long l11 = l10 - (l9 = (object2 = audioBean.getDuration()) != null ? (Long)object2 : -500L);
            long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (l12 < 0) {
                bl = false;
                object = null;
            }
            int n12 = audioBean.getStatus();
            int n13 = 6;
            if (n12 == n13 || bl) {
                object2 = l8;
                audioBean.setReadProcess((Long)object2);
            }
            RecentListFragment.e0(this.a).set(false);
            audioBean.setStatus(n9);
            object2 = new Object[]{};
            object2 = (IAudioApi)TheRouter.d((Class)object3, (Object[])object2);
            if (object2 != null) {
                object2.d(audioBean, false);
            }
        }
        object2 = this.a;
        object = audioBean.getReadProcess();
        if (object != null) {
            l8 = (Long)object;
        }
        String string3 = audioBean.getAudioUrl();
        string2 = audioBean.getAudioUrl();
        object3 = object;
        object = new e(string3, string2, 0, null, null, 28, null);
        ((RecentListFragment)object2).onProgress(l8, (e)object);
    }
}

