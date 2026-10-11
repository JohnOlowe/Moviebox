package com.transsion.search_pugc.constant;

import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class ResultCollectItemWrapper {

    /* renamed from: a  reason: collision with root package name */
    private final UGCVideo f64532a;

    /* renamed from: b  reason: collision with root package name */
    private final Type f64533b;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/transsion/search_pugc/constant/ResultCollectItemWrapper$Type;", "", "<init>", "(Ljava/lang/String;I)V", "DATA", "FOOTER", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public enum Type {
        DATA,
        FOOTER;

        static {
            Type[] $values;
            $ENTRIES = EnumEntriesKt.a($values);
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public ResultCollectItemWrapper() {
        this((UGCVideo) null, (Type) null, 3, (DefaultConstructorMarker) null);
    }

    public final UGCVideo a() {
        return this.f64532a;
    }

    public final Type b() {
        return this.f64533b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResultCollectItemWrapper)) {
            return false;
        }
        ResultCollectItemWrapper resultCollectItemWrapper = (ResultCollectItemWrapper) obj;
        if (Intrinsics.c(this.f64532a, resultCollectItemWrapper.f64532a) && this.f64533b == resultCollectItemWrapper.f64533b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i11;
        UGCVideo uGCVideo = this.f64532a;
        if (uGCVideo == null) {
            i11 = 0;
        } else {
            i11 = uGCVideo.hashCode();
        }
        return (i11 * 31) + this.f64533b.hashCode();
    }

    public String toString() {
        UGCVideo uGCVideo = this.f64532a;
        Type type = this.f64533b;
        return "ResultCollectItemWrapper(data=" + uGCVideo + ", type=" + type + ")";
    }

    public ResultCollectItemWrapper(UGCVideo uGCVideo, Type type) {
        Intrinsics.h(type, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.f64532a = uGCVideo;
        this.f64533b = type;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ResultCollectItemWrapper(UGCVideo uGCVideo, Type type, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : uGCVideo, (i11 & 2) != 0 ? Type.DATA : type);
    }
}
