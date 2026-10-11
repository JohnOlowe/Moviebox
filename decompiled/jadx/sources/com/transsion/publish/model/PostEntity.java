package com.transsion.publish.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/transsion/publish/model/PostEntity;", "Landroid/os/Parcelable;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "success", "Z", "getSuccess", "()Z", "setSuccess", "(Z)V", "count", "Ljava/lang/Integer;", "getCount", "()Ljava/lang/Integer;", "setCount", "(Ljava/lang/Integer;)V", "CREATOR", "a", "Publish_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class PostEntity implements Parcelable {
    public static final a CREATOR = new a((DefaultConstructorMarker) null);
    private Integer count;
    private boolean success;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public PostEntity createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new PostEntity(parcel);
        }

        /* renamed from: b */
        public PostEntity[] newArray(int i11) {
            return new PostEntity[i11];
        }

        private a() {
        }
    }

    public PostEntity() {
        this.count = 0;
    }

    public int describeContents() {
        return 0;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final void setCount(Integer num) {
        this.count = num;
    }

    public final void setSuccess(boolean z10) {
        this.success = z10;
    }

    public void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "parcel");
        parcel.writeByte(this.success ? (byte) 1 : 0);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public PostEntity(Parcel parcel) {
        this();
        Intrinsics.h(parcel, "parcel");
        this.success = parcel.readByte() != 0;
        this.count = Integer.valueOf(parcel.readInt());
    }
}
