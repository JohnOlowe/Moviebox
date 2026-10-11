package com.transsion.search.fragment.group;

import com.transsion.search.fragment.group.SearchUploadGroupFragment;
import java.util.List;

/* compiled from: source */
public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f60855a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SearchUploadGroupFragment f60856b;

    public /* synthetic */ s(List list, SearchUploadGroupFragment searchUploadGroupFragment) {
        this.f60855a = list;
        this.f60856b = searchUploadGroupFragment;
    }

    public final void run() {
        SearchUploadGroupFragment.f.c(this.f60855a, this.f60856b);
    }
}
