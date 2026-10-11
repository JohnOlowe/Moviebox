package com.transsion.rewardscenter.task.member;

import android.view.View;
import com.transsion.rewardscenterapi.MemberTaskItem;

/* compiled from: source */
public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseTaskCommonProvider f60049a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MemberTaskItem f60050b;

    public /* synthetic */ a(BaseTaskCommonProvider baseTaskCommonProvider, MemberTaskItem memberTaskItem) {
        this.f60049a = baseTaskCommonProvider;
        this.f60050b = memberTaskItem;
    }

    public final void onClick(View view) {
        BaseTaskCommonProvider.A(this.f60049a, this.f60050b, view);
    }
}
