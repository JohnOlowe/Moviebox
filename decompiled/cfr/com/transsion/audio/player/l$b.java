/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import com.aliyun.player.IPlayer$OnLoadingStatusListener;
import com.transsion.audio.player.l;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import lg.a;
import lg.a$a;

public final class l$b
implements IPlayer$OnLoadingStatusListener {
    final /* synthetic */ l a;

    l$b(l l8) {
        this.a = l8;
    }

    public void onLoadingBegin() {
        Object object = lg.a.a;
        String string2 = l.n(this.a);
        int n8 = 4;
        String string3 = "onLoadingBegin--->";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = l.m(this.a);
        if (object != null) {
            int n9 = 1;
            string3 = null;
            f$a.j((f)object, null, n9, null);
        }
    }

    public void onLoadingEnd() {
        Object object = lg.a.a;
        String string2 = l.n(this.a);
        int n8 = 4;
        String string3 = "onLoadingEnd----->";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = l.m(this.a);
        if (object != null) {
            int n9 = 1;
            string3 = null;
            f$a.l((f)object, null, n9, null);
        }
    }

    public void onLoadingProgress(int n8, float f9) {
        Object object = lg.a.a;
        Object object2 = l.n(this.a);
        CharSequence charSequence = new StringBuilder();
        charSequence.append("onLoadingProgress percent:");
        charSequence.append(n8);
        charSequence.append(",netSpeed:");
        charSequence.append(f9);
        charSequence = charSequence.toString();
        int n9 = 4;
        int n10 = 0;
        a$a.f((a$a)object, (String)object2, (String)charSequence, false, n9, null);
        object = this.a;
        object2 = l.m((l)object);
        if (object2 != null) {
            n10 = 4;
            n9 = 0;
            f$a.n((f)object2, n8, f9, null, n10, null);
        }
    }
}

