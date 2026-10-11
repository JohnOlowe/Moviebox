package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import com.transsion.usercenter.profile.bean.MineNovel;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class s implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MineNovel f69100a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ u f69101b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MeItemInfo f69102c;

    public /* synthetic */ s(MineNovel mineNovel, u uVar, MeItemInfo meItemInfo) {
        this.f69100a = mineNovel;
        this.f69101b = uVar;
        this.f69102c = meItemInfo;
    }

    public final Object invoke(Object obj) {
        return u.G(this.f69100a, this.f69101b, this.f69102c, (View) obj);
    }
}
