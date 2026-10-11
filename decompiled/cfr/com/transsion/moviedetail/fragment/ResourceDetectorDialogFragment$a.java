/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetail.fragment.ResourceDetectorDialogFragment;
import com.transsion.moviedetailapi.bean.ResourceDetectors;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ResourceDetectorDialogFragment$a {
    private ResourceDetectorDialogFragment$a() {
    }

    public /* synthetic */ ResourceDetectorDialogFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ResourceDetectorDialogFragment a(String object, ResourceDetectors serializable) {
        Intrinsics.h(object, "title");
        Intrinsics.h(serializable, "resourceDetectors");
        ResourceDetectorDialogFragment resourceDetectorDialogFragment = new ResourceDetectorDialogFragment();
        object = TuplesKt.a("arguments_resource_detectors_title", object);
        serializable = TuplesKt.a("arguments_resource_detectors", serializable);
        Pair[] pairArray = new Pair[]{object, serializable};
        object = d.b(pairArray);
        resourceDetectorDialogFragment.setArguments((Bundle)object);
        return resourceDetectorDialogFragment;
    }
}

