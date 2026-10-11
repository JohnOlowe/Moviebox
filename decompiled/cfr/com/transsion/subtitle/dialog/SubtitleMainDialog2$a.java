/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.dialog;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.dialog.SubtitleMainDialog2;
import com.transsion.subtitle.h;
import com.transsion.subtitle.helper.LocalVideoUiType;
import java.io.Serializable;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleMainDialog2$a {
    private SubtitleMainDialog2$a() {
    }

    public /* synthetic */ SubtitleMainDialog2$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final SubtitleMainDialog2 a(boolean bl, boolean bl2, List object, DownloadBean object2, String pairArray) {
        Intrinsics.h(object, "dubs");
        SubtitleMainDialog2 subtitleMainDialog2 = new SubtitleMainDialog2();
        SubtitleMainDialog2.r0(subtitleMainDialog2, (List)object);
        subtitleMainDialog2.G0((DownloadBean)object2);
        object = TuplesKt.a("EXTRA_FRAGMENT_TYPE", "NO_SUBTITLE");
        Serializable serializable = bl2;
        serializable = TuplesKt.a("KEY_VIDEO_START_CHECK", serializable);
        Object object3 = bl;
        object3 = TuplesKt.a("EXTRA_IS_LAND", object3);
        object2 = TuplesKt.a("KEY_PAGE_NAME", pairArray);
        pairArray = new Pair[]{object, serializable, object3, object2};
        object3 = d.b(pairArray);
        subtitleMainDialog2.setArguments((Bundle)object3);
        return subtitleMainDialog2;
    }

    /*
     * WARNING - void declaration
     */
    public final SubtitleMainDialog2 b(boolean bl, boolean bl2, List object, List pairArray, DownloadBean downloadBean, LocalVideoUiType localVideoUiType, Integer n8, String string2) {
        void var8_9;
        void var7_8;
        int n9;
        void var5_6;
        Object var6_7;
        Pair[] pairArray2;
        Pair pair;
        Intrinsics.h(pair, "list");
        Intrinsics.h(pairArray2, "dubs");
        Intrinsics.h(var6_7, "layerType");
        SubtitleMainDialog2 subtitleMainDialog2 = new SubtitleMainDialog2();
        SubtitleMainDialog2.r0(subtitleMainDialog2, (List)pairArray2);
        subtitleMainDialog2.G0((DownloadBean)var5_6);
        subtitleMainDialog2.I0(n9 != 0, (List)((Object)pair));
        SubtitleMainDialog2.s0(subtitleMainDialog2, var6_7, (Integer)var7_8);
        Pair pair2 = TuplesKt.a("EXTRA_FRAGMENT_TYPE", "SELECT_SUBTITLE");
        Object object2 = bl;
        object2 = TuplesKt.a("EXTRA_IS_LAND", object2);
        pair = TuplesKt.a("KEY_PAGE_NAME", var8_9);
        int n10 = 3;
        pairArray2 = new Pair[n10];
        var6_7 = null;
        pairArray2[0] = pair2;
        n9 = 1;
        pairArray2[n9] = object2;
        int n11 = 2;
        pairArray2[n11] = pair;
        object2 = d.b(pairArray2);
        subtitleMainDialog2.setArguments((Bundle)object2);
        if (var5_6 != null) {
            object2 = h.a.b();
            object2.i((DownloadBean)var5_6);
        }
        return subtitleMainDialog2;
    }
}

