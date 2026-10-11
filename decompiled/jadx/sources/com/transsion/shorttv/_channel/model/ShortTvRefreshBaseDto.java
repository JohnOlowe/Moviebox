package com.transsion.shorttv._channel.model;

import androidx.core.app.NotificationCompat;
import com.tn.lib.net.bean.BaseDto;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\b\u001a\u00020\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvRefreshBaseDto;", "T", "Lcom/tn/lib/net/bean/BaseDto;", "msg", "", "code", "data", "reason", "isRefresh", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Z)V", "()Z", "setRefresh", "(Z)V", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShortTvRefreshBaseDto<T> extends BaseDto<T> {
    private boolean isRefresh;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ShortTvRefreshBaseDto(String str, String str2, T t11, String str3, boolean z10) {
        super(str, str2, t11, str3);
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        Intrinsics.h(str2, "code");
        Intrinsics.h(str3, "reason");
        this.isRefresh = z10;
    }

    public final boolean isRefresh() {
        return this.isRefresh;
    }

    public final void setRefresh(boolean z10) {
        this.isRefresh = z10;
    }
}
