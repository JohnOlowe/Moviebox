.class final LX/2102;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field private static final short:[S


# instance fields
.field private final context:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/4 v0, 0x1

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x18

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2102;->short:[S

    return-void

    nop

    :array_0
    .array-data 2
        0x36as
        0x37bs
        0x371s
        0x37ds
        0x37cs
        0xad6s
        0xa88s
        0xa96s
        0xa9fs
        0xc2cs
        0xc28s
        0xc24s
        0xc22s
        0xc20s
        0xc6bs
        0xc35s
        0xc2bs
        0xc22s
        0xafcs
        0xaeds
        0xae7s
        0xaebs
        0xaeas
        0xaabs
    .end array-data
.end method

.method constructor <init>(Landroid/content/Context;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2102;->context:Landroid/content/Context;

    return-void
.end method

.method public static native ccsn()Ljava/util/concurrent/ConcurrentHashMap;
.end method

.method public static native onnn(Ljava/lang/Object;)Landroid/content/Context;
.end method

.method public static native snco()[S
.end method


# virtual methods
.method public native run()V
.end method
