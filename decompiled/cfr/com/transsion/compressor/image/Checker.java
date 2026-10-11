/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.compressor.image;

import android.graphics.BitmapFactory;
import android.util.Log;
import com.transsion.compressor.image.d;
import com.transsion.compressor.image.j;
import java.io.File;
import java.io.InputStream;
import java.util.Arrays;

public final class Checker
extends Enum {
    private static final /* synthetic */ Checker[] $VALUES;
    private static final int IS_JPG_TAG = 3;
    private static final byte[] JPEG_SIGNATURE;
    private static final String JPG = ".jpg";
    public static final /* enum */ Checker SINGLE;

    private static /* synthetic */ Checker[] $values() {
        Checker checker = SINGLE;
        Checker[] checkerArray = new Checker[]{checker};
        return checkerArray;
    }

    static {
        Object object;
        SINGLE = object = new Checker("SINGLE", 0);
        $VALUES = Checker.$values();
        Object object2 = object = (Object)new byte[3];
        object2[0] = (Checker)-1;
        object2[1] = (Checker)-40;
        object2[2] = (Checker)-1;
        JPEG_SIGNATURE = (byte[])object;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Checker() {
        void var2_-1;
        void var1_-1;
    }

    /*
     * Enabled aggressive block sorting
     */
    private int getOrientation(byte[] object) {
        int n8;
        int n9;
        int n10;
        int n11;
        int n12;
        int n13;
        int n14;
        int n15;
        int n16;
        block19: {
            block17: {
                block18: {
                    if (object == null) {
                        return 0;
                    }
                    n16 = 0;
                    while (true) {
                        n15 = n16 + 3;
                        n14 = ((byte[])object).length;
                        n13 = 1;
                        n12 = 4;
                        n11 = 8;
                        n10 = 2;
                        if (n15 >= n14) break block17;
                        n15 = n16 + 1;
                        n14 = object[n16];
                        n9 = 255;
                        if ((n14 &= n9) != n9) break block18;
                        n14 = object[n15] & n9;
                        if (n14 != n9) {
                            n15 = n16 + 2;
                            n9 = 216;
                            if (n14 != n9 && n14 != n13) {
                                n9 = 217;
                                if (n14 == n9 || n14 == (n9 = 218)) break block18;
                                n9 = this.pack((byte[])object, n15, n10, false);
                                if (n9 < n10 || (n15 += n9) > (n8 = ((byte[])object).length)) break;
                                n8 = 225;
                                if (n14 == n8 && n9 >= n11) {
                                    n14 = n16 + 4;
                                    if ((n14 = this.pack((byte[])object, n14, n12, false)) == (n8 = 1165519206)) {
                                        n14 = n16 + 8;
                                        if ((n14 = this.pack((byte[])object, n14, n10, false)) == 0) {
                                            n16 += 10;
                                            n9 += -8;
                                            break block19;
                                        }
                                    }
                                }
                            }
                        }
                        n16 = n15;
                    }
                    j.f("Invalid length");
                    return 0;
                }
                n9 = 0;
                n16 = n15;
                break block19;
            }
            n9 = 0;
        }
        if (n9 <= n11) return 0;
        n15 = this.pack((byte[])object, n16, n12, false);
        if (n15 != (n14 = 1229531648) && n15 != (n8 = 1296891946)) {
            j.f("Invalid byte order");
            return 0;
        }
        n15 = n15 == n14 ? n13 : 0;
        n14 = n16 + 4;
        if ((n14 = this.pack((byte[])object, n14, n12, n15 != 0) + n10) < (n12 = 10) || n14 > n9) {
            String string2 = "Invalid offset";
            j.f(string2);
            return 0;
        } else {
            n16 += n14;
            n9 -= n14;
            n14 = n16 + -2;
            n14 = this.pack((byte[])object, n14, n10, n15 != 0);
            while (true) {
                n12 = n14 + -1;
                if (n14 <= 0 || n9 < (n14 = 12)) return 0;
                n14 = this.pack((byte[])object, n16, n10, n15 != 0);
                if (n14 == (n8 = 274)) {
                    int n17 = this.pack((byte[])object, n16 += n11, n10, n15 != 0);
                    if (n17 == n13) {
                        return 0;
                    }
                    n16 = 3;
                    if (n17 == n16) {
                        return 180;
                    }
                    n16 = 6;
                    if (n17 == n16) {
                        return 90;
                    }
                    if (n17 == n11) return 270;
                    j.f("Unsupported orientation");
                    return 0;
                }
                n16 += 12;
                n9 += -12;
                n14 = n12;
            }
        }
    }

    private boolean isJpg(byte[] byArray) {
        int n8;
        int n9 = 2;
        int n10 = 1;
        int n11 = 3;
        if (byArray != null && (n8 = byArray.length) >= n11) {
            n8 = byArray[0];
            byte by = byArray[n10];
            byte by2 = byArray[n9];
            byte[] byArray2 = new byte[n11];
            byArray2[0] = n8;
            byArray2[n10] = by;
            byArray2[n9] = by2;
            return Arrays.equals(JPEG_SIGNATURE, byArray2);
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private int pack(byte[] byArray, int n8, int n9, boolean bl) {
        if (bl) {
            int n10 = n9 + -1;
            n8 += n10;
            int n11 = -1;
        } else {
            boolean bl2 = true;
        }
        int n12 = 0;
        while (true) {
            void var4_8;
            int n13 = n9 + -1;
            if (n9 <= 0) break;
            n9 = n12 << 8;
            n12 = byArray[n8] & 0xFF | n9;
            n8 += var4_8;
            n9 = n13;
        }
        return n12;
    }

    public static Checker valueOf(String string2) {
        return Enum.valueOf(Checker.class, string2);
    }

    public static Checker[] values() {
        return (Checker[])$VALUES.clone();
    }

    String extSuffix(d object) {
        boolean bl;
        Object object2;
        try {
            object2 = new BitmapFactory.Options();
            bl = true;
        }
        catch (Exception exception) {
            return JPG;
        }
        ((BitmapFactory.Options)object2).inJustDecodeBounds = bl;
        object = object.open();
        bl = false;
        String string2 = null;
        BitmapFactory.decodeStream((InputStream)object, null, (BitmapFactory.Options)object2);
        object = ((BitmapFactory.Options)object2).outMimeType;
        object2 = "image/";
        string2 = ".";
        return ((String)object).replace((CharSequence)object2, string2);
    }

    int getOrientation(InputStream object) {
        object = j.g((InputStream)object);
        return this.getOrientation((byte[])object);
    }

    boolean isJpg(InputStream object) {
        object = j.g((InputStream)object);
        return this.isJpg((byte[])object);
    }

    boolean needCompress(int n8, String string2) {
        boolean bl;
        block6: {
            Exception exception2;
            block5: {
                block7: {
                    block4: {
                        File file;
                        bl = true;
                        if (n8 <= 0) break block6;
                        try {
                            file = new File(string2);
                            boolean bl2 = file.exists();
                            if (!bl2) break block4;
                        }
                        catch (Exception exception2) {
                            break block5;
                        }
                        long l8 = file.length();
                        long l9 = n8;
                        int n9 = 10;
                        long l10 = l8 - (l9 <<= n9);
                        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
                        if (n8 <= 0) break block4;
                        break block7;
                    }
                    bl = false;
                }
                return bl;
            }
            String string3 = Log.getStackTraceString(exception2);
            j.f(string3);
        }
        return bl;
    }
}

