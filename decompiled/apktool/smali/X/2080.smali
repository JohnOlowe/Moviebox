.class final LX/2080;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field private static final short:[S


# instance fields
.field private final activity:Landroid/app/Activity;

.field private final dialog:Landroid/app/Dialog;

.field private final json:Lorg/json/JSONObject;

.field private final toggle:Landroid/widget/CompoundButton;


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x54

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x1f

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2080;->short:[S

    return-void

    :array_0
    .array-data 2
        0x1dcs
        0x1d1s
        0x633s
        0x634s
        0x62as
        0x618s
        0x617s
        0x61ds
        0x60bs
        0x616s
        0x610s
        0x61ds
        0x657s
        0x610s
        0x617s
        0x60ds
        0x61cs
        0x617s
        0x60ds
        0x657s
        0x618s
        0x61as
        0x60ds
        0x610s
        0x616s
        0x617s
        0x657s
        0x62fs
        0x630s
        0x63cs
        0x62es
    .end array-data
.end method

.method constructor <init>(Landroid/app/Activity;Lorg/json/JSONObject;Landroid/widget/CompoundButton;Landroid/app/Dialog;)V
    .locals 51

    move-object/from16 v4, p4

    move-object/from16 v3, p3

    move-object/from16 v2, p2

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2080;->activity:Landroid/app/Activity;

    iput-object v2, v0, LX/2080;->json:Lorg/json/JSONObject;

    iput-object v3, v0, LX/2080;->toggle:Landroid/widget/CompoundButton;

    iput-object v4, v0, LX/2080;->dialog:Landroid/app/Dialog;

    return-void
.end method

.method public static native ccco(Ljava/lang/Object;)Landroid/app/Dialog;
.end method

.method public static native onnc()[S
.end method

.method public static native scoo()V
.end method

.method public static native snnc(Ljava/lang/Object;)Landroid/app/Activity;
.end method

.method public static native snsn(Ljava/lang/Object;)Lorg/json/JSONObject;
.end method


# virtual methods
.method public native onClick(Landroid/view/View;)V
.end method
