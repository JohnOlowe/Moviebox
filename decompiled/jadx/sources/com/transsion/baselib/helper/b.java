package com.transsion.baselib.helper;

import android.net.Uri;
import android.text.TextUtils;
import com.cloud.tmc.kernel.utils.UrlUtils;
import com.meituan.android.walle.ChannelReader;
import com.transsion.search_pugc.fragment.hot.SearchHotFragment;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final b f52516a = new b();

    private b() {
    }

    private final String a(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (Intrinsics.c(str, "/search/activity/search_manager")) {
            return SearchHotFragment.PAGE_NAME;
        }
        if (Intrinsics.c(str, "/download/panel_activity")) {
            return "/download/ugc_my_downloads";
        }
        return str;
    }

    private final boolean f(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return CollectionsKt.o("/rank/all", "/home/movieFilter", "/home/playlist", "/movie/staff", "/home/category").contains(str);
    }

    public final ReferrerBean c(Uri uri) {
        String str;
        String str2;
        String str3;
        String queryParameter;
        String uri2;
        ReferrerBean referrerBean = new ReferrerBean((String) null, (String) null, (String) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
        String str4 = null;
        if (uri != null) {
            str = uri.getPath();
        } else {
            str = null;
        }
        if (StringsKt.c0(String.valueOf(str), "/share", false, 2, (Object) null)) {
            referrerBean.setUtmSource("share");
        } else {
            if (!(uri == null || (uri2 = uri.toString()) == null || !StringsKt.c0(uri2, "utm_source", false, 2, (Object) null))) {
                Uri parse = Uri.parse(UrlUtils.QUESTION_MARK + uri);
                String valueOf = String.valueOf(parse.getQueryParameter("utm_source"));
                referrerBean.setUtmContent(parse.getQueryParameter("utm_content"));
                referrerBean.setUtmCampaign(parse.getQueryParameter("utm_campaign"));
                if (!TextUtils.isEmpty(valueOf)) {
                    referrerBean.setUtmSource(valueOf);
                    return referrerBean;
                }
            }
            if (uri != null) {
                str2 = uri.getQueryParameter("utm_source");
            } else {
                str2 = null;
            }
            String str5 = "";
            if (!TextUtils.isEmpty(str2) ? !(uri == null || (queryParameter = uri.getQueryParameter("utm_source")) == null) : !(uri == null || (queryParameter = uri.getQueryParameter(ChannelReader.CHANNEL_KEY)) == null)) {
                str5 = queryParameter;
            }
            referrerBean.setUtmSource(str5);
            if (uri != null) {
                str3 = uri.getQueryParameter("utm_content");
            } else {
                str3 = null;
            }
            referrerBean.setUtmContent(str3);
            if (uri != null) {
                str4 = uri.getQueryParameter("utm_campaign");
            }
            referrerBean.setUtmCampaign(str4);
        }
        return referrerBean;
    }

    public final ReferrerBean d(String str) {
        if (str == null || str.length() == 0) {
            return new ReferrerBean((String) null, (String) null, (String) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
        }
        return c(Uri.parse(str));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001d, code lost:
        if (kotlin.jvm.internal.Intrinsics.c(r0, "http") != false) goto L_0x001f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(android.net.Uri r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 == 0) goto L_0x0008
            java.lang.String r1 = r4.getScheme()
            goto L_0x0009
        L_0x0008:
            r1 = r0
        L_0x0009:
            java.lang.String r2 = "https"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)
            if (r1 != 0) goto L_0x001f
            if (r4 == 0) goto L_0x0017
            java.lang.String r0 = r4.getScheme()
        L_0x0017:
            java.lang.String r1 = "http"
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r0, r1)
            if (r0 == 0) goto L_0x002b
        L_0x001f:
            java.lang.String r4 = r4.getQuery()
            boolean r4 = com.google.common.base.p.b(r4)
            if (r4 == 0) goto L_0x002b
            r4 = 1
            goto L_0x002c
        L_0x002b:
            r4 = 0
        L_0x002c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.helper.b.e(android.net.Uri):boolean");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v55, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v16, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.net.Uri g(android.net.Uri r21) {
        /*
            r20 = this;
            r1 = r21
            r0 = 1
            java.lang.String r2 = "type"
            r3 = 0
            if (r1 != 0) goto L_0x0009
            return r3
        L_0x0009:
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch:{ all -> 0x0046 }
            java.lang.String r4 = r1.getQueryParameter(r2)     // Catch:{ all -> 0x0046 }
            java.lang.String r5 = ""
            if (r4 != 0) goto L_0x0014
            r4 = r5
        L_0x0014:
            int r6 = r4.length()     // Catch:{ all -> 0x0046 }
            java.lang.String r7 = "/"
            java.lang.String r8 = "getQueryParameterNames(...)"
            java.lang.String r9 = "/main/tab"
            java.lang.String r10 = "subject_id"
            java.lang.String r11 = "/ugc_video/detail"
            java.lang.String r12 = "id"
            java.lang.String r13 = "/movie/detail"
            if (r6 <= 0) goto L_0x012b
            ak.g r0 = ak.g.f50097a     // Catch:{ all -> 0x0046 }
            boolean r0 = r0.b()     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x0114
            com.transsion.baselib.helper.b r0 = f52516a     // Catch:{ all -> 0x0046 }
            boolean r5 = r0.f(r4)     // Catch:{ all -> 0x0046 }
            if (r5 == 0) goto L_0x0049
            android.net.Uri$Builder r0 = new android.net.Uri$Builder     // Catch:{ all -> 0x0046 }
            r0.<init>()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r0 = r0.encodedPath(r9)     // Catch:{ all -> 0x0046 }
            android.net.Uri r0 = r0.build()     // Catch:{ all -> 0x0046 }
            return r0
        L_0x0046:
            r0 = move-exception
            goto L_0x02e0
        L_0x0049:
            java.lang.String r0 = r0.a(r4)     // Catch:{ all -> 0x0046 }
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r0, r4)     // Catch:{ all -> 0x0046 }
            if (r5 != 0) goto L_0x009b
            android.net.Uri$Builder r3 = r21.buildUpon()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r3 = r3.path(r0)     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r3 = r3.clearQuery()     // Catch:{ all -> 0x0046 }
            java.util.Set r4 = r21.getQueryParameterNames()     // Catch:{ all -> 0x0046 }
            kotlin.jvm.internal.Intrinsics.g(r4, r8)     // Catch:{ all -> 0x0046 }
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch:{ all -> 0x0046 }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ all -> 0x0046 }
        L_0x006c:
            boolean r5 = r4.hasNext()     // Catch:{ all -> 0x0046 }
            if (r5 == 0) goto L_0x008c
            java.lang.Object r5 = r4.next()     // Catch:{ all -> 0x0046 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x0046 }
            boolean r6 = kotlin.jvm.internal.Intrinsics.c(r5, r2)     // Catch:{ all -> 0x0046 }
            if (r6 == 0) goto L_0x0082
            r3.appendQueryParameter(r2, r0)     // Catch:{ all -> 0x0046 }
            goto L_0x006c
        L_0x0082:
            java.lang.String r6 = r1.getQueryParameter(r5)     // Catch:{ all -> 0x0046 }
            if (r6 == 0) goto L_0x006c
            r3.appendQueryParameter(r5, r6)     // Catch:{ all -> 0x0046 }
            goto L_0x006c
        L_0x008c:
            android.net.Uri r0 = r3.build()     // Catch:{ all -> 0x0046 }
            com.transsion.baselib.helper.b r2 = f52516a     // Catch:{ all -> 0x0046 }
            android.net.Uri r1 = r2.b(r0)     // Catch:{ all -> 0x0046 }
            if (r1 != 0) goto L_0x0099
            goto L_0x009a
        L_0x0099:
            r0 = r1
        L_0x009a:
            return r0
        L_0x009b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r4, r13)     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x0114
            java.lang.String r0 = r1.getQueryParameter(r12)     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r4 = r21.buildUpon()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r4 = r4.path(r11)     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r4 = r4.clearQuery()     // Catch:{ all -> 0x0046 }
            java.util.Set r5 = r21.getQueryParameterNames()     // Catch:{ all -> 0x0046 }
            kotlin.jvm.internal.Intrinsics.g(r5, r8)     // Catch:{ all -> 0x0046 }
            java.lang.Iterable r5 = (java.lang.Iterable) r5     // Catch:{ all -> 0x0046 }
            java.util.Iterator r5 = r5.iterator()     // Catch:{ all -> 0x0046 }
        L_0x00be:
            boolean r6 = r5.hasNext()     // Catch:{ all -> 0x0046 }
            if (r6 == 0) goto L_0x00ea
            java.lang.Object r6 = r5.next()     // Catch:{ all -> 0x0046 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x0046 }
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r6, r12)     // Catch:{ all -> 0x0046 }
            if (r8 == 0) goto L_0x00d6
            if (r0 == 0) goto L_0x00be
            r4.appendQueryParameter(r10, r0)     // Catch:{ all -> 0x0046 }
            goto L_0x00be
        L_0x00d6:
            boolean r8 = kotlin.jvm.internal.Intrinsics.c(r6, r2)     // Catch:{ all -> 0x0046 }
            if (r8 == 0) goto L_0x00e0
            r4.appendQueryParameter(r2, r11)     // Catch:{ all -> 0x0046 }
            goto L_0x00be
        L_0x00e0:
            java.lang.String r8 = r1.getQueryParameter(r6)     // Catch:{ all -> 0x0046 }
            if (r8 == 0) goto L_0x00be
            r4.appendQueryParameter(r6, r8)     // Catch:{ all -> 0x0046 }
            goto L_0x00be
        L_0x00ea:
            if (r0 != 0) goto L_0x010f
            java.lang.String r13 = r21.getPath()     // Catch:{ all -> 0x0046 }
            if (r13 == 0) goto L_0x010a
            java.lang.String[] r14 = new java.lang.String[]{r7}     // Catch:{ all -> 0x0046 }
            r17 = 6
            r18 = 0
            r15 = 0
            r16 = 0
            java.util.List r0 = kotlin.text.StringsKt.S0(r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x010a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.v0(r0)     // Catch:{ all -> 0x0046 }
            r3 = r0
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x0046 }
        L_0x010a:
            if (r3 == 0) goto L_0x010f
            r4.appendQueryParameter(r10, r3)     // Catch:{ all -> 0x0046 }
        L_0x010f:
            android.net.Uri r0 = r4.build()     // Catch:{ all -> 0x0046 }
            return r0
        L_0x0114:
            android.net.Uri$Builder r0 = r21.buildUpon()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r0 = r0.path(r4)     // Catch:{ all -> 0x0046 }
            android.net.Uri r0 = r0.build()     // Catch:{ all -> 0x0046 }
            com.transsion.baselib.helper.b r2 = f52516a     // Catch:{ all -> 0x0046 }
            android.net.Uri r1 = r2.b(r0)     // Catch:{ all -> 0x0046 }
            if (r1 != 0) goto L_0x0129
            goto L_0x012a
        L_0x0129:
            r0 = r1
        L_0x012a:
            return r0
        L_0x012b:
            java.util.HashMap r2 = new java.util.HashMap     // Catch:{ all -> 0x0046 }
            r2.<init>()     // Catch:{ all -> 0x0046 }
            java.lang.String r4 = "subject"
            r2.put(r4, r13)     // Catch:{ all -> 0x0046 }
            java.lang.String r4 = "post"
            java.lang.String r6 = "/post/detail"
            r2.put(r4, r6)     // Catch:{ all -> 0x0046 }
            java.lang.String r14 = r21.toString()     // Catch:{ all -> 0x0046 }
            java.lang.String r4 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.g(r14, r4)     // Catch:{ all -> 0x0046 }
            boolean r4 = android.text.TextUtils.isEmpty(r14)     // Catch:{ all -> 0x0046 }
            r6 = 2
            r15 = 0
            if (r4 != 0) goto L_0x0210
            java.lang.String r4 = "-"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ all -> 0x0046 }
            r18 = 6
            r19 = 0
            r16 = 0
            r17 = 0
            r3 = r15
            r15 = r4
            java.util.List r4 = kotlin.text.StringsKt.S0(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0046 }
            int r14 = r4.size()     // Catch:{ all -> 0x0046 }
            if (r14 < r6) goto L_0x0211
            java.lang.Object r14 = r4.get(r3)     // Catch:{ all -> 0x0046 }
            java.lang.Object r2 = r2.get(r14)     // Catch:{ all -> 0x0046 }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0046 }
            java.lang.Object r4 = r4.get(r0)     // Catch:{ all -> 0x0046 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0046 }
            if (r2 == 0) goto L_0x0211
            ak.g r0 = ak.g.f50097a     // Catch:{ all -> 0x0046 }
            boolean r0 = r0.b()     // Catch:{ all -> 0x0046 }
            java.lang.String r3 = "id="
            if (r0 == 0) goto L_0x01ef
            com.transsion.baselib.helper.b r0 = f52516a     // Catch:{ all -> 0x0046 }
            boolean r5 = r0.f(r2)     // Catch:{ all -> 0x0046 }
            if (r5 == 0) goto L_0x0199
            android.net.Uri$Builder r0 = new android.net.Uri$Builder     // Catch:{ all -> 0x0046 }
            r0.<init>()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r0 = r0.encodedPath(r9)     // Catch:{ all -> 0x0046 }
            android.net.Uri r0 = r0.build()     // Catch:{ all -> 0x0046 }
            return r0
        L_0x0199:
            java.lang.String r0 = r0.a(r2)     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x01c6
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r0, r2)     // Catch:{ all -> 0x0046 }
            if (r5 != 0) goto L_0x01c6
            android.net.Uri$Builder r2 = new android.net.Uri$Builder     // Catch:{ all -> 0x0046 }
            r2.<init>()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r0 = r2.encodedPath(r0)     // Catch:{ all -> 0x0046 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0046 }
            r2.<init>()     // Catch:{ all -> 0x0046 }
            r2.append(r3)     // Catch:{ all -> 0x0046 }
            r2.append(r4)     // Catch:{ all -> 0x0046 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r0 = r0.encodedQuery(r2)     // Catch:{ all -> 0x0046 }
            android.net.Uri r0 = r0.build()     // Catch:{ all -> 0x0046 }
            return r0
        L_0x01c6:
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r2, r13)     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x01ef
            android.net.Uri$Builder r0 = new android.net.Uri$Builder     // Catch:{ all -> 0x0046 }
            r0.<init>()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r0 = r0.encodedPath(r11)     // Catch:{ all -> 0x0046 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0046 }
            r2.<init>()     // Catch:{ all -> 0x0046 }
            java.lang.String r3 = "subject_id="
            r2.append(r3)     // Catch:{ all -> 0x0046 }
            r2.append(r4)     // Catch:{ all -> 0x0046 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r0 = r0.encodedQuery(r2)     // Catch:{ all -> 0x0046 }
            android.net.Uri r0 = r0.build()     // Catch:{ all -> 0x0046 }
            return r0
        L_0x01ef:
            android.net.Uri$Builder r0 = new android.net.Uri$Builder     // Catch:{ all -> 0x0046 }
            r0.<init>()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r0 = r0.encodedPath(r2)     // Catch:{ all -> 0x0046 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0046 }
            r2.<init>()     // Catch:{ all -> 0x0046 }
            r2.append(r3)     // Catch:{ all -> 0x0046 }
            r2.append(r4)     // Catch:{ all -> 0x0046 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r0 = r0.encodedQuery(r2)     // Catch:{ all -> 0x0046 }
            android.net.Uri r0 = r0.build()     // Catch:{ all -> 0x0046 }
            return r0
        L_0x0210:
            r3 = r15
        L_0x0211:
            java.lang.String r2 = r21.getPath()     // Catch:{ all -> 0x0046 }
            if (r2 != 0) goto L_0x0219
            r14 = r5
            goto L_0x021a
        L_0x0219:
            r14 = r2
        L_0x021a:
            r15 = r3
        L_0x021b:
            int r2 = r14.length()     // Catch:{ all -> 0x0046 }
            if (r15 >= r2) goto L_0x022c
            char r2 = r14.charAt(r15)     // Catch:{ all -> 0x0046 }
            r4 = 47
            if (r2 != r4) goto L_0x022a
            int r3 = r3 + r0
        L_0x022a:
            int r15 = r15 + r0
            goto L_0x021b
        L_0x022c:
            if (r3 >= r6) goto L_0x0230
            r0 = 0
            return r0
        L_0x0230:
            ak.g r0 = ak.g.f50097a     // Catch:{ all -> 0x0046 }
            boolean r0 = r0.b()     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x02d6
            com.transsion.baselib.helper.b r0 = f52516a     // Catch:{ all -> 0x0046 }
            boolean r2 = r0.f(r14)     // Catch:{ all -> 0x0046 }
            if (r2 == 0) goto L_0x024e
            android.net.Uri$Builder r0 = new android.net.Uri$Builder     // Catch:{ all -> 0x0046 }
            r0.<init>()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r0 = r0.encodedPath(r9)     // Catch:{ all -> 0x0046 }
            android.net.Uri r0 = r0.build()     // Catch:{ all -> 0x0046 }
            return r0
        L_0x024e:
            java.lang.String r2 = r0.a(r14)     // Catch:{ all -> 0x0046 }
            boolean r3 = kotlin.jvm.internal.Intrinsics.c(r2, r14)     // Catch:{ all -> 0x0046 }
            if (r3 != 0) goto L_0x026f
            android.net.Uri$Builder r3 = r21.buildUpon()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r2 = r3.path(r2)     // Catch:{ all -> 0x0046 }
            android.net.Uri r3 = r2.build()     // Catch:{ all -> 0x0046 }
            android.net.Uri r0 = r0.b(r3)     // Catch:{ all -> 0x0046 }
            if (r0 != 0) goto L_0x026e
            android.net.Uri r0 = r2.build()     // Catch:{ all -> 0x0046 }
        L_0x026e:
            return r0
        L_0x026f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r14, r13)     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x02d6
            java.lang.String r0 = r1.getQueryParameter(r12)     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r2 = r21.buildUpon()     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r2 = r2.path(r11)     // Catch:{ all -> 0x0046 }
            android.net.Uri$Builder r2 = r2.clearQuery()     // Catch:{ all -> 0x0046 }
            java.util.Set r3 = r21.getQueryParameterNames()     // Catch:{ all -> 0x0046 }
            kotlin.jvm.internal.Intrinsics.g(r3, r8)     // Catch:{ all -> 0x0046 }
            java.lang.Iterable r3 = (java.lang.Iterable) r3     // Catch:{ all -> 0x0046 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ all -> 0x0046 }
        L_0x0292:
            boolean r4 = r3.hasNext()     // Catch:{ all -> 0x0046 }
            if (r4 == 0) goto L_0x02b4
            java.lang.Object r4 = r3.next()     // Catch:{ all -> 0x0046 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0046 }
            boolean r5 = kotlin.jvm.internal.Intrinsics.c(r4, r12)     // Catch:{ all -> 0x0046 }
            if (r5 == 0) goto L_0x02aa
            if (r0 == 0) goto L_0x0292
            r2.appendQueryParameter(r10, r0)     // Catch:{ all -> 0x0046 }
            goto L_0x0292
        L_0x02aa:
            java.lang.String r5 = r1.getQueryParameter(r4)     // Catch:{ all -> 0x0046 }
            if (r5 == 0) goto L_0x0292
            r2.appendQueryParameter(r4, r5)     // Catch:{ all -> 0x0046 }
            goto L_0x0292
        L_0x02b4:
            if (r0 != 0) goto L_0x02d1
            java.lang.String[] r15 = new java.lang.String[]{r7}     // Catch:{ all -> 0x0046 }
            r18 = 6
            r19 = 0
            r16 = 0
            r17 = 0
            java.util.List r0 = kotlin.text.StringsKt.S0(r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0046 }
            java.lang.Object r0 = kotlin.collections.CollectionsKt.v0(r0)     // Catch:{ all -> 0x0046 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0046 }
            if (r0 == 0) goto L_0x02d1
            r2.appendQueryParameter(r10, r0)     // Catch:{ all -> 0x0046 }
        L_0x02d1:
            android.net.Uri r0 = r2.build()     // Catch:{ all -> 0x0046 }
            return r0
        L_0x02d6:
            com.transsion.baselib.helper.b r0 = f52516a     // Catch:{ all -> 0x0046 }
            android.net.Uri r0 = r0.b(r1)     // Catch:{ all -> 0x0046 }
            if (r0 != 0) goto L_0x02df
            r0 = r1
        L_0x02df:
            return r0
        L_0x02e0:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x02f1
            goto L_0x02f6
        L_0x02f1:
            java.lang.String r0 = "请升级最新版本"
            com.transsion.core.utils.ToastUtil.f(r0)
        L_0x02f6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.baselib.helper.b.g(android.net.Uri):android.net.Uri");
    }

    private final Uri b(Uri uri) {
        return uri;
    }
}
