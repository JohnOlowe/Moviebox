package com.transsion.shorttv.utils;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import hj.i;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ks.b;

/* compiled from: source */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    public static final C0753a f65849e = new C0753a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final String f65850a;

    /* renamed from: b  reason: collision with root package name */
    private final HashSet f65851b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private final HashSet f65852c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    private final HashSet f65853d = new HashSet();

    /* renamed from: com.transsion.shorttv.utils.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0753a {
        public /* synthetic */ C0753a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0753a() {
        }
    }

    public a(String str) {
        Intrinsics.h(str, "pageName");
        this.f65850a = str;
    }

    public static /* synthetic */ void b(a aVar, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, Integer num, String str8, long j11, Boolean bool2, String str9, int i11, Object obj) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        Boolean bool3;
        String str16;
        Integer num2;
        String str17;
        long j12;
        Boolean bool4;
        int i12 = i11;
        String str18 = null;
        if ((i12 & 1) != 0) {
            str10 = null;
        } else {
            str10 = str;
        }
        if ((i12 & 2) != 0) {
            str11 = null;
        } else {
            str11 = str2;
        }
        if ((i12 & 4) != 0) {
            str12 = null;
        } else {
            str12 = str3;
        }
        if ((i12 & 8) != 0) {
            str13 = null;
        } else {
            str13 = str4;
        }
        if ((i12 & 16) != 0) {
            str14 = null;
        } else {
            str14 = str5;
        }
        if ((i12 & 32) != 0) {
            str15 = null;
        } else {
            str15 = str6;
        }
        if ((i12 & 64) != 0) {
            bool3 = null;
        } else {
            bool3 = bool;
        }
        if ((i12 & 128) != 0) {
            str16 = null;
        } else {
            str16 = str7;
        }
        if ((i12 & 256) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i12 & 512) != 0) {
            str17 = null;
        } else {
            str17 = str8;
        }
        if ((i12 & 1024) != 0) {
            j12 = 0;
        } else {
            j12 = j11;
        }
        if ((i12 & 2048) != 0) {
            bool4 = Boolean.FALSE;
        } else {
            bool4 = bool2;
        }
        if ((i12 & 4096) == 0) {
            str18 = str9;
        }
        aVar.a(str10, str11, str12, str13, str14, str15, bool3, str16, num2, str17, j12, bool4, str18);
    }

    public static /* synthetic */ void d(a aVar, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, String str7, Integer num, String str8, Boolean bool3, String str9, int i11, Object obj) {
        String str10;
        String str11;
        String str12;
        Boolean bool4;
        Boolean bool5;
        String str13;
        Integer num2;
        String str14;
        Boolean bool6;
        String str15;
        int i12 = i11;
        if ((i12 & 8) != 0) {
            str10 = null;
        } else {
            str10 = str4;
        }
        if ((i12 & 16) != 0) {
            str11 = null;
        } else {
            str11 = str5;
        }
        if ((i12 & 32) != 0) {
            str12 = null;
        } else {
            str12 = str6;
        }
        if ((i12 & 64) != 0) {
            bool4 = null;
        } else {
            bool4 = bool;
        }
        if ((i12 & 128) != 0) {
            bool5 = null;
        } else {
            bool5 = bool2;
        }
        if ((i12 & 256) != 0) {
            str13 = null;
        } else {
            str13 = str7;
        }
        if ((i12 & 512) != 0) {
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i12 & 1024) != 0) {
            str14 = null;
        } else {
            str14 = str8;
        }
        if ((i12 & 2048) != 0) {
            bool6 = Boolean.FALSE;
        } else {
            bool6 = bool3;
        }
        if ((i12 & 4096) != 0) {
            str15 = null;
        } else {
            str15 = str9;
        }
        aVar.c(str, str2, str3, str10, str11, str12, bool4, bool5, str13, num2, str14, bool6, str15);
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x007c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x007d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.Boolean r16, java.lang.String r17, java.lang.Integer r18, java.lang.String r19, long r20, java.lang.Boolean r22, java.lang.String r23) {
        /*
            r9 = this;
            r0 = r9
            r1 = r10
            r2 = r12
            r3 = r13
            r4 = r18
            if (r1 == 0) goto L_0x0108
            int r5 = r10.length()
            if (r5 != 0) goto L_0x0010
            goto L_0x0108
        L_0x0010:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.lang.String r6 = ""
            if (r11 != 0) goto L_0x001b
            r7 = r6
            goto L_0x001c
        L_0x001b:
            r7 = r11
        L_0x001c:
            java.lang.String r8 = "item_type"
            r5.put(r8, r7)
            if (r2 != 0) goto L_0x0025
            r7 = r6
            goto L_0x0026
        L_0x0025:
            r7 = r2
        L_0x0026:
            java.lang.String r8 = "opt_type"
            r5.put(r8, r7)
            com.transsion.shorttv.bean.ShortTvItemType r7 = com.transsion.shorttv.bean.ShortTvItemType.OP_SUBJECTS_MOVIE
            java.lang.String r7 = r7.getValue()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r12, r7)
            if (r7 == 0) goto L_0x0045
            if (r3 == 0) goto L_0x0079
            java.util.HashSet r2 = r0.f65851b
            boolean r2 = r2.contains(r13)
            java.util.HashSet r7 = r0.f65851b
            r7.add(r13)
            goto L_0x007a
        L_0x0045:
            com.transsion.shorttv.bean.ShortTvItemType r7 = com.transsion.shorttv.bean.ShortTvItemType.BANNER
            java.lang.String r7 = r7.getValue()
            boolean r7 = kotlin.jvm.internal.Intrinsics.c(r12, r7)
            if (r7 == 0) goto L_0x005f
            if (r4 == 0) goto L_0x0079
            java.util.HashSet r2 = r0.f65852c
            boolean r2 = r2.contains(r4)
            java.util.HashSet r7 = r0.f65852c
            r7.add(r4)
            goto L_0x007a
        L_0x005f:
            com.transsion.shorttv.bean.ShortTvItemType r7 = com.transsion.shorttv.bean.ShortTvItemType.OP_RANKING
            java.lang.String r7 = r7.getValue()
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r12, r7)
            if (r2 == 0) goto L_0x0079
            if (r3 == 0) goto L_0x0079
            java.util.HashSet r2 = r0.f65853d
            boolean r2 = r2.contains(r13)
            java.util.HashSet r7 = r0.f65853d
            r7.add(r13)
            goto L_0x007a
        L_0x0079:
            r2 = 0
        L_0x007a:
            if (r2 == 0) goto L_0x007d
            return
        L_0x007d:
            if (r3 != 0) goto L_0x0080
            r3 = r6
        L_0x0080:
            java.lang.String r2 = "subject_id"
            r5.put(r2, r3)
            if (r14 != 0) goto L_0x0089
            r2 = r6
            goto L_0x008a
        L_0x0089:
            r2 = r14
        L_0x008a:
            java.lang.String r3 = "group_id"
            r5.put(r3, r2)
            if (r15 != 0) goto L_0x0092
            goto L_0x0093
        L_0x0092:
            r6 = r15
        L_0x0093:
            java.lang.String r2 = "ops"
            r5.put(r2, r6)
            java.lang.String r2 = java.lang.String.valueOf(r16)
            java.lang.String r3 = "has_resource"
            r5.put(r3, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = r17
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "deeplink"
            r5.put(r3, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "position"
            r5.put(r3, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = r19
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "cover"
            r5.put(r3, r2)
            java.lang.String r2 = "browse_duration"
            java.lang.String r3 = java.lang.String.valueOf(r20)
            r5.put(r2, r3)
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r3 = r22
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r3, r2)
            if (r2 == 0) goto L_0x00ee
            java.lang.String r2 = "1"
            goto L_0x00f0
        L_0x00ee:
            java.lang.String r2 = "0"
        L_0x00f0:
            java.lang.String r3 = "builtin"
            r5.put(r3, r2)
            java.lang.String r2 = java.lang.String.valueOf(r23)
            java.lang.String r3 = "tag"
            r5.put(r3, r2)
            ks.b r2 = ks.b.f75608a
            r2.a()
            hj.i r2 = hj.i.f61672a
            r2.D(r10, r5)
        L_0x0108:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv.utils.a.a(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.String, java.lang.Integer, java.lang.String, long, java.lang.Boolean, java.lang.String):void");
    }

    public final void c(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, Boolean bool2, String str7, Integer num, String str8, Boolean bool3, String str9) {
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        if (str != null && str.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str15 = "";
            if (str2 == null) {
                str10 = str15;
            } else {
                str10 = str2;
            }
            linkedHashMap.put("item_type", str10);
            if (str3 == null) {
                str11 = str15;
            } else {
                str11 = str3;
            }
            linkedHashMap.put("opt_type", str11);
            if (str4 == null) {
                str12 = str15;
            } else {
                str12 = str4;
            }
            linkedHashMap.put("subject_id", str12);
            if (str5 == null) {
                str13 = str15;
            } else {
                str13 = str5;
            }
            linkedHashMap.put("group_id", str13);
            if (str6 != null) {
                str15 = str6;
            }
            linkedHashMap.put("ops", str15);
            linkedHashMap.put("has_resource", String.valueOf(bool));
            linkedHashMap.put("check_in", String.valueOf(bool2));
            StringBuilder sb2 = new StringBuilder();
            String str16 = str7;
            sb2.append(str7);
            linkedHashMap.put("deeplink", sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            Integer num2 = num;
            sb3.append(num);
            linkedHashMap.put(RequestParameters.POSITION, sb3.toString());
            linkedHashMap.put("cover", str8);
            if (Intrinsics.c(bool3, Boolean.TRUE)) {
                str14 = "1";
            } else {
                str14 = "0";
            }
            linkedHashMap.put("builtin", str14);
            linkedHashMap.put("tag", String.valueOf(str9));
            b.f75608a.a();
            i.f61672a.p(str, linkedHashMap);
        }
    }
}
