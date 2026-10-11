/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.hashtag;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.transsion.home.fragment.hashtag.UGCHashTagFragment;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UGCHashTagFragment$a {
    private UGCHashTagFragment$a() {
    }

    public /* synthetic */ UGCHashTagFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCHashTagFragment a(UGCVideoHashTag object, ArrayList arrayList, String string2, String string3, int n8) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("hash_tag", (Parcelable)object);
        bundle.putParcelableArrayList("hash_tags", arrayList);
        bundle.putString("fromOptId", string2);
        bundle.putString("UGCVideoId", string3);
        bundle.putInt("tabId", n8);
        object = new UGCHashTagFragment();
        ((Fragment)object).setArguments(bundle);
        return object;
    }

    public final UGCHashTagFragment b(String object, String string2, String string3, int n8) {
        Bundle bundle = new Bundle();
        bundle.putString("hashtag", (String)object);
        bundle.putString("fromOptId", string2);
        bundle.putString("UGCVideoId", string3);
        bundle.putInt("tabId", n8);
        object = new UGCHashTagFragment();
        ((Fragment)object).setArguments(bundle);
        return object;
    }
}

