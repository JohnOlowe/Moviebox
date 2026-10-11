/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.transsion.moviedetail.fragment.SubjectListFragment;
import com.transsion.user.action.sync.event.CommentEvent;
import kotlin.jvm.functions.Function1;

public final class g2
implements Function1 {
    public final /* synthetic */ SubjectListFragment a;

    public /* synthetic */ g2(SubjectListFragment subjectListFragment) {
        this.a = subjectListFragment;
    }

    public final Object invoke(Object object) {
        SubjectListFragment subjectListFragment = this.a;
        object = (CommentEvent)object;
        return SubjectListFragment.w0(subjectListFragment, (CommentEvent)object);
    }
}

