/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.player.orplayer.a;
import com.transsion.player.orplayer.b;
import com.transsion.player.orplayer.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import oo.e;
import t1.j;
import t1.k;

public final class c
implements AudioManager.OnAudioFocusChangeListener {
    private final d a;
    private final Function1 b;
    private String c;
    private final AudioManager d;
    private boolean e;
    private boolean f;
    private boolean g;
    private AudioFocusRequest h;

    public c(d object, Function1 object2) {
        Intrinsics.h(object, "player");
        Intrinsics.h(object2, "callback");
        this.a = object;
        this.b = object2;
        this.c = "AudioFocusHelper";
        object = ((Context)Utils.a()).getApplicationContext().getSystemService("audio");
        Intrinsics.f(object, "null cannot be cast to non-null type android.media.AudioManager");
        this.d = object = (AudioManager)object;
        Object object3 = oo.e.a;
        String string2 = this.c;
        object = new StringBuilder();
        object2 = "AudioFocusHelper orPlayer ";
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(this);
        String string3 = ((StringBuilder)object).toString();
        int n8 = 4;
        oo.e.b((e)object3, string2, string3, false, n8, null);
        int bl = Build.VERSION.SDK_INT;
        int n9 = 26;
        if (bl >= n9) {
            boolean bl2 = true;
            object2 = t1.a.a(bl2 ? 1 : 0);
            object3 = new AudioAttributes.Builder();
            ((AudioAttributes.Builder)object3).setUsage(14);
            int n10 = 2;
            ((AudioAttributes.Builder)object3).setContentType(n10);
            object3 = ((AudioAttributes.Builder)object3).build();
            t1.b.a((AudioFocusRequest.Builder)object2, (AudioAttributes)object3);
            com.transsion.player.orplayer.a.a((AudioFocusRequest.Builder)object2, bl2);
            com.google.android.exoplayer2.d.a((AudioFocusRequest.Builder)object2, this);
            this.h = object = t1.e.a((AudioFocusRequest.Builder)object2);
        }
    }

    public static /* synthetic */ void a(c c9, int n8) {
        com.transsion.player.orplayer.c.d(c9, n8);
    }

    private final void c(int n8) {
        e e9 = oo.e.a;
        String string2 = this.c;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("handleAudioFocusChange ------------ ");
        ((StringBuilder)object).append(this);
        ((StringBuilder)object).append(", focusChange = ");
        ((StringBuilder)object).append(n8);
        String string3 = ((StringBuilder)object).toString();
        int n9 = 4;
        boolean bl = false;
        StringBuilder stringBuilder = null;
        object = e9;
        oo.e.b(e9, string2, string3, false, n9, null);
        int n10 = -3;
        float f9 = 1.0f;
        if (n8 != n10) {
            n10 = -2;
            string2 = ", isUserPause = ";
            if (n8 != n10 && n8 != (n10 = -1)) {
                n10 = 1;
                if (n8 == n10 || n8 == (n10 = 2)) {
                    string3 = this.c;
                    n10 = this.e ? 1 : 0;
                    bl = this.f;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("handleAudioFocusChange GAIN, focusChange = ");
                    stringBuilder2.append(n8);
                    stringBuilder2.append("\uff0c mStartRequested = ");
                    stringBuilder2.append(n10 != 0);
                    stringBuilder2.append(string2);
                    stringBuilder2.append(bl);
                    Object object2 = stringBuilder2.toString();
                    n9 = 4;
                    bl = false;
                    stringBuilder = null;
                    object = e9;
                    string2 = string3;
                    string3 = object2;
                    oo.e.b(e9, string2, (String)object2, false, n9, null);
                    object2 = this.b;
                    object = Boolean.FALSE;
                    object2.invoke(object);
                    n8 = this.e ? 1 : 0;
                    if (n8 != 0 && (n8 = (int)(this.f ? 1 : 0)) == 0) {
                        object2 = this.a;
                        object2.play();
                    }
                    if ((n8 = (int)((object2 = this.a).isMute() ? 1 : 0)) == 0) {
                        object2 = this.a;
                        object2.setVolume(f9);
                    }
                }
            } else {
                string3 = this.c;
                n10 = this.f ? 1 : 0;
                stringBuilder = new StringBuilder();
                String string4 = "handleAudioFocusChange LOSS, focusChange = ";
                stringBuilder.append(string4);
                stringBuilder.append(n8);
                stringBuilder.append(string2);
                stringBuilder.append(n10 != 0);
                Object object3 = stringBuilder.toString();
                n9 = 4;
                bl = false;
                stringBuilder = null;
                object = e9;
                string2 = string3;
                string3 = object3;
                oo.e.i(e9, string2, (String)object3, false, n9, null);
                object3 = this.b;
                object = Boolean.TRUE;
                object3.invoke(object);
                n8 = this.g ? 1 : 0;
                if (n8 != 0) {
                    object3 = this.a;
                    object3.pause();
                }
            }
        } else {
            n10 = this.g ? 1 : 0;
            if (n10 != 0 && (n10 = (int)((object = this.a).isMute() ? 1 : 0)) == 0) {
                string2 = this.c;
                object = new StringBuilder();
                ((StringBuilder)object).append("handleAudioFocusChange AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK, focusChange = ");
                ((StringBuilder)object).append(n8);
                string3 = ((StringBuilder)object).toString();
                n9 = 4;
                bl = false;
                stringBuilder = null;
                object = e9;
                oo.e.b(e9, string2, string3, false, n9, null);
                d d9 = this.a;
                d9.setVolume(f9);
            }
        }
    }

    private static final void d(c c9, int n8) {
        c9.c(n8);
    }

    public final void b() {
        Object object = oo.e.a;
        Object object2 = this.c;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("abandonFocus ");
        charSequence.append(this);
        charSequence = charSequence.toString();
        int n8 = 4;
        oo.e.b((e)object, (String)object2, (String)charSequence, false, n8, null);
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 26;
        if (n9 >= n10) {
            object = this.h;
            if (object != null) {
                object2 = this.d;
                j.a((AudioManager)object2, (AudioFocusRequest)object);
            }
        } else {
            object = this.d;
            ((AudioManager)object).abandonAudioFocus(this);
        }
        this.e = false;
    }

    public final void e() {
        e e9 = oo.e.a;
        String string2 = this.c;
        Object object = new StringBuilder();
        ((StringBuilder)object).append("requestFocus ");
        ((StringBuilder)object).append(this);
        String string3 = ((StringBuilder)object).toString();
        int n8 = 4;
        StringBuilder stringBuilder = null;
        object = e9;
        oo.e.b(e9, string2, string3, false, n8, null);
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 26;
        int n11 = 1;
        string3 = "requestFocus, result:";
        if (n9 >= n10) {
            object = this.h;
            if (object != null) {
                n9 = k.a(this.d, (AudioFocusRequest)object);
                string2 = this.c;
                stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(n9);
                string3 = stringBuilder.toString();
                n8 = 4;
                stringBuilder = null;
                object = e9;
                oo.e.b(e9, string2, string3, false, n8, null);
            }
        } else {
            object = this.d;
            n10 = 3;
            n9 = ((AudioManager)object).requestAudioFocus(this, n10, n11);
            string2 = this.c;
            stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(n9);
            string3 = stringBuilder.toString();
            n8 = 4;
            stringBuilder = null;
            object = e9;
            oo.e.b(e9, string2, string3, false, n8, null);
        }
        this.e = n11;
    }

    public final void f(boolean bl) {
        this.g = bl;
    }

    public final void g(boolean bl) {
        this.f = bl;
    }

    public void onAudioFocusChange(int n8) {
        b b9 = new b(this, n8);
        ThreadUtils.k(b9);
    }
}

