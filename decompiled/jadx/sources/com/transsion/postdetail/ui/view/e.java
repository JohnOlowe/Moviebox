package com.transsion.postdetail.ui.view;

import com.transsnet.flow.event.sync.event.AddToDownloadEvent;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class e implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImmVideoItemView f58961a;

    public /* synthetic */ e(ImmVideoItemView immVideoItemView) {
        this.f58961a = immVideoItemView;
    }

    public final Object invoke(Object obj) {
        return ImmVideoItemView.J(this.f58961a, (AddToDownloadEvent) obj);
    }
}
