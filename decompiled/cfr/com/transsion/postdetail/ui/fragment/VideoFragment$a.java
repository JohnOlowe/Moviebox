/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.postdetail.ui.fragment.VideoFragment;
import com.transsion.postdetail.ui.fragment.preload.VideoDataLoader;
import com.transsion.postdetail.ui.fragment.preload.VideoImmersiveDataLoaderV2;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qm.b;
import qm.e;

public final class VideoFragment$a {
    private VideoFragment$a() {
    }

    public /* synthetic */ VideoFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ VideoFragment b(VideoFragment$a videoFragment$a, String string2, String string3, Integer n8, boolean bl, boolean n9, String string4, boolean bl2, String string5, String string6, boolean bl3, ArrayList arrayList, boolean bl4, boolean bl5, int n10, Object object) {
        int n11 = n10;
        int n12 = n10 & 0x10;
        int n13 = n12 != 0 ? (n12 = 1) : n9;
        n12 = n11 & 0x20;
        Object object2 = "";
        Object object3 = n12 != 0 ? object2 : string4;
        n12 = n11 & 0x40;
        boolean bl6 = n12 != 0 ? false : bl2;
        n12 = n11 & 0x80;
        Object object4 = n12 != 0 ? object2 : string5;
        n12 = n11 & 0x100;
        object2 = null;
        String string7 = n12 != 0 ? null : string6;
        n12 = n11 & 0x200;
        boolean bl7 = n12 != 0 ? false : bl3;
        n12 = n11 & 0x400;
        ArrayList arrayList2 = n12 != 0 ? null : arrayList;
        n12 = n11 & 0x800;
        boolean bl8 = n12 != 0 ? false : bl4;
        boolean bl9 = (n11 &= 0x1000) != 0 ? false : bl5;
        object2 = videoFragment$a;
        return videoFragment$a.a(string2, string3, n8, bl, n13 != 0, (String)object3, bl6, (String)object4, string7, bl7, arrayList2, bl8, bl9);
    }

    public final VideoFragment a(String string2, String string3, Integer n8, boolean bl, boolean bl2, String string4, boolean bl3, String string5, String string6, boolean bl4, ArrayList arrayList, boolean bl5, boolean bl6) {
        Object object;
        Object object2;
        Object object3;
        int n9;
        Object object4 = string2;
        Object object5 = string6;
        int n10 = 8;
        Pair pair = null;
        int n11 = 1;
        VideoFragment videoFragment = new VideoFragment();
        if (string2 != null && (n9 = string2.length()) != 0) {
            object3 = new VideoDataLoader(string2);
            object2 = e.a;
            object = new b[n11];
            object[0] = object3;
            n9 = ((e)object2).c((b)object);
        } else {
            object3 = new VideoImmersiveDataLoaderV2((String)object5, "0", "1", n10);
            object2 = e.a;
            object = new b[n11];
            object[0] = object3;
            n9 = ((e)object2).c((b)object);
        }
        object4 = TuplesKt.a("id", object4);
        object = string3;
        object2 = TuplesKt.a("item_type", string3);
        Serializable serializable = n8;
        object = TuplesKt.a("tab_id", n8);
        serializable = Boolean.valueOf(bl);
        serializable = TuplesKt.a("video_load_more", serializable);
        Serializable serializable2 = bl2;
        serializable2 = TuplesKt.a("from_comment", serializable2);
        Object object6 = string4;
        Pair pair2 = TuplesKt.a("rec_ops", string4);
        object6 = bl3;
        object6 = TuplesKt.a("attach_to_main", object6);
        object3 = n9;
        object3 = TuplesKt.a("yy_preload_id", object3);
        Object object7 = string5;
        Pair pair3 = TuplesKt.a("comment_id", string5);
        object5 = TuplesKt.a("page_from", object5);
        object7 = bl4;
        object7 = TuplesKt.a("need_back_to_room", object7);
        Serializable serializable3 = arrayList;
        serializable3 = TuplesKt.a("downloaded_shorts_list", arrayList);
        Pair[] pairArray = Boolean.valueOf(bl5);
        Pair pair4 = TuplesKt.a("prioritize_downloaded", pairArray);
        pairArray = bl6;
        pair = TuplesKt.a("is_from_downloaded", pairArray);
        pairArray = new Pair[]{object4, object2, object, serializable, serializable2, pair2, object6, object3, pair3, object5, object7, serializable3, pair4, pair};
        object4 = d.b(pairArray);
        videoFragment.setArguments((Bundle)object4);
        return videoFragment;
    }
}

