/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.baselib.report.h;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoader;
import com.transsion.postdetail.viewmodel.ImmVideoRequestEntity;
import java.io.Serializable;
import java.util.Queue;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qm.e;
import wj.a;
import wj.b;

public final class ShortTvVideoFragment$a {
    private ShortTvVideoFragment$a() {
    }

    public /* synthetic */ ShortTvVideoFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ ShortTvVideoFragment b(ShortTvVideoFragment$a shortTvVideoFragment$a, Context context, String string2, String string3, Integer n8, boolean bl, boolean n9, String string4, boolean bl2, int n10, Object object) {
        boolean bl3;
        String string5;
        int n11 = n10;
        int n12 = n10 & 0x20;
        int n13 = n12 != 0 ? (n12 = 1) : n9;
        n12 = n11 & 0x40;
        String string6 = n12 != 0 ? (string5 = "") : string4;
        if ((n11 &= 0x80) != 0) {
            n11 = 0;
            bl3 = false;
        } else {
            bl3 = bl2;
        }
        return shortTvVideoFragment$a.a(context, string2, string3, n8, bl, n13 != 0, string6, bl3);
    }

    public final ShortTvVideoFragment a(Context object, String object2, String object3, Integer serializable, boolean bl, boolean bl2, String object4, boolean bl3) {
        int n8;
        int n9 = 1;
        Intrinsics.h(object, "context");
        ShortTvVideoFragment shortTvVideoFragment = new ShortTvVideoFragment();
        ShortTvVideoFragment.s0(shortTvVideoFragment, (Context)object);
        object = new ImmVideoRequestEntity();
        String string2 = "1";
        ((ImmVideoRequestEntity)object).setPage(string2);
        int n10 = 5;
        ((ImmVideoRequestEntity)object).setPerPage(n10);
        Pair[] pairArray = yg.b.a.h();
        ((ImmVideoRequestEntity)object).setSessionId((String)pairArray);
        pairArray = h.a.c();
        qm.b[] bArray = "";
        if (pairArray == null || (pairArray = pairArray.toString()) == null) {
            pairArray = bArray;
        }
        ((ImmVideoRequestEntity)object).setDeepLink((String)pairArray);
        ((ImmVideoRequestEntity)object).setUserPrefer((String)bArray);
        bArray = b.a.e();
        pairArray = new a((Queue)bArray);
        ((ImmVideoRequestEntity)object).setLatest_events((Queue)pairArray);
        pairArray = "0";
        ((ImmVideoRequestEntity)object).setPostId((String)pairArray);
        if (serializable != null) {
            n8 = serializable;
        } else {
            n8 = 0;
            pairArray = null;
        }
        ((ImmVideoRequestEntity)object).setTabId(n8);
        ((ImmVideoRequestEntity)object).setImmersiveRecType(n9);
        pairArray = new VideoImmersiveDataLoader((ImmVideoRequestEntity)object);
        object = e.a;
        bArray = new qm.b[n9];
        bArray[0] = pairArray;
        int n11 = ((e)object).c(bArray);
        object2 = TuplesKt.a("id", object2);
        object3 = TuplesKt.a("item_type", object3);
        serializable = TuplesKt.a("tab_id", serializable);
        Serializable serializable2 = bl;
        serializable2 = TuplesKt.a("video_load_more", serializable2);
        Serializable serializable3 = bl2;
        serializable3 = TuplesKt.a("from_comment", serializable3);
        object4 = TuplesKt.a("rec_ops", object4);
        Serializable serializable4 = bl3;
        serializable4 = TuplesKt.a("attach_to_main", serializable4);
        object = n11;
        object = TuplesKt.a("yy_preload_id", object);
        pairArray = new Pair[8];
        pairArray[0] = object2;
        pairArray[n9] = object3;
        pairArray[2] = serializable;
        pairArray[3] = serializable2;
        pairArray[4] = serializable3;
        pairArray[n10] = object4;
        pairArray[6] = serializable4;
        pairArray[7] = object;
        object = d.b(pairArray);
        shortTvVideoFragment.setArguments((Bundle)object);
        return shortTvVideoFragment;
    }
}

