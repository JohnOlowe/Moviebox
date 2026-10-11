package com.transsion.search_pugc.fragment.suggest;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.transsion.search_pugc.bean.SearchSuggestItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/transsion/search_pugc/fragment/suggest/e;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lcom/transsion/search_pugc/bean/SearchSuggestItem;", "<init>", "()V", "", "keyWord", "", "R1", "(Ljava/lang/String;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "G", "Ljava/lang/String;", "Q1", "()Ljava/lang/String;", "S1", "mKeyWord", "H", "a", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class e extends BaseProviderMultiAdapter<SearchSuggestItem> {
    public static final a H = new a((DefaultConstructorMarker) null);
    private String G = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x003d A[Catch:{ all -> 0x0022 }, RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x003e A[Catch:{ all -> 0x0022 }] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.CharSequence a(java.lang.String r10, java.lang.String r11) {
            /*
                r9 = this;
                java.lang.String r0 = ""
                java.lang.String r1 = "toUpperCase(...)"
                java.lang.String r2 = "mKeyWord"
                kotlin.jvm.internal.Intrinsics.h(r10, r2)
                kotlin.Result$Companion r2 = kotlin.Result.Companion     // Catch:{ all -> 0x0022 }
                java.util.Locale r2 = java.util.Locale.ROOT     // Catch:{ all -> 0x0022 }
                java.lang.String r10 = r10.toUpperCase(r2)     // Catch:{ all -> 0x0022 }
                kotlin.jvm.internal.Intrinsics.g(r10, r1)     // Catch:{ all -> 0x0022 }
                if (r11 == 0) goto L_0x0024
                java.lang.String r2 = r11.toUpperCase(r2)     // Catch:{ all -> 0x0022 }
                kotlin.jvm.internal.Intrinsics.g(r2, r1)     // Catch:{ all -> 0x0022 }
                if (r2 != 0) goto L_0x0020
                goto L_0x0024
            L_0x0020:
                r3 = r2
                goto L_0x0025
            L_0x0022:
                r10 = move-exception
                goto L_0x006a
            L_0x0024:
                r3 = r0
            L_0x0025:
                java.lang.CharSequence r1 = kotlin.text.StringsKt.n1(r10)     // Catch:{ all -> 0x0022 }
                java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x0022 }
                int r1 = r1.length()     // Catch:{ all -> 0x0022 }
                if (r1 != 0) goto L_0x0034
                return r11
            L_0x0034:
                r1 = 2
                r2 = 0
                r4 = 0
                boolean r1 = kotlin.text.StringsKt.c0(r3, r10, r4, r1, r2)     // Catch:{ all -> 0x0022 }
                if (r1 != 0) goto L_0x003e
                return r11
            L_0x003e:
                r7 = 6
                r8 = 0
                r5 = 0
                r6 = 0
                r4 = r10
                int r1 = kotlin.text.StringsKt.o0(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0022 }
                int r10 = r10.length()     // Catch:{ all -> 0x0022 }
                int r10 = r10 + r1
                android.text.SpannableStringBuilder r2 = new android.text.SpannableStringBuilder     // Catch:{ all -> 0x0022 }
                r2.<init>()     // Catch:{ all -> 0x0022 }
                r2.append(r11)     // Catch:{ all -> 0x0022 }
                if (r10 == 0) goto L_0x0069
                r11 = -1
                if (r1 == r11) goto L_0x0069
                android.text.style.ForegroundColorSpan r11 = new android.text.style.ForegroundColorSpan     // Catch:{ all -> 0x0022 }
                java.lang.String r3 = "#10A84D"
                int r3 = android.graphics.Color.parseColor(r3)     // Catch:{ all -> 0x0022 }
                r11.<init>(r3)     // Catch:{ all -> 0x0022 }
                r3 = 33
                r2.setSpan(r11, r1, r10, r3)     // Catch:{ all -> 0x0022 }
            L_0x0069:
                return r2
            L_0x006a:
                kotlin.Result$Companion r11 = kotlin.Result.Companion
                java.lang.Object r10 = kotlin.ResultKt.a(r10)
                kotlin.Result.m1constructorimpl(r10)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.fragment.suggest.e.a.a(java.lang.String, java.lang.String):java.lang.CharSequence");
        }

        private a() {
        }
    }

    public e() {
        super((List) null, 1, (DefaultConstructorMarker) null);
        F1(new er.a());
    }

    /* access modifiers changed from: protected */
    public int N1(List<SearchSuggestItem> list, int i11) {
        Intrinsics.h(list, "data");
        return 0;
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
