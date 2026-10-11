/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import com.transsion.postdetail.ui.fragment.CommentFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class CommentFragment$a {
    private CommentFragment$a() {
    }

    public /* synthetic */ CommentFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ CommentFragment b(CommentFragment$a commentFragment$a, String string2, String string3, long l8, boolean n8, boolean bl, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, int n9, Object object) {
        boolean bl2;
        String string12;
        int n10 = n9;
        int n11 = n9 & 8;
        int n12 = n11 != 0 ? (n11 = 1) : n8;
        n11 = n10 & 0x10;
        if (n11) {
            n11 = 0;
            string12 = null;
            bl2 = false;
        } else {
            bl2 = bl;
        }
        n11 = n10 & 0x20;
        String string13 = n11 != 0 ? (string12 = "") : string4;
        n11 = n10 & 0x80;
        String string14 = n11 != 0 ? null : string6;
        n11 = n10 & 0x100;
        String string15 = n11 != 0 ? null : string7;
        n11 = n10 & 0x200;
        String string16 = n11 != 0 ? null : string8;
        n11 = n10 & 0x400;
        String string17 = n11 != 0 ? null : string9;
        n11 = n10 & 0x800;
        String string18 = n11 != 0 ? null : string10;
        String string19 = (n10 &= 0x1000) != 0 ? null : string11;
        return commentFragment$a.a(string2, string3, l8, n12 != 0, bl2, string13, string5, string14, string15, string16, string17, string18, string19);
    }

    public final CommentFragment a(String string2, String string3, long l8, boolean bl, boolean bl2, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11) {
        Intrinsics.h(string4, "commentId");
        CommentFragment commentFragment = new CommentFragment();
        Bundle bundle = new Bundle();
        bundle.putString("POST_ID", string2);
        bundle.putString("TOPIC_TYPE", string3);
        bundle.putLong("comment_count", l8);
        bundle.putBoolean("show_download", bl);
        bundle.putBoolean("from_detail", bl2);
        String string12 = "page_from";
        bundle.putString(string12, string5);
        int n8 = string4.length();
        if (n8 > 0) {
            string12 = "comment_id";
            bundle.putString(string12, string4);
        }
        string12 = string6;
        bundle.putString("TRACK_ID", string6);
        string12 = string7;
        bundle.putString("PREVIOUS_TRACK_ID", string7);
        string12 = string8;
        bundle.putString("PREVIOUS_PAGE_VIDEO_ID", string8);
        string12 = string9;
        bundle.putString("UGC_VIDEO_ID", string9);
        string12 = string10;
        bundle.putString("PAGE_NAME", string10);
        string12 = string11;
        bundle.putString("COLLECTION_ID", string11);
        commentFragment.setArguments(bundle);
        return commentFragment;
    }
}

