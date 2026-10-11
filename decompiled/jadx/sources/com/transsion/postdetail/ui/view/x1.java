package com.transsion.postdetail.ui.view;

import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class x1 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PublishDetailSubjectView f59021a;

    public /* synthetic */ x1(PublishDetailSubjectView publishDetailSubjectView) {
        this.f59021a = publishDetailSubjectView;
    }

    public final Object invoke(Object obj) {
        return PublishDetailSubjectView.p(this.f59021a, (AddToDownloadEvent) obj);
    }
}
