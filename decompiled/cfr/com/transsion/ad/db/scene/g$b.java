/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.scene;

import androidx.room.e;
import com.transsion.ad.db.scene.AdSceneLimit;
import com.transsion.ad.db.scene.g;

class g$b
extends e {
    final /* synthetic */ g a;

    g$b(g g9) {
        this.a = g9;
    }

    protected String b() {
        return "UPDATE OR ABORT `ad_scene_limit_table` SET `sceneId` = ?,`lastDisplayAdDate` = ?,`lastDisplayAdTimestamp` = ?,`displayTimes` = ? WHERE `sceneId` = ?";
    }

    protected void d(z3.e e9, AdSceneLimit object) {
        String string2 = ((AdSceneLimit)object).getSceneId();
        int n8 = 1;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((AdSceneLimit)object).getSceneId();
            e9.j(n8, string2);
        }
        string2 = ((AdSceneLimit)object).getLastDisplayAdDate();
        n8 = 2;
        if (string2 == null) {
            e9.g(n8);
        } else {
            string2 = ((AdSceneLimit)object).getLastDisplayAdDate();
            e9.j(n8, string2);
        }
        long l8 = ((AdSceneLimit)object).getLastDisplayAdTimestamp();
        e9.c(3, l8);
        int n9 = ((AdSceneLimit)object).getDisplayTimes();
        long l9 = n9;
        int n10 = 4;
        e9.c(n10, l9);
        string2 = ((AdSceneLimit)object).getSceneId();
        n8 = 5;
        if (string2 == null) {
            e9.g(n8);
        } else {
            object = ((AdSceneLimit)object).getSceneId();
            e9.j(n8, (String)object);
        }
    }
}

