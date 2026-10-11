/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.fragment.AudioSelectListFragment;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class AudioSelectListFragment$a {
    private AudioSelectListFragment$a() {
    }

    public /* synthetic */ AudioSelectListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final AudioSelectListFragment a(List object, DownloadBean pairArray, String string2) {
        Intrinsics.h(object, "list");
        AudioSelectListFragment audioSelectListFragment = new AudioSelectListFragment();
        AudioSelectListFragment.g0(audioSelectListFragment, (List)object, (DownloadBean)pairArray);
        object = TuplesKt.a("KEY_PAGE_NAME", string2);
        pairArray = new Pair[]{object};
        object = d.b(pairArray);
        audioSelectListFragment.setArguments((Bundle)object);
        return audioSelectListFragment;
    }
}

