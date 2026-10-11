/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import android.os.Bundle;
import com.transsion.home.fragment.hashtag.HashTagPageFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HashTagPageFragment$a {
    private HashTagPageFragment$a() {
    }

    public /* synthetic */ HashTagPageFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final HashTagPageFragment a(String string2, String string3, String string4, String string5) {
        Intrinsics.h(string2, "tabId");
        Intrinsics.h(string4, "hashtagTitle");
        HashTagPageFragment hashTagPageFragment = new HashTagPageFragment();
        Bundle bundle = new Bundle();
        bundle.putString("arg_tab_id", string2);
        bundle.putString("ugc_video_id", string5);
        bundle.putString("fromOptId", string3);
        bundle.putString("hashtag_title", string4);
        hashTagPageFragment.setArguments(bundle);
        return hashTagPageFragment;
    }
}

