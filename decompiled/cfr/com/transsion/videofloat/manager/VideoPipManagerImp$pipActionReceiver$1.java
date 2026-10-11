/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videofloat.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.transsion.videofloat.manager.VideoPipManagerImp;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class VideoPipManagerImp$pipActionReceiver$1
extends BroadcastReceiver {
    final /* synthetic */ VideoPipManagerImp a;

    VideoPipManagerImp$pipActionReceiver$1(VideoPipManagerImp videoPipManagerImp) {
        this.a = videoPipManagerImp;
    }

    public void onReceive(Context object, Intent object2) {
        boolean bl;
        object = lg.a.a;
        Object object3 = VideoPipManagerImp.t(this.a);
        CharSequence charSequence = object2 != null ? ((Intent)object2).getAction() : null;
        String[] stringArray = new StringBuilder();
        stringArray.append((String)object3);
        stringArray.append(" --pipActionReceiver action:");
        stringArray.append((String)charSequence);
        stringArray = stringArray.toString();
        int n8 = 4;
        charSequence = "VideoFloat-pip";
        object3 = object;
        a$a.v((a$a)object, (String)charSequence, (String)stringArray, false, n8, null);
        if (object2 != null && (bl = Intrinsics.c(object3 = ((Intent)object2).getAction(), charSequence = "pip_action_control"))) {
            boolean bl2 = ((Intent)object2).getIntExtra("control_type", 0);
            object3 = VideoPipManagerImp.t(this.a);
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object3);
            ((StringBuilder)charSequence).append(" --pipActionReceiver controlType:");
            ((StringBuilder)charSequence).append(bl2 ? 1 : 0);
            object3 = ((StringBuilder)charSequence).toString();
            stringArray = new String[]{object3};
            n8 = 4;
            charSequence = "VideoFloat-pip";
            object3 = object;
            a$a.r((a$a)object, (String)charSequence, stringArray, false, n8, null);
            boolean bl3 = true;
            if (bl2 != bl3) {
                boolean bl4 = 2 != 0;
                if (bl2 != bl4) {
                    boolean bl5 = 3 != 0;
                    if (bl2 == bl5) {
                        object = this.a;
                        VideoPipManagerImp.r((VideoPipManagerImp)object, false);
                    }
                } else {
                    object2 = this.a;
                    VideoPipManagerImp.r((VideoPipManagerImp)object2, bl3);
                }
            } else {
                object = this.a;
                VideoPipManagerImp.v((VideoPipManagerImp)object);
            }
        }
    }
}

