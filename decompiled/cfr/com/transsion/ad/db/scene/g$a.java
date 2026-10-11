/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import com.transsion.ad.db.scene.AdSceneLimit;
import com.transsion.ad.db.scene.g;
import z3.e;

class g$a
extends androidx.room.g {
    final /* synthetic */ g a;

    g$a(g g9) {
        this.a = g9;
    }

    protected String b() {
        return "INSERT OR REPLACE INTO `ad_scene_limit_table` (`sceneId`,`lastDisplayAdDate`,`lastDisplayAdTimestamp`,`displayTimes`) VALUES (?,?,?,?)";
    }

    protected void f(e e9, AdSceneLimit adSceneLimit) {
        String string2 = adSceneLimit.getSceneId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = adSceneLimit.getSceneId();
            e9.j(n8, string2);
        }
        string2 = adSceneLimit.getLastDisplayAdDate();
        n8 = 2;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = adSceneLimit.getLastDisplayAdDate();
            e9.j(n8, string2);
        }
        long l8 = adSceneLimit.getLastDisplayAdTimestamp();
        e9.c(3, l8);
        long l9 = adSceneLimit.getDisplayTimes();
        e9.c(4, l9);
    }
}

