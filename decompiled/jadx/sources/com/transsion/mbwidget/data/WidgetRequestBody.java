package com.transsion.mbwidget.data;

import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/transsion/mbwidget/data/WidgetRequestBody;", "Ljava/io/Serializable;", "hotListCnt", "", "userInterestsCnt", "<init>", "(II)V", "getHotListCnt", "()I", "getUserInterestsCnt", "DeskWidget_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class WidgetRequestBody implements Serializable {
    private final int hotListCnt;
    private final int userInterestsCnt;

    public WidgetRequestBody() {
        this(0, 0, 3, (DefaultConstructorMarker) null);
    }

    public final int getHotListCnt() {
        return this.hotListCnt;
    }

    public final int getUserInterestsCnt() {
        return this.userInterestsCnt;
    }

    public WidgetRequestBody(int i11, int i12) {
        this.hotListCnt = i11;
        this.userInterestsCnt = i12;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WidgetRequestBody(int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? 0 : i11, (i13 & 2) != 0 ? 8 : i12);
    }
}
