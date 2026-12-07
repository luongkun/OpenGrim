__int64 *__fastcall sub_46EF35CA89F0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        __int64 (__fastcall *a18)(),
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        void *a45,
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+358h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x618] = 0;
      *(_OWORD *)&STACK[0x628] = 0;
      *(_OWORD *)&STACK[0x638] = 0;
      *(_OWORD *)&STACK[0x648] = 0;
      v67 = &unk_46EF43E2E997;
      a5 = &unk_46EF43E47810;
      a6 = sub_46EF41DF8220;
      a7 = &unk_46EF43E2E568;
      a8 = &unk_46EF43E37D4C;
      a9 = sub_46EF41DF9800;
      a10 = &unk_46EF43E2F38B;
      a11 = &unk_46EF43E37FF5;
      a12 = sub_46EF41DF9900;
      a13 = &unk_46EF43E2F4EC;
      a14 = &unk_46EF43E37FFE;
      a15 = sub_46EF41DFBA40;
      a16 = &unk_46EF43E2E711;
      a17 = &unk_46EF43E37FFE;
      a18 = sub_46EF41DFC610;
      a19 = &unk_46EF43E2E85E;
      a20 = &unk_46EF43E38016;
      a21 = sub_46EF41DFE410;
      a22 = &unk_46EF43E2E56E;
      a23 = &unk_46EF43E38030;
      a24 = sub_46EF41E3B0D0;
      a25 = &unk_46EF43E2E75B;
      a26 = &unk_46EF43E38016;
      a27 = sub_46EF41DFEEA0;
      a28 = &unk_46EF43E2E8F7;
      a29 = &unk_46EF43E38016;
      a30 = sub_46EF41DFF930;
      a31 = &unk_46EF43E2F007;
      a32 = &unk_46EF43E3F302;
      a33 = sub_46EF41E003C0;
      a34 = &unk_46EF43E2F3A1;
      a35 = &unk_46EF43E38040;
      a36 = sub_46EF41E018C0;
      a37 = &unk_46EF43E2E568;
      a38 = &unk_46EF43E2E23E;
      a39 = sub_46EF41E0CB50;
      a40 = &unk_46EF43E2E354;
      a41 = &unk_46EF43E47824;
      a42 = sub_46EF41E10150;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E229;
      a45 = &unk_46EF41E242A0;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2EC80;
      a48 = sub_46EF41E242B0;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2ECA0;
      a51 = sub_46EF41E24A40;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2ECC0;
      a54 = sub_46EF41E26770;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2ECF0;
      a57 = sub_46EF41E288E0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E4C0;
      a60 = sub_46EF41E26870;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E238;
      a63 = sub_46EF41E27A20;
      a64 = &unk_46EF43E2E227;
      STACK[0x540] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x548] = (unsigned __int64)sub_46EF41E29420;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x558] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x560] = (unsigned __int64)sub_46EF41E2DF60;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x570] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x578] = (unsigned __int64)sub_46EF41E2E740;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x588] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x590] = (unsigned __int64)sub_46EF41E2EBC0;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x5A0] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x5A8] = (unsigned __int64)sub_46EF41E2EFA0;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5B8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5C0] = (unsigned __int64)sub_46EF41E30F80;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5D8] = (unsigned __int64)sub_46EF41E31700;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x5F0] = (unsigned __int64)sub_46EF41E31B60;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x608] = (unsigned __int64)sub_46EF41E35080;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x620] = (unsigned __int64)sub_46EF41E36E90;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x638] = (unsigned __int64)sub_46EF41E37510;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E47830;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x650] = (unsigned __int64)sub_46EF41E386C0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            32);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
