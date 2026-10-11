/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import com.transsion.postdetail.ui.view.PublishDetailSubjectAndGroupView;
import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

public final class u1
implements Function1 {
    public final /* synthetic */ PublishDetailSubjectAndGroupView a;

    public /* synthetic */ u1(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView) {
        this.a = publishDetailSubjectAndGroupView;
    }

    public final Object invoke(Object object) {
        PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView = this.a;
        object = (AddToDownloadEvent)object;
        return PublishDetailSubjectAndGroupView.j(publishDetailSubjectAndGroupView, (AddToDownloadEvent)object);
    }
}

