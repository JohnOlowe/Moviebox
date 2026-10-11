/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.preload;

import android.os.BaseBundle;
import android.os.Bundle;
import com.transsion.moviedetail.preload.MovieDetailDownloadListLoader;
import com.transsion.moviedetail.preload.MovieDetailResourcesSeasonLoader;
import com.transsion.moviedetail.preload.b;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qm.c;

public final class d
implements c {
    public List a(String object, Bundle object2) {
        String string2;
        block8: {
            int n8;
            block6: {
                block7: {
                    Object[] objectArray;
                    n8 = Intrinsics.c(object, "/movie/detail");
                    string2 = null;
                    if (n8 == 0) break block6;
                    if (object2 != null) {
                        n8 = ((BaseBundle)object2).getInt("season");
                        objectArray = object = Integer.valueOf(n8);
                    } else {
                        objectArray = null;
                    }
                    if (object2 == null || (object = ((BaseBundle)object2).getString("id")) == null) break block7;
                    int n9 = 4;
                    Object object3 = object2;
                    Object[] objectArray2 = object;
                    object2 = new b((String)object, (Integer)objectArray, false, n9, null);
                    object3 = new MovieDetailDownloadListLoader((String)object);
                    objectArray2 = new MovieDetailResourcesSeasonLoader((String)object);
                    n8 = 3;
                    object = new qm.b[n8];
                    objectArray = null;
                    object[0] = object2;
                    object[1] = object3;
                    int n10 = 2;
                    object[n10] = objectArray2;
                    if ((object = CollectionsKt.h(object)) != null) break block8;
                }
                object = Collections.emptyList();
                object2 = "emptyList(...)";
                Intrinsics.g(object, (String)object2);
                break block8;
            }
            n8 = 0;
            object = null;
        }
        if (object == null) {
            object = "iPreloadList";
            Intrinsics.z((String)object);
        } else {
            string2 = object;
        }
        return string2;
    }

    public String getPath() {
        return "/movie/detail";
    }
}

