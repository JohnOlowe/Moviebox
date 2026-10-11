package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, d2 = {"Lcom/transsion/search_pugc/bean/FeedbackEntity;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "result", "Z", "getResult", "()Z", "setResult", "(Z)V", "CREATOR", "a", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class FeedbackEntity implements Parcelable {
    public static final a CREATOR = new a((DefaultConstructorMarker) null);
    private boolean result;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public FeedbackEntity createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new FeedbackEntity(parcel);
        }

        /* renamed from: b */
        public FeedbackEntity[] newArray(int i11) {
            return new FeedbackEntity[i11];
        }

        private a() {
        }
    }

    public FeedbackEntity() {
    }

    public int describeContents() {
        return 0;
    }

    public final boolean getResult() {
        return this.result;
    }

    public final void setResult(boolean z10) {
        this.result = z10;
    }

    public void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "parcel");
        parcel.writeByte(this.result ? (byte) 1 : 0);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public FeedbackEntity(Parcel parcel) {
        this();
        Intrinsics.h(parcel, "parcel");
        this.result = parcel.readByte() != 0;
    }
}
