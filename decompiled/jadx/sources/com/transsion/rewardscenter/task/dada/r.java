package com.transsion.rewardscenter.task.dada;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class r {

    /* renamed from: a  reason: collision with root package name */
    private DadaTaskState f60043a;

    public r() {
        this((DadaTaskState) null, 1, (DefaultConstructorMarker) null);
    }

    public final DadaTaskState a() {
        return this.f60043a;
    }

    public final void b(DadaTaskState dadaTaskState) {
        Intrinsics.h(dadaTaskState, "<set-?>");
        this.f60043a = dadaTaskState;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof r) && this.f60043a == ((r) obj).f60043a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f60043a.hashCode();
    }

    public String toString() {
        DadaTaskState dadaTaskState = this.f60043a;
        return "DadaTaskItem(taskState=" + dadaTaskState + ")";
    }

    public r(DadaTaskState dadaTaskState) {
        Intrinsics.h(dadaTaskState, "taskState");
        this.f60043a = dadaTaskState;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(DadaTaskState dadaTaskState, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? DadaTaskState.NORMAL : dadaTaskState);
    }
}
