package com.transsion.al.util;

import com.tencent.mmkv.MMKV;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/transsion/al/util/AlMMkvUtil;", "", "<init>", "()V", "Companion", "Keepalive_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AlMMkvUtil {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String table_name = "kv_alive_table";

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\nJ\u0016\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000eJ\u0016\u0010\u0010\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0011R\u000e\u0010\u0004\u001a\u00020\u0005XT¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/transsion/al/util/AlMMkvUtil$Companion;", "", "<init>", "()V", "table_name", "", "putBoolean", "", "key", "value", "", "getBoolean", "defaultValue", "putLong", "", "getLong", "putInt", "", "getInt", "Keepalive_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getBoolean(String str, boolean z10) {
            Intrinsics.h(str, "key");
            MMKV J = MMKV.J(AlMMkvUtil.table_name, 2);
            Intrinsics.g(J, "mmkvWithID(...)");
            return J.getBoolean(str, z10);
        }

        public final int getInt(String str, int i11) {
            Intrinsics.h(str, "key");
            MMKV J = MMKV.J(AlMMkvUtil.table_name, 2);
            Intrinsics.g(J, "mmkvWithID(...)");
            return J.getInt(str, i11);
        }

        public final long getLong(String str, long j11) {
            Intrinsics.h(str, "key");
            MMKV J = MMKV.J(AlMMkvUtil.table_name, 2);
            Intrinsics.g(J, "mmkvWithID(...)");
            return J.getLong(str, j11);
        }

        public final void putBoolean(String str, boolean z10) {
            Intrinsics.h(str, "key");
            MMKV J = MMKV.J(AlMMkvUtil.table_name, 2);
            Intrinsics.g(J, "mmkvWithID(...)");
            J.putBoolean(str, z10);
        }

        public final void putInt(String str, int i11) {
            Intrinsics.h(str, "key");
            MMKV J = MMKV.J(AlMMkvUtil.table_name, 2);
            Intrinsics.g(J, "mmkvWithID(...)");
            J.putInt(str, i11);
        }

        public final void putLong(String str, long j11) {
            Intrinsics.h(str, "key");
            MMKV J = MMKV.J(AlMMkvUtil.table_name, 2);
            Intrinsics.g(J, "mmkvWithID(...)");
            J.putLong(str, j11);
        }

        private Companion() {
        }
    }
}
