/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.os.Bundle;
import com.transsion.ugcvideodetail.fragment.UGCVideoDialogPlayListFragment;
import com.transsion.ugcvideodetail.hepler.UGCVideoPlayFrom;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCVideoDialogPlayListFragment$a {
    private UGCVideoDialogPlayListFragment$a() {
    }

    public /* synthetic */ UGCVideoDialogPlayListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCVideoDialogPlayListFragment a(int n8, int n9, int n10, UGCVideoPlayFrom uGCVideoPlayFrom) {
        Intrinsics.h((Object)uGCVideoPlayFrom, "videoFrom");
        UGCVideoDialogPlayListFragment uGCVideoDialogPlayListFragment = new UGCVideoDialogPlayListFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("tab_index", n8);
        bundle.putInt("tab_start_position", n9);
        bundle.putInt("tab_end_position", n10);
        n9 = uGCVideoPlayFrom.getValue();
        bundle.putInt("video_from", n9);
        uGCVideoDialogPlayListFragment.setArguments(bundle);
        return uGCVideoDialogPlayListFragment;
    }
}

