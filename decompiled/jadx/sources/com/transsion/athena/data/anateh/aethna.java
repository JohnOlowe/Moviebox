package com.transsion.athena.data.anateh;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.transsion.athena.config.data.model.ehanat;
import com.transsion.athena.data.AppIdData;
import com.transsion.athena.data.Track;
import com.transsion.athena.data.anateh.anehat;
import com.transsion.athena.data.enatha;
import com.transsion.athena.hatnea.anateh;
import com.transsion.athena.hatnea.taaneh;
import com.transsion.ga.i;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: source */
public class aethna {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: a  reason: collision with root package name */
    private static volatile aethna f51966a;

    /* renamed from: b  reason: collision with root package name */
    private Context f51967b;

    /* renamed from: c  reason: collision with root package name */
    private anehat f51968c;

    /* renamed from: d  reason: collision with root package name */
    private String f51969d;

    /* compiled from: source */
    public interface athena {
        void a(anateh anateh);
    }

    private aethna(Context context) {
        try {
            this.f51967b = context;
            this.f51968c = anehat.a(context);
            this.f51969d = context.getFilesDir().getPath();
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.a(e11);
        }
    }

    public static aethna a(Context context) {
        if (f51966a == null) {
            synchronized (aethna.class) {
                try {
                    if (f51966a == null) {
                        f51966a = new aethna(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f51966a;
    }

    public void b() {
        this.f51968c.a(true);
    }

    public List<AppIdData> c() {
        try {
            return this.f51968c.a(anehat.athena.APPID_CONFIG);
        } catch (com.transsion.ga.anateh e11) {
            int i11 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
            return null;
        }
    }

    public synchronized void a(long j11, athena athena2) {
        try {
            String str = this.f51969d + File.separator + ehanat.f51920k;
            if (new File(str).exists()) {
                for (File next : com.transsion.athena.taaneh.athena.a(str, j11)) {
                    if (!next.getName().contains("upload")) {
                        if (!next.getName().startsWith("f_")) {
                            if (next.getName().startsWith("r_")) {
                            }
                            next = null;
                        }
                        File file = new File(next.getPath() + "upload" + System.currentTimeMillis());
                        if (!next.renameTo(file)) {
                            next = null;
                        } else {
                            next = file;
                        }
                    }
                    if (next != null) {
                        athena2.a(new taaneh(j11, next, com.transsion.athena.aethna.athena.c().a(j11)));
                    }
                }
            }
            String str2 = this.f51969d + File.separator + ehanat.f51921l;
            if (new File(str2).exists()) {
                com.transsion.athena.taaneh.athena.a(this.f51967b, str2);
            }
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
        } catch (Throwable th2) {
            while (true) {
                throw th2;
            }
        }
    }

    public void a(enatha<SparseArray<com.transsion.athena.config.data.model.athena>> enatha) {
        try {
            this.f51968c.a(enatha);
        } catch (com.transsion.ga.anateh e11) {
            int i11 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
        }
    }

    public synchronized void a(com.transsion.athena.config.data.model.athena athena2, boolean z10) {
        try {
            this.f51968c.a(anehat.athena.APPID_CONFIG, athena2, z10);
        } catch (com.transsion.ga.anateh e11) {
            int i11 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
        }
    }

    public void a(AppIdData appIdData) {
        try {
            this.f51968c.a(anehat.athena.APPID_CONFIG, appIdData);
        } catch (com.transsion.ga.anateh e11) {
            int i11 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
        }
    }

    public synchronized void a(List<AppIdData> list) {
        try {
            this.f51968c.a(anehat.athena.APPID_CONFIG, list);
        } catch (com.transsion.ga.anateh e11) {
            int i11 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
        }
    }

    public int a(Track track) {
        int i11 = 1;
        if (!(track.getTrackFlag() == 1 || track.getTrackFlag() == 2)) {
            i11 = 0;
        }
        try {
            return this.f51968c.a(anehat.athena.EVENTS, track, i11);
        } catch (com.transsion.ga.anateh e11) {
            int i12 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
            return 0;
        }
    }

    public int a(ArrayList<Track> arrayList, enatha<LongSparseArray<Integer>> enatha) {
        try {
            return this.f51968c.b(anehat.athena.EVENTS, arrayList, enatha);
        } catch (com.transsion.ga.anateh e11) {
            int i11 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
            return 0;
        }
    }

    public synchronized com.transsion.athena.data.anehat a(long j11, long j12, String str, int i11, int i12) {
        com.transsion.athena.data.anehat a11;
        synchronized (this) {
            try {
                a11 = this.f51968c.a(anehat.athena.EVENTS, j11, j12, str, i11, i12);
            } catch (com.transsion.ga.anateh e11) {
                int i13 = com.transsion.ga.anateh.f53313a;
                i.a().c(e11);
                return null;
            }
        }
        return a11;
    }

    public synchronized void a(List<Long> list, boolean z10, enatha<String> enatha) {
        if (z10) {
            try {
                String str = this.f51969d + File.separator + ehanat.f51920k;
                if (new File(str).exists()) {
                    for (File next : com.transsion.athena.taaneh.athena.a(str)) {
                        String name = next.getName();
                        if (!name.startsWith("f_")) {
                            if (!name.startsWith("r_")) {
                                com.transsion.athena.taaneh.aethna.a("cleanupEvents deleteFile " + name + " " + com.transsion.athena.taaneh.athena.b(this.f51967b, next));
                            }
                        }
                        if (list.contains(Long.valueOf(Long.parseLong(name.substring(2, name.indexOf(45)))))) {
                            com.transsion.athena.taaneh.aethna.a("cleanupEvents deleteFile " + name + " " + com.transsion.athena.taaneh.athena.b(this.f51967b, next));
                        }
                    }
                }
                String str2 = this.f51969d + File.separator + ehanat.f51921l;
                if (new File(str2).exists()) {
                    com.transsion.athena.taaneh.athena.a(this.f51967b, str2);
                }
            } catch (Exception e11) {
                com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
            } catch (Throwable th2) {
                while (true) {
                    throw th2;
                }
            }
        }
        try {
            this.f51968c.a(anehat.athena.EVENTS, list, enatha);
        } catch (com.transsion.ga.anateh e12) {
            int i11 = com.transsion.ga.anateh.f53313a;
            i.a().c(e12);
        }
    }

    public int a(int i11, enatha<String> enatha) {
        try {
            return this.f51968c.a(anehat.athena.EVENTS, i11, enatha);
        } catch (com.transsion.ga.anateh e11) {
            int i12 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
            return -1;
        }
    }

    public synchronized boolean a(int i11) {
        try {
        } catch (com.transsion.ga.anateh e11) {
            int i12 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
            return false;
        }
        return this.f51968c.a(anehat.athena.EVENTS, i11);
    }

    public synchronized void a(List<AppIdData> list, int i11) {
        try {
            this.f51968c.a(anehat.athena.APPID_CONFIG, list, i11);
        } catch (com.transsion.ga.anateh e11) {
            int i12 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
        }
    }

    public synchronized void a(List<AppIdData> list, String str) {
        try {
            this.f51968c.a(anehat.athena.EVENTS, list, str);
        } catch (com.transsion.ga.anateh e11) {
            int i11 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
        }
    }

    public synchronized void a(String str, long j11) {
        try {
            this.f51968c.a(anehat.athena.EVENTS, str, j11);
        } catch (com.transsion.ga.anateh e11) {
            int i11 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
        }
    }

    public synchronized void a(List<AppIdData> list, long j11, String str, enatha<SparseArray<enatha>> enatha) {
        try {
            this.f51968c.a(anehat.athena.EVENTS, list, j11, str, enatha);
        } catch (com.transsion.ga.anateh e11) {
            int i11 = com.transsion.ga.anateh.f53313a;
            i.a().c(e11);
        }
    }

    public synchronized void a() {
        this.f51968c.a();
        try {
            Context context = this.f51967b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f51969d);
            String str = File.separator;
            sb2.append(str);
            sb2.append(ehanat.f51920k);
            com.transsion.athena.taaneh.athena.a(context, sb2.toString());
            Context context2 = this.f51967b;
            com.transsion.athena.taaneh.athena.a(context2, this.f51969d + str + ehanat.f51921l);
        } catch (Exception e11) {
            com.transsion.athena.taaneh.aethna.b(Log.getStackTraceString(e11));
        }
    }
}
