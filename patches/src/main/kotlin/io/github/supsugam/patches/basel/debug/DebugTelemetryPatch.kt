package io.github.supsugam.patches.basel.debug

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import io.github.supsugam.patches.shared.Constants

private const val TEL_LOG_TAG = "MORPHE_DEBUG_TEL"

internal object TelFp0 : Fingerprint(definingClass = "LX/02ju;", name = "A01", parameters = listOf("LX/02kq;", "I"))
internal object TelFp1 : Fingerprint(definingClass = "LX/02jw;", name = "A01", parameters = listOf("LX/02kq;", "I"))
internal object TelFp2 : Fingerprint(definingClass = "LX/02ks;", name = "A01", parameters = listOf("LX/02kq;", "I"))
internal object TelFp3 : Fingerprint(definingClass = "LX/02so;", name = "A22", parameters = listOf("Ljava/lang/String;", "D"))
internal object TelFp4 : Fingerprint(definingClass = "Lcom/facebook/pando/NodeStoreJNI;", name = "fieldStateForNodeKey\$fbandroid_libraries_pando_graphql_pando_graphql", parameters = listOf("LX/0All;", "Ljava/lang/String;", "LX/0Azo;", "Z"))
internal object TelFp5 : Fingerprint(definingClass = "LX/03zp;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp6 : Fingerprint(definingClass = "LX/03zs;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp7 : Fingerprint(definingClass = "LX/03zt;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp8 : Fingerprint(definingClass = "LX/03zu;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp9 : Fingerprint(definingClass = "LX/03zv;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp10 : Fingerprint(definingClass = "LX/03zw;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp11 : Fingerprint(definingClass = "LX/04A1;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp12 : Fingerprint(definingClass = "LX/04A2;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp13 : Fingerprint(definingClass = "LX/04A6;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp14 : Fingerprint(definingClass = "LX/04A7;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp15 : Fingerprint(definingClass = "LX/04A8;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp16 : Fingerprint(definingClass = "LX/04AA;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp17 : Fingerprint(definingClass = "LX/04AF;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp18 : Fingerprint(definingClass = "LX/04AI;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp19 : Fingerprint(definingClass = "LX/04AJ;", name = "AWn", parameters = listOf("LX/03zk;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp20 : Fingerprint(definingClass = "Landroidx/room/ObservedTableVersions;", name = "A00", parameters = listOf("LX/02pv;", "LX/07m0;"))
internal object TelFp21 : Fingerprint(definingClass = "LX/05ma;", name = "A0z", parameters = listOf("Landroid/content/Context;", "Lcom/instagram/common/session/UserSession;"))
internal object TelFp22 : Fingerprint(definingClass = "LX/06gA;", name = "A02", parameters = listOf("Landroid/content/Context;", "Lcom/instagram/common/session/UserSession;"))
internal object TelFp23 : Fingerprint(definingClass = "LX/06kh;", name = "A06", parameters = listOf("Landroid/content/Context;", "LX/0QSd;"))
internal object TelFp24 : Fingerprint(definingClass = "Lcom/instagram/pendingmedia/model/ErrorType\$Companion;", name = "A03", parameters = listOf("Lcom/instagram/pendingmedia/model/ErrorType;", "LX/06io;", "Ljava/lang/Throwable;"))
internal object TelFp25 : Fingerprint(definingClass = "LX/08qe;", name = "A03", parameters = listOf("Landroid/content/Context;", "Z"))
internal object TelFp26 : Fingerprint(definingClass = "LX/09sg;", name = "A05", parameters = listOf("LX/00l2;", "Z"))
internal object TelFp27 : Fingerprint(definingClass = "LX/09ta;", name = "A08", parameters = listOf("LX/06ra;", "LX/03oj;", "Ljava/lang/String;", "J"))
internal object TelFp28 : Fingerprint(definingClass = "LX/0Fak;", name = "A00", parameters = listOf("LX/03dE;", "Lkotlin/jvm/functions/Function0;"))
internal object TelFp29 : Fingerprint(definingClass = "LX/0MUw;", name = "A04", parameters = listOf("LX/0OCD;", "Z"))
internal object TelFp30 : Fingerprint(definingClass = "LX/0MWo;", name = "A03", parameters = listOf("LX/0HGA;", "LX/0KVC;"))
internal object TelFp31 : Fingerprint(definingClass = "LX/0Ml8;", name = "A02", parameters = listOf("Landroid/content/Context;", "Lcom/instagram/common/session/UserSession;", "Z"))
internal object TelFp32 : Fingerprint(definingClass = "LX/0NDS;", name = "A07", parameters = listOf("LX/0MID;", "Lcom/instagram/unifieddatamodel/audio/AudioOverlayTrack;"))
internal object TelFp33 : Fingerprint(definingClass = "LX/0NGB;", name = "A0T", parameters = listOf("Lcom/instagram/common/session/UserSession;", "Ljava/util/Set;", "LX/02pv;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function0;"))
internal object TelFp34 : Fingerprint(definingClass = "LX/0QlW;", name = "emit", parameters = listOf("Ljava/lang/Object;", "LX/02pv;"))
internal object TelFp35 : Fingerprint(definingClass = "LX/0Qy2;", name = "A01", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/0GVY;", "Ljava/lang/Integer;"))
internal object TelFp36 : Fingerprint(definingClass = "LX/0Rgu;", name = "A05", parameters = listOf("LX/0L7f;", "LX/0O9e;", "Z"))
internal object TelFp37 : Fingerprint(definingClass = "LX/0Rgu;", name = "A06", parameters = listOf("LX/0L7f;", "LX/0QRl;", "Z"))
internal object TelFp38 : Fingerprint(definingClass = "LX/0SBK;", name = "A0E", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/0NOJ;", "LX/0GVR;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function0;", "Z"))
internal object TelFp39 : Fingerprint(definingClass = "LX/0UCx;", name = "AOk", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/0IEe;", "LX/0RMx;"))
internal object TelFp40 : Fingerprint(definingClass = "LX/0UDj;", name = "AOk", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/0IEe;", "LX/0RMx;"))
internal object TelFp41 : Fingerprint(definingClass = "LX/0UDk;", name = "AOk", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/0IEe;", "LX/0RMx;"))
internal object TelFp42 : Fingerprint(definingClass = "LX/0crl;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp43 : Fingerprint(definingClass = "LX/0Wie;", name = "A01", parameters = listOf("LX/1ANl;", "LX/1ja3;"))
internal object TelFp44 : Fingerprint(definingClass = "LX/0bb1;", name = "A01", parameters = listOf("Lcom/instagram/clips/intf/ClipsViewerSource;", "Lcom/instagram/common/session/UserSession;"))
internal object TelFp45 : Fingerprint(definingClass = "LX/0cpo;", name = "A01", parameters = listOf("LX/0cjN;", "Lcom/instagram/common/session/UserSession;"))
internal object TelFp46 : Fingerprint(definingClass = "LX/0doP;", name = "A04", parameters = listOf("LX/0cjN;", "Lcom/instagram/common/session/UserSession;"))
internal object TelFp47 : Fingerprint(definingClass = "LX/0eAk;", name = "A0A", parameters = listOf("Landroid/content/Context;", "Lcom/instagram/common/session/UserSession;", "Ljava/lang/String;"))
internal object TelFp48 : Fingerprint(definingClass = "LX/0mkg;", name = "ALD", parameters = listOf("LX/0bh0;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/String;"))
internal object TelFp49 : Fingerprint(definingClass = "LX/0oaW;", name = "AJp", parameters = listOf("LX/0cxl;", "LX/1maO;"))
internal object TelFp50 : Fingerprint(definingClass = "LX/0oaf;", name = "AJp", parameters = listOf("LX/0cxl;", "LX/1maO;"))
internal object TelFp51 : Fingerprint(definingClass = "LX/0sa8;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp52 : Fingerprint(definingClass = "LX/0UiR;", name = "A0R", parameters = listOf("LX/0LRO;", "Ljava/lang/String;"))
internal object TelFp53 : Fingerprint(definingClass = "LX/0aw0;", name = "A00", parameters = listOf("LX/0RVY;", "Z"))
internal object TelFp54 : Fingerprint(definingClass = "LX/0aw0;", name = "A01", parameters = listOf("LX/0RVY;", "Z"))
internal object TelFp55 : Fingerprint(definingClass = "LX/0bex;", name = "A03", parameters = listOf("Lcom/instagram/common/session/UserSession;", "Ljava/lang/String;"))
internal object TelFp56 : Fingerprint(definingClass = "LX/0bgb;", name = "A02", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/0Ao6;"))
internal object TelFp57 : Fingerprint(definingClass = "LX/0bit;", name = "A03", parameters = listOf("Landroid/app/Activity;", "Lcom/instagram/common/session/UserSession;", "Ljava/lang/Integer;"))
internal object TelFp58 : Fingerprint(definingClass = "LX/0bji;", name = "A08", parameters = listOf("Ljava/util/List;", "Ljava/lang/String;"))
internal object TelFp59 : Fingerprint(definingClass = "LX/0bkq;", name = "A04", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/087z;", "Ljava/lang/String;"))
internal object TelFp60 : Fingerprint(definingClass = "LX/0bkr;", name = "A04", parameters = listOf("LX/0S8i;", "Ljava/lang/String;", "Z"))
internal object TelFp61 : Fingerprint(definingClass = "LX/0bld;", name = "A05", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/0BAl;", "LX/0VFh;", "Ljava/lang/Integer;", "Ljava/lang/String;"))
internal object TelFp62 : Fingerprint(definingClass = "LX/0bpO;", name = "A0H", parameters = listOf("LX/0cjN;", "LX/0cjN;", "LX/0SC1;", "Lcom/instagram/common/session/UserSession;", "LX/0ajr;"))
internal object TelFp63 : Fingerprint(definingClass = "LX/0bpO;", name = "A0I", parameters = listOf("LX/0cjN;", "LX/0cjN;", "LX/0SC1;", "Lcom/instagram/common/session/UserSession;", "LX/0ajr;"))
internal object TelFp64 : Fingerprint(definingClass = "LX/0bpd;", name = "A0L", parameters = listOf("Lcom/instagram/common/session/UserSession;", "Ljava/lang/String;"))
internal object TelFp65 : Fingerprint(definingClass = "LX/0cjj;", name = "AOk", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/0IEe;", "LX/0RMx;"))
internal object TelFp66 : Fingerprint(definingClass = "LX/0fjd;", name = "A03", parameters = listOf("LX/0XDR;", "Ljava/util/Set;"))
internal object TelFp67 : Fingerprint(definingClass = "LX/0gdr;", name = "DU3", parameters = listOf("LX/07t4;", "LX/07t7;", "LX/04h2;", "I"))
internal object TelFp68 : Fingerprint(definingClass = "LX/0gds;", name = "DU3", parameters = listOf("LX/07t4;", "LX/07t7;", "LX/04h2;", "I"))
internal object TelFp69 : Fingerprint(definingClass = "LX/0gmv;", name = "ALD", parameters = listOf("LX/0bh0;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/String;"))
internal object TelFp70 : Fingerprint(definingClass = "Lcom/instagram/quicksnap/viewer/compose/AnimatedReactionSetState;", name = "A01", parameters = listOf("LX/02pv;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;"))
internal object TelFp71 : Fingerprint(definingClass = "LX/0YgD;", name = "A02", parameters = listOf("LX/0QU0;", "Ljava/lang/Integer;", "Ljava/lang/Integer;", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function0;", "Z"))
internal object TelFp72 : Fingerprint(definingClass = "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", name = "A08", parameters = listOf("LX/0lpH;", "LX/02pv;"))
internal object TelFp73 : Fingerprint(definingClass = "Lcom/instagram/basel/common/ui/valuefield/EditableValueLabelKt\$EditableValueLabelInput\$signedNumberInputInterceptor\$1\$1;", name = "DUe", parameters = listOf("LX/0lpN;", "LX/0lyt;", "LX/02pv;"))
internal object TelFp74 : Fingerprint(definingClass = "LX/0b3p;", name = "GEn", parameters = listOf("LX/0W8m;", "Ljava/util/List;"))
internal object TelFp75 : Fingerprint(definingClass = "LX/0b3z;", name = "GEn", parameters = listOf("LX/0W8m;", "Ljava/util/List;"))
internal object TelFp76 : Fingerprint(definingClass = "LX/0bOz;", name = "A01", parameters = listOf("LX/0mar;", "LX/0YNc;"))
internal object TelFp77 : Fingerprint(definingClass = "LX/0Q6Q;", name = "A0R", parameters = listOf("Ljava/lang/Integer;", "Ljava/lang/Integer;"))
internal object TelFp78 : Fingerprint(definingClass = "LX/0Q6Q;", name = "A0S", parameters = listOf("Ljava/lang/Integer;", "Ljava/lang/Integer;"))
internal object TelFp79 : Fingerprint(definingClass = "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", name = "A0u", parameters = listOf("LX/02sq;", "LX/0Q6Q;", "Ljava/lang/Class;"))
internal object TelFp80 : Fingerprint(definingClass = "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", name = "A0x", parameters = listOf("LX/02sq;", "LX/0Q6Q;", "Ljava/lang/Class;"))
internal object TelFp81 : Fingerprint(definingClass = "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", name = "A0y", parameters = listOf("LX/02sq;", "LX/0Q6Q;", "Ljava/lang/Class;"))
internal object TelFp82 : Fingerprint(definingClass = "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;", name = "A10", parameters = listOf("LX/0Q6Q;", "Ljava/lang/Class;", "Ljava/lang/Integer;", "Ljava/lang/String;"))
internal object TelFp83 : Fingerprint(definingClass = "LX/0mnC;", name = "A05", parameters = listOf("Lcom/instagram/common/session/UserSession;", "I"))
internal object TelFp84 : Fingerprint(definingClass = "Lcom/facebook/wearable/common/comms/hera/shared/logging/MutableDeviceInfo;", name = "getMessage", parameters = listOf("Ljava/lang/Long;", "Ljava/lang/Long;"))
internal object TelFp85 : Fingerprint(definingClass = "LX/0ncG;", name = "FXt", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;"))
internal object TelFp86 : Fingerprint(definingClass = "LX/0oeO;", name = "A01", parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;", "Ljava/util/Set;", "Ljava/util/Set;"))
internal object TelFp87 : Fingerprint(definingClass = "LX/0oeO;", name = "A02", parameters = listOf("Ljava/lang/String;", "Z"))
internal object TelFp88 : Fingerprint(definingClass = "LX/0pyh;", name = "A0L", parameters = listOf("LX/0kmZ;", "LX/0mBH;"))
internal object TelFp89 : Fingerprint(definingClass = "LX/0D9h;", name = "A0k", parameters = listOf("LX/0fgZ;", "LX/0vdP;", "Z"))
internal object TelFp90 : Fingerprint(definingClass = "LX/0WHs;", name = "A01", parameters = listOf("Lcom/facebook/video/heroplayer/basel/MaskFrameData;", "LX/0ZlD;"))
internal object TelFp91 : Fingerprint(definingClass = "LX/0fv2;", name = "A03", parameters = listOf("Ljava/util/List;", "Lkotlin/jvm/functions/Function1;", "[B"))
internal object TelFp92 : Fingerprint(definingClass = "LX/0h1l;", name = "A0J", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/014g;", "Z"))
internal object TelFp93 : Fingerprint(definingClass = "LX/0iRM;", name = "FJL", parameters = listOf("LX/0fgZ;", "LX/0cIA;"))
internal object TelFp94 : Fingerprint(definingClass = "LX/0nBF;", name = "createContext", parameters = listOf("Ljavax/microedition/khronos/egl/EGL10;", "Ljavax/microedition/khronos/egl/EGLDisplay;", "Ljavax/microedition/khronos/egl/EGLConfig;"))
internal object TelFp95 : Fingerprint(definingClass = "LX/0nBG;", name = "createContext", parameters = listOf("Ljavax/microedition/khronos/egl/EGL10;", "Ljavax/microedition/khronos/egl/EGLDisplay;", "Ljavax/microedition/khronos/egl/EGLConfig;"))
internal object TelFp96 : Fingerprint(definingClass = "LX/0m3N;", name = "A04", parameters = listOf("Lcom/instagram/common/session/UserSession;", "LX/0SeB;", "Ljava/lang/String;", "Z"))
internal object TelFp97 : Fingerprint(definingClass = "Lcom/facebook/phonenumbers/PhoneNumberUtil;", name = "A0F", parameters = listOf("LX/0pSe;", "LX/0pSe;"))
internal object TelFp98 : Fingerprint(definingClass = "Lcom/facebook/phonenumbers/PhoneNumberUtil;", name = "A0G", parameters = listOf("LX/0pSe;", "Ljava/lang/String;"))
internal object TelFp99 : Fingerprint(definingClass = "LX/0mFV;", name = "A0J", parameters = listOf("Landroid/graphics/RectF;", "Landroid/net/Uri;"))
internal object TelFp100 : Fingerprint(definingClass = "LX/0uBQ;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp101 : Fingerprint(definingClass = "LX/0teJ;", name = "A02", parameters = listOf("Landroid/content/ServiceConnection;", "LX/0pqF;", "Ljava/lang/String;"))
internal object TelFp102 : Fingerprint(definingClass = "Lcom/meta/connectivity/airshield/stream/Framing;", name = "pack", parameters = listOf("Ljava/nio/ByteBuffer;", "Ljava/nio/ByteBuffer;"))
internal object TelFp103 : Fingerprint(definingClass = "Lcom/meta/connectivity/airshield/stream/Framing;", name = "unpack", parameters = listOf("Ljava/nio/ByteBuffer;", "Ljava/nio/ByteBuffer;"))
internal object TelFp104 : Fingerprint(definingClass = "LX/0vf2;", name = "G8y", parameters = listOf("LX/0iFc;", "Lkotlin/jvm/functions/Function1;", "J"))
internal object TelFp105 : Fingerprint(definingClass = "LX/13Zy;", name = "Ety", parameters = listOf("LX/05rj;", "LX/00l2;", "LX/00l2;", "LX/1Lcf;", "LX/0lw9;", "Z"))
internal object TelFp106 : Fingerprint(definingClass = "LX/1AKO;", name = "put", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp107 : Fingerprint(definingClass = "LX/0WO7;", name = "A0K", parameters = listOf("Ljava/util/Collection;", "Ljava/util/List;"))
internal object TelFp108 : Fingerprint(definingClass = "LX/0WO8;", name = "A0K", parameters = listOf("Ljava/util/Collection;", "Ljava/util/List;"))
internal object TelFp109 : Fingerprint(definingClass = "LX/0WP3;", name = "A0K", parameters = listOf("Ljava/util/Collection;", "Ljava/util/List;"))
internal object TelFp110 : Fingerprint(definingClass = "LX/0dJe;", name = "A02", parameters = listOf("Lkotlin/jvm/functions/Function2;", "I"))
internal object TelFp111 : Fingerprint(definingClass = "Landroidx/compose/ui/platform/AndroidComposeView;", name = "GAP", parameters = listOf("LX/02pv;", "Lkotlin/jvm/functions/Function2;"))
internal object TelFp112 : Fingerprint(definingClass = "Landroidx/compose/runtime/CompositionImpl;", name = "DUz", parameters = listOf("LX/00oJ;", "Ljava/lang/Object;"))
internal object TelFp113 : Fingerprint(definingClass = "LX/00JG;", name = "A09", parameters = listOf("LX/00Yb;", "Ljava/util/List;"))
internal object TelFp114 : Fingerprint(definingClass = "LX/00JG;", name = "E8B", parameters = listOf("Landroid/view/View;", "LX/00Yb;"))
internal object TelFp115 : Fingerprint(definingClass = "LX/00QC;", name = "G5o", parameters = listOf("LX/00oY;", "Lkotlin/jvm/functions/Function1;", "I"))
internal object TelFp116 : Fingerprint(definingClass = "LX/00QC;", name = "G5p", parameters = listOf("LX/00oY;", "Lkotlin/jvm/functions/Function1;", "I"))
internal object TelFp117 : Fingerprint(definingClass = "LX/00jW;", name = "A02", parameters = listOf("LX/00jY;", "Ljava/lang/String;"))
internal object TelFp118 : Fingerprint(definingClass = "LX/00qD;", name = "put", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp119 : Fingerprint(definingClass = "LX/01bL;", name = "DUz", parameters = listOf("LX/00oJ;", "Ljava/lang/Object;"))
internal object TelFp120 : Fingerprint(definingClass = "LX/03xK;", name = "A01", parameters = listOf("Ljava/lang/Object;", "LX/02pv;"))
internal object TelFp121 : Fingerprint(definingClass = "LX/02Yb;", name = "A0S", parameters = listOf("LX/0aqa;", "LX/09dz;"))
internal object TelFp122 : Fingerprint(definingClass = "LX/05i8;", name = "DU3", parameters = listOf("LX/07t4;", "LX/07t7;", "LX/04h2;", "I"))
internal object TelFp123 : Fingerprint(definingClass = "LX/05i9;", name = "DU3", parameters = listOf("LX/07t4;", "LX/07t7;", "LX/04h2;", "I"))
internal object TelFp124 : Fingerprint(definingClass = "LX/05n8;", name = "A0A", parameters = listOf("LX/04i4;", "Z"))
internal object TelFp125 : Fingerprint(definingClass = "LX/05o5;", name = "DU3", parameters = listOf("LX/07t4;", "LX/07t7;", "LX/04h2;", "I"))
internal object TelFp126 : Fingerprint(definingClass = "LX/05o6;", name = "DU3", parameters = listOf("LX/07t4;", "LX/07t7;", "LX/04h2;", "I"))
internal object TelFp127 : Fingerprint(definingClass = "LX/05o7;", name = "DU3", parameters = listOf("LX/07t4;", "LX/07t7;", "LX/04h2;", "I"))
internal object TelFp128 : Fingerprint(definingClass = "LX/05o8;", name = "DU3", parameters = listOf("LX/07t4;", "LX/07t7;", "LX/04h2;", "I"))
internal object TelFp129 : Fingerprint(definingClass = "LX/06Kg;", name = "FFk", parameters = listOf("Landroid/app/Activity;", "LX/0DmK;", "Lcom/instagram/common/session/UserSession;"))
internal object TelFp130 : Fingerprint(definingClass = "LX/08RI;", name = "A0R", parameters = listOf("LX/02wt;", "LX/02wx;", "Ljava/lang/String;"))
internal object TelFp131 : Fingerprint(definingClass = "LX/0Egj;", name = "A00", parameters = listOf("Lcom/instagram/common/session/UserSession;", "Ljava/lang/String;", "Ljava/util/List;"))
internal object TelFp132 : Fingerprint(definingClass = "LX/0Egj;", name = "A01", parameters = listOf("Lcom/instagram/common/session/UserSession;", "Ljava/lang/String;", "Ljava/util/List;", "Ljava/util/List;"))
internal object TelFp133 : Fingerprint(definingClass = "LX/0Fyt;", name = "A00", parameters = listOf("Lcom/instagram/common/session/UserSession;", "Z"))
internal object TelFp134 : Fingerprint(definingClass = "LX/0GqP;", name = "A06", parameters = listOf("LX/05Bp;", "Lcom/instagram/common/session/UserSession;", "I"))
internal object TelFp135 : Fingerprint(definingClass = "LX/0GuO;", name = "A09", parameters = listOf("Landroid/content/Context;", "LX/02wt;", "LX/03oy;", "LX/06ra;", "LX/0hil;", "Lcom/instagram/profile/intf/UserDetailEntryInfo;", "Lcom/instagram/search/common/analytics/SearchContext;", "LX/0SEN;", "LX/0AEz;", "LX/03A9;", "Ljava/lang/Boolean;", "Ljava/lang/Double;", "Ljava/lang/Integer;", "Ljava/lang/Long;", "Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;", "Ljava/lang/String;", "Z"))
internal object TelFp136 : Fingerprint(definingClass = "LX/0GvP;", name = "A09", parameters = listOf("LX/0A57;", "Ljava/lang/String;"))
internal object TelFp137 : Fingerprint(definingClass = "LX/0FjJ;", name = "A07", parameters = listOf("LX/06Ag;", "Lcom/instagram/common/session/UserSession;", "LX/06Af;", "Z"))
internal object TelFp138 : Fingerprint(definingClass = "Lcom/meta/genai/c2pa/C2paJni;", name = "restoreJpegXmp", parameters = listOf("Ljava/lang/String;", "[B"))
internal object TelFp139 : Fingerprint(definingClass = "Landroidx/compose/runtime/ProduceStateScopeImpl;", name = "AGW", parameters = listOf("LX/02pv;", "Lkotlin/jvm/functions/Function0;"))
internal object TelFp140 : Fingerprint(definingClass = "LX/0Jjm;", name = "FFk", parameters = listOf("Landroid/app/Activity;", "LX/0DmK;", "Lcom/instagram/common/session/UserSession;"))
internal object TelFp141 : Fingerprint(definingClass = "LX/0JtR;", name = "A01", parameters = listOf("Ljava/io/File;", "Lkotlin/jvm/functions/Function1;"))
internal object TelFp142 : Fingerprint(definingClass = "LX/02E9;", name = "A0u", parameters = listOf("Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;"))
internal object TelFp143 : Fingerprint(definingClass = "LX/0Ejh;", name = "A00", parameters = listOf("Landroid/content/Context;", "Ljava/lang/String;"))
internal object TelFp144 : Fingerprint(definingClass = "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;", name = "A00", parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "LX/02pv;"))
internal object TelFp145 : Fingerprint(definingClass = "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;", name = "A01", parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "LX/02pv;"))
internal object TelFp146 : Fingerprint(definingClass = "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;", name = "A02", parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "LX/02pv;"))
internal object TelFp147 : Fingerprint(definingClass = "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;", name = "A03", parameters = listOf("Ljava/lang/String;", "Ljava/lang/String;", "LX/02pv;"))
internal object TelFp148 : Fingerprint(definingClass = "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;", name = "A04", parameters = listOf("Ljava/lang/String;", "LX/02pv;"))
internal object TelFp149 : Fingerprint(definingClass = "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;", name = "A05", parameters = listOf("Ljava/lang/String;", "LX/02pv;", "Z"))
internal object TelFp150 : Fingerprint(definingClass = "LX/0Ogx;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp151 : Fingerprint(definingClass = "LX/0Oig;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp152 : Fingerprint(definingClass = "LX/022S;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp153 : Fingerprint(definingClass = "LX/034R;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp154 : Fingerprint(definingClass = "LX/0NZr;", name = "BC8", parameters = listOf("LX/0Usn;", "LX/0NKV;", "LX/0hMi;", "Lcom/instagram/compose/ui/snackbar/SnackbarHostState;", "I"))
internal object TelFp155 : Fingerprint(definingClass = "LX/0Nf1;", name = "AGs", parameters = listOf("LX/00oE;", "Ljava/lang/Integer;"))
internal object TelFp156 : Fingerprint(definingClass = "LX/0Qxk;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp157 : Fingerprint(definingClass = "LX/0Qyj;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp158 : Fingerprint(definingClass = "LX/0RA4;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp159 : Fingerprint(definingClass = "LX/0RAF;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp160 : Fingerprint(definingClass = "LX/0RaA;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp161 : Fingerprint(definingClass = "LX/0RaI;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp162 : Fingerprint(definingClass = "LX/0Rab;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp163 : Fingerprint(definingClass = "LX/0Rai;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp164 : Fingerprint(definingClass = "LX/0Rak;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp165 : Fingerprint(definingClass = "LX/0Ral;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp166 : Fingerprint(definingClass = "LX/0Ran;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp167 : Fingerprint(definingClass = "LX/0Rat;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp168 : Fingerprint(definingClass = "LX/0Rau;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp169 : Fingerprint(definingClass = "LX/0SmA;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;"))
internal object TelFp170 : Fingerprint(definingClass = "LX/0Sml;", name = "invoke", parameters = listOf("Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;", "Ljava/lang/Object;"))

@Suppress("unused")
val debugTelemetryPatch = patch(
    name = "Debug: Log telemetry candidate calls",
    description = "Temporary diagnostic patch - logs every call to a structurally-plausible telemetry/analytics builder candidate, to find the real one by call frequency.",
    default = false,
) {
    compatibleWith(Constants.COMPATIBILITY_BASEL)

    execute {
        val targets = listOf(
            TelFp0 to "LX/02ju;;A01",
            TelFp1 to "LX/02jw;;A01",
            TelFp2 to "LX/02ks;;A01",
            TelFp3 to "LX/02so;;A22",
            TelFp4 to "Lcom/facebook/pando/NodeStoreJNI;;fieldStateForNodeKey\$fbandroid_libraries_pando_graphql_pando_graphql",
            TelFp5 to "LX/03zp;;AWn",
            TelFp6 to "LX/03zs;;AWn",
            TelFp7 to "LX/03zt;;AWn",
            TelFp8 to "LX/03zu;;AWn",
            TelFp9 to "LX/03zv;;AWn",
            TelFp10 to "LX/03zw;;AWn",
            TelFp11 to "LX/04A1;;AWn",
            TelFp12 to "LX/04A2;;AWn",
            TelFp13 to "LX/04A6;;AWn",
            TelFp14 to "LX/04A7;;AWn",
            TelFp15 to "LX/04A8;;AWn",
            TelFp16 to "LX/04AA;;AWn",
            TelFp17 to "LX/04AF;;AWn",
            TelFp18 to "LX/04AI;;AWn",
            TelFp19 to "LX/04AJ;;AWn",
            TelFp20 to "Landroidx/room/ObservedTableVersions;;A00",
            TelFp21 to "LX/05ma;;A0z",
            TelFp22 to "LX/06gA;;A02",
            TelFp23 to "LX/06kh;;A06",
            TelFp24 to "Lcom/instagram/pendingmedia/model/ErrorType\$Companion;;A03",
            TelFp25 to "LX/08qe;;A03",
            TelFp26 to "LX/09sg;;A05",
            TelFp27 to "LX/09ta;;A08",
            TelFp28 to "LX/0Fak;;A00",
            TelFp29 to "LX/0MUw;;A04",
            TelFp30 to "LX/0MWo;;A03",
            TelFp31 to "LX/0Ml8;;A02",
            TelFp32 to "LX/0NDS;;A07",
            TelFp33 to "LX/0NGB;;A0T",
            TelFp34 to "LX/0QlW;;emit",
            TelFp35 to "LX/0Qy2;;A01",
            TelFp36 to "LX/0Rgu;;A05",
            TelFp37 to "LX/0Rgu;;A06",
            TelFp38 to "LX/0SBK;;A0E",
            TelFp39 to "LX/0UCx;;AOk",
            TelFp40 to "LX/0UDj;;AOk",
            TelFp41 to "LX/0UDk;;AOk",
            TelFp42 to "LX/0crl;;invoke",
            TelFp43 to "LX/0Wie;;A01",
            TelFp44 to "LX/0bb1;;A01",
            TelFp45 to "LX/0cpo;;A01",
            TelFp46 to "LX/0doP;;A04",
            TelFp47 to "LX/0eAk;;A0A",
            TelFp48 to "LX/0mkg;;ALD",
            TelFp49 to "LX/0oaW;;AJp",
            TelFp50 to "LX/0oaf;;AJp",
            TelFp51 to "LX/0sa8;;invoke",
            TelFp52 to "LX/0UiR;;A0R",
            TelFp53 to "LX/0aw0;;A00",
            TelFp54 to "LX/0aw0;;A01",
            TelFp55 to "LX/0bex;;A03",
            TelFp56 to "LX/0bgb;;A02",
            TelFp57 to "LX/0bit;;A03",
            TelFp58 to "LX/0bji;;A08",
            TelFp59 to "LX/0bkq;;A04",
            TelFp60 to "LX/0bkr;;A04",
            TelFp61 to "LX/0bld;;A05",
            TelFp62 to "LX/0bpO;;A0H",
            TelFp63 to "LX/0bpO;;A0I",
            TelFp64 to "LX/0bpd;;A0L",
            TelFp65 to "LX/0cjj;;AOk",
            TelFp66 to "LX/0fjd;;A03",
            TelFp67 to "LX/0gdr;;DU3",
            TelFp68 to "LX/0gds;;DU3",
            TelFp69 to "LX/0gmv;;ALD",
            TelFp70 to "Lcom/instagram/quicksnap/viewer/compose/AnimatedReactionSetState;;A01",
            TelFp71 to "LX/0YgD;;A02",
            TelFp72 to "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;;A08",
            TelFp73 to "Lcom/instagram/basel/common/ui/valuefield/EditableValueLabelKt\$EditableValueLabelInput\$signedNumberInputInterceptor\$1\$1;;DUe",
            TelFp74 to "LX/0b3p;;GEn",
            TelFp75 to "LX/0b3z;;GEn",
            TelFp76 to "LX/0bOz;;A01",
            TelFp77 to "LX/0Q6Q;;A0R",
            TelFp78 to "LX/0Q6Q;;A0S",
            TelFp79 to "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;;A0u",
            TelFp80 to "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;;A0x",
            TelFp81 to "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;;A0y",
            TelFp82 to "Lcom/fasterxml/jackson/databind/deser/std/StdDeserializer;;A10",
            TelFp83 to "LX/0mnC;;A05",
            TelFp84 to "Lcom/facebook/wearable/common/comms/hera/shared/logging/MutableDeviceInfo;;getMessage",
            TelFp85 to "LX/0ncG;;FXt",
            TelFp86 to "LX/0oeO;;A01",
            TelFp87 to "LX/0oeO;;A02",
            TelFp88 to "LX/0pyh;;A0L",
            TelFp89 to "LX/0D9h;;A0k",
            TelFp90 to "LX/0WHs;;A01",
            TelFp91 to "LX/0fv2;;A03",
            TelFp92 to "LX/0h1l;;A0J",
            TelFp93 to "LX/0iRM;;FJL",
            TelFp94 to "LX/0nBF;;createContext",
            TelFp95 to "LX/0nBG;;createContext",
            TelFp96 to "LX/0m3N;;A04",
            TelFp97 to "Lcom/facebook/phonenumbers/PhoneNumberUtil;;A0F",
            TelFp98 to "Lcom/facebook/phonenumbers/PhoneNumberUtil;;A0G",
            TelFp99 to "LX/0mFV;;A0J",
            TelFp100 to "LX/0uBQ;;invoke",
            TelFp101 to "LX/0teJ;;A02",
            TelFp102 to "Lcom/meta/connectivity/airshield/stream/Framing;;pack",
            TelFp103 to "Lcom/meta/connectivity/airshield/stream/Framing;;unpack",
            TelFp104 to "LX/0vf2;;G8y",
            TelFp105 to "LX/13Zy;;Ety",
            TelFp106 to "LX/1AKO;;put",
            TelFp107 to "LX/0WO7;;A0K",
            TelFp108 to "LX/0WO8;;A0K",
            TelFp109 to "LX/0WP3;;A0K",
            TelFp110 to "LX/0dJe;;A02",
            TelFp111 to "Landroidx/compose/ui/platform/AndroidComposeView;;GAP",
            TelFp112 to "Landroidx/compose/runtime/CompositionImpl;;DUz",
            TelFp113 to "LX/00JG;;A09",
            TelFp114 to "LX/00JG;;E8B",
            TelFp115 to "LX/00QC;;G5o",
            TelFp116 to "LX/00QC;;G5p",
            TelFp117 to "LX/00jW;;A02",
            TelFp118 to "LX/00qD;;put",
            TelFp119 to "LX/01bL;;DUz",
            TelFp120 to "LX/03xK;;A01",
            TelFp121 to "LX/02Yb;;A0S",
            TelFp122 to "LX/05i8;;DU3",
            TelFp123 to "LX/05i9;;DU3",
            TelFp124 to "LX/05n8;;A0A",
            TelFp125 to "LX/05o5;;DU3",
            TelFp126 to "LX/05o6;;DU3",
            TelFp127 to "LX/05o7;;DU3",
            TelFp128 to "LX/05o8;;DU3",
            TelFp129 to "LX/06Kg;;FFk",
            TelFp130 to "LX/08RI;;A0R",
            TelFp131 to "LX/0Egj;;A00",
            TelFp132 to "LX/0Egj;;A01",
            TelFp133 to "LX/0Fyt;;A00",
            TelFp134 to "LX/0GqP;;A06",
            TelFp135 to "LX/0GuO;;A09",
            TelFp136 to "LX/0GvP;;A09",
            TelFp137 to "LX/0FjJ;;A07",
            TelFp138 to "Lcom/meta/genai/c2pa/C2paJni;;restoreJpegXmp",
            TelFp139 to "Landroidx/compose/runtime/ProduceStateScopeImpl;;AGW",
            TelFp140 to "LX/0Jjm;;FFk",
            TelFp141 to "LX/0JtR;;A01",
            TelFp142 to "LX/02E9;;A0u",
            TelFp143 to "LX/0Ejh;;A00",
            TelFp144 to "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;;A00",
            TelFp145 to "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;;A01",
            TelFp146 to "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;;A02",
            TelFp147 to "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;;A03",
            TelFp148 to "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;;A04",
            TelFp149 to "Lcom/instagram/barcelona/magicrecs/repository/MagicWordRecsRecommendationRepository;;A05",
            TelFp150 to "LX/0Ogx;;invoke",
            TelFp151 to "LX/0Oig;;invoke",
            TelFp152 to "LX/022S;;invoke",
            TelFp153 to "LX/034R;;invoke",
            TelFp154 to "LX/0NZr;;BC8",
            TelFp155 to "LX/0Nf1;;AGs",
            TelFp156 to "LX/0Qxk;;invoke",
            TelFp157 to "LX/0Qyj;;invoke",
            TelFp158 to "LX/0RA4;;invoke",
            TelFp159 to "LX/0RAF;;invoke",
            TelFp160 to "LX/0RaA;;invoke",
            TelFp161 to "LX/0RaI;;invoke",
            TelFp162 to "LX/0Rab;;invoke",
            TelFp163 to "LX/0Rai;;invoke",
            TelFp164 to "LX/0Rak;;invoke",
            TelFp165 to "LX/0Ral;;invoke",
            TelFp166 to "LX/0Ran;;invoke",
            TelFp167 to "LX/0Rat;;invoke",
            TelFp168 to "LX/0Rau;;invoke",
            TelFp169 to "LX/0SmA;;invoke",
            TelFp170 to "LX/0Sml;;invoke",
        )
        targets.forEach { (fp, tag) ->
            fp.method.addInstructions(
                0,
                """
                    const-string t0, "$TEL_LOG_TAG"
                    const-string t1, "TAGPLACEHOLDER"
                    invoke-static {t0, t1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
                """.trimIndent().replace("TAGPLACEHOLDER", tag),
            )
        }
    }
}

// 459.0.0.54.68 diagnostic build.
