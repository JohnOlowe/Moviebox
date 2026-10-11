package com.transsion.member.dialog;

import com.transsion.member.view.CheckInView;
import kotlin.jvm.functions.Function2;

/* compiled from: source */
public final /* synthetic */ class w implements Function2 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CheckInView f55464a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MemberTaskCheckInDialog f55465b;

    public /* synthetic */ w(CheckInView checkInView, MemberTaskCheckInDialog memberTaskCheckInDialog) {
        this.f55464a = checkInView;
        this.f55465b = memberTaskCheckInDialog;
    }

    public final Object invoke(Object obj, Object obj2) {
        return MemberTaskCheckInDialog.x0(this.f55464a, this.f55465b, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
    }
}
