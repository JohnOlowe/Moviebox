/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.proxy;

import android.app.Application;
import androidx.collection.s;
import com.blankj.utilcode.util.Utils;
import com.danikula.videocache.q;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.AppDatabase$g1;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.download.DownloadRange;
import com.transsnet.downloader.core.task.DownloadTaskUtil;
import com.transsnet.downloader.proxy.DownloadFileCache$a;
import com.transsnet.downloader.proxy.DownloadFileCache$updateDBRanges$1;
import com.transsnet.downloader.proxy.DownloadFileCache$updateDBRanges$lambda$6$$inlined$sortBy$1;
import com.transsnet.downloader.proxy.a;
import com.transsnet.downloader.proxy.c;
import com.transsnet.downloader.util.DownloadUtil;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import lj.n0;
import nh.m;
import ny.d;

public final class DownloadFileCache
implements com.danikula.videocache.a {
    private final long a;
    private long b;
    private final Lazy c;
    private RandomAccessFile d;
    private DownloadBean e;
    private String f;
    private c g;
    private ConcurrentHashMap h;
    private DownloadRange i;
    private int j;
    private String k;
    private long l;
    private com.danikula.videocache.m m;
    private boolean n;
    private final d o;

    public DownloadFileCache() {
        long l8;
        this.a = l8 = 0x300000L;
        this.b = l8;
        Object object = new a();
        this.c = object = LazyKt.b((Function0)object);
        object = new ConcurrentHashMap();
        this.h = object;
        this.k = "";
        this.n = true;
        this.o = object = new DownloadFileCache$a(this);
    }

    public static /* synthetic */ n0 a() {
        return DownloadFileCache.m();
    }

    public static final /* synthetic */ long b(DownloadFileCache downloadFileCache) {
        return downloadFileCache.l;
    }

    public static final /* synthetic */ DownloadRange c(DownloadFileCache downloadFileCache) {
        return downloadFileCache.i;
    }

    public static final /* synthetic */ com.danikula.videocache.m d(DownloadFileCache downloadFileCache) {
        return downloadFileCache.m;
    }

    public static final /* synthetic */ n0 e(DownloadFileCache downloadFileCache) {
        return downloadFileCache.k();
    }

    private final void g(long l8) {
        boolean bl;
        DownloadFileCache downloadFileCache = this;
        long l9 = l8;
        Object object = this.i;
        if (object != null) {
            Intrinsics.e(object);
            bl = ((DownloadRange)object).contains(l8);
            if (bl) {
                return;
            }
        }
        if ((object = downloadFileCache.e) == null) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        Object object2 = new StringBuilder();
        Object object3 = "checkDownloadNewV2Ranges = ";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(bl);
        q.a(((StringBuilder)object2).toString());
        object = downloadFileCache.e;
        if (object != null) {
            boolean bl2;
            boolean bl3;
            DownloadRange downloadRange;
            int n8;
            object2 = downloadFileCache.i;
            object3 = ((DownloadBean)object).getDownloadRanges().iterator();
            while ((n8 = object3.hasNext()) != 0) {
                int n9;
                downloadRange = (DownloadRange)object3.next();
                bl3 = downloadRange.contains(l9);
                if (!bl3) continue;
                downloadFileCache.j = n9 = downloadRange.getThreadIndex();
                downloadFileCache.i = downloadRange;
                break;
            }
            object3 = lg.a.a;
            n8 = downloadFileCache.j;
            Object object4 = downloadFileCache.i;
            Long l10 = null;
            if (object4 != null) {
                bl3 = ((DownloadRange)object4).isDownloading();
                object4 = bl3;
            } else {
                bl3 = false;
                object4 = null;
            }
            Object object5 = downloadFileCache.i;
            if (object5 != null) {
                bl2 = ((DownloadRange)object5).isRangeDownloadSuccess();
                object5 = bl2;
            } else {
                bl2 = false;
                object5 = null;
            }
            Object object6 = downloadFileCache.i;
            if (object6 != null) {
                int n10 = ((DownloadRange)object6).getRangeId();
                object6 = n10;
            } else {
                object6 = "range is null";
            }
            Object object7 = downloadFileCache.i;
            if (object7 != null) {
                long l11 = ((DownloadRange)object7).getStart();
                object7 = l11;
            } else {
                object7 = null;
            }
            Object object8 = downloadFileCache.i;
            if (object8 != null) {
                long l12 = ((DownloadRange)object8).getEnd();
                object8 = l12;
            } else {
                object8 = null;
            }
            Object object9 = downloadFileCache.i;
            if (object9 != null) {
                long l13 = ((DownloadRange)object9).getProgress();
                l10 = l13;
            }
            object9 = ((DownloadBean)object).getResourceId();
            String string2 = ((DownloadBean)object).getName();
            CharSequence charSequence = new StringBuilder();
            Object object10 = object2;
            object2 = "download&play checkDownloadNewV2Ranges, offset=";
            charSequence.append((String)object2);
            charSequence.append(l9);
            charSequence.append(",index = ");
            charSequence.append(n8);
            charSequence.append(" \n                  currentRange, isDownloading: ");
            charSequence.append(object4);
            charSequence.append(", downloadSuccess: ");
            charSequence.append(object5);
            charSequence.append("\n                  rangeId: ");
            charSequence.append(object6);
            charSequence.append(", start: ");
            charSequence.append(object7);
            charSequence.append(", end: ");
            charSequence.append(object8);
            charSequence.append(",progress: ");
            charSequence.append(l10);
            charSequence.append("\n                  resourceId:");
            charSequence.append((String)object9);
            charSequence.append(",name:");
            charSequence.append(string2);
            charSequence.append("\n                ");
            Object object11 = StringsKt.n(charSequence.toString());
            Object object12 = "download";
            int n11 = 1;
            ((a$a)object3).c((String)object12, (String)object11, n11 != 0);
            object11 = downloadFileCache.i;
            if (object11 != null) {
                Intrinsics.e(object11);
                boolean bl4 = ((DownloadRange)object11).isDownloading();
                if (!bl4) {
                    object11 = downloadFileCache.i;
                    Intrinsics.e(object11);
                    bl4 = ((DownloadRange)object11).isRangeDownloadSuccess();
                    if (!bl4 && (bl4 = ((m)(object11 = nh.m.a)).e())) {
                        boolean bl5;
                        object11 = downloadFileCache.g;
                        if (object11 != null) {
                            object12 = ((DownloadBean)object).getResourceId();
                            n11 = downloadFileCache.j;
                            object2 = downloadFileCache.i;
                            Intrinsics.e(object2);
                            object3 = object10;
                            object11.a((String)object12, n11, (DownloadRange)object10, (DownloadRange)object2);
                        } else {
                            object3 = object10;
                        }
                        object11 = downloadFileCache.h.entrySet().iterator();
                        while (bl5 = object11.hasNext()) {
                            object12 = object11.next();
                            charSequence = object12.getKey();
                            object2 = ((DownloadBean)object).getResourceId();
                            if (object2 == null) {
                                object2 = ((DownloadBean)object).getUrl();
                            }
                            if ((n11 = (int)(Intrinsics.c(charSequence, object2) ? 1 : 0)) == 0) continue;
                            object12 = (c)object12.getValue();
                            charSequence = ((DownloadBean)object).getResourceId();
                            int n12 = downloadFileCache.j;
                            downloadRange = downloadFileCache.i;
                            Intrinsics.e(downloadRange);
                            object12.a((String)charSequence, n12, (DownloadRange)object3, downloadRange);
                        }
                    }
                }
            }
        }
    }

    private final void h(String object, long l8) {
        boolean bl;
        Object object2 = this.e;
        if (object2 != null) {
            object2 = ((DownloadBean)object2).getDownloadRanges();
        } else {
            bl = false;
            object2 = null;
        }
        object2 = (Collection)object2;
        if (object2 != null && !(bl = object2.isEmpty())) {
            int n8;
            object2 = this.e;
            Intrinsics.e(object2);
            object2 = ((DownloadBean)object2).getDownloadRanges().iterator();
            while ((n8 = object2.hasNext()) != 0) {
                int n9;
                boolean bl2;
                Object object3;
                boolean bl3;
                StringBuilder stringBuilder;
                Object object4;
                long l9;
                Object object5 = (DownloadRange)object2.next();
                boolean n10 = ((DownloadRange)object5).contains(l8);
                if (!n10) continue;
                object2 = this.i;
                long l10 = ((DownloadRange)object5).getStart();
                long l11 = ((DownloadRange)object5).totalProgress();
                long l12 = l8 - l11;
                long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                if (l13 <= 0 && (l9 = l10 == l8 ? 0 : (l10 < l8 ? -1 : 1)) <= 0) {
                    this.i = object5;
                    object4 = new StringBuilder();
                    ((StringBuilder)object4).append((String)object);
                    ((StringBuilder)object4).append("_range1");
                    object4 = ((StringBuilder)object4).toString();
                    n8 = ((DownloadRange)object5).getRangeId();
                    stringBuilder = new StringBuilder();
                    stringBuilder.append((String)object);
                    stringBuilder.append(" \u6682\u505c\u5f53\u524d\u7ebf\u7a0b\uff0c\u542f\u52a8\u65b0\u7ebf\u7a0b\u4e0b\u8f7d, \u5df2\u7ecf\u4e0b\u8f7d\uff0c\u76f4\u63a5\u8fd4\u56de, offset = ");
                    stringBuilder.append(l8);
                    stringBuilder.append(", rangeId = ");
                    stringBuilder.append(n8);
                    object = stringBuilder.toString();
                    this.r((String)object4, (String)object);
                } else {
                    l10 = ((DownloadRange)object5).getStart();
                    l11 = ((DownloadRange)object5).getProgress();
                    l10 += l11;
                    l11 = this.b;
                    long l14 = l8 - (l10 += l11);
                    long l15 = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                    if (l15 < 0) {
                        this.i = object5;
                        object5 = new StringBuilder();
                        ((StringBuilder)object5).append((String)object);
                        ((StringBuilder)object5).append("_range2");
                        object5 = ((StringBuilder)object5).toString();
                        object4 = new StringBuilder();
                        ((StringBuilder)object4).append((String)object);
                        ((StringBuilder)object4).append(" \u6682\u505c\u5f53\u524d\u7ebf\u7a0b\uff0c\u542f\u52a8\u65b0\u7ebf\u7a0b\u4e0b\u8f7d, \u5c0f\u4e8e\u9608\u503c\uff0c\u7b49\u5f85\u4e0b\u8f7d,\u53ea\u7684\u542f\u52a8\u7ebf\u7a0b\uff0c\u4e0d\u5904\u7406range, offset = ");
                        ((StringBuilder)object4).append(l8);
                        object = ((StringBuilder)object4).toString();
                        this.r((String)object5, (String)object);
                    } else {
                        l10 = ((DownloadRange)object5).getEnd() - l8;
                        long l16 = l10 - (l11 = this.b);
                        long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
                        if (l17 < 0) {
                            object4 = new StringBuilder();
                            ((StringBuilder)object4).append((String)object);
                            ((StringBuilder)object4).append("_range3");
                            object4 = ((StringBuilder)object4).toString();
                            stringBuilder = new StringBuilder();
                            stringBuilder.append((String)object);
                            stringBuilder.append(" \u6682\u505c\u5f53\u524d\u7ebf\u7a0b\uff0c\u542f\u52a8\u65b0\u7ebf\u7a0b\u4e0b\u8f7d, \u65b0\u589e\u5206\u7247\u5c0f\u4e8e\u9608\u503c\uff0c\u4f7f\u7528\u9608\u503c\u5927\u5c0f, offset = ");
                            stringBuilder.append(l8);
                            object = stringBuilder.toString();
                            this.r((String)object4, (String)object);
                            long l18 = ((DownloadRange)object5).getEnd();
                            l10 = this.b;
                            l8 = l18 - l10;
                        } else {
                            object4 = new StringBuilder();
                            ((StringBuilder)object4).append((String)object);
                            ((StringBuilder)object4).append("_range4");
                            object4 = ((StringBuilder)object4).toString();
                            stringBuilder = new StringBuilder();
                            stringBuilder.append((String)object);
                            stringBuilder.append(" \u6682\u505c\u5f53\u524d\u7ebf\u7a0b\uff0c\u542f\u52a8\u65b0\u7ebf\u7a0b\u4e0b\u8f7d, \u65b0\u589e\u5206\u7247\u5927\u4e8e\u9608\u503c, offset = ");
                            stringBuilder.append(l8);
                            object = stringBuilder.toString();
                            this.r((String)object4, (String)object);
                        }
                        object = nh.m.a;
                        bl3 = ((m)object).e();
                        if (bl3) {
                            object = new DownloadRange();
                            object4 = this.e;
                            if (object4 == null || (object4 = ((DownloadBean)object4).getResourceId()) == null) {
                                boolean bl4 = false;
                                object4 = 0;
                            }
                            int n11 = object4.hashCode();
                            ((DownloadRange)object).setThreadId(n11);
                            int n12 = s.a(((DownloadRange)object5).getEnd() + l8);
                            ((DownloadRange)object).setRangeId(n12);
                            object4 = ((DownloadRange)object5).getResourceId();
                            ((DownloadRange)object).setResourceId((String)object4);
                            ((DownloadRange)object).setStart(l8);
                            l8 = ((DownloadRange)object5).getEnd();
                            ((DownloadRange)object).setEnd(l8);
                            ((DownloadRange)object).setProgress(0L);
                            l8 = ((DownloadRange)object).getStart();
                            l10 = 1L;
                            ((DownloadRange)object5).setEnd(l8 -= l10);
                            object3 = this.e;
                            if (object3 != null && (object3 = ((DownloadBean)object3).getDownloadRanges()) != null) {
                                object3.add(object);
                            }
                            this.i = object;
                            object = this.e;
                            if (object != null) {
                                object = ((DownloadBean)object).getDownloadRanges();
                            } else {
                                bl3 = false;
                                object = null;
                            }
                            this.s((List)object);
                        }
                    }
                }
                object = this.i;
                if (object == null) break;
                Intrinsics.e(object);
                bl3 = ((DownloadRange)object).isRangeDownloadSuccess();
                if (bl3) break;
                object = this.i;
                Intrinsics.e(object);
                bl3 = ((DownloadRange)object).isDownloading();
                if (bl3 || !(bl3 = ((m)(object = nh.m.a)).e())) break;
                object = this.g;
                if (object != null) {
                    object3 = this.e;
                    if (object3 != null) {
                        object3 = ((DownloadBean)object3).getResourceId();
                    } else {
                        bl2 = false;
                        object3 = null;
                    }
                    n9 = this.j;
                    object5 = this.i;
                    Intrinsics.e(object5);
                    object.a((String)object3, n9, (DownloadRange)object2, (DownloadRange)object5);
                }
                object = this.h.entrySet().iterator();
                while (bl2 = object.hasNext()) {
                    object3 = object.next();
                    Object object6 = object3.getKey();
                    object5 = this.e;
                    if (object5 == null || (object5 = ((DownloadBean)object5).getResourceId()) == null) {
                        object5 = this.e;
                        if (object5 != null) {
                            object5 = ((DownloadBean)object5).getUrl();
                        } else {
                            n8 = 0;
                            object5 = null;
                        }
                    }
                    if ((n9 = (int)(Intrinsics.c(object6, object5) ? 1 : 0)) == 0) continue;
                    object3 = (c)object3.getValue();
                    object6 = this.e;
                    if (object6 != null) {
                        object6 = ((DownloadBean)object6).getResourceId();
                    } else {
                        n9 = 0;
                        object6 = null;
                    }
                    n8 = this.j;
                    object4 = this.i;
                    Intrinsics.e(object4);
                    object3.a((String)object6, n8, (DownloadRange)object2, (DownloadRange)object4);
                }
                break block0;
            }
        }
    }

    private final n0 k() {
        return (n0)this.c.getValue();
    }

    private static final n0 m() {
        AppDatabase$g1 appDatabase$g1 = AppDatabase.p;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        return appDatabase$g1.b(application).q1();
    }

    private final void r(String charSequence, String string2) {
        String string3 = this.k;
        boolean bl = Intrinsics.c(string3, charSequence);
        if (bl) {
            return;
        }
        this.k = charSequence;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("================range,  ");
        ((StringBuilder)charSequence).append(string2);
        q.a(((StringBuilder)charSequence).toString());
    }

    private final void s(List list2) {
        boolean bl;
        Object object = list2;
        object = list2;
        if (object != null && !(bl = object.isEmpty())) {
            Object object2 = new ArrayList();
            object2.addAll(object);
            int n8 = object2.size();
            int n9 = 1;
            if (n8 > n9) {
                object = new DownloadFileCache$updateDBRanges$lambda$6$$inlined$sortBy$1();
                CollectionsKt.A(object2, (Comparator)object);
            }
            list2.clear();
            list2.addAll(object2);
            object2 = o0.a(y0.b());
            n8 = 0;
            object = null;
            DownloadFileCache$updateDBRanges$1 downloadFileCache$updateDBRanges$1 = new DownloadFileCache$updateDBRanges$1(list2, this, null);
            int n10 = 3;
            n9 = 0;
            kotlinx.coroutines.i.d((kotlinx.coroutines.n0)object2, null, null, downloadFileCache$updateDBRanges$1, n10, null);
        }
    }

    public long A() {
        Object object = this.e;
        long l8 = object != null && (object = ((DownloadBean)object).getSize()) != null ? (Long)object : 0L;
        return l8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void B() {
        Throwable throwable3;
        String string2;
        Object object;
        Object object2;
        String string3;
        block9: {
            Throwable throwable22;
            block8: {
                int n8;
                Object object3;
                block7: {
                    block6: {
                        string3 = null;
                        try {
                            object3 = this.e;
                            if (object3 == null) break block6;
                            object3 = ((DownloadBean)object3).getPath();
                            break block7;
                        }
                        catch (Throwable throwable22) {
                            break block8;
                        }
                    }
                    n8 = 0;
                    object3 = null;
                }
                if (object3 != null && (n8 = object3.length()) != 0) {
                    object3 = "1-path create";
                    q.b((String)object3);
                    Object object4 = this.e;
                    object4 = object4 != null ? ((DownloadBean)object4).getPath() : null;
                    String string4 = "r";
                    this.d = object3 = new RandomAccessFile((String)object4, string4);
                    return;
                }
                object3 = "path is null, is not downloading";
                q.b((String)object3);
                return;
            }
            object2 = this.e;
            object2 = object2 != null ? ((DownloadBean)object2).getPath() : null;
            object = new StringBuilder();
            string2 = "1--path = ";
            ((StringBuilder)object).append(string2);
            ((StringBuilder)object).append((String)object2);
            object2 = ",error = ";
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append(throwable22);
            q.b(((StringBuilder)object).toString());
            Object object5 = "2-path create";
            try {
                q.b((String)object5);
                object = this.e;
                object = object != null ? ((DownloadBean)object).getPath() : null;
            }
            catch (Throwable throwable3) {
                break block9;
            }
            string2 = "rwd";
            this.d = object5 = new RandomAccessFile((String)object, string2);
            return;
        }
        object = this.e;
        if (object != null) {
            string3 = ((DownloadBean)object).getPath();
        }
        object = new StringBuilder();
        string2 = "2--path = ";
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(throwable3);
        string3 = ((StringBuilder)object).toString();
        q.b(string3);
    }

    public void C(long l8) {
        long l9;
        Object object = DownloadTaskUtil.a;
        boolean n8 = ((DownloadTaskUtil)object).j();
        if (n8) {
            this.g(l8);
            return;
        }
        object = this.i;
        String string2 = null;
        if (object == null) {
            object = lg.a.a;
            Object object2 = this.e;
            if (object2 != null) {
                object2 = ((DownloadBean)object2).getResourceId();
            } else {
                boolean bl = false;
                object2 = null;
            }
            Object object3 = this.e;
            if (object3 != null) {
                string2 = ((DownloadBean)object3).getName();
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append("download&play currentRangeNull currentRange is null, offset = ");
            ((StringBuilder)object3).append(l8);
            ((StringBuilder)object3).append(",resourceId=");
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(",,name=");
            ((StringBuilder)object3).append(string2);
            String string3 = ((StringBuilder)object3).toString();
            ((a$a)object).i("download", string3, true);
            return;
        }
        Intrinsics.e(object);
        long l10 = ((DownloadRange)object).getStart();
        object = this.i;
        Intrinsics.e(object);
        long l11 = ((DownloadRange)object).totalProgress();
        long l12 = l8 == l11 ? 0 : (l8 < l11 ? -1 : 1);
        if (l12 <= 0 && (l9 = l10 == l8 ? 0 : (l10 < l8 ? -1 : 1)) <= 0) {
            object = new StringBuilder();
            ((StringBuilder)object).append("\u5f53\u524d\u5206\u7247\u5df2\u4e0b\u8f7d\u8fdb\u5ea6\u5185\uff0c\u4e0d\u505a\u4efb\u4f55\u5904\u7406\uff0c\u76f4\u63a5\u8fd4\u56de, offset = ");
            ((StringBuilder)object).append(l8);
            String string4 = ((StringBuilder)object).toString();
            this.r("currentRange1", string4);
            return;
        }
        object = this.i;
        Intrinsics.e(object);
        l10 = ((DownloadRange)object).getStart();
        long l13 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1);
        if (l13 < 0) {
            this.h("beforeRange", l8);
            return;
        }
        object = this.i;
        Intrinsics.e(object);
        l10 = ((DownloadRange)object).getEnd();
        long l14 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1);
        if (l14 < 0) {
            int n9;
            int n10;
            Object object4;
            Object object5;
            Object object6;
            object = this.i;
            Intrinsics.e(object);
            l10 = ((DownloadRange)object).getStart();
            object = this.i;
            Intrinsics.e(object);
            l11 = ((DownloadRange)object).getProgress();
            l10 += l11;
            l11 = this.b;
            long l15 = l8 - (l10 += l11);
            long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
            if (l16 < 0) {
                object = new StringBuilder();
                ((StringBuilder)object).append("\u5f53\u524d\u5206\u7247\u5185\uff0c\u5feb\u8fdb\u5c0f\u4e8e\u9608\u503c\uff0c\u7b49\u5f85\u4e0b\u8f7d, offset = ");
                ((StringBuilder)object).append(l8);
                String string5 = ((StringBuilder)object).toString();
                this.r("currentRange21", string5);
                return;
            }
            object = this.i;
            Intrinsics.e(object);
            l10 = ((DownloadRange)object).getEnd() - l8;
            l11 = this.b;
            long l17 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            if (l17 < 0) {
                object = new StringBuilder();
                object6 = "\u5f53\u524d\u5206\u7247\u5185\uff0c\uff08\u6682\u505c\u5f53\u524d\u7ebf\u7a0b\uff0c\u542f\u52a8\u65b0\u7ebf\u7a0b\u4e0b\u8f7d\uff09\u5feb\u8fdb \u65b0\u589e\u5206\u7247\u5c0f\u4e8e\u9608\u503c\uff0c\u4f7f\u7528\u9608\u503c\u5927\u5c0f, offset = ";
                ((StringBuilder)object).append((String)object6);
                ((StringBuilder)object).append(l8);
                object5 = ((StringBuilder)object).toString();
                object4 = "currentRange22";
                this.r((String)object4, (String)object5);
                object5 = this.i;
                Intrinsics.e(object5);
                l8 = ((DownloadRange)object5).getEnd();
                l10 = this.b;
                l8 -= l10;
            } else {
                object = new StringBuilder();
                ((StringBuilder)object).append("\u5f53\u524d\u5206\u7247\u5185\uff0c\uff08\u6682\u505c\u5f53\u524d\u7ebf\u7a0b\uff0c\u542f\u52a8\u65b0\u7ebf\u7a0b\u4e0b\u8f7d\uff09\u5feb\u8fdb \u65b0\u589e\u5206\u7247\u5927\u4e8e\u9608\u503c, offset = ");
                ((StringBuilder)object).append(l8);
                object = ((StringBuilder)object).toString();
                object6 = "currentRange23";
                this.r((String)object6, (String)object);
            }
            object = nh.m.a;
            boolean bl = ((m)object).e();
            if (!bl) {
                return;
            }
            object = new DownloadRange();
            object6 = this.e;
            if (object6 == null || (object6 = ((DownloadBean)object6).getResourceId()) == null) {
                n10 = 0;
                object6 = 0;
            }
            n10 = object6.hashCode();
            ((DownloadRange)object).setThreadId(n10);
            object6 = this.i;
            Intrinsics.e(object6);
            n10 = s.a(((DownloadRange)object6).getEnd() + l8);
            ((DownloadRange)object).setRangeId(n10);
            object6 = this.i;
            Intrinsics.e(object6);
            object6 = ((DownloadRange)object6).getResourceId();
            ((DownloadRange)object).setResourceId((String)object6);
            ((DownloadRange)object).setStart(l8);
            object5 = this.i;
            Intrinsics.e(object5);
            l8 = ((DownloadRange)object5).getEnd();
            ((DownloadRange)object).setEnd(l8);
            l8 = 0L;
            ((DownloadRange)object).setProgress(l8);
            object5 = this.i;
            Intrinsics.e(object5);
            l10 = ((DownloadRange)object).getStart();
            l11 = 1L;
            ((DownloadRange)object5).setEnd(l10 -= l11);
            object5 = this.e;
            if (object5 != null && (object5 = ((DownloadBean)object5).getDownloadRanges()) != null) {
                object5.add(object);
            }
            object5 = this.i;
            this.i = object;
            object4 = this.e;
            object4 = object4 != null ? ((DownloadBean)object4).getDownloadRanges() : null;
            this.s((List)object4);
            object4 = this.g;
            if (object4 != null) {
                object6 = this.e;
                if (object6 != null) {
                    object6 = ((DownloadBean)object6).getResourceId();
                } else {
                    n10 = 0;
                    object6 = null;
                }
                n9 = this.j;
                object4.a((String)object6, n9, (DownloadRange)object5, (DownloadRange)object);
            }
            object4 = this.h.entrySet().iterator();
            while ((n10 = (int)(object4.hasNext() ? 1 : 0)) != 0) {
                int n11;
                object6 = object4.next();
                Object object7 = object6.getKey();
                Object object8 = this.e;
                if (object8 == null || (object8 = ((DownloadBean)object8).getResourceId()) == null) {
                    object8 = this.e;
                    if (object8 != null) {
                        object8 = ((DownloadBean)object8).getUrl();
                    } else {
                        n11 = 0;
                        object8 = null;
                    }
                }
                if ((n9 = (int)(Intrinsics.c(object7, object8) ? 1 : 0)) == 0) continue;
                object6 = (c)object6.getValue();
                object7 = this.e;
                if (object7 != null) {
                    object7 = ((DownloadBean)object7).getResourceId();
                } else {
                    n9 = 0;
                    object7 = null;
                }
                n11 = this.j;
                object6.a((String)object7, n11, (DownloadRange)object5, (DownloadRange)object);
            }
            return;
        }
        this.h("afterRange", l8);
    }

    /*
     * Enabled aggressive block sorting
     */
    public int D(byte[] byArray, long l8, int n8, String object) {
        int n9;
        Object object2;
        long l9;
        long l10;
        long l11;
        long l12;
        long l13;
        Intrinsics.h(byArray, "buffer");
        Object object3 = "url";
        Intrinsics.h(object, (String)object3);
        object = this.d;
        if (object == null) {
            this.B();
        }
        if ((l13 = (l12 = (l11 = (object = this.d) != null ? ((RandomAccessFile)object).length() : l10) - (l10 = 0L)) == 0L ? 0 : (l12 < 0L ? -1 : 1)) == false && (l13 = (l9 = (l11 = (object = this.i) != null ? ((DownloadRange)object).getProgress() : l10) - l10) == 0L ? 0 : (l9 < 0L ? -1 : 1)) > 0) {
            object = "read error, create new data file";
            q.f((String)object);
            this.B();
        }
        if ((object = this.d) != null) {
            ((RandomAccessFile)object).seek(l8);
        }
        object = this.i;
        Intrinsics.e(object);
        l10 = ((DownloadRange)object).totalProgress();
        l13 = l8 == l10 ? 0 : (l8 < l10 ? -1 : 1);
        int n10 = -1;
        if (l13 <= 0 && (object = this.d) != null) {
            object2 = null;
            n9 = ((RandomAccessFile)object).read(byArray, 0, n8);
        } else {
            n9 = n10;
        }
        if (n9 == n10) {
            Object object4 = this.d;
            l13 = 0;
            object = null;
            if (object4 != null) {
                l10 = ((RandomAccessFile)object4).length();
                object4 = l10;
            } else {
                n8 = 0;
                object4 = null;
            }
            object3 = this.i;
            if (object3 != null) {
                n10 = ((DownloadRange)object3).getRangeId();
                object3 = n10;
            } else {
                n10 = 0;
                object3 = null;
            }
            object2 = this.i;
            if (object2 != null) {
                long l14 = ((DownloadRange)object2).getStart();
                object2 = l14;
            } else {
                object2 = null;
            }
            Object object5 = this.i;
            if (object5 != null) {
                l11 = ((DownloadRange)object5).getEnd();
                object5 = l11;
            } else {
                object5 = null;
            }
            Object object6 = this.i;
            if (object6 != null) {
                long l15 = ((DownloadRange)object6).totalProgress();
                object = l15;
            }
            object6 = new StringBuilder();
            String string2 = "read -1, dataFile created & length= ";
            ((StringBuilder)object6).append(string2);
            ((StringBuilder)object6).append(object4);
            ((StringBuilder)object6).append(", rangeId = ");
            ((StringBuilder)object6).append(object3);
            object4 = ", offset = ";
            ((StringBuilder)object6).append((String)object4);
            ((StringBuilder)object6).append(l8);
            ((StringBuilder)object6).append(" , start =  ");
            ((StringBuilder)object6).append(object2);
            ((StringBuilder)object6).append(",end =  ");
            ((StringBuilder)object6).append(object5);
            ((StringBuilder)object6).append(", totalProgress = ");
            ((StringBuilder)object6).append(object);
            String string3 = ((StringBuilder)object6).toString();
            q.b(string3);
        }
        return n9;
    }

    /*
     * WARNING - void declaration
     */
    public void E(long l8) {
        block18: {
            void var4_7;
            long l9;
            Object object;
            Object object2;
            block17: {
                long l10;
                object2 = DownloadTaskUtil.a;
                boolean n8 = ((DownloadTaskUtil)object2).j();
                if (n8) {
                    return;
                }
                object2 = this.i;
                if (object2 == null) break block17;
                Intrinsics.e(object2);
                long l11 = ((DownloadRange)object2).getStart();
                object = this.i;
                Intrinsics.e(object);
                long l12 = ((DownloadRange)object).getEnd();
                l9 = l8 == l12 ? 0 : (l8 < l12 ? -1 : 1);
                if (l9 <= 0 && (l10 = l11 == l8 ? 0 : (l11 < l8 ? -1 : 1)) <= 0) break block18;
            }
            object2 = this.e;
            boolean bl = true;
            if (object2 == null) {
                boolean bl2 = bl;
            } else {
                boolean bl3 = false;
                object2 = null;
            }
            object = new StringBuilder();
            Object object3 = "check  downloadBean = ";
            ((StringBuilder)object).append((String)object3);
            ((StringBuilder)object).append((boolean)var4_7);
            q.a(((StringBuilder)object).toString());
            object2 = this.e;
            if (object2 != null) {
                long l13;
                object2 = ((DownloadBean)object2).getDownloadRanges().iterator();
                while ((l9 = (long)object2.hasNext()) != false) {
                    int n8;
                    object = (DownloadRange)object2.next();
                    boolean bl4 = ((DownloadRange)object).contains(l8);
                    if (!bl4) continue;
                    this.j = n8 = ((DownloadRange)object).getThreadIndex();
                    this.i = object;
                    break;
                }
                object2 = lg.a.a;
                l9 = this.j;
                object3 = this.i;
                if (object3 != null) {
                    int n9 = ((DownloadRange)object3).getRangeId();
                    object3 = n9;
                } else {
                    object3 = "range is null";
                }
                Object object4 = this.i;
                String string2 = null;
                if (object4 != null) {
                    l13 = ((DownloadRange)object4).getStart();
                    object4 = l13;
                } else {
                    object4 = null;
                }
                Object object5 = this.i;
                if (object5 != null) {
                    l13 = ((DownloadRange)object5).getEnd();
                    object5 = l13;
                } else {
                    object5 = null;
                }
                Object object6 = this.i;
                if (object6 != null) {
                    long l14 = ((DownloadRange)object6).getProgress();
                    object6 = l14;
                } else {
                    object6 = null;
                }
                Object object7 = this.e;
                object7 = object7 != null ? ((DownloadBean)object7).getResourceId() : null;
                Object object8 = this.e;
                if (object8 != null) {
                    string2 = ((DownloadBean)object8).getName();
                }
                object8 = new StringBuilder();
                String string3 = "download&play set new download thread, offset=";
                ((StringBuilder)object8).append(string3);
                ((StringBuilder)object8).append(l8);
                ((StringBuilder)object8).append(",index = ");
                ((StringBuilder)object8).append((int)l9);
                ((StringBuilder)object8).append(" \n                           currentRange.rangeId = ");
                ((StringBuilder)object8).append(object3);
                ((StringBuilder)object8).append(", start = ");
                ((StringBuilder)object8).append(object4);
                ((StringBuilder)object8).append(", end = ");
                ((StringBuilder)object8).append(object5);
                ((StringBuilder)object8).append(",\n                           progress = ");
                ((StringBuilder)object8).append(object6);
                ((StringBuilder)object8).append(",resourceId=");
                ((StringBuilder)object8).append((String)object7);
                ((StringBuilder)object8).append(",name=");
                ((StringBuilder)object8).append(string2);
                ((StringBuilder)object8).append("\n                    ");
                String string4 = StringsKt.n(((StringBuilder)object8).toString());
                String string5 = "download";
                ((a$a)object2).c(string5, string4, bl);
            }
        }
    }

    public void F(com.danikula.videocache.m m8) {
        Intrinsics.h(m8, "proxyCache");
        this.m = m8;
    }

    public long G() {
        DownloadRange downloadRange = this.i;
        long l8 = downloadRange != null ? downloadRange.getEnd() : this.A();
        return l8;
    }

    public boolean H(long l8, int n8, String object) {
        String string2 = "url";
        Intrinsics.h(object, string2);
        this.l = l8;
        object = this.e;
        if (object != null) {
            ((DownloadBean)object).setCurrentOffset(l8);
        }
        object = this.i;
        boolean bl = false;
        string2 = null;
        if (object == null) {
            return false;
        }
        object = this.d;
        long l9 = object != null ? ((RandomAccessFile)object).length() : 0L;
        long l10 = l9 - l8;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            return false;
        }
        object = this.i;
        Intrinsics.e(object);
        l11 = (long)((DownloadRange)object).isRangeDownloadSuccess();
        boolean bl2 = true;
        if (l11 != false) {
            return bl2;
        }
        long l12 = n8;
        l8 += l12;
        DownloadRange downloadRange = this.i;
        Intrinsics.e(downloadRange);
        l12 = downloadRange.totalProgress();
        long l13 = l8 == l12 ? 0 : (l8 < l12 ? -1 : 1);
        if (l13 <= 0) {
            bl = bl2;
        }
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void close() {
        Object object;
        block5: {
            try {
                object = this.d;
                if (object == null) break block5;
            }
            catch (Throwable throwable) {
                return;
            }
            ((RandomAccessFile)object).close();
        }
        object = "";
        this.k = object;
    }

    public final void f(String string2, c c9) {
        Intrinsics.h(string2, "resourceId");
        Intrinsics.h(c9, "callback");
        this.h.put(string2, c9);
    }

    public final DownloadBean i() {
        return this.e;
    }

    public boolean isCompleted() {
        int n8;
        int n9;
        DownloadBean downloadBean = this.e;
        boolean bl = false;
        if (downloadBean != null && (n9 = downloadBean.getStatus()) == (n8 = 5)) {
            bl = true;
        }
        return bl;
    }

    public final d j() {
        return this.o;
    }

    public final boolean l() {
        return this.n;
    }

    public final void n(String string2) {
        Intrinsics.h(string2, "resourceId");
        this.h.remove(string2);
    }

    public final void o() {
        this.i = null;
        this.j = 0;
        this.k = "";
        this.close();
        this.d = null;
        this.m = null;
        this.n = true;
    }

    public final void p(String string2) {
        this.f = string2;
    }

    public final void q(DownloadBean downloadBean) {
        long l8;
        long l9;
        Intrinsics.h(downloadBean, "downloadBean");
        this.n = false;
        Object object = downloadBean.getName();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "set new video =  ";
        stringBuilder.append(string2);
        stringBuilder.append((String)object);
        q.e(stringBuilder.toString());
        this.e = downloadBean;
        object = downloadBean.getSize();
        if (object != null) {
            l9 = (Long)object;
            int n8 = 120;
            l8 = n8;
            l9 /= l8;
        } else {
            l9 = this.a;
        }
        l8 = this.a;
        long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l10 > 0) {
            l9 = l8;
        }
        this.b = l9;
        DownloadUtil.a.B(downloadBean);
    }

    public String z() {
        Object object = this.f;
        if (object == null) {
            int n8;
            int n9;
            object = this.e;
            object = object != null && (n9 = ((DownloadBean)object).getType()) == (n8 = 1) ? "audio/mpeg" : "video/mp4";
        }
        return object;
    }
}

