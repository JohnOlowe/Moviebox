package com.transsion.transfer.impl.entity;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000e\u0010\u0013\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00028\u0000HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0007\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/transsion/transfer/impl/entity/TransferResponse;", "T", "", "code", "", "errorMsg", "", "data", "<init>", "(ILjava/lang/String;Ljava/lang/Object;)V", "getCode", "()I", "getErrorMsg", "()Ljava/lang/String;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Object;)Lcom/transsion/transfer/impl/entity/TransferResponse;", "equals", "", "other", "hashCode", "toString", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class TransferResponse<T> {
    private final int code;
    private final T data;
    private final String errorMsg;

    public TransferResponse(int i11, String str, T t11) {
        Intrinsics.h(str, "errorMsg");
        this.code = i11;
        this.errorMsg = str;
        this.data = t11;
    }

    public static /* synthetic */ TransferResponse copy$default(TransferResponse transferResponse, int i11, String str, T t11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = transferResponse.code;
        }
        if ((i12 & 2) != 0) {
            str = transferResponse.errorMsg;
        }
        if ((i12 & 4) != 0) {
            t11 = transferResponse.data;
        }
        return transferResponse.copy(i11, str, t11);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.errorMsg;
    }

    public final T component3() {
        return this.data;
    }

    public final TransferResponse<T> copy(int i11, String str, T t11) {
        Intrinsics.h(str, "errorMsg");
        return new TransferResponse<>(i11, str, t11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransferResponse)) {
            return false;
        }
        TransferResponse transferResponse = (TransferResponse) obj;
        if (this.code == transferResponse.code && Intrinsics.c(this.errorMsg, transferResponse.errorMsg) && Intrinsics.c(this.data, transferResponse.data)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public int hashCode() {
        int i11;
        int hashCode = ((this.code * 31) + this.errorMsg.hashCode()) * 31;
        T t11 = this.data;
        if (t11 == null) {
            i11 = 0;
        } else {
            i11 = t11.hashCode();
        }
        return hashCode + i11;
    }

    public String toString() {
        int i11 = this.code;
        String str = this.errorMsg;
        T t11 = this.data;
        return "TransferResponse(code=" + i11 + ", errorMsg=" + str + ", data=" + t11 + ")";
    }
}
