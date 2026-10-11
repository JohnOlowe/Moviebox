package com.transsion.postdetail.util;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.Video;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.subtitle.helper.LocalVideoUiType;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class u {

    /* compiled from: source */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f59068a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f59069b;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|(2:13|14)|15|17|18|19|20|(2:21|22)|23|25) */
        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|13|14|15|17|18|19|20|21|22|23|25) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x002b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0045 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004d */
        static {
            /*
                com.tn.lib.util.networkinfo.NetworkType[] r0 = com.tn.lib.util.networkinfo.NetworkType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tn.lib.util.networkinfo.NetworkType r2 = com.tn.lib.util.networkinfo.NetworkType.NETWORK_WIFI     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tn.lib.util.networkinfo.NetworkType r3 = com.tn.lib.util.networkinfo.NetworkType.NETWORK_5G     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.tn.lib.util.networkinfo.NetworkType r4 = com.tn.lib.util.networkinfo.NetworkType.NETWORK_4G     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tn.lib.util.networkinfo.NetworkType r4 = com.tn.lib.util.networkinfo.NetworkType.NETWORK_3G     // Catch:{ NoSuchFieldError -> 0x002b }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r5 = 4
                r0[r4] = r5     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tn.lib.util.networkinfo.NetworkType r4 = com.tn.lib.util.networkinfo.NetworkType.NETWORK_2G     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r5 = 5
                r0[r4] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                f59068a = r0
                com.transsion.postdetail.layer.local.LocalUiType[] r0 = com.transsion.postdetail.layer.local.LocalUiType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.transsion.postdetail.layer.local.LocalUiType r4 = com.transsion.postdetail.layer.local.LocalUiType.LAND     // Catch:{ NoSuchFieldError -> 0x0045 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0045 }
                r0[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0045 }
            L_0x0045:
                com.transsion.postdetail.layer.local.LocalUiType r1 = com.transsion.postdetail.layer.local.LocalUiType.MIDDLE     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                com.transsion.postdetail.layer.local.LocalUiType r1 = com.transsion.postdetail.layer.local.LocalUiType.PORTRAIT     // Catch:{ NoSuchFieldError -> 0x0055 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0055 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0055 }
            L_0x0055:
                f59069b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.transsion.postdetail.util.u.a.<clinit>():void");
        }
    }

    public static final Video a(List list) {
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Video video = (Video) it.next();
                Integer definition = video.getDefinition();
                if (definition != null && definition.intValue() == 3) {
                    obj = video;
                }
            }
        }
        if (obj == null && list != null && (!list.isEmpty())) {
            obj = list.get(0);
        }
        return (Video) obj;
    }

    public static final String b(DownloadBean downloadBean) {
        if (downloadBean == null || !downloadBean.isInnerRes()) {
            return "2";
        }
        if (downloadBean == null || downloadBean.getStatus() != 5) {
            return "1";
        }
        return "0";
    }

    public static final LocalVideoUiType c(LocalUiType localUiType) {
        Intrinsics.h(localUiType, "uiType");
        int i11 = a.f59069b[localUiType.ordinal()];
        if (i11 == 1) {
            return LocalVideoUiType.LAND;
        }
        if (i11 == 2) {
            return LocalVideoUiType.MIDDLE;
        }
        if (i11 == 3) {
            return LocalVideoUiType.PORTRAIT;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final String d() {
        return new SimpleDateFormat("HH:mm").format(Long.valueOf(System.currentTimeMillis())).toString();
    }
}
