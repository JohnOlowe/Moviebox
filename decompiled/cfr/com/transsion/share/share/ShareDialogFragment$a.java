/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.share.share;

import android.os.Bundle;
import com.transsion.share.bean.PostType;
import com.transsion.share.share.ShareDialogFragment;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ShareDialogFragment$a {
    private ShareDialogFragment$a() {
    }

    public /* synthetic */ ShareDialogFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ ShareDialogFragment b(ShareDialogFragment$a shareDialogFragment$a, PostType postType, String string2, String string3, String string4, String string5, String string6, boolean bl, boolean bl2, boolean bl3, String string7, String string8, String string9, int n8, Object object) {
        int n9 = n8;
        int n10 = n8 & 0x10;
        String string10 = "";
        String string11 = n10 != 0 ? string10 : string5;
        n10 = n9 & 0x20;
        String string12 = n10 != 0 ? string10 : string6;
        n10 = n9 & 0x40;
        boolean bl4 = n10 != 0 ? false : bl;
        n10 = n9 & 0x80;
        boolean bl5 = n10 != 0 ? false : bl2;
        n10 = n9 & 0x100;
        boolean bl6 = n10 != 0 ? false : bl3;
        n10 = n9 & 0x400;
        String string13 = n10 != 0 ? string10 : string8;
        String string14 = (n9 &= 0x800) != 0 ? string10 : string9;
        return shareDialogFragment$a.a(postType, string2, string3, string4, string11, string12, bl4, bl5, bl6, string7, string13, string14);
    }

    public final ShareDialogFragment a(PostType postType, String string2, String string3, String string4, String string5, String string6, boolean bl, boolean bl2, boolean bl3, String string7, String string8, String string9) {
        String string10 = "postType";
        Intrinsics.h((Object)postType, string10);
        Intrinsics.h(string4, "reportType");
        String string11 = "source";
        Intrinsics.h(string7, string11);
        ShareDialogFragment shareDialogFragment = new ShareDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(string10, (Serializable)((Object)postType));
        string10 = string2;
        bundle.putString("subjectId", string2);
        bundle.putBoolean("subject_delete", bl2);
        bundle.putBoolean("subject_download", bl);
        bundle.putBoolean("subject_checkout", bl3);
        string10 = string5;
        bundle.putString("share_title", string5);
        string10 = string6;
        bundle.putString("share_score", string6);
        bundle.putString(string11, string7);
        bundle.putString("author_id", string3);
        bundle.putString("report_type", string4);
        bundle.putString("ops", string8);
        bundle.putString("download_name", string9);
        shareDialogFragment.setArguments(bundle);
        return shareDialogFragment;
    }
}

