/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.transsion.publish.adapter.b0;
import com.transsion.publish.adapter.x;
import com.transsion.publish.api.AudioEntity;
import com.transsion.publish.ui.SelectMusicActivity;
import com.transsion.publish.ui.d1;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;
import mp.d;

public final class SelectMusicActivity$b
implements x {
    final /* synthetic */ SelectMusicActivity a;

    SelectMusicActivity$b(SelectMusicActivity selectMusicActivity) {
        this.a = selectMusicActivity;
    }

    public static /* synthetic */ void b(SelectMusicActivity selectMusicActivity, AudioEntity audioEntity, MediaPlayer mediaPlayer) {
        SelectMusicActivity$b.c(selectMusicActivity, audioEntity, mediaPlayer);
    }

    private static final void c(SelectMusicActivity object, AudioEntity audioEntity, MediaPlayer iterator) {
        int n8;
        iterator = SelectMusicActivity.l0((SelectMusicActivity)object);
        int n9 = -1;
        if (iterator != null && (iterator = ((b0)((Object)iterator)).h()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            int n10 = 0;
            n8 = n9;
            while (bl = iterator.hasNext()) {
                Object object2 = iterator.next();
                int n11 = n10 + 1;
                if (n10 < 0) {
                    CollectionsKt.u();
                }
                if (bl = Intrinsics.c(audioEntity, object2 = (AudioEntity)object2)) {
                    n8 = n10;
                }
                n10 = n11;
            }
        } else {
            n8 = n9;
        }
        if (n8 != n9) {
            audioEntity.setPlay(false);
            object = SelectMusicActivity.l0((SelectMusicActivity)object);
            if (object != null) {
                ((RecyclerView$Adapter)object).notifyItemChanged(n8);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(AudioEntity object) {
        Exception exception2;
        Object object2;
        block6: {
            d d9;
            Object object3;
            boolean bl;
            Object object4;
            block5: {
                object2 = "info";
                Intrinsics.h(object, (String)object2);
                try {
                    object2 = this.a;
                    object2 = SelectMusicActivity.k0((SelectMusicActivity)object2);
                    if (object2 != null) break block5;
                    object2 = this.a;
                    object4 = new d();
                    SelectMusicActivity.s0((SelectMusicActivity)object2, (d)object4);
                }
                catch (Exception exception2) {
                    break block6;
                }
            }
            object2 = this.a;
            boolean bl2 = Intrinsics.c(object2 = SelectMusicActivity.n0((SelectMusicActivity)object2), object4 = ((AudioEntity)object).getLocalPath());
            if (bl2) {
                object2 = this.a;
                if ((object2 = SelectMusicActivity.k0((SelectMusicActivity)object2)) != null && (bl2 = ((d)object2).b()) == (bl = true)) {
                    object = this.a;
                    if ((object = SelectMusicActivity.k0((SelectMusicActivity)object)) == null) return;
                    ((d)object).c();
                    return;
                }
            }
            if ((object2 = ((AudioEntity)object).getLocalPath()) != null && (object3 = SelectMusicActivity.o0((SelectMusicActivity)(object4 = this.a))) != null && (object3 = ((View)object3).getContext()) != null && (d9 = SelectMusicActivity.k0((SelectMusicActivity)object4)) != null) {
                d1 d12 = new d1((SelectMusicActivity)object4, (AudioEntity)object);
                bl = false;
                object4 = null;
                d9.d((Context)object3, (String)object2, false, d12);
            }
            object2 = this.a;
            object = ((AudioEntity)object).getLocalPath();
            SelectMusicActivity.t0((SelectMusicActivity)object2, (String)object);
            return;
        }
        String string2 = exception2.getMessage();
        if (string2 == null) return;
        object2 = lg.a.a;
        int n8 = 4;
        String string3 = "audioTAG";
        Object var7_11 = null;
        a$a.f((a$a)object2, string3, string2, false, n8, null);
    }
}

