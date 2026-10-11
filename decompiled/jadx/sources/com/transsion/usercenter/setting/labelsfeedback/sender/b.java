package com.transsion.usercenter.setting.labelsfeedback.sender;

import androidx.lifecycle.LiveData;
import androidx.work.w;
import com.transsion.usercenter.setting.labelsfeedback.sender.FBSender;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.n0;

/* compiled from: source */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f69576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ w f69577b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LiveData f69578c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ FBSender.a f69579d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f69580e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ FBSender f69581f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ String f69582g;

    public /* synthetic */ b(n0 n0Var, w wVar, LiveData liveData, FBSender.a aVar, AtomicBoolean atomicBoolean, FBSender fBSender, String str) {
        this.f69576a = n0Var;
        this.f69577b = wVar;
        this.f69578c = liveData;
        this.f69579d = aVar;
        this.f69580e = atomicBoolean;
        this.f69581f = fBSender;
        this.f69582g = str;
    }

    public final void run() {
        FBSender$sendJson$1$1.d(this.f69576a, this.f69577b, this.f69578c, this.f69579d, this.f69580e, this.f69581f, this.f69582g);
    }
}
