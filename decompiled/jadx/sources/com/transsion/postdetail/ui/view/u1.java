package com.transsion.postdetail.ui.view;

import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class u1 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PublishDetailSubjectAndGroupView f59011a;

    public /* synthetic */ u1(PublishDetailSubjectAndGroupView publishDetailSubjectAndGroupView) {
        this.f59011a = publishDetailSubjectAndGroupView;
    }

    public final Object invoke(Object obj) {
        return PublishDetailSubjectAndGroupView.r(this.f59011a, (AddToDownloadEvent) obj);
    }
}
