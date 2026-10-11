package com.transsion.moviedetail.preload;

import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qm.c;

/* compiled from: source */
public final class d implements c {
    public List a(String str, Bundle bundle) {
        List list;
        Integer num;
        String string;
        if (Intrinsics.c(str, "/movie/detail")) {
            if (bundle != null) {
                num = Integer.valueOf(bundle.getInt("season"));
            } else {
                num = null;
            }
            if (bundle == null || (string = bundle.getString("id")) == null || (list = CollectionsKt.h(new b(string, num, false, 4, (DefaultConstructorMarker) null), new MovieDetailDownloadListLoader(string), new MovieDetailResourcesSeasonLoader(string))) == null) {
                list = Collections.emptyList();
                Intrinsics.g(list, "emptyList(...)");
            }
        } else {
            list = null;
        }
        if (list != null) {
            return list;
        }
        Intrinsics.z("iPreloadList");
        return null;
    }

    public String getPath() {
        return "/movie/detail";
    }
}
