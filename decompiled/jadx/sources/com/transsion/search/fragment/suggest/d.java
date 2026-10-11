package com.transsion.search.fragment.suggest;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.search.bean.SuggestEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import wq.b;
import wq.c;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/transsion/search/fragment/suggest/d;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/search/bean/SuggestEntity;", "<init>", "()V", "", "keyWord", "", "R1", "(Ljava/lang/String;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "G", "Ljava/lang/String;", "Q1", "()Ljava/lang/String;", "S1", "mKeyWord", "H", "a", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class d extends BaseProviderMultiAdapter<SuggestEntity> {
    public static final a H = new a((DefaultConstructorMarker) null);
    public static final int I = 3;
    public static final int J = 2;
    public static final int K = 1;
    public static final int L = 0;
    private String G = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x0032 A[Catch:{ all -> 0x0024 }] */
        /* JADX WARNING: Removed duplicated region for block: B:32:0x006b A[Catch:{ all -> 0x0024 }, RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x006c A[Catch:{ all -> 0x0024 }] */
        /* JADX WARNING: Removed duplicated region for block: B:42:0x0053 A[EDGE_INSN: B:42:0x0053->B:27:0x0053 ?: BREAK  , SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.CharSequence a(java.lang.String r12, java.lang.String r13) {
            /*
                r11 = this;
                r0 = -1
                r1 = 1
                java.lang.String r2 = ""
                java.lang.String r3 = "toUpperCase(...)"
                java.lang.String r4 = "mKeyWord"
                kotlin.jvm.internal.Intrinsics.h(r12, r4)
                kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch:{ all -> 0x0024 }
                java.util.Locale r4 = java.util.Locale.ROOT     // Catch:{ all -> 0x0024 }
                java.lang.String r12 = r12.toUpperCase(r4)     // Catch:{ all -> 0x0024 }
                kotlin.jvm.internal.Intrinsics.g(r12, r3)     // Catch:{ all -> 0x0024 }
                if (r13 == 0) goto L_0x0027
                java.lang.String r4 = r13.toUpperCase(r4)     // Catch:{ all -> 0x0024 }
                kotlin.jvm.internal.Intrinsics.g(r4, r3)     // Catch:{ all -> 0x0024 }
                if (r4 != 0) goto L_0x0022
                goto L_0x0027
            L_0x0022:
                r5 = r4
                goto L_0x0028
            L_0x0024:
                r12 = move-exception
                goto L_0x0097
            L_0x0027:
                r5 = r2
            L_0x0028:
                int r3 = r12.length()     // Catch:{ all -> 0x0024 }
                int r3 = r3 - r1
                r4 = 0
                r6 = r4
                r7 = r6
            L_0x0030:
                if (r6 > r3) goto L_0x0053
                if (r7 != 0) goto L_0x0036
                r8 = r6
                goto L_0x0037
            L_0x0036:
                r8 = r3
            L_0x0037:
                char r8 = r12.charAt(r8)     // Catch:{ all -> 0x0024 }
                r9 = 32
                int r8 = kotlin.jvm.internal.Intrinsics.j(r8, r9)     // Catch:{ all -> 0x0024 }
                if (r8 > 0) goto L_0x0045
                r8 = r1
                goto L_0x0046
            L_0x0045:
                r8 = r4
            L_0x0046:
                if (r7 != 0) goto L_0x004e
                if (r8 != 0) goto L_0x004c
                r7 = r1
                goto L_0x0030
            L_0x004c:
                int r6 = r6 + r1
                goto L_0x0030
            L_0x004e:
                if (r8 != 0) goto L_0x0051
                goto L_0x0053
            L_0x0051:
                int r3 = r3 + r0
                goto L_0x0030
            L_0x0053:
                int r3 = r3 + r1
                java.lang.CharSequence r1 = r12.subSequence(r6, r3)     // Catch:{ all -> 0x0024 }
                java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0024 }
                int r1 = r1.length()     // Catch:{ all -> 0x0024 }
                if (r1 != 0) goto L_0x0063
                return r13
            L_0x0063:
                r1 = 2
                r3 = 0
                boolean r1 = kotlin.text.StringsKt.c0(r5, r12, r4, r1, r3)     // Catch:{ all -> 0x0024 }
                if (r1 != 0) goto L_0x006c
                return r13
            L_0x006c:
                r9 = 6
                r10 = 0
                r7 = 0
                r8 = 0
                r6 = r12
                int r1 = kotlin.text.StringsKt.o0(r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x0024 }
                int r12 = r12.length()     // Catch:{ all -> 0x0024 }
                int r12 = r12 + r1
                android.text.SpannableStringBuilder r3 = new android.text.SpannableStringBuilder     // Catch:{ all -> 0x0024 }
                r3.<init>()     // Catch:{ all -> 0x0024 }
                r3.append(r13)     // Catch:{ all -> 0x0024 }
                if (r12 == 0) goto L_0x0096
                if (r1 == r0) goto L_0x0096
                android.text.style.ForegroundColorSpan r13 = new android.text.style.ForegroundColorSpan     // Catch:{ all -> 0x0024 }
                java.lang.String r0 = "#10A84D"
                int r0 = android.graphics.Color.parseColor(r0)     // Catch:{ all -> 0x0024 }
                r13.<init>(r0)     // Catch:{ all -> 0x0024 }
                r0 = 33
                r3.setSpan(r13, r1, r12, r0)     // Catch:{ all -> 0x0024 }
            L_0x0096:
                return r3
            L_0x0097:
                kotlin.Result$Companion r13 = kotlin.Result.Companion
                java.lang.Object r12 = kotlin.ResultKt.a(r12)
                kotlin.Result.m1constructorimpl(r12)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.search.fragment.suggest.d.a.a(java.lang.String, java.lang.String):java.lang.CharSequence");
        }

        private a() {
        }
    }

    public d() {
        super((List) null, 1, (DefaultConstructorMarker) null);
        F1(new wq.d());
        F1(new b());
        F1(new c());
        F1(new wq.a());
    }

    /* access modifiers changed from: protected */
    public int N1(List<SuggestEntity> list, int i11) {
        Intrinsics.h(list, "data");
        Integer type = list.get(i11).getType();
        if (type != null && type.intValue() == 2) {
            return 2;
        }
        if (type != null && type.intValue() == 1) {
            return 1;
        }
        if ((type != null && type.intValue() == 0) || type == null || type.intValue() != 3) {
            return 0;
        }
        return 3;
    }

    public final String Q1() {
        return this.G;
    }

    public final void R1(String str) {
        Intrinsics.h(str, "keyWord");
        this.G = str;
    }

    public final void S1(String str) {
        Intrinsics.h(str, "<set-?>");
        this.G = str;
    }
}
