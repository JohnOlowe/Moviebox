/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.fragment;

import android.os.Bundle;
import com.transsion.ugcvideodetail.fragment.UGCImmVideoDialogPlayListFragment;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class UGCImmVideoDialogPlayListFragment$a {
    private UGCImmVideoDialogPlayListFragment$a() {
    }

    public /* synthetic */ UGCImmVideoDialogPlayListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UGCImmVideoDialogPlayListFragment a(boolean bl, int n8, int n9, int n10) {
        UGCImmVideoDialogPlayListFragment uGCImmVideoDialogPlayListFragment = new UGCImmVideoDialogPlayListFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("ISC_COLLECTION_LIST", bl);
        bundle.putInt("tab_index", n8);
        bundle.putInt("tab_start_position", n9);
        bundle.putInt("tab_end_position", n10);
        uGCImmVideoDialogPlayListFragment.setArguments(bundle);
        return uGCImmVideoDialogPlayListFragment;
    }
}

