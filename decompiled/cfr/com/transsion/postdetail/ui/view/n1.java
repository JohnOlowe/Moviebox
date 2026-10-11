/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.postdetail.ui.view.PostDetailSubjectView;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class n1
implements Function1 {
    public final /* synthetic */ PostDetailSubjectView a;

    public /* synthetic */ n1(PostDetailSubjectView postDetailSubjectView) {
        this.a = postDetailSubjectView;
    }

    public final Object invoke(Object object) {
        PostDetailSubjectView postDetailSubjectView = this.a;
        object = (AddToDownloadEvent)object;
        return PostDetailSubjectView.h(postDetailSubjectView, (AddToDownloadEvent)object);
    }
}

