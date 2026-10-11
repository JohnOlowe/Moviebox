/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import com.transsion.baselib.db.download.SubtitleBean;
import com.transsion.moviedetailapi.bean.SubtitleItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleItem$a {
    private SubtitleItem$a() {
    }

    public /* synthetic */ SubtitleItem$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ SubtitleBean b(SubtitleItem$a subtitleItem$a, SubtitleItem subtitleItem, String string2, String string3, int n8, int n9, int n10, Object object) {
        int n11 = n10 & 2;
        String string4 = "";
        String string5 = n11 != 0 ? string4 : string2;
        int n12 = n10 & 4;
        String string6 = n12 != 0 ? string4 : string3;
        n12 = n10 & 8;
        string3 = null;
        int n13 = n12 != 0 ? 0 : n8;
        n12 = n10 & 0x10;
        int n14 = n12 != 0 ? 0 : n9;
        return subtitleItem$a.a(subtitleItem, string5, string6, n13, n14);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final SubtitleBean a(SubtitleItem subtitleItem, String string2, String string3, int n8, int n9) {
        int n10;
        Intrinsics.h(subtitleItem, "item");
        Intrinsics.h(string2, "postId");
        Object object = subtitleItem.getType();
        n10 = object != null ? (Integer)object : ((object = subtitleItem.getLan()) != null && (n10 = object.length()) > 0 && (object = subtitleItem.getLanName()) != null && (n10 = object.length()) > 0 ? 1 : 2);
        int n11 = n10;
        Object object2 = subtitleItem.getId();
        String string4 = "";
        Object object3 = object2 == null && (object2 = subtitleItem.getUrl()) == null ? string4 : object2;
        String string5 = subtitleItem.getUrl();
        String string6 = subtitleItem.getLan();
        object2 = subtitleItem.getLanName();
        Object object4 = object2 == null ? string4 : object2;
        String string7 = subtitleItem.getName();
        Long l8 = subtitleItem.getSize();
        Long l9 = subtitleItem.getDelay();
        object2 = object;
        string4 = object3;
        object3 = string5;
        string5 = string6;
        string6 = object4;
        object4 = string3;
        return new SubtitleBean(string4, string2, (String)object3, "", string5, string6, string7, l8, l9, 0, n11, null, string3, n8, n9, 0, 35328, null);
    }
}

