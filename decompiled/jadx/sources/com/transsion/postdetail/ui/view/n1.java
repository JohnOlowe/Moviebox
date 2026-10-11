package com.transsion.postdetail.ui.view;

import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class n1 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PostDetailSubjectView f58988a;

    public /* synthetic */ n1(PostDetailSubjectView postDetailSubjectView) {
        this.f58988a = postDetailSubjectView;
    }

    public final Object invoke(Object obj) {
        return PostDetailSubjectView.p(this.f58988a, (AddToDownloadEvent) obj);
    }
}
