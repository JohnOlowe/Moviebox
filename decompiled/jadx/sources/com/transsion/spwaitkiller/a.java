package com.transsion.spwaitkiller;

import java.util.LinkedList;

/* compiled from: source */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LinkedList f2056a;

    public /* synthetic */ a(LinkedList linkedList) {
        this.f2056a = linkedList;
    }

    public final void run() {
        ProxySWork.delegateWork$lambda$0(this.f2056a);
    }
}
