.class public final LX/2013;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;
.implements Ljava/lang/Runnable;


# static fields
.field private static volatile blockedActivityId:I

.field private static final expectedSignature:[B

.field private static final short:[S

.field private static volatile state:I

.field private static volatile warningActivityId:I

.field private static volatile warningState:I


# instance fields
.field private final activity:Landroid/app/Activity;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x66

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x16e

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2013;->short:[S

    invoke-static/range {}, LX/2013;->csss()[S

    move-result-object v18

    const v21, 0x550

    const v19, 0x0

    const v20, 0x40

    invoke-static/range {v18 .. v21}, LX/2103;->nono([SIII)Ljava/lang/String;

    move-result-object v18

    move-object/from16 v0, v18

    invoke-static {v0}, LX/2013;->noco(Ljava/lang/Object;)[B

    move-result-object v0

    sput-object v0, LX/2013;->expectedSignature:[B

    return-void

    nop

    :array_0
    .array-data 2
        0x566s
        0x531s
        0x567s
        0x566s
        0x565s
        0x531s
        0x568s
        0x535s
        0x564s
        0x565s
        0x534s
        0x531s
        0x532s
        0x566s
        0x532s
        0x564s
        0x568s
        0x531s
        0x531s
        0x565s
        0x532s
        0x536s
        0x533s
        0x564s
        0x535s
        0x568s
        0x535s
        0x567s
        0x560s
        0x566s
        0x565s
        0x569s
        0x532s
        0x563s
        0x564s
        0x567s
        0x567s
        0x568s
        0x561s
        0x534s
        0x535s
        0x566s
        0x564s
        0x533s
        0x563s
        0x536s
        0x536s
        0x565s
        0x563s
        0x560s
        0x536s
        0x562s
        0x567s
        0x534s
        0x533s
        0x564s
        0x563s
        0x536s
        0x561s
        0x532s
        0x535s
        0x569s
        0x531s
        0x564s
        0x979s
        -0x2eb2s
        -0x286es
        -0x884s
        0x953s
        0x920s
        0x936s
        0x930s
        0x926s
        0x921s
        0x93as
        0x927s
        0x92as
        0x953s
        0x924s
        0x932s
        0x921s
        0x93ds
        0x93as
        0x93ds
        0x934s
        0x953s
        -0x2eb2s
        -0x286es
        -0x884s
        0x3dbs
        0x3fcs
        0x3f6s
        0x3f8s
        0x3bds
        0x3ces
        0x3f2s
        0x3fbs
        0x3e9s
        0x3eas
        0x3fcs
        0x3efs
        0x3f8s
        0x3bds
        0x3d9s
        0x3f8s
        0x3e9s
        0x3f8s
        0x3fes
        0x3e9s
        0x3f8s
        0x3f9s
        0x397s
        0x397s
        0x3c9s
        0x3f5s
        0x3f8s
        0x3bds
        0x3fes
        0x3e8s
        0x3efs
        0x3efs
        0x3f8s
        0x3f3s
        0x3e9s
        0x3bds
        0x3ebs
        0x3f8s
        0x3efs
        0x3ees
        0x3f4s
        0x3f2s
        0x3f3s
        0x3bds
        0x3f2s
        0x3fbs
        0x3bds
        0x3e9s
        0x3f5s
        0x3f8s
        0x3bds
        0x3fcs
        0x3eds
        0x3eds
        0x3bds
        0x3f4s
        0x3ees
        0x3bds
        0x3f3s
        0x3f2s
        0x3e9s
        0x3bds
        0x3ees
        0x3f8s
        0x3fes
        0x3e8s
        0x3efs
        0x3f8s
        0x3b3s
        0x3bds
        0x3d9s
        0x3f2s
        0x3eas
        0x3f3s
        0x3f1s
        0x3f2s
        0x3fcs
        0x3f9s
        0x3bds
        0x3e9s
        0x3f5s
        0x3f8s
        0x3bds
        0x3f1s
        0x3fcs
        0x3e9s
        0x3f8s
        0x3ees
        0x3e9s
        0x3bds
        0x3ebs
        0x3f8s
        0x3efs
        0x3ees
        0x3f4s
        0x3f2s
        0x3f3s
        0x3bds
        0x3fbs
        0x3efs
        0x3f2s
        0x3f0s
        0x3bds
        0x3f2s
        0x3e8s
        0x3efs
        0x3bds
        0x3f2s
        0x3fbs
        0x3fbs
        0x3f4s
        0x3fes
        0x3f4s
        0x3fcs
        0x3f1s
        0x3bds
        0x3eas
        0x3f8s
        0x3ffs
        0x3ees
        0x3f4s
        0x3e9s
        0x3f8s
        0x3b3s
        0x397s
        0xba5s
        0xb8es
        0xb96s
        0xb8fs
        0xb8ds
        0xb8es
        0xb80s
        0xb85s
        0xbc1s
        0xb87s
        0xb93s
        0xb8es
        0xb8cs
        0xbc1s
        0xbb6s
        0xb84s
        0xb83s
        0xb92s
        0xb88s
        0xb95s
        0xb84s
        0x2a6s
        0x2bcs
        0x2b2s
        0x2bbs
        0x2bcs
        0x2bbs
        0x2b2s
        0x29cs
        0x2bbs
        0x2b3s
        0x2bas
        0xb7ds
        0xb74s
        0xb66s
        0xb58s
        0xb60s
        0xb79s
        0xb61s
        0xb7cs
        0xb65s
        0xb79s
        0xb70s
        0xb46s
        0xb7cs
        0xb72s
        0xb7bs
        0xb70s
        0xb67s
        0xb66s
        0x671s
        0x673s
        0x662s
        0x657s
        0x666s
        0x67ds
        0x655s
        0x679s
        0x678s
        0x662s
        0x673s
        0x678s
        0x662s
        0x665s
        0x645s
        0x67fs
        0x671s
        0x678s
        0x673s
        0x664s
        0x665s
        0x46es
        0x46cs
        0x47ds
        0x45as
        0x460s
        0x46es
        0x467s
        0x460s
        0x467s
        0x46es
        0x44as
        0x46cs
        0x47bs
        0x47ds
        0x460s
        0x46fs
        0x460s
        0x46as
        0x468s
        0x47ds
        0x46cs
        0x441s
        0x460s
        0x47as
        0x47ds
        0x466s
        0x47bs
        0x470s
        0x11es
        0x105s
        0x10cs
        0x160s
        0x17fs
        0x178s
        0x17bs
        0x230s
        0x23fs
        0x235s
        0x223s
        0x23es
        0x238s
        0x235s
        0x27fs
        0x238s
        0x23fs
        0x225s
        0x234s
        0x23fs
        0x225s
        0x27fs
        0x230s
        0x232s
        0x225s
        0x238s
        0x23es
        0x23fs
        0x27fs
        0x207s
        0x218s
        0x214s
        0x206s
        0x678s
        0x664s
        0x664s
        0x660s
        0x663s
        0x62as
        0x63fs
        0x63fs
        0x677s
        0x675s
        0x664s
        0x67ds
        0x67fs
        0x674s
        0x660s
        0x673s
        0x63es
        0x673s
        0x67fs
        0x67ds
    .end array-data
.end method

.method private constructor <init>(Landroid/app/Activity;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2013;->activity:Landroid/app/Activity;

    return-void
.end method

.method public static synchronized native check(Landroid/content/Context;)V
.end method

.method public static native coco(Ljava/lang/Object;)Z
.end method

.method private static native createPanelBackground()Landroid/graphics/drawable/GradientDrawable;
.end method

.method private static native createPrimaryButton()Landroid/graphics/drawable/GradientDrawable;
.end method

.method private static native createSecondaryButton()Landroid/graphics/drawable/GradientDrawable;
.end method

.method public static native cssc(Ljava/lang/Object;)V
.end method

.method public static native csss()[S
.end method

.method private static synchronized native deliverScheduledWarning(Landroid/content/Context;)V
.end method

.method private static native hexToBytes(Ljava/lang/String;)[B
.end method

.method public static native nnoo()I
.end method

.method public static native noco(Ljava/lang/Object;)[B
.end method

.method public static native nosc()I
.end method

.method public static native nsns()I
.end method

.method public static native onco(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native onno()I
.end method

.method public static native onoo(Ljava/lang/Object;Ljava/lang/Object;)I
.end method

.method public static native oooc(Ljava/lang/Object;)V
.end method

.method public static native osoc(Ljava/lang/Object;)V
.end method

.method public static native ossn(Ljava/lang/Object;)V
.end method

.method private static synchronized native prepareBlockedWindow(Landroid/content/Context;)V
.end method

.method private static synchronized native requestWarningOnce(Landroid/content/Context;)V
.end method

.method public static native sccn()Landroid/graphics/drawable/GradientDrawable;
.end method

.method private static native scheduleWarning(Landroid/content/Context;)V
.end method

.method private static native showWarning(Landroid/content/Context;)Z
.end method

.method public static native signature(Landroid/content/Context;)Z
.end method

.method public static native snos(Ljava/lang/Object;)V
.end method

.method public static native snsn(Ljava/lang/Object;Ljava/lang/Object;)I
.end method

.method public static native sooo()Landroid/graphics/drawable/GradientDrawable;
.end method

.method public static native ssco(Ljava/lang/Object;Z)I
.end method

.method public static native sscs()[B
.end method

.method private static native styleDialog(Landroid/app/AlertDialog;)V
.end method

.method private static native verifyLegacy(Landroid/content/pm/PackageManager;Ljava/lang/String;)I
.end method

.method private static native verifyModern(Landroid/content/pm/PackageManager;Ljava/lang/String;)I
.end method

.method private static native verifySignatures([Landroid/content/pm/Signature;Z)I
.end method


# virtual methods
.method public native onClick(Landroid/content/DialogInterface;I)V
.end method

.method public native run()V
.end method
