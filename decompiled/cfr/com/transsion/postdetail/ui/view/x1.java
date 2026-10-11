/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.postdetail.ui.view.PublishDetailSubjectView;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class x1
implements Function1 {
    public final /* synthetic */ PublishDetailSubjectView a;

    public /* synthetic */ x1(PublishDetailSubjectView publishDetailSubjectView) {
        this.a = publishDetailSubjectView;
    }

    public final Object invoke(Object object) {
        PublishDetailSubjectView publishDetailSubjectView = this.a;
        object = (AddToDownloadEvent)object;
        return PublishDetailSubjectView.h(publishDetailSubjectView, (AddToDownloadEvent)object);
    }
}

