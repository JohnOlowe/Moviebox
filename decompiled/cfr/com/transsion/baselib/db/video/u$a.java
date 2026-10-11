/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.g;
import com.transsion.baselib.db.video.UGCCollectionVideoGroup;
import com.transsion.baselib.db.video.u;
import ij.b;
import java.util.ArrayList;
import z3.e;

class u$a
extends g {
    final /* synthetic */ u a;

    u$a(u u8) {
        this.a = u8;
    }

    protected String b() {
        return "INSERT OR REPLACE INTO `ugc_collection_video_group` (`collectionId`,`ugcVideoIds`) VALUES (?,?)";
    }

    protected void f(e e9, UGCCollectionVideoGroup object) {
        Object object2 = ((UGCCollectionVideoGroup)object).getCollectionId();
        int n8 = 1;
        if (object2 == null) {
            e9.g(n8);
        } else {
            object2 = ((UGCCollectionVideoGroup)object).getCollectionId();
            e9.j(n8, (String)object2);
        }
        object2 = u.i(this.a);
        object = ((UGCCollectionVideoGroup)object).getUgcVideoIds();
        object = ((b)object2).a((ArrayList)object);
        int n9 = 2;
        if (object == null) {
            e9.g(n9);
        } else {
            e9.j(n9, (String)object);
        }
    }
}

