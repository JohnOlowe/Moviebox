/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.compressor.image;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public abstract class j {
    public static int[] a(File file) {
        boolean bl;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = bl = true;
        options.inSampleSize = bl ? 1 : 0;
        BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        int n8 = options.outWidth;
        int n9 = options.outHeight;
        return new int[]{n8, n9};
    }

    private static boolean b(File object) {
        boolean bl;
        boolean bl2 = true;
        if (object == null) {
            return bl2;
        }
        boolean bl3 = ((File)object).exists();
        if (bl3) {
            return bl2;
        }
        Object object2 = ((File)object).getParentFile();
        if (object2 != null && !(bl = ((File)object2).exists())) {
            return j.b((File)object2);
        }
        bl3 = ((File)object).mkdirs();
        if (!bl3 && !(bl3 = ((File)object).exists())) {
            bl2 = false;
        }
        if (!bl2) {
            object2 = new StringBuilder();
            String string2 = "createFileDir fail ";
            ((StringBuilder)object2).append(string2);
            ((StringBuilder)object2).append(object);
            object = ((StringBuilder)object2).toString();
            object2 = "FileUtil";
            Log.e((String)object2, (String)object);
        }
        return bl2;
    }

    public static void c(File object) {
        block9: {
            j.b((File)object);
            boolean bl = ((File)object).exists();
            if (bl && (bl = ((File)object).isDirectory())) {
                ((File)object).delete();
            }
            if (!(bl = ((File)object).exists())) {
                bl = ((File)object).createNewFile();
                if (bl) break block9;
                StringBuilder stringBuilder = new StringBuilder();
                String string2 = "create file failure --> file.path = ";
                stringBuilder.append(string2);
                object = ((File)object).getAbsolutePath();
                stringBuilder.append((String)object);
                object = stringBuilder.toString();
                try {
                    j.f((String)object);
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
    }

    public static void d(File fileArray) {
        int n8 = fileArray.exists();
        if (n8 != 0 && (n8 = fileArray.isDirectory()) != 0) {
            if ((fileArray = fileArray.listFiles()) == null) {
                return;
            }
            for (File file : fileArray) {
                if (file == null) continue;
                boolean bl = file.isFile();
                if (bl) {
                    file.delete();
                    continue;
                }
                bl = file.isDirectory();
                if (!bl) continue;
                j.d(file);
            }
        }
    }

    public static File e(Context object) {
        if ((object = ((Context)object).getExternalCacheDir()) != null) {
            String string2 = "tran_disk_cache";
            File file = new File((File)object, string2);
            boolean bl = file.mkdirs();
            if (!(bl || (bl = file.exists()) && (bl = file.isDirectory()))) {
                return null;
            }
            return file;
        }
        j.f("default disk cache dir is null");
        return null;
    }

    public static void f(String string2) {
        String string3 = "tran_c";
        boolean bl = Log.isLoggable(string3, 5);
        if (bl) {
            Log.w(string3, string2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static byte[] g(InputStream object) {
        Throwable throwable222222;
        int n8;
        int n9;
        if (object == null) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int n10 = 4096;
        byte[] byArray = new byte[n10];
        while ((n9 = ((InputStream)object).read(byArray, 0, n10)) != (n8 = -1)) {
            byteArrayOutputStream.write(byArray, 0, n9);
        }
        try {
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        }
        catch (IOException iOException) {
            return byteArrayOutputStream.toByteArray();
        }
        {
            block12: {
                catch (Throwable throwable222222) {
                    break block12;
                }
                catch (Exception exception) {}
                {
                    object = new byte[0];
                }
                byteArrayOutputStream.close();
                return object;
            }
            byteArrayOutputStream.close();
        }
        catch (IOException iOException) {
            throw throwable222222;
        }
        {
            throw throwable222222;
            catch (IOException iOException) {
                return object;
            }
        }
    }
}

