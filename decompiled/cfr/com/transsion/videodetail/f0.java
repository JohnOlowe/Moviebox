/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.videodetail.SubjectDetailHeaderFragment;
import kotlin.jvm.functions.Function1;

public final class f0
implements Function1 {
    public final /* synthetic */ SubjectDetailHeaderFragment a;

    public /* synthetic */ f0(SubjectDetailHeaderFragment subjectDetailHeaderFragment) {
        this.a = subjectDetailHeaderFragment;
    }

    public final Object invoke(Object object) {
        SubjectDetailHeaderFragment subjectDetailHeaderFragment = this.a;
        object = (ResourcesSeasonList)object;
        return SubjectDetailHeaderFragment.f0(subjectDetailHeaderFragment, (ResourcesSeasonList)object);
    }
}

