package com.transsion.athena.anateh;

import java.io.File;
import java.nio.ByteBuffer;

/* compiled from: source */
public class aethna {

    /* renamed from: a  reason: collision with root package name */
    private static ByteBuffer f51867a;

    /* renamed from: b  reason: collision with root package name */
    private File f51868b;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.nio.channels.spi.AbstractInterruptibleChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.nio.channels.spi.AbstractInterruptibleChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.nio.channels.FileLock} */
    /* JADX WARNING: type inference failed for: r0v14 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00d1 A[SYNTHETIC, Splitter:B:54:0x00d1] */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00d9 A[Catch:{ IOException -> 0x00d5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00e6 A[SYNTHETIC, Splitter:B:62:0x00e6] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x00f8 A[SYNTHETIC, Splitter:B:68:0x00f8] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0100 A[Catch:{ IOException -> 0x00fc }] */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x010d A[SYNTHETIC, Splitter:B:76:0x010d] */
    /* JADX WARNING: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public aethna(java.lang.String r8) {
        /*
            r7 = this;
            r7.<init>()
            java.io.File r0 = new java.io.File
            r0.<init>(r8)
            r7.f51868b = r0
            boolean r8 = r0.exists()
            if (r8 != 0) goto L_0x0026
            java.io.File r8 = r7.f51868b     // Catch:{ Exception -> 0x001e }
            boolean r8 = r8.createNewFile()     // Catch:{ Exception -> 0x001e }
            if (r8 == 0) goto L_0x0026
            java.lang.String r8 = "EncryptFile created"
            com.transsion.athena.taaneh.aethna.c(r8)     // Catch:{ Exception -> 0x001e }
            goto L_0x0026
        L_0x001e:
            r8 = move-exception
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            com.transsion.athena.taaneh.aethna.b(r8)
        L_0x0026:
            java.nio.ByteBuffer r8 = f51867a
            if (r8 != 0) goto L_0x0033
            r8 = 32808(0x8028, float:4.5974E-41)
            java.nio.ByteBuffer r8 = java.nio.ByteBuffer.allocate(r8)
            f51867a = r8
        L_0x0033:
            r8 = 0
            java.io.File r0 = r7.f51868b     // Catch:{ Exception -> 0x00a0, all -> 0x009e }
            long r0 = r0.length()     // Catch:{ Exception -> 0x00a0, all -> 0x009e }
            r2 = 8192(0x2000, double:4.0474E-320)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x00a3
            java.io.RandomAccessFile r0 = new java.io.RandomAccessFile     // Catch:{ Exception -> 0x00a0, all -> 0x009e }
            java.io.File r1 = r7.f51868b     // Catch:{ Exception -> 0x00a0, all -> 0x009e }
            java.lang.String r2 = "rw"
            r0.<init>(r1, r2)     // Catch:{ Exception -> 0x00a0, all -> 0x009e }
            java.nio.channels.FileChannel r1 = r0.getChannel()     // Catch:{ Exception -> 0x0097, all -> 0x0093 }
            java.nio.channels.FileLock r8 = r1.lock()     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            java.nio.ByteBuffer r2 = f51867a     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            r3 = 0
            r2.putInt(r3, r3)     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            com.transsion.athena.aethna.athena r2 = com.transsion.athena.aethna.athena.c()     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            android.util.Pair r2 = r2.i()     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            java.lang.Object r2 = r2.first     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            int r2 = r2.intValue()     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            java.nio.ByteBuffer r4 = f51867a     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            r5 = 4
            r4.putInt(r5, r2)     // Catch:{ Exception -> 0x007f, all -> 0x007c }
        L_0x006d:
            r2 = 8192(0x2000, float:1.148E-41)
            if (r3 >= r2) goto L_0x0084
            java.nio.ByteBuffer r2 = f51867a     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            int r4 = r3 + 10
            int r4 = r4 * r5
            r2.putInt(r4, r3)     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            int r3 = r3 + 4
            goto L_0x006d
        L_0x007c:
            r2 = move-exception
            goto L_0x00f6
        L_0x007f:
            r2 = move-exception
            r6 = r1
            r1 = r8
            r8 = r6
            goto L_0x0099
        L_0x0084:
            r2 = 0
            r0.seek(r2)     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            java.nio.ByteBuffer r2 = f51867a     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            byte[] r2 = r2.array()     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            r0.write(r2)     // Catch:{ Exception -> 0x007f, all -> 0x007c }
            goto L_0x00a5
        L_0x0093:
            r2 = move-exception
            r1 = r8
            goto L_0x00f6
        L_0x0097:
            r2 = move-exception
            r1 = r8
        L_0x0099:
            r6 = r0
            r0 = r8
            r8 = r1
            r1 = r6
            goto L_0x00c8
        L_0x009e:
            r0 = move-exception
            goto L_0x00c2
        L_0x00a0:
            r0 = move-exception
            r2 = r0
            goto L_0x00c6
        L_0x00a3:
            r0 = r8
            r1 = r0
        L_0x00a5:
            if (r8 == 0) goto L_0x00ad
            r8.release()     // Catch:{ IOException -> 0x00ab }
            goto L_0x00ad
        L_0x00ab:
            r8 = move-exception
            goto L_0x00b3
        L_0x00ad:
            if (r1 == 0) goto L_0x00ba
            r1.close()     // Catch:{ IOException -> 0x00ab }
            goto L_0x00ba
        L_0x00b3:
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            com.transsion.athena.taaneh.aethna.b(r8)
        L_0x00ba:
            if (r0 == 0) goto L_0x00f1
            r0.close()     // Catch:{ IOException -> 0x00c0 }
            goto L_0x00f1
        L_0x00c0:
            r8 = move-exception
            goto L_0x00ea
        L_0x00c2:
            r1 = r8
            r2 = r0
            r0 = r1
            goto L_0x00f6
        L_0x00c6:
            r0 = r8
            r1 = r0
        L_0x00c8:
            java.lang.String r2 = android.util.Log.getStackTraceString(r2)     // Catch:{ all -> 0x00f2 }
            com.transsion.athena.taaneh.aethna.b(r2)     // Catch:{ all -> 0x00f2 }
            if (r8 == 0) goto L_0x00d7
            r8.release()     // Catch:{ IOException -> 0x00d5 }
            goto L_0x00d7
        L_0x00d5:
            r8 = move-exception
            goto L_0x00dd
        L_0x00d7:
            if (r0 == 0) goto L_0x00e4
            r0.close()     // Catch:{ IOException -> 0x00d5 }
            goto L_0x00e4
        L_0x00dd:
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            com.transsion.athena.taaneh.aethna.b(r8)
        L_0x00e4:
            if (r1 == 0) goto L_0x00f1
            r1.close()     // Catch:{ IOException -> 0x00c0 }
            goto L_0x00f1
        L_0x00ea:
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            com.transsion.athena.taaneh.aethna.b(r8)
        L_0x00f1:
            return
        L_0x00f2:
            r2 = move-exception
            r6 = r1
            r1 = r0
            r0 = r6
        L_0x00f6:
            if (r8 == 0) goto L_0x00fe
            r8.release()     // Catch:{ IOException -> 0x00fc }
            goto L_0x00fe
        L_0x00fc:
            r8 = move-exception
            goto L_0x0104
        L_0x00fe:
            if (r1 == 0) goto L_0x010b
            r1.close()     // Catch:{ IOException -> 0x00fc }
            goto L_0x010b
        L_0x0104:
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            com.transsion.athena.taaneh.aethna.b(r8)
        L_0x010b:
            if (r0 == 0) goto L_0x0119
            r0.close()     // Catch:{ IOException -> 0x0111 }
            goto L_0x0119
        L_0x0111:
            r8 = move-exception
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            com.transsion.athena.taaneh.aethna.b(r8)
        L_0x0119:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.anateh.aethna.<init>(java.lang.String):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v1, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: java.io.RandomAccessFile} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v7, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v16, resolved type: java.nio.channels.FileLock} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v17, resolved type: java.nio.channels.FileChannel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v18, resolved type: java.nio.channels.FileChannel} */
    /* JADX WARNING: type inference failed for: r4v1 */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0101 A[Catch:{ all -> 0x0107 }] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x010d A[SYNTHETIC, Splitter:B:66:0x010d] */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0115 A[Catch:{ IOException -> 0x0111 }] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0122 A[SYNTHETIC, Splitter:B:74:0x0122] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0137 A[SYNTHETIC, Splitter:B:81:0x0137] */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x013f A[Catch:{ IOException -> 0x013b }] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x014c A[SYNTHETIC, Splitter:B:89:0x014c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String a() {
        /*
            r13 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            com.transsion.athena.aethna.athena r1 = com.transsion.athena.aethna.athena.c()
            java.util.List r1 = r1.d()
            boolean r2 = com.transsion.athena.config.data.model.anehat.a((java.util.Collection<?>) r1)
            if (r2 == 0) goto L_0x001b
            java.lang.String r0 = "readBuffer passwords is empty"
            com.transsion.athena.taaneh.aethna.a((java.lang.String) r0)
            java.lang.String r0 = ""
            return r0
        L_0x001b:
            r2 = 0
            java.io.RandomAccessFile r3 = new java.io.RandomAccessFile     // Catch:{ Exception -> 0x00ef, all -> 0x00eb }
            java.io.File r4 = r13.f51868b     // Catch:{ Exception -> 0x00ef, all -> 0x00eb }
            java.lang.String r5 = "rw"
            r3.<init>(r4, r5)     // Catch:{ Exception -> 0x00ef, all -> 0x00eb }
            java.nio.channels.FileChannel r4 = r3.getChannel()     // Catch:{ Exception -> 0x00e8, all -> 0x00e3 }
            java.nio.channels.FileLock r2 = r4.lock()     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            r5 = 0
            r3.seek(r5)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            java.nio.ByteBuffer r5 = f51867a     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            byte[] r5 = r5.array()     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            r6 = 32808(0x8028, float:4.5974E-41)
            r7 = 0
            r3.read(r5, r7, r6)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            java.nio.ByteBuffer r5 = f51867a     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            r6 = 4
            int r5 = r5.getInt(r6)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            java.lang.Object r1 = r1.get(r5)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            byte[] r1 = (byte[]) r1     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            if (r1 == 0) goto L_0x00ca
            com.transsion.athena.anateh.athena r5 = new com.transsion.athena.anateh.athena     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            r5.<init>(r1)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            r1 = 1
            r8 = r7
        L_0x0055:
            java.nio.ByteBuffer r9 = f51867a     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            int r9 = r9.getInt(r7)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            if (r8 >= r9) goto L_0x00ca
            if (r8 != 0) goto L_0x0075
            java.nio.ByteBuffer r9 = f51867a     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            int r10 = r8 + 10
            int r10 = r10 * r6
            int r9 = r9.getInt(r10)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            byte[] r10 = new byte[r9]     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            r3.read(r10, r7, r9)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            goto L_0x008d
        L_0x006e:
            r0 = move-exception
            r1 = r2
            r2 = r4
            goto L_0x00e5
        L_0x0073:
            r1 = move-exception
            goto L_0x00c6
        L_0x0075:
            java.nio.ByteBuffer r9 = f51867a     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            int r10 = r8 + 10
            int r10 = r10 * r6
            int r9 = r9.getInt(r10)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            java.nio.ByteBuffer r10 = f51867a     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            int r11 = r8 + 9
            int r11 = r11 * r6
            int r10 = r10.getInt(r11)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            int r9 = r9 - r10
            byte[] r10 = new byte[r9]     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            r3.read(r10, r7, r9)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
        L_0x008d:
            byte[] r9 = r5.a((byte[]) r10)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            java.lang.String r10 = new java.lang.String     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            r10.<init>(r9)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ Exception -> 0x00bb, all -> 0x00b8 }
            r9.<init>(r10)     // Catch:{ Exception -> 0x00bb, all -> 0x00b8 }
            java.lang.String r11 = "tid"
            boolean r11 = r9.has(r11)     // Catch:{ Exception -> 0x00bb, all -> 0x00b8 }
            if (r11 == 0) goto L_0x00c3
            java.lang.String r11 = "event"
            boolean r9 = r9.has(r11)     // Catch:{ Exception -> 0x00bb, all -> 0x00b8 }
            if (r9 != 0) goto L_0x00ac
            goto L_0x00c3
        L_0x00ac:
            if (r1 != 0) goto L_0x00b3
            java.lang.String r1 = "\n"
            r0.append(r1)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
        L_0x00b3:
            r0.append(r10)     // Catch:{ Exception -> 0x0073, all -> 0x006e }
            r1 = r7
            goto L_0x00c3
        L_0x00b8:
            r0 = move-exception
            goto L_0x0135
        L_0x00bb:
            r9 = move-exception
            java.lang.String r9 = android.util.Log.getStackTraceString(r9)     // Catch:{ Exception -> 0x0073, all -> 0x00b8 }
            com.transsion.athena.taaneh.aethna.b(r9)     // Catch:{ Exception -> 0x0073, all -> 0x00b8 }
        L_0x00c3:
            int r8 = r8 + 1
            goto L_0x0055
        L_0x00c6:
            r12 = r4
            r4 = r2
            r2 = r12
            goto L_0x00f2
        L_0x00ca:
            if (r2 == 0) goto L_0x00d2
            r2.release()     // Catch:{ IOException -> 0x00d0 }
            goto L_0x00d2
        L_0x00d0:
            r1 = move-exception
            goto L_0x00d6
        L_0x00d2:
            r4.close()     // Catch:{ IOException -> 0x00d0 }
            goto L_0x00dd
        L_0x00d6:
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            com.transsion.athena.taaneh.aethna.b(r1)
        L_0x00dd:
            r3.close()     // Catch:{ IOException -> 0x00e1 }
            goto L_0x012d
        L_0x00e1:
            r1 = move-exception
            goto L_0x0126
        L_0x00e3:
            r0 = move-exception
            r1 = r2
        L_0x00e5:
            r4 = r2
            r2 = r1
            goto L_0x0135
        L_0x00e8:
            r1 = move-exception
            r4 = r2
            goto L_0x00f2
        L_0x00eb:
            r0 = move-exception
            r1 = r2
            r4 = r1
            goto L_0x0132
        L_0x00ef:
            r1 = move-exception
            r3 = r2
            r4 = r3
        L_0x00f2:
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)     // Catch:{ all -> 0x0107 }
            com.transsion.athena.taaneh.aethna.b(r1)     // Catch:{ all -> 0x0107 }
            java.io.File r1 = r13.f51868b     // Catch:{ all -> 0x0107 }
            boolean r1 = r1.delete()     // Catch:{ all -> 0x0107 }
            if (r1 == 0) goto L_0x010b
            java.lang.String r1 = "file deleted"
            com.transsion.athena.taaneh.aethna.c(r1)     // Catch:{ all -> 0x0107 }
            goto L_0x010b
        L_0x0107:
            r0 = move-exception
            r1 = r2
            r2 = r3
            goto L_0x0132
        L_0x010b:
            if (r4 == 0) goto L_0x0113
            r4.release()     // Catch:{ IOException -> 0x0111 }
            goto L_0x0113
        L_0x0111:
            r1 = move-exception
            goto L_0x0119
        L_0x0113:
            if (r2 == 0) goto L_0x0120
            r2.close()     // Catch:{ IOException -> 0x0111 }
            goto L_0x0120
        L_0x0119:
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            com.transsion.athena.taaneh.aethna.b(r1)
        L_0x0120:
            if (r3 == 0) goto L_0x012d
            r3.close()     // Catch:{ IOException -> 0x00e1 }
            goto L_0x012d
        L_0x0126:
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            com.transsion.athena.taaneh.aethna.b(r1)
        L_0x012d:
            java.lang.String r0 = r0.toString()
            return r0
        L_0x0132:
            r3 = r2
            r2 = r4
            r4 = r1
        L_0x0135:
            if (r2 == 0) goto L_0x013d
            r2.release()     // Catch:{ IOException -> 0x013b }
            goto L_0x013d
        L_0x013b:
            r1 = move-exception
            goto L_0x0143
        L_0x013d:
            if (r4 == 0) goto L_0x014a
            r4.close()     // Catch:{ IOException -> 0x013b }
            goto L_0x014a
        L_0x0143:
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            com.transsion.athena.taaneh.aethna.b(r1)
        L_0x014a:
            if (r3 == 0) goto L_0x0158
            r3.close()     // Catch:{ IOException -> 0x0150 }
            goto L_0x0158
        L_0x0150:
            r1 = move-exception
            java.lang.String r1 = android.util.Log.getStackTraceString(r1)
            com.transsion.athena.taaneh.aethna.b(r1)
        L_0x0158:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.athena.anateh.aethna.a():java.lang.String");
    }
}
